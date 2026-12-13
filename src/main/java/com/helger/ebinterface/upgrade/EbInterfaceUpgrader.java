/*
 * Copyright (C) 2014-2026 Philip Helger (www.helger.com)
 * philip[at]helger[dot]com
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.helger.ebinterface.upgrade;

import java.time.LocalDate;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.ebinterface.EEbInterfaceVersion;
import com.helger.ebinterface.EbInterface302Marshaller;
import com.helger.ebinterface.EbInterface30Marshaller;
import com.helger.ebinterface.EbInterface40Marshaller;
import com.helger.ebinterface.EbInterface41Marshaller;
import com.helger.ebinterface.EbInterface42Marshaller;
import com.helger.ebinterface.EbInterface43Marshaller;
import com.helger.ebinterface.EbInterface50Marshaller;
import com.helger.ebinterface.EbInterface60Marshaller;
import com.helger.ebinterface.EbInterface61Marshaller;
import com.helger.ebinterface.v30.Ebi30InvoiceType;
import com.helger.ebinterface.v302.Ebi302InvoiceType;
import com.helger.ebinterface.v40.Ebi40InvoiceType;
import com.helger.ebinterface.v41.Ebi41InvoiceType;
import com.helger.ebinterface.v42.Ebi42InvoiceType;
import com.helger.ebinterface.v43.Ebi43InvoiceType;
import com.helger.ebinterface.v50.Ebi50InvoiceType;
import com.helger.ebinterface.v60.Ebi60InvoiceType;
import com.helger.ebinterface.v61.Ebi61InvoiceType;
import com.helger.xsds.xmldsig.CXMLDSig;

/**
 * Upgrades ebInterface invoices of any supported version (3.0 and later) to the latest ebInterface
 * version (6.1). The upgrade runs in steps from version to version. Steps that would lose
 * information are skipped: ebInterface 4.3 is upgraded directly to 6.1, because ebInterface 5.0
 * cannot represent all information of 4.3 (e.g. below the line items). Information that the latest
 * version cannot represent otherwise is kept in <code>Extension/Custom</code> elements, and each
 * such case is reported as a warning.<br>
 * XML signatures are always removed, because they become invalid by the upgrade.<br>
 * The resulting invoice is validated against the XML Schema of the latest version.
 *
 * @author Philip Helger
 * @since 8.2.0
 */
@NotThreadSafe
public class EbInterfaceUpgrader
{
  /**
   * The invoice date of the cancelled original document that is used, if the source document is an
   * ebInterface 3.0, 3.02 or 4.0 cancellation document and no date was provided via
   * {@link #setCancelledOriginalDocumentDate(LocalDate)}.
   */
  public static final LocalDate DEFAULT_CANCELLED_ORIGINAL_DOCUMENT_DATE = LocalDate.of (1900, 1, 1);

  private LocalDate m_aCancelledOriginalDocumentDate;

  public EbInterfaceUpgrader ()
  {}

  /**
   * @return The date of the cancelled original document to use, if the source document is an
   *         ebInterface 3.0, 3.02 or 4.0 cancellation document. May be <code>null</code>.
   */
  @Nullable
  public final LocalDate getCancelledOriginalDocumentDate ()
  {
    return m_aCancelledOriginalDocumentDate;
  }

  /**
   * Set the date of the cancelled original document. ebInterface 3.0, 3.02 and 4.0 only contain the
   * number of the cancelled original document, but the latest ebInterface version also requires its
   * date. If this date is not provided, {@link #DEFAULT_CANCELLED_ORIGINAL_DOCUMENT_DATE} is used and
   * a warning is reported.
   *
   * @param aCancelledOriginalDocumentDate
   *        The invoice date of the cancelled original document. May be <code>null</code>.
   * @return this for chaining
   */
  @NonNull
  public final EbInterfaceUpgrader setCancelledOriginalDocumentDate (@Nullable final LocalDate aCancelledOriginalDocumentDate)
  {
    m_aCancelledOriginalDocumentDate = aCancelledOriginalDocumentDate;
    return this;
  }

  @NonNull
  private EbInterfaceUpgradeContext _createContext ()
  {
    return new EbInterfaceUpgradeContext (m_aCancelledOriginalDocumentDate);
  }

  @NonNull
  private static EbInterfaceUpgradeResult _finish (@NonNull final EEbInterfaceVersion eSourceVersion,
                                                   @Nullable final Ebi61InvoiceType aInvoice,
                                                   @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    if (aInvoice == null || aCtx.hasErrors ())
      return new EbInterfaceUpgradeResult (eSourceVersion, null, aCtx.errorList ());

    aCtx.setCurrentStep ("validation");
    if (aCtx.hasCarryOverElements ())
      aCtx.addError ("Invoice", "Internal error: not all information of older versions was transferred");

    // Validate against the XML Schema
    final Document aDoc = new EbInterface61Marshaller ().setCollectErrors (aCtx.errorList ()).getAsDocument (aInvoice);
    if (aDoc == null && !aCtx.hasErrors ())
      aCtx.addError ("Invoice", "The upgraded invoice could not be serialised");

    return new EbInterfaceUpgradeResult (eSourceVersion, aCtx.hasErrors () ? null : aInvoice, aCtx.errorList ());
  }

