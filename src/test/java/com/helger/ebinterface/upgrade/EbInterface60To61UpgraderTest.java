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
import org.w3c.dom.Element;

import com.helger.collection.commons.ICommonsList;
import com.helger.diagnostics.error.IError;
import com.helger.diagnostics.error.list.ErrorList;
import com.helger.ebinterface.EEbInterfaceTestFiles;
import com.helger.ebinterface.EbInterface60Marshaller;
import com.helger.ebinterface.EbInterface61Marshaller;
import com.helger.ebinterface.v60.Ebi60BillerType;
import com.helger.ebinterface.v60.Ebi60CustomType;
import com.helger.ebinterface.v60.Ebi60DetailsType;
import com.helger.ebinterface.v60.Ebi60ExtensionType;
import com.helger.ebinterface.v60.Ebi60InvoiceRecipientType;
import com.helger.ebinterface.v60.Ebi60InvoiceType;
import com.helger.ebinterface.v60.Ebi60ItemListType;
import com.helger.ebinterface.v60.Ebi60ListLineItemType;
import com.helger.ebinterface.v60.Ebi60OrderingPartyType;
import com.helger.ebinterface.v61.Ebi61CustomType;
import com.helger.ebinterface.v61.Ebi61InvoiceType;
import com.helger.ebinterface.v61.Ebi61ListLineItemType;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.xml.serialize.read.DOMReader;

/**
 * Test class for class {@link EbInterface60To61Upgrader}.
 *
 * @author Philip Helger
 */
public final class EbInterface60To61UpgraderTest
{
  private static final Logger LOGGER = LoggerFactory.getLogger (EbInterface60To61UpgraderTest.class);

  private static final String [] UPGRADE_TEST_FILES = { "external/ebinterface/v60/upgrade/ebinterface_6p0_upgrade_full.xml",
                                                        "external/ebinterface/v60/upgrade/ebinterface_6p0_upgrade_paymentcard.xml",
                                                        "external/ebinterface/v60/upgrade/ebinterface_6p0_upgrade_banktransfer.xml" };

  @NonNull
  private static EbInterfaceUpgradeContext _createContext ()
  {
    final EbInterfaceUpgradeContext aCtx = new EbInterfaceUpgradeContext (null);
    aCtx.setCurrentStep ("6.0 -> 6.1");
    return aCtx;
  }

  private static void _log (@NonNull final String sPath, @NonNull final ErrorList aErrorList)
  {
    for (final IError aError : aErrorList)
      LOGGER.info ("  " + sPath + ": " + aError.getAsString (Locale.US));
  }

  @NonNull
  private static Element _element (@NonNull final String sXML)
  {
    return DOMReader.readXMLDOM (sXML).getDocumentElement ();
  }

  @NonNull
  private static Ebi60ExtensionType _extension (@NonNull final Element... aElements)
  {
    final Ebi60ExtensionType ret = new Ebi60ExtensionType ();
    int nIndex = 0;
    for (final Element aElement : aElements)
    {
      final Ebi60CustomType aCustom = new Ebi60CustomType ();
      aCustom.setID ("id" + nIndex);
      aCustom.setName ("name" + nIndex);
      aCustom.setAny (aElement);
      ret.addCustom (aCustom);
      ++nIndex;
    }
    return ret;
  }

