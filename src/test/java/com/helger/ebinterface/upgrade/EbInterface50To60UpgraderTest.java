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
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.jspecify.annotations.NonNull;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Element;

import com.helger.collection.commons.CommonsArrayList;
import com.helger.collection.commons.ICommonsList;
import com.helger.diagnostics.error.IError;
import com.helger.diagnostics.error.list.ErrorList;
import com.helger.ebinterface.EEbInterfaceTestFiles;
import com.helger.ebinterface.EbInterface50Marshaller;
import com.helger.ebinterface.EbInterface60Marshaller;
import com.helger.ebinterface.v50.Ebi50AddressType;
import com.helger.ebinterface.v50.Ebi50BillerType;
import com.helger.ebinterface.v50.Ebi50DetailsType;
import com.helger.ebinterface.v50.Ebi50InvoiceType;
import com.helger.ebinterface.v50.Ebi50ItemListType;
import com.helger.ebinterface.v50.Ebi50ListLineItemType;
import com.helger.ebinterface.v50.Ebi50OtherPaymentType;
import com.helger.ebinterface.v50.Ebi50OtherTaxType;
import com.helger.ebinterface.v50.Ebi50PaymentMethodType;
import com.helger.ebinterface.v50.Ebi50TaxType;
import com.helger.ebinterface.v60.Ebi60AdditionalInformationType;
import com.helger.ebinterface.v60.Ebi60InvoiceType;
import com.helger.ebinterface.v60.Ebi60ListLineItemType;
import com.helger.ebinterface.v60.Ebi60OtherTaxType;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.xml.serialize.read.DOMReader;

/**
 * Test class for class {@link EbInterface50To60Upgrader}.
 *
 * @author Philip Helger
 */
public final class EbInterface50To60UpgraderTest
{
  private static final Logger LOGGER = LoggerFactory.getLogger (EbInterface50To60UpgraderTest.class);

  private static final String [] UPGRADE_TEST_FILES = { "external/ebinterface/v50/upgrade/ebinterface_5p0_upgrade_full.xml",
                                                        "external/ebinterface/v50/upgrade/ebinterface_5p0_upgrade_paymentcard.xml",
                                                        "external/ebinterface/v50/upgrade/ebinterface_5p0_upgrade_nopayment.xml",
                                                        "external/ebinterface/v50/upgrade/ebinterface_5p0_upgrade_banktransfer.xml" };

  private static final Pattern PATTERN_LANGUAGE = Pattern.compile (" Language=\"([^\"]*)\"");
  private static final Pattern PATTERN_OTHER_TAX = Pattern.compile ("(<OtherTax>\\s*)<Comment>(.*?)</Comment>(\\s*)<Amount>(.*?)</Amount>",
                                                                    Pattern.DOTALL);

  @NonNull
  private static EbInterfaceUpgradeContext _createContext ()
  {
    final EbInterfaceUpgradeContext aCtx = new EbInterfaceUpgradeContext (null);
    aCtx.setCurrentStep ("5.0 -> 6.0");
    return aCtx;
  }

  private static void _log (@NonNull final String sPath, @NonNull final ErrorList aErrorList)
  {
    for (final IError aError : aErrorList)
      LOGGER.info ("  " + sPath + ": " + aError.getAsString (Locale.US));
  }

  @NonNull
  private static String _replaceLanguage (@NonNull final String sXML)
  {
    final Matcher aMatcher = PATTERN_LANGUAGE.matcher (sXML);
    final StringBuilder aSB = new StringBuilder ();
    while (aMatcher.find ())
    {
      final String sNew = EbInterfaceLanguageHelper.getTwoLetterCode (aMatcher.group (1));
      aMatcher.appendReplacement (aSB, sNew == null ? "" : " Language=\"" + sNew + "\"");
    }
    aMatcher.appendTail (aSB);
    return aSB.toString ();
  }

  /**
   * Convert the serialised 5.0 invoice textually to the expected serialised 6.0 invoice. This
   * makes sure that no field is forgotten.
   */
  @NonNull
  private static String _getExpected60XML (@NonNull final String s50XML)
  {
    String ret = s50XML.replace ("http://www.ebinterface.at/schema/5p0/", "http://www.ebinterface.at/schema/6p0/");
    ret = ret.replace ("<AddressExtension>", "<AdditionalInformation>")
             .replace ("</AddressExtension>", "</AdditionalInformation>")
             .replace ("<AddressExtension/>", "<AdditionalInformation/>");
    ret = PATTERN_OTHER_TAX.matcher (ret).replaceAll ("$1<TaxAmount>$4</TaxAmount>$3<Comment>$2</Comment>");
    return _replaceLanguage (ret);
  }

