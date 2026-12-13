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

import com.helger.collection.commons.ICommonsList;
import com.helger.diagnostics.error.IError;
import com.helger.diagnostics.error.list.ErrorList;
import com.helger.ebinterface.EEbInterfaceTestFiles;
import com.helger.ebinterface.EbInterface302Marshaller;
import com.helger.ebinterface.EbInterface30Marshaller;
import com.helger.ebinterface.v30.Ebi30CustomType;
import com.helger.ebinterface.v30.Ebi30DetailsType;
import com.helger.ebinterface.v30.Ebi30InvoiceType;
import com.helger.ebinterface.v30.Ebi30ItemListType;
import com.helger.ebinterface.v30.Ebi30LanguageType;
import com.helger.ebinterface.v30.Ebi30ListLineItemType;
import com.helger.ebinterface.v302.Ebi302InvoiceType;
import com.helger.ebinterface.v302.Ebi302LanguageType;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.xml.XMLFactory;
import com.helger.xsds.xmldsig.SignatureType;

/**
 * Test class for class {@link EbInterface30To302Upgrader}.
 *
 * @author Philip Helger
 */
public final class EbInterface30To302UpgraderTest
{
  private static final Logger LOGGER = LoggerFactory.getLogger (EbInterface30To302UpgraderTest.class);

  @NonNull
  private static EbInterfaceUpgradeContext _createContext ()
  {
    final EbInterfaceUpgradeContext aCtx = new EbInterfaceUpgradeContext (null);
    aCtx.setCurrentStep ("3.0 -> 3.02");
    return aCtx;
  }

  private static boolean _contains (@NonNull final EbInterfaceUpgradeContext aCtx,
                                    @NonNull final String sField,
                                    final boolean bError)
  {
    for (final IError aError : aCtx.errorList ())
      if (sField.equals (aError.getErrorFieldName ()) && aError.isError () == bError)
        return true;
    return false;
  }

  @NonNull
  private static Ebi302InvoiceType _upgradeAndValidate (@NonNull final IReadableResource aRes)
  {
    final Ebi30InvoiceType aSrc = new EbInterface30Marshaller ().read (aRes);
    assertNotNull (aRes.getPath (), aSrc);

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi302InvoiceType aResult = new EbInterface30To302Upgrader (aCtx).convert (aSrc);
    assertNotNull (aResult);
    for (final IError aError : aCtx.errorList ())
      LOGGER.info ("  " + aRes.getPath () + ": " + aError.getAsString (Locale.US));
    assertFalse (aRes.getPath () + " - " + aCtx.errorList (), aCtx.hasErrors ());

    final ErrorList aErrorList = new ErrorList ();
    assertNotNull (aRes.getPath (),
                   new EbInterface302Marshaller ().setCollectErrors (aErrorList).getAsDocument (aResult));
    assertTrue (aRes.getPath () + " - " + aErrorList, aErrorList.containsNoError ());
    return aResult;
  }

  @Test
  public void testAllTestFiles ()
  {
    for (final IReadableResource aRes : EEbInterfaceTestFiles.V30.getTestResources ())
      _upgradeAndValidate (aRes);
  }

  @Test
  public void testSeveralCustomElements ()
  {
    // Not part of the default test files: two Custom elements per list line item and a TaxCode
    // that is invalid in 4.0 - both irrelevant for 3.02
    for (final String sPath : new String [] { "external/ebinterface/v30/InvoiceExample1.xml",
                                              "external/ebinterface/v30/ebInterface_Instance_withExtension.xml" })
    {
      final Ebi302InvoiceType aResult = _upgradeAndValidate (new ClassPathResource (sPath));
      assertEquals (2, aResult.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (0).getCustomCount ());
    }
  }

  @Test
  public void testLanguage ()
  {
    final Ebi30InvoiceType aSrc = new Ebi30InvoiceType ();
    aSrc.setLanguage (Ebi30LanguageType.GER);
    EbInterfaceUpgradeContext aCtx = _createContext ();
    Ebi302InvoiceType aResult = new EbInterface30To302Upgrader (aCtx).convert (aSrc);
    assertSame (Ebi302LanguageType.GER, aResult.getLanguage ());
    assertTrue (aCtx.errorList ().isEmpty ());

    // Removed in 3.02
    aSrc.setLanguage (Ebi30LanguageType.SKI);
    aCtx = _createContext ();
    aResult = new EbInterface30To302Upgrader (aCtx).convert (aSrc);
    assertNull (aResult.getLanguage ());
    assertFalse (aCtx.hasErrors ());
    assertTrue (_contains (aCtx, "Invoice/@Language", false));
  }

  @Test
  public void testSignatureIsRemoved ()
  {
    final Ebi30InvoiceType aSrc = new Ebi30InvoiceType ();
    aSrc.setSignature (new SignatureType ());
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi302InvoiceType aResult = new EbInterface30To302Upgrader (aCtx).convert (aSrc);
    assertNull (aResult.getSignature ());
    assertFalse (aCtx.hasErrors ());
    assertTrue (_contains (aCtx, "Invoice/Signature", false));
  }

  @Test
  public void testCustomIsDeepCopied ()
  {
    final Document aDoc = XMLFactory.newDocument ();
    final Element aElement = aDoc.createElementNS ("urn:example", "ex:Foo");
    aElement.appendChild (aDoc.createElementNS ("urn:example", "ex:Bar")).setTextContent ("x");
    final Ebi30CustomType aCustom = new Ebi30CustomType ();
    aCustom.setAny (aElement);

    final Ebi30InvoiceType aSrc = new Ebi30InvoiceType ();
    aSrc.addCustom (aCustom);
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi302InvoiceType aResult = new EbInterface30To302Upgrader (aCtx).convert (aSrc);
    assertEquals (1, aResult.getCustomCount ());
    final Element aCopy = (Element) aResult.getCustomAtIndex (0).getAny ();
    assertNotSame (aElement, aCopy);
    assertTrue (aElement.isEqualNode (aCopy));
    assertTrue (aCtx.errorList ().isEmpty ());
  }

  @Test
  public void testCarryOverIsTransferred ()
  {
    final Ebi30InvoiceType aSrc = new Ebi30InvoiceType ();
    final Ebi30ListLineItemType aSrcItem = new Ebi30ListLineItemType ();
    final Ebi30ItemListType aItemList = new Ebi30ItemListType ();
    aItemList.addListLineItem (aSrcItem);
    final Ebi30DetailsType aDetails = new Ebi30DetailsType ();
    aDetails.addItemList (aItemList);
    aSrc.setDetails (aDetails);

    final Document aDoc = XMLFactory.newDocument ();
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    aCtx.addCarryOverElement (aSrc, aDoc.createElementNS ("urn:example", "Invoice"));
    aCtx.addCarryOverElement (aSrcItem, aDoc.createElementNS ("urn:example", "Item"));

    final Ebi302InvoiceType aResult = new EbInterface30To302Upgrader (aCtx).convert (aSrc);
    final ICommonsList <Element> aInvoiceElements = aCtx.removeCarryOverElements (aResult);
    assertEquals (1, aInvoiceElements.size ());
    assertEquals ("Invoice", aInvoiceElements.getFirstOrNull ().getLocalName ());
    final ICommonsList <Element> aItemElements = aCtx.removeCarryOverElements (aResult.getDetails ()
                                                                                       .getItemListAtIndex (0)
                                                                                       .getListLineItemAtIndex (0));
    assertEquals (1, aItemElements.size ());
    assertEquals ("Item", aItemElements.getFirstOrNull ().getLocalName ());
    assertFalse (aCtx.hasCarryOverElements ());
  }
}