  @Nullable
  private static Ebi61InvoiceType _from60 (@NonNull final Ebi60InvoiceType aSrc,
                                           @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    aCtx.setCurrentStep ("6.0 -> 6.1");
    return new EbInterface60To61Upgrader (aCtx).convert (aSrc);
  }

  @Nullable
  private static Ebi61InvoiceType _from50 (@NonNull final Ebi50InvoiceType aSrc,
                                           @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    aCtx.setCurrentStep ("5.0 -> 6.0");
    final Ebi60InvoiceType aNext = new EbInterface50To60Upgrader (aCtx).convert (aSrc);
    return aCtx.hasErrors () ? null : _from60 (aNext, aCtx);
  }

  @Nullable
  private static Ebi61InvoiceType _from43 (@NonNull final Ebi43InvoiceType aSrc,
                                           @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    // Directly to 6.1 to not lose information
    aCtx.setCurrentStep ("4.3 -> 6.1");
    return new EbInterface43To61Upgrader (aCtx).convert (aSrc);
  }

  @Nullable
  private static Ebi61InvoiceType _from42 (@NonNull final Ebi42InvoiceType aSrc,
                                           @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    aCtx.setCurrentStep ("4.2 -> 4.3");
    final Ebi43InvoiceType aNext = new EbInterface42To43Upgrader (aCtx).convert (aSrc);
    return aCtx.hasErrors () ? null : _from43 (aNext, aCtx);
  }

  @Nullable
  private static Ebi61InvoiceType _from41 (@NonNull final Ebi41InvoiceType aSrc,
                                           @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    aCtx.setCurrentStep ("4.1 -> 4.2");
    final Ebi42InvoiceType aNext = new EbInterface41To42Upgrader (aCtx).convert (aSrc);
    return aCtx.hasErrors () ? null : _from42 (aNext, aCtx);
  }

  @Nullable
  private static Ebi61InvoiceType _from40 (@NonNull final Ebi40InvoiceType aSrc,
                                           @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    aCtx.setCurrentStep ("4.0 -> 4.1");
    final Ebi41InvoiceType aNext = new EbInterface40To41Upgrader (aCtx).convert (aSrc);
    return aCtx.hasErrors () ? null : _from41 (aNext, aCtx);
  }

  @Nullable
  private static Ebi61InvoiceType _from302 (@NonNull final Ebi302InvoiceType aSrc,
                                            @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    aCtx.setCurrentStep ("3.02 -> 4.0");
    final Ebi40InvoiceType aNext = new EbInterface302To40Upgrader (aCtx).convert (aSrc);
    return aCtx.hasErrors () ? null : _from40 (aNext, aCtx);
  }

  @Nullable
  private static Ebi61InvoiceType _from30 (@NonNull final Ebi30InvoiceType aSrc,
                                           @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    aCtx.setCurrentStep ("3.0 -> 3.02");
    final Ebi302InvoiceType aNext = new EbInterface30To302Upgrader (aCtx).convert (aSrc);
    return aCtx.hasErrors () ? null : _from302 (aNext, aCtx);
  }

  /**
   * Upgrade an ebInterface 3.0 invoice to the latest version.
   *
   * @param aInvoice
   *        The invoice to upgrade. May not be <code>null</code>. It is not modified, because the
   *        upgrade works on a copy.
   * @return The upgrade result. Never <code>null</code>.
   */
  @NonNull
  public EbInterfaceUpgradeResult upgradeToLatest (@NonNull final Ebi30InvoiceType aInvoice)
  {
    ValueEnforcer.notNull (aInvoice, "Invoice");
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    return _finish (EEbInterfaceVersion.V30, _from30 (aInvoice.clone (), aCtx), aCtx);
  }

  /**
   * Upgrade an ebInterface 3.02 invoice to the latest version.
   *
   * @param aInvoice
   *        The invoice to upgrade. May not be <code>null</code>. It is not modified, because the
   *        upgrade works on a copy.
   * @return The upgrade result. Never <code>null</code>.
   */
  @NonNull
  public EbInterfaceUpgradeResult upgradeToLatest (@NonNull final Ebi302InvoiceType aInvoice)
  {
    ValueEnforcer.notNull (aInvoice, "Invoice");
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    return _finish (EEbInterfaceVersion.V302, _from302 (aInvoice.clone (), aCtx), aCtx);
  }