  @Test
  public void testAllTestFiles ()
  {
    final ICommonsList <IReadableResource> aFiles = EEbInterfaceTestFiles.V60.getTestResources ();
    for (final String sPath : UPGRADE_TEST_FILES)
      aFiles.add (new ClassPathResource (sPath));

    for (final IReadableResource aRes : aFiles)
    {
      // Reading includes XSD validation
      final Ebi60InvoiceType aSrc = new EbInterface60Marshaller ().read (aRes);
      assertNotNull (aRes.getPath (), aSrc);
      final String sSrcXML = new EbInterface60Marshaller ().getAsString (aSrc);
      assertNotNull (sSrcXML);

      final EbInterfaceUpgradeContext aCtx = _createContext ();
      final Ebi61InvoiceType aResult = new EbInterface60To61Upgrader (aCtx).convert (aSrc);
      assertNotNull (aResult);
      _log (aRes.getPath (), aCtx.errorList ());
      assertFalse (aRes.getPath () + " - " + aCtx.errorList (), aCtx.hasErrors ());

      // Source is unchanged (compared as XML, because the getters lazily create empty lists)
      assertEquals (sSrcXML, new EbInterface60Marshaller ().getAsString (aSrc));

      // Must be valid according to the 6.1 XSD
      final ErrorList aErrorList = new ErrorList ();
      assertNotNull (new EbInterface61Marshaller ().setCollectErrors (aErrorList).getAsDocument (aResult));
      assertTrue (aRes.getPath () + " - " + aErrorList, aErrorList.containsNoError ());

      // No field may be lost
      final String sExpected = sSrcXML.replace ("\"http://www.ebinterface.at/schema/6p0/\"",
                                                "\"http://www.ebinterface.at/schema/6p1/\"")
                                      .replace (">00000000<", ">ATU00000000<");
      // The cloned Custom content keeps all namespace declarations that were in scope in the
      // source document, so the old default namespace is declared there in the result
      final String sActual = new EbInterface61Marshaller ().getAsString (aResult)
                                                           .replace (" xmlns=\"http://www.ebinterface.at/schema/6p0/\"",
                                                                     "");
      assertEquals (aRes.getPath (), sExpected, sActual);
    }
  }

  @Test
  public void testVATIdentificationNumberPlaceholder ()
  {
    final Ebi60InvoiceType aSrc = new Ebi60InvoiceType ();
    final Ebi60BillerType aBiller = new Ebi60BillerType ();
    aBiller.setVATIdentificationNumber ("ATU12345678");
    aSrc.setBiller (aBiller);
    final Ebi60InvoiceRecipientType aRecipient = new Ebi60InvoiceRecipientType ();
    aRecipient.setVATIdentificationNumber ("00000000");
    aSrc.setInvoiceRecipient (aRecipient);
    final Ebi60OrderingPartyType aOrderingParty = new Ebi60OrderingPartyType ();
    // Only the exact value is the placeholder
    aOrderingParty.setVATIdentificationNumber (" 00000000");
    aSrc.setOrderingParty (aOrderingParty);

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi61InvoiceType aResult = new EbInterface60To61Upgrader (aCtx).convert (aSrc);
    assertEquals ("ATU12345678", aResult.getBiller ().getVATIdentificationNumber ());
    assertEquals ("ATU00000000", aResult.getInvoiceRecipient ().getVATIdentificationNumber ());
    assertEquals (" 00000000", aResult.getOrderingParty ().getVATIdentificationNumber ());
    // Source unchanged
    assertEquals ("00000000", aRecipient.getVATIdentificationNumber ());

    assertFalse (aCtx.hasErrors ());
    assertEquals (1, aCtx.errorList ().size ());
    assertEquals ("Invoice/InvoiceRecipient/VATIdentificationNumber", aCtx.errorList ().get (0).getErrorFieldName ());
  }

  @Test
  public void testCustomIsDeepCloned ()
  {
    final Element aElement = _element ("<x:Root xmlns:x='urn:example' x:a='b'><x:Child>text</x:Child><y:Other xmlns:y='urn:other'/></x:Root>");
    final Ebi60InvoiceType aSrc = new Ebi60InvoiceType ();
    aSrc.setExtension (_extension (aElement));

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi61InvoiceType aResult = new EbInterface60To61Upgrader (aCtx).convert (aSrc);
    assertTrue (aCtx.errorList ().isEmpty ());

    assertNotNull (aResult.getExtension ());
    assertEquals (1, aResult.getExtension ().getCustomCount ());
    final Ebi61CustomType aCustom = aResult.getExtension ().getCustomAtIndex (0);
    assertEquals ("id0", aCustom.getID ());
    assertEquals ("name0", aCustom.getName ());
    final Element aResultElement = (Element) aCustom.getAny ();
    assertNotSame (aElement, aResultElement);
    assertTrue (aElement.isEqualNode (aResultElement));
    // Namespace is never rewritten
    assertEquals ("urn:example", aResultElement.getNamespaceURI ());

    // Modifying the result does not modify the source
    aResultElement.setAttribute ("new", "value");
    assertFalse (aElement.hasAttribute ("new"));
  }

