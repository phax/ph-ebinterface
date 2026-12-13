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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

import org.jspecify.annotations.NonNull;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.helger.base.io.stream.StreamHelper;
import com.helger.collection.commons.CommonsArrayList;
import com.helger.collection.commons.ICommonsList;
import com.helger.diagnostics.error.IError;
import com.helger.diagnostics.error.level.EErrorLevel;
import com.helger.diagnostics.error.list.ErrorList;
import com.helger.ebinterface.EEbInterfaceTestFiles;
import com.helger.ebinterface.EbInterface42Marshaller;
import com.helger.ebinterface.EbInterface43Marshaller;
import com.helger.ebinterface.v42.Ebi42InvoiceType;
import com.helger.ebinterface.v42.Ebi42ListLineItemType;
import com.helger.ebinterface.v43.Ebi43InvoiceType;
import com.helger.ebinterface.v43.Ebi43ListLineItemType;
import com.helger.ebinterface.v43.Ebi43OrderReferenceDetailType;
import com.helger.ebinterface.v43.Ebi43OtherVATableTaxBaseType;
import com.helger.ebinterface.v43.Ebi43OtherVATableTaxType;
import com.helger.ebinterface.v43.Ebi43ReductionAndSurchargeType;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.xml.XMLFactory;
import com.helger.xsds.xmldsig.SignatureType;

import jakarta.xml.bind.JAXBElement;

/**
 * Test class for class {@link EbInterface42To43Upgrader}.
 *
 * @author Philip Helger
 */
public final class EbInterface42To43UpgraderTest
{
  private static final Logger LOGGER = LoggerFactory.getLogger (EbInterface42To43UpgraderTest.class);
  private static final String STEP = "4.2 -> 4.3";
  private static final String ALL_ELEMENTS = "external/ebinterface/v42/upgrade/testinstance-all-elements.xml";

  @NonNull
  private static Ebi42InvoiceType _read (@NonNull final IReadableResource aRes)
  {
    final Ebi42InvoiceType ret = new EbInterface42Marshaller ().read (aRes);
    assertNotNull (aRes.getPath (), ret);
    return ret;
  }

  @NonNull
  private static EbInterfaceUpgradeContext _createContext ()
  {
    final EbInterfaceUpgradeContext aCtx = new EbInterfaceUpgradeContext (null);
    aCtx.setCurrentStep (STEP);
    return aCtx;
  }

  @NonNull
  private static Ebi43InvoiceType _convert (@NonNull final Ebi42InvoiceType aSrc,
                                            @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    final Ebi42InvoiceType aSrcCopy = aSrc.clone ();
    final Ebi43InvoiceType ret = new EbInterface42To43Upgrader (aCtx).convert (aSrc);
    assertNotNull (ret);
    // Source must not be modified (compared as XML, because the list getters create empty lists)
    final EbInterface42Marshaller aMarshaller = new EbInterface42Marshaller ();
    assertEquals (aMarshaller.getAsString (aSrcCopy), aMarshaller.getAsString (aSrc));
    for (final IError aError : aCtx.errorList ())
      LOGGER.info ("  " + aError.getAsString (Locale.US));
    return ret;
  }

  @NonNull
  private static Document _assertValid (@NonNull final Ebi43InvoiceType aInvoice)
  {
    final ErrorList aErrorList = new ErrorList ();
    final Document aDoc = new EbInterface43Marshaller ().setCollectErrors (aErrorList).getAsDocument (aInvoice);
    assertTrue (aErrorList.toString (), aErrorList.containsNoError ());
    assertNotNull (aDoc);
    return aDoc;
  }

  @NonNull
  private static String _withoutNamespaceDeclarations (@NonNull final String sXML)
  {
    return sXML.replaceAll ("\\s+xmlns(:\\w+)?=\"[^\"]*\"", "");
  }

  @Test
  public void testAllTestFiles ()
  {
    final ICommonsList <IReadableResource> aFiles = new CommonsArrayList <> (EEbInterfaceTestFiles.V42.getTestResources ());
    aFiles.add (new ClassPathResource (ALL_ELEMENTS));
    for (final IReadableResource aRes : aFiles)
    {
      LOGGER.info ("Upgrading " + aRes.getPath ());
      final Ebi42InvoiceType aSrc = _read (aRes);
      final EbInterfaceUpgradeContext aCtx = _createContext ();
      final Ebi43InvoiceType aDst = _convert (aSrc, aCtx);
      // No warnings or errors expected
      assertTrue (aRes.getPath () + " - " + aCtx.errorList (), aCtx.errorList ().isEmpty ());
      _assertValid (aDst);
    }
  }