  /**
   * Upgrade an ebInterface 4.0 invoice to the latest version.
   *
   * @param aInvoice
   *        The invoice to upgrade. May not be <code>null</code>. It is not modified, because the
   *        upgrade works on a copy.
   * @return The upgrade result. Never <code>null</code>.
   */
  @NonNull
  public EbInterfaceUpgradeResult upgradeToLatest (@NonNull final Ebi40InvoiceType aInvoice)
  {
    ValueEnforcer.notNull (aInvoice, "Invoice");
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    return _finish (EEbInterfaceVersion.V40, _from40 (aInvoice.clone (), aCtx), aCtx);
  }

  /**
   * Upgrade an ebInterface 4.1 invoice to the latest version.
   *
   * @param aInvoice
   *        The invoice to upgrade. May not be <code>null</code>. It is not modified, because the
   *        upgrade works on a copy.
   * @return The upgrade result. Never <code>null</code>.
   */
  @NonNull
  public EbInterfaceUpgradeResult upgradeToLatest (@NonNull final Ebi41InvoiceType aInvoice)
  {
    ValueEnforcer.notNull (aInvoice, "Invoice");
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    return _finish (EEbInterfaceVersion.V41, _from41 (aInvoice.clone (), aCtx), aCtx);
  }

  /**
   * Upgrade an ebInterface 4.2 invoice to the latest version.
   *
   * @param aInvoice
   *        The invoice to upgrade. May not be <code>null</code>. It is not modified, because the
   *        upgrade works on a copy.
   * @return The upgrade result. Never <code>null</code>.
   */
  @NonNull
  public EbInterfaceUpgradeResult upgradeToLatest (@NonNull final Ebi42InvoiceType aInvoice)
  {
    ValueEnforcer.notNull (aInvoice, "Invoice");
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    return _finish (EEbInterfaceVersion.V42, _from42 (aInvoice.clone (), aCtx), aCtx);
  }

  /**
   * Upgrade an ebInterface 4.3 invoice to the latest version.
   *
   * @param aInvoice
   *        The invoice to upgrade. May not be <code>null</code>. It is not modified, because the
   *        upgrade works on a copy.
   * @return The upgrade result. Never <code>null</code>.
   */
  @NonNull
  public EbInterfaceUpgradeResult upgradeToLatest (@NonNull final Ebi43InvoiceType aInvoice)
  {
    ValueEnforcer.notNull (aInvoice, "Invoice");
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    return _finish (EEbInterfaceVersion.V43, _from43 (aInvoice.clone (), aCtx), aCtx);
  }

  /**
   * Upgrade an ebInterface 5.0 invoice to the latest version.
   *
   * @param aInvoice
   *        The invoice to upgrade. May not be <code>null</code>. It is not modified, because the
   *        upgrade works on a copy.
   * @return The upgrade result. Never <code>null</code>.
   */
  @NonNull
  public EbInterfaceUpgradeResult upgradeToLatest (@NonNull final Ebi50InvoiceType aInvoice)
  {
    ValueEnforcer.notNull (aInvoice, "Invoice");
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    return _finish (EEbInterfaceVersion.V50, _from50 (aInvoice.clone (), aCtx), aCtx);
  }

  /**
   * Upgrade an ebInterface 6.0 invoice to the latest version.
   *
   * @param aInvoice
   *        The invoice to upgrade. May not be <code>null</code>. It is not modified, because the
   *        upgrade works on a copy.
   * @return The upgrade result. Never <code>null</code>.
   */
  @NonNull
  public EbInterfaceUpgradeResult upgradeToLatest (@NonNull final Ebi60InvoiceType aInvoice)
  {
    ValueEnforcer.notNull (aInvoice, "Invoice");
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    return _finish (EEbInterfaceVersion.V60, _from60 (aInvoice.clone (), aCtx), aCtx);
  }

  /**
   * "Upgrade" an ebInterface 6.1 invoice to the latest version. As 6.1 is the latest version, only
   * a copy is created and validated.
   *
   * @param aInvoice
   *        The invoice to upgrade. May not be <code>null</code>. It is not modified, because the
   *        upgrade works on a copy.
   * @return The upgrade result. Never <code>null</code>.
   */
  @NonNull
  public EbInterfaceUpgradeResult upgradeToLatest (@NonNull final Ebi61InvoiceType aInvoice)
  {
    ValueEnforcer.notNull (aInvoice, "Invoice");
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    return _finish (EEbInterfaceVersion.V61, aInvoice.clone (), aCtx);
  }

  @Nullable
  private static Element _findWrappedInvoice (@NonNull final Element aSignature)
  {
    final NodeList aNL = aSignature.getElementsByTagNameNS ("*", "Invoice");
    for (int i = 0; i < aNL.getLength (); ++i)
    {
      final Element aElement = (Element) aNL.item (i);
      if (EEbInterfaceVersion.getFromNamespaceURIOrNull (aElement.getNamespaceURI ()) != null)
        return aElement;
    }
    return null;
  }