  @Test
  public void testAllTestFiles ()
  {
    final ICommonsList <IReadableResource> aFiles = EEbInterfaceTestFiles.V50.getTestResources ();
    for (final String sPath : UPGRADE_TEST_FILES)
      aFiles.add (new ClassPathResource (sPath));

    for (final IReadableResource aRes : aFiles)
    {
      // Reading includes XSD validation
      final Ebi50InvoiceType aSrc = new EbInterface50Marshaller ().read (aRes);
      assertNotNull (aRes.getPath (), aSrc);
      final String sSrcXML = new EbInterface50Marshaller ().getAsString (aSrc);
      assertNotNull (sSrcXML);

      final EbInterfaceUpgradeContext aCtx = _createContext ();
      final Ebi60InvoiceType aResult = new EbInterface50To60Upgrader (aCtx).convert (aSrc);
      assertNotNull (aResult);
      _log (aRes.getPath (), aCtx.errorList ());
      assertFalse (aRes.getPath () + " - " + aCtx.errorList (), aCtx.hasErrors ());

      // Source is unchanged (compared as XML, because the getters lazily create empty lists)
      assertEquals (sSrcXML, new EbInterface50Marshaller ().getAsString (aSrc));

      // Must be valid according to the 6.0 XSD
      final ErrorList aErrorList = new ErrorList ();
      assertNotNull (new EbInterface60Marshaller ().setCollectErrors (aErrorList).getAsDocument (aResult));
      assertTrue (aRes.getPath () + " - " + aErrorList, aErrorList.containsNoError ());

      // No field may be lost
      final String sExpected = _getExpected60XML (sSrcXML);
      final String sActual = new EbInterface60Marshaller ().getAsString (aResult);
      assertEquals (aRes.getPath (), sExpected, sActual);
    }
  }

  @Test
  public void testLanguage ()
  {
    for (final String [] aPair : new String [] [] { { "ger", "de" },
                                                    { "deu", "de" },
                                                    { "GER", "de" },
                                                    { "eng", "en" },
                                                    { "fre", "fr" } })
    {
      final Ebi50InvoiceType aSrc = new Ebi50InvoiceType ();
      aSrc.setLanguage (aPair[0]);
      final EbInterfaceUpgradeContext aCtx = _createContext ();
      final Ebi60InvoiceType aResult = new EbInterface50To60Upgrader (aCtx).convert (aSrc);
      assertEquals (aPair[1], aResult.getLanguage ());
      assertTrue (aCtx.errorList ().isEmpty ());
    }

    // No language
    {
      final EbInterfaceUpgradeContext aCtx = _createContext ();
      final Ebi60InvoiceType aResult = new EbInterface50To60Upgrader (aCtx).convert (new Ebi50InvoiceType ());
      assertNull (aResult.getLanguage ());
      assertTrue (aCtx.errorList ().isEmpty ());
    }

    // No two letter equivalent
    for (final String sLanguage : new String [] { "mul", "und", "xyz" })
    {
      final Ebi50InvoiceType aSrc = new Ebi50InvoiceType ();
      aSrc.setLanguage (sLanguage);
      final EbInterfaceUpgradeContext aCtx = _createContext ();
      final Ebi60InvoiceType aResult = new EbInterface50To60Upgrader (aCtx).convert (aSrc);
      assertNull (aResult.getLanguage ());
      assertFalse (aCtx.hasErrors ());
      assertEquals (1, aCtx.errorList ().size ());
      assertEquals ("Invoice/@Language", aCtx.errorList ().get (0).getErrorFieldName ());
      assertEquals ("5.0 -> 6.0", aCtx.errorList ().get (0).getErrorID ());
    }
  }