  @Test
  public void testAllElements ()
  {
    final ClassPathResource aRes = new ClassPathResource (ALL_ELEMENTS);
    final Ebi42InvoiceType aSrc = _read (aRes);
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi43InvoiceType aDst = _convert (aSrc, aCtx);
    assertTrue (aCtx.errorList ().isEmpty ());
    final Document aDstDoc = _assertValid (aDst);

    // The result must be identical to the 4.3 version of the same document, which differs only in
    // the namespace URIs
    final String sExpectedXML = StreamHelper.getAllBytesAsString (aRes, StandardCharsets.UTF_8)
                                            .replace ("http://www.ebinterface.at/schema/4p2/",
                                                      "http://www.ebinterface.at/schema/4p3/");
    final Ebi43InvoiceType aExpected = new EbInterface43Marshaller ().read (sExpectedXML);
    assertNotNull (aExpected);
    // Ignore namespace declarations, because the copied custom elements keep the namespace
    // declarations of the source document
    final EbInterface43Marshaller aMarshaller43 = new EbInterface43Marshaller ();
    assertEquals (_withoutNamespaceDeclarations (aMarshaller43.getAsString (aExpected)),
                  _withoutNamespaceDeclarations (aMarshaller43.getAsString (aDst)));
    assertNotNull (aDstDoc);

    // Derived types
    assertTrue (aDst.getBiller ().getOrderReference () instanceof Ebi43OrderReferenceDetailType);
    final Ebi43ListLineItemType aLine = aDst.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (0);
    final ICommonsList <JAXBElement <?>> aRSLines = new CommonsArrayList <> (aLine.getReductionAndSurchargeListLineItemDetails ()
                                                                                    .getReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem ());
    assertEquals (3, aRSLines.size ());
    assertEquals ("SurchargeListLineItem", aRSLines.get (1).getName ().getLocalPart ());
    assertTrue (aRSLines.get (1).getValue () instanceof Ebi43ReductionAndSurchargeType);
    assertEquals (Ebi43OtherVATableTaxBaseType.class, aRSLines.get (2).getValue ().getClass ());
    assertTrue (aDst.getReductionAndSurchargeDetails ()
                    .getReductionOrSurchargeOrOtherVATableTaxAtIndex (2)
                    .getValue () instanceof Ebi43OtherVATableTaxType);

    // Simple values (enumerations in 4.1)
    assertEquals ("EUR", aDst.getInvoiceCurrency ());
    assertEquals ("ger", aDst.getLanguage ());
    assertEquals ("AT", aDst.getBiller ().getAddress ().getCountry ().getCountryCode ());
    assertEquals ("Österreich", aDst.getBiller ().getAddress ().getCountry ().getValue ());
    assertEquals ("I3939", aLine.getArticleNumberAtIndex (0).getValue ());

    // Custom content is a deep copy
    final Object aSrcAny = aSrc.getTax ().getTaxExtension ().getCustom ().getAny ();
    final Object aDstAny = aDst.getTax ().getTaxExtension ().getCustom ().getAny ();
    assertTrue (aDstAny instanceof Element);
    assertNotSame (aSrcAny, aDstAny);
    assertEquals ("urn:example:other", ((Element) aDstAny).getNamespaceURI ());
  }

  @Test
  public void testSignature ()
  {
    final Ebi42InvoiceType aSrc = _read (new ClassPathResource (ALL_ELEMENTS));
    aSrc.setSignature (new SignatureType ());
    final EbInterfaceUpgradeContext aCtx = new EbInterfaceUpgradeContext (null);
    aCtx.setCurrentStep (STEP);
    final Ebi43InvoiceType aDst = new EbInterface42To43Upgrader (aCtx).convert (aSrc);
    assertFalse (aCtx.hasErrors ());
    assertNull (aDst.getSignature ());
    assertTrue (aCtx.errorList ()
                    .containsAny (x -> x.hasErrorLevel (EErrorLevel.WARN) &&
                                       "Invoice/Signature".equals (x.getErrorFieldName ())));
    _assertValid (aDst);
  }

  @Test
  public void testCarryOver ()
  {
    final Ebi42InvoiceType aSrc = _read (new ClassPathResource (ALL_ELEMENTS));
    final Ebi42ListLineItemType aSrcLine = aSrc.getDetails ().getItemListAtIndex (1).getListLineItemAtIndex (0);
    final Document aDoc = XMLFactory.newDocument ();
    final Element aElement1 = aDoc.createElementNS ("urn:example", "a");
    final Element aElement2 = aDoc.createElementNS ("urn:example", "b");

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    aCtx.addCarryOverElement (aSrc, aElement1);
    aCtx.addCarryOverElement (aSrcLine, aElement2);
    final Ebi43InvoiceType aDst = _convert (aSrc, aCtx);
    assertFalse (aCtx.hasErrors ());

    final ICommonsList <Element> aInvoiceElements = aCtx.removeCarryOverElements (aDst);
    assertEquals (1, aInvoiceElements.size ());
    assertSame (aElement1, aInvoiceElements.get (0));
    final ICommonsList <Element> aLineElements = aCtx.removeCarryOverElements (aDst.getDetails ()
                                                                                   .getItemListAtIndex (1)
                                                                                   .getListLineItemAtIndex (0));
    assertEquals (1, aLineElements.size ());
    assertSame (aElement2, aLineElements.get (0));
    assertFalse (aCtx.hasCarryOverElements ());
  }
}