  @Test
  public void testCustomIn61Namespace ()
  {
    final Ebi60InvoiceType aSrc = new Ebi60InvoiceType ();
    aSrc.setExtension (_extension (_element ("<x:Foo xmlns:x='http://www.ebinterface.at/schema/6p1/'/>")));

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi61InvoiceType aResult = new EbInterface60To61Upgrader (aCtx).convert (aSrc);
    assertNull (aResult.getExtension ());
    assertFalse (aCtx.hasErrors ());
    assertEquals (2, aCtx.errorList ().size ());
    assertEquals ("Invoice/Extension/Custom[1]", aCtx.errorList ().get (0).getErrorFieldName ());
    assertEquals ("Invoice/Extension", aCtx.errorList ().get (1).getErrorFieldName ());
  }

  @Test
  public void testCustomPartiallyRemoved ()
  {
    final Ebi60ListLineItemType aLine = new Ebi60ListLineItemType ();
    aLine.setExtension (_extension (_element ("<x:Keep xmlns:x='urn:example'/>"),
                                    _element ("<x:Foo xmlns:x='http://www.ebinterface.at/schema/6p1/'/>"),
                                    _element ("<x:Keep2 xmlns:x='urn:example'/>")));
    final Ebi60ItemListType aItemList = new Ebi60ItemListType ();
    aItemList.addListLineItem (aLine);
    final Ebi60DetailsType aDetails = new Ebi60DetailsType ();
    aDetails.addItemList (aItemList);
    final Ebi60InvoiceType aSrc = new Ebi60InvoiceType ();
    aSrc.setDetails (aDetails);

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi61InvoiceType aResult = new EbInterface60To61Upgrader (aCtx).convert (aSrc);
    final Ebi61ListLineItemType aResultLine = aResult.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (0);
    assertEquals (2, aResultLine.getExtension ().getCustomCount ());
    assertEquals ("id0", aResultLine.getExtension ().getCustomAtIndex (0).getID ());
    assertEquals ("id2", aResultLine.getExtension ().getCustomAtIndex (1).getID ());
    assertFalse (aCtx.hasErrors ());
    assertEquals (1, aCtx.errorList ().size ());
    assertEquals ("Invoice/Details/ItemList[1]/ListLineItem[1]/Extension/Custom[2]",
                  aCtx.errorList ().get (0).getErrorFieldName ());
  }

  @Test
  public void testSignatureInCustom ()
  {
    final Ebi60InvoiceType aSrc = new Ebi60InvoiceType ();
    aSrc.setExtension (_extension (_element ("<ds:Signature xmlns:ds='http://www.w3.org/2000/09/xmldsig#'/>")));

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi61InvoiceType aResult = new EbInterface60To61Upgrader (aCtx).convert (aSrc);
    assertNull (aResult.getExtension ());
    assertFalse (aCtx.hasErrors ());
    assertEquals (2, aCtx.errorList ().size ());
    assertEquals ("Invoice/Extension/Custom[1]", aCtx.errorList ().get (0).getErrorFieldName ());
  }

  @Test
  public void testCarryOver ()
  {
    final Ebi60ListLineItemType aLine = new Ebi60ListLineItemType ();
    final Ebi60ItemListType aItemList = new Ebi60ItemListType ();
    aItemList.addListLineItem (aLine);
    final Ebi60DetailsType aDetails = new Ebi60DetailsType ();
    aDetails.addItemList (aItemList);
    final Ebi60InvoiceType aSrc = new Ebi60InvoiceType ();
    aSrc.setDetails (aDetails);

    final Element aInvoiceElement = _element ("<x:Invoice xmlns:x='urn:example'/>");
    final Element aLineElement = _element ("<x:Line xmlns:x='urn:example'/>");

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    aCtx.addCarryOverElement (aSrc, aInvoiceElement);
    aCtx.addCarryOverElement (aLine, aLineElement);
    final Ebi61InvoiceType aResult = new EbInterface60To61Upgrader (aCtx).convert (aSrc);
    assertTrue (aCtx.errorList ().isEmpty ());

    final Ebi61ListLineItemType aResultLine = aResult.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (0);
    final ICommonsList <Element> aInvoiceElements = aCtx.removeCarryOverElements (aResult);
    assertEquals (1, aInvoiceElements.size ());
    assertSame (aInvoiceElement, aInvoiceElements.get (0));
    final ICommonsList <Element> aLineElements = aCtx.removeCarryOverElements (aResultLine);
    assertEquals (1, aLineElements.size ());
    assertSame (aLineElement, aLineElements.get (0));
    assertFalse (aCtx.hasCarryOverElements ());
  }
}
