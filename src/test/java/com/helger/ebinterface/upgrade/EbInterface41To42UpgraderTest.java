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

import java.util.Locale;

import org.jspecify.annotations.NonNull;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.helger.collection.commons.CommonsArrayList;
import com.helger.collection.commons.ICommonsList;
import com.helger.diagnostics.error.IError;
import com.helger.diagnostics.error.level.EErrorLevel;
import com.helger.diagnostics.error.list.ErrorList;
import com.helger.ebinterface.EEbInterfaceTestFiles;
import com.helger.ebinterface.EbInterface41Marshaller;
import com.helger.ebinterface.EbInterface42Marshaller;
import com.helger.ebinterface.v41.Ebi41InvoiceType;
import com.helger.ebinterface.v41.Ebi41ListLineItemType;
import com.helger.ebinterface.v42.Ebi42InvoiceType;
import com.helger.ebinterface.v42.Ebi42ListLineItemType;
import com.helger.ebinterface.v42.Ebi42OrderReferenceDetailType;
import com.helger.ebinterface.v42.Ebi42OtherVATableTaxBaseType;
import com.helger.ebinterface.v42.Ebi42OtherVATableTaxType;
import com.helger.ebinterface.v42.Ebi42ReductionAndSurchargeType;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.xml.XMLFactory;
import com.helger.xsds.xmldsig.SignatureType;

import jakarta.xml.bind.JAXBElement;

/**
 * Test class for class {@link EbInterface41To42Upgrader}.
 *
 * @author Philip Helger
 */
public final class EbInterface41To42UpgraderTest
{
  private static final Logger LOGGER = LoggerFactory.getLogger (EbInterface41To42UpgraderTest.class);
  private static final String STEP = "4.1 -> 4.2";
  private static final String ALL_ELEMENTS = "external/ebinterface/v41/upgrade/testinstance-all-elements.xml";

  @NonNull
  private static Ebi41InvoiceType _read (@NonNull final IReadableResource aRes)
  {
    final Ebi41InvoiceType ret = new EbInterface41Marshaller ().read (aRes);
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
  private static Ebi42InvoiceType _convert (@NonNull final Ebi41InvoiceType aSrc,
                                            @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    final Ebi41InvoiceType aSrcCopy = aSrc.clone ();
    final Ebi42InvoiceType ret = new EbInterface41To42Upgrader (aCtx).convert (aSrc);
    assertNotNull (ret);
    // Source must not be modified (compared as XML, because the list getters create empty lists)
    final EbInterface41Marshaller aMarshaller = new EbInterface41Marshaller ();
    assertEquals (aMarshaller.getAsString (aSrcCopy), aMarshaller.getAsString (aSrc));
    for (final IError aError : aCtx.errorList ())
      LOGGER.info ("  " + aError.getAsString (Locale.US));
    return ret;
  }

  @NonNull
  private static Document _assertValid (@NonNull final Ebi42InvoiceType aInvoice)
  {
    final ErrorList aErrorList = new ErrorList ();
    final Document aDoc = new EbInterface42Marshaller ().setCollectErrors (aErrorList).getAsDocument (aInvoice);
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
    final ICommonsList <IReadableResource> aFiles = new CommonsArrayList <> (EEbInterfaceTestFiles.V41.getTestResources ());
    aFiles.add (new ClassPathResource (ALL_ELEMENTS));
    for (final IReadableResource aRes : aFiles)
    {
      LOGGER.info ("Upgrading " + aRes.getPath ());
      final Ebi41InvoiceType aSrc = _read (aRes);
      final EbInterfaceUpgradeContext aCtx = _createContext ();
      final Ebi42InvoiceType aDst = _convert (aSrc, aCtx);
      // No warnings or errors expected
      assertTrue (aRes.getPath () + " - " + aCtx.errorList (), aCtx.errorList ().isEmpty ());
      _assertValid (aDst);
    }
  }

  @Test
  public void testAllElements ()
  {
    final ClassPathResource aRes = new ClassPathResource (ALL_ELEMENTS);
    final Ebi41InvoiceType aSrc = _read (aRes);
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi42InvoiceType aDst = _convert (aSrc, aCtx);
    assertTrue (aCtx.errorList ().isEmpty ());
    final Document aDstDoc = _assertValid (aDst);

    // The result must be identical to the manually created 4.2 version of the same document
    final Ebi42InvoiceType aExpected = new EbInterface42Marshaller ().read (new ClassPathResource ("external/ebinterface/v42/upgrade/testinstance-all-elements.xml"));
    assertNotNull (aExpected);
    // Ignore namespace declarations, because the copied custom elements keep the namespace
    // declarations of the source document
    final EbInterface42Marshaller aMarshaller42 = new EbInterface42Marshaller ();
    assertEquals (_withoutNamespaceDeclarations (aMarshaller42.getAsString (aExpected)),
                  _withoutNamespaceDeclarations (aMarshaller42.getAsString (aDst)));
    assertNotNull (aDstDoc);

    // Derived types
    assertTrue (aDst.getBiller ().getOrderReference () instanceof Ebi42OrderReferenceDetailType);
    final Ebi42ListLineItemType aLine = aDst.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (0);
    final ICommonsList <JAXBElement <?>> aRSLines = new CommonsArrayList <> (aLine.getReductionAndSurchargeListLineItemDetails ()
                                                                                    .getReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem ());
    assertEquals (3, aRSLines.size ());
    assertEquals ("SurchargeListLineItem", aRSLines.get (1).getName ().getLocalPart ());
    assertTrue (aRSLines.get (1).getValue () instanceof Ebi42ReductionAndSurchargeType);
    assertEquals (Ebi42OtherVATableTaxBaseType.class, aRSLines.get (2).getValue ().getClass ());
    assertTrue (aDst.getReductionAndSurchargeDetails ()
                    .getReductionOrSurchargeOrOtherVATableTaxAtIndex (2)
                    .getValue () instanceof Ebi42OtherVATableTaxType);

    // Enumerations that became strings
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
    final Ebi41InvoiceType aSrc = _read (new ClassPathResource (ALL_ELEMENTS));
    aSrc.setSignature (new SignatureType ());
    final EbInterfaceUpgradeContext aCtx = new EbInterfaceUpgradeContext (null);
    aCtx.setCurrentStep (STEP);
    final Ebi42InvoiceType aDst = new EbInterface41To42Upgrader (aCtx).convert (aSrc);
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
    final Ebi41InvoiceType aSrc = _read (new ClassPathResource (ALL_ELEMENTS));
    final Ebi41ListLineItemType aSrcLine = aSrc.getDetails ().getItemListAtIndex (1).getListLineItemAtIndex (0);
    final Document aDoc = XMLFactory.newDocument ();
    final Element aElement1 = aDoc.createElementNS ("urn:example", "a");
    final Element aElement2 = aDoc.createElementNS ("urn:example", "b");

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    aCtx.addCarryOverElement (aSrc, aElement1);
    aCtx.addCarryOverElement (aSrcLine, aElement2);
    final Ebi42InvoiceType aDst = _convert (aSrc, aCtx);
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