  @Test
  public void testAddressExtension ()
  {
    final Ebi50AddressType aAddress = new Ebi50AddressType ();
    aAddress.setName ("Name");
    aAddress.addAddressExtension ("Ext 1");
    aAddress.addAddressExtension ("Ext 2");
    final Ebi50BillerType aBiller = new Ebi50BillerType ();
    aBiller.setAddress (aAddress);
    final Ebi50InvoiceType aSrc = new Ebi50InvoiceType ();
    aSrc.setBiller (aBiller);

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi60InvoiceType aResult = new EbInterface50To60Upgrader (aCtx).convert (aSrc);
    assertTrue (aCtx.errorList ().isEmpty ());

    final ICommonsList <Ebi60AdditionalInformationType> aAIs = new CommonsArrayList <> (aResult.getBiller ()
                                                                                              .getAddress ()
                                                                                              .getAdditionalInformation ());
    assertEquals (2, aAIs.size ());
    assertEquals ("Ext 1", aAIs.get (0).getValue ());
    assertNull (aAIs.get (0).getKey ());
    assertEquals ("Ext 2", aAIs.get (1).getValue ());
    assertNull (aAIs.get (1).getKey ());
    assertEquals ("Name", aResult.getBiller ().getAddress ().getName ());
  }

  @Test
  public void testOtherTax ()
  {
    final Ebi50OtherTaxType aOtherTax = new Ebi50OtherTaxType ();
    aOtherTax.setComment ("Comment");
    aOtherTax.setAmount (new BigDecimal ("12.34"));
    final Ebi50TaxType aTax = new Ebi50TaxType ();
    aTax.addOtherTax (aOtherTax);
    final Ebi50InvoiceType aSrc = new Ebi50InvoiceType ();
    aSrc.setTax (aTax);

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi60InvoiceType aResult = new EbInterface50To60Upgrader (aCtx).convert (aSrc);
    assertTrue (aCtx.errorList ().isEmpty ());

    assertEquals (1, aResult.getTax ().getOtherTaxCount ());
    final Ebi60OtherTaxType aResultOtherTax = aResult.getTax ().getOtherTaxAtIndex (0);
    assertEquals (new BigDecimal ("12.34"), aResultOtherTax.getTaxAmount ());
    assertEquals ("Comment", aResultOtherTax.getComment ());
    assertNull (aResultOtherTax.getTaxableAmount ());
    assertNull (aResultOtherTax.getTaxPercent ());
    assertNull (aResultOtherTax.getExtension ());
  }

  @Test
  public void testOtherPayment ()
  {
    final Ebi50PaymentMethodType aPM = new Ebi50PaymentMethodType ();
    aPM.setComment ("Other");
    aPM.setOtherPayment (new Ebi50OtherPaymentType ());
    final Ebi50InvoiceType aSrc = new Ebi50InvoiceType ();
    aSrc.setPaymentMethod (aPM);

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi60InvoiceType aResult = new EbInterface50To60Upgrader (aCtx).convert (aSrc);
    assertTrue (aCtx.errorList ().isEmpty ());
    assertEquals ("Other", aResult.getPaymentMethod ().getComment ());
    assertNotNull (aResult.getPaymentMethod ().getOtherPayment ());
    assertNull (aResult.getPaymentMethod ().getNoPayment ());
    assertNull (aResult.getPaymentMethod ().getUniversalBankTransaction ());
  }

  @Test
  public void testCarryOver ()
  {
    final Ebi50ListLineItemType aLine = new Ebi50ListLineItemType ();
    final Ebi50ItemListType aItemList = new Ebi50ItemListType ();
    aItemList.addListLineItem (aLine);
    final Ebi50DetailsType aDetails = new Ebi50DetailsType ();
    aDetails.addItemList (aItemList);
    final Ebi50InvoiceType aSrc = new Ebi50InvoiceType ();
    aSrc.setDetails (aDetails);

    final Element aInvoiceElement = DOMReader.readXMLDOM ("<x:Invoice xmlns:x='urn:example'/>").getDocumentElement ();
    final Element aLineElement = DOMReader.readXMLDOM ("<x:Line xmlns:x='urn:example'/>").getDocumentElement ();

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    aCtx.addCarryOverElement (aSrc, aInvoiceElement);
    aCtx.addCarryOverElement (aLine, aLineElement);
    final Ebi60InvoiceType aResult = new EbInterface50To60Upgrader (aCtx).convert (aSrc);
    assertTrue (aCtx.errorList ().isEmpty ());

    final Ebi60ListLineItemType aResultLine = aResult.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (0);
    final ICommonsList <Element> aInvoiceElements = aCtx.removeCarryOverElements (aResult);
    assertEquals (1, aInvoiceElements.size ());
    assertSame (aInvoiceElement, aInvoiceElements.get (0));
    final ICommonsList <Element> aLineElements = aCtx.removeCarryOverElements (aResultLine);
    assertEquals (1, aLineElements.size ());
    assertSame (aLineElement, aLineElements.get (0));
    assertFalse (aCtx.hasCarryOverElements ());
  }
}