  /**
   * Upgrade an ebInterface invoice of any supported version, provided as a DOM node, to the latest
   * version. The source document must be valid according to its XML Schema. Documents that have an
   * XML signature as the root element with the invoice inside are supported as well.
   *
   * @param aNode
   *        The document or element containing the invoice. May not be <code>null</code>. It is not
   *        modified.
   * @return The upgrade result. Never <code>null</code>.
   */
  @NonNull
  public EbInterfaceUpgradeResult upgradeToLatest (@NonNull final Node aNode)
  {
    ValueEnforcer.notNull (aNode, "Node");

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    aCtx.setCurrentStep ("read");

    Element aRoot = null;
    if (aNode instanceof final Document aDoc)
      aRoot = aDoc.getDocumentElement ();
    else
      if (aNode instanceof final Element aElement)
        aRoot = aElement;
    if (aRoot == null)
    {
      aCtx.addError ("/", "The passed node is neither a document nor an element");
      return new EbInterfaceUpgradeResult (null, null, aCtx.errorList ());
    }

    if (CXMLDSig.NAMESPACE_URI.equals (aRoot.getNamespaceURI ()) && "Signature".equals (aRoot.getLocalName ()))
    {
      final Element aInvoice = _findWrappedInvoice (aRoot);
      if (aInvoice == null)
      {
        aCtx.addError ("/Signature", "The XML signature does not contain an ebInterface invoice");
        return new EbInterfaceUpgradeResult (null, null, aCtx.errorList ());
      }
      aCtx.addWarning ("/Signature",
                       "The invoice was taken out of the enveloping XML signature. The signature was removed, because it is invalid after the upgrade.");
      aRoot = aInvoice;
    }

    final EEbInterfaceVersion eVersion = EEbInterfaceVersion.getFromNamespaceURIOrNull (aRoot.getNamespaceURI ());
    if (eVersion == null)
    {
      aCtx.addError ("/" + aRoot.getLocalName (),
                     "The namespace URI '" + aRoot.getNamespaceURI () + "' is not a supported ebInterface namespace");
      return new EbInterfaceUpgradeResult (null, null, aCtx.errorList ());
    }

    final Ebi61InvoiceType aResult = switch (eVersion)
    {
      case V30 ->
      {
        final Ebi30InvoiceType aInvoice = new EbInterface30Marshaller ().setCollectErrors (aCtx.errorList ()).read (aRoot);
        yield aInvoice == null ? null : _from30 (aInvoice, aCtx);
      }
      case V302 ->
      {
        final Ebi302InvoiceType aInvoice = new EbInterface302Marshaller ().setCollectErrors (aCtx.errorList ()).read (aRoot);
        yield aInvoice == null ? null : _from302 (aInvoice, aCtx);
      }
      case V40 ->
      {
        final Ebi40InvoiceType aInvoice = new EbInterface40Marshaller ().setCollectErrors (aCtx.errorList ()).read (aRoot);
        yield aInvoice == null ? null : _from40 (aInvoice, aCtx);
      }
      case V41 ->
      {
        final Ebi41InvoiceType aInvoice = new EbInterface41Marshaller ().setCollectErrors (aCtx.errorList ()).read (aRoot);
        yield aInvoice == null ? null : _from41 (aInvoice, aCtx);
      }
      case V42 ->
      {
        final Ebi42InvoiceType aInvoice = new EbInterface42Marshaller ().setCollectErrors (aCtx.errorList ()).read (aRoot);
        yield aInvoice == null ? null : _from42 (aInvoice, aCtx);
      }
      case V43 ->
      {
        final Ebi43InvoiceType aInvoice = new EbInterface43Marshaller ().setCollectErrors (aCtx.errorList ()).read (aRoot);
        yield aInvoice == null ? null : _from43 (aInvoice, aCtx);
      }
      case V50 ->
      {
        final Ebi50InvoiceType aInvoice = new EbInterface50Marshaller ().setCollectErrors (aCtx.errorList ()).read (aRoot);
        yield aInvoice == null ? null : _from50 (aInvoice, aCtx);
      }
      case V60 ->
      {
        final Ebi60InvoiceType aInvoice = new EbInterface60Marshaller ().setCollectErrors (aCtx.errorList ()).read (aRoot);
        yield aInvoice == null ? null : _from60 (aInvoice, aCtx);
      }
      case V61 -> new EbInterface61Marshaller ().setCollectErrors (aCtx.errorList ()).read (aRoot);
    };
    if (aResult == null && !aCtx.hasErrors ())
      aCtx.addError ("/" + aRoot.getLocalName (), "The source document could not be read as an ebInterface invoice");
    return _finish (eVersion, aResult, aCtx);
  }
}
