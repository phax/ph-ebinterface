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

import java.math.BigDecimal;
import java.math.BigInteger;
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
import com.helger.ebinterface.CEbInterface;
import com.helger.ebinterface.EEbInterfaceTestFiles;
import com.helger.ebinterface.EbInterface302Marshaller;
import com.helger.ebinterface.EbInterface30Marshaller;
import com.helger.ebinterface.EbInterface40Marshaller;
import com.helger.ebinterface.v30.Ebi30InvoiceType;
import com.helger.ebinterface.v302.Ebi302AccountType;
import com.helger.ebinterface.v302.Ebi302BankCodeCType;
import com.helger.ebinterface.v302.Ebi302CountryCodeType;
import com.helger.ebinterface.v302.Ebi302CurrencyType;
import com.helger.ebinterface.v302.Ebi302CustomType;
import com.helger.ebinterface.v302.Ebi302DetailsType;
import com.helger.ebinterface.v302.Ebi302InvoiceType;
import com.helger.ebinterface.v302.Ebi302ItemListType;
import com.helger.ebinterface.v302.Ebi302ListLineItemType;
import com.helger.ebinterface.v302.Ebi302ReductionDetailsType;
import com.helger.ebinterface.v302.Ebi302ReductionType;
import com.helger.ebinterface.v302.Ebi302TaxRateType;
import com.helger.ebinterface.v302.Ebi302UnitType;
import com.helger.ebinterface.v302.Ebi302UniversalBankTransactionType;
import com.helger.ebinterface.v40.Ebi40ArticleNumberTypeType;
import com.helger.ebinterface.v40.Ebi40CountryCodeType;
import com.helger.ebinterface.v40.Ebi40CurrencyType;
import com.helger.ebinterface.v40.Ebi40InvoiceType;
import com.helger.ebinterface.v40.Ebi40ListLineItemType;
import com.helger.ebinterface.v40.Ebi40ReductionAndSurchargeBaseType;
import com.helger.ebinterface.v40.Ebi40ReductionAndSurchargeType;
import com.helger.ebinterface.v40.Ebi40UniversalBankTransactionType;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.xml.XMLFactory;
import com.helger.xsds.xmldsig.CXMLDSig;
import com.helger.xsds.xmldsig.ObjectFactory;
import com.helger.xsds.xmldsig.SignatureType;

/**
 * Test class for class {@link EbInterface302To40Upgrader}.
 *
 * @author Philip Helger
 */
public final class EbInterface302To40UpgraderTest
{
  private static final Logger LOGGER = LoggerFactory.getLogger (EbInterface302To40UpgraderTest.class);
  private static final String NS_EXAMPLE = "urn:example";

  @NonNull
  private static EbInterfaceUpgradeContext _createContext ()
  {
    final EbInterfaceUpgradeContext aCtx = new EbInterfaceUpgradeContext (null);
    aCtx.setCurrentStep ("3.02 -> 4.0");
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
  private static Ebi40InvoiceType _upgradeAndValidate (@NonNull final String sPath,
                                                       @NonNull final Ebi302InvoiceType aSrc,
                                                       @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    aCtx.setCurrentStep ("3.02 -> 4.0");
    final Ebi40InvoiceType aResult = new EbInterface302To40Upgrader (aCtx).convert (aSrc);
    assertNotNull (aResult);
    for (final IError aError : aCtx.errorList ())
      LOGGER.info ("  " + sPath + ": " + aError.getAsString (Locale.US));
    assertFalse (sPath + " - " + aCtx.errorList (), aCtx.hasErrors ());

    final ErrorList aErrorList = new ErrorList ();
    assertNotNull (sPath, new EbInterface40Marshaller ().setCollectErrors (aErrorList).getAsDocument (aResult));
    assertTrue (sPath + " - " + aErrorList, aErrorList.containsNoError ());
    return aResult;
  }

  @NonNull
  private static Ebi40InvoiceType _upgradeAndValidate302 (@NonNull final IReadableResource aRes)
  {
    final Ebi302InvoiceType aSrc = new EbInterface302Marshaller ().read (aRes);
    assertNotNull (aRes.getPath (), aSrc);
    return _upgradeAndValidate (aRes.getPath (), aSrc, _createContext ());
  }

  @NonNull
  private static Ebi40InvoiceType _upgradeAndValidate30 (@NonNull final IReadableResource aRes,
                                                         @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    final Ebi30InvoiceType aSrc = new EbInterface30Marshaller ().read (aRes);
    assertNotNull (aRes.getPath (), aSrc);
    aCtx.setCurrentStep ("3.0 -> 3.02");
    final Ebi302InvoiceType a302 = new EbInterface30To302Upgrader (aCtx).convert (aSrc);
    assertFalse (aRes.getPath () + " - " + aCtx.errorList (), aCtx.hasErrors ());
    return _upgradeAndValidate (aRes.getPath (), a302, aCtx);
  }

  @NonNull
  private static Element _createElement (@NonNull final String sNamespaceURI, @NonNull final String sLocalName)
  {
    final Document aDoc = XMLFactory.newDocument ();
    final Element ret = aDoc.createElementNS (sNamespaceURI, sLocalName);
    aDoc.appendChild (ret);
    return ret;
  }

  @NonNull
  private static Ebi302CustomType _createCustom (@NonNull final String sNamespaceURI, @NonNull final String sLocalName)
  {
    final Ebi302CustomType ret = new Ebi302CustomType ();
    ret.setAny (_createElement (sNamespaceURI, sLocalName));
    return ret;
  }

  @NonNull
  private static Ebi302InvoiceType _createInvoiceWithLineItem (@NonNull final Ebi302ListLineItemType aItem)
  {
    final Ebi302ItemListType aItemList = new Ebi302ItemListType ();
    aItemList.addListLineItem (aItem);
    final Ebi302DetailsType aDetails = new Ebi302DetailsType ();
    aDetails.addItemList (aItemList);
    final Ebi302InvoiceType ret = new Ebi302InvoiceType ();
    ret.setDetails (aDetails);
    return ret;
  }

  @NonNull
  private static Ebi40ListLineItemType _getFirstLineItem (@NonNull final Ebi40InvoiceType aInvoice)
  {
    return aInvoice.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (0);
  }

  @NonNull
  private static Ebi302ListLineItemType _createLineItem (@NonNull final String sQuantity,
                                                         @NonNull final String sUnitPrice,
                                                         @NonNull final String sReductionRate)
  {
    final Ebi302UnitType aQuantity = new Ebi302UnitType ();
    aQuantity.setValue (new BigDecimal (sQuantity));
    aQuantity.setUnit ("STK");
    final Ebi302ListLineItemType ret = new Ebi302ListLineItemType ();
    ret.setQuantity (aQuantity);
    ret.setUnitPrice (new BigDecimal (sUnitPrice));
    ret.setReductionRate (new BigDecimal (sReductionRate));
    return ret;
  }

  @Test
  public void testAllTestFiles ()
  {
    for (final IReadableResource aRes : EEbInterfaceTestFiles.V302.getTestResources ())
      _upgradeAndValidate302 (aRes);
  }

  @Test
  public void testAllTestFilesFrom30 ()
  {
    for (final IReadableResource aRes : EEbInterfaceTestFiles.V30.getTestResources ())
    {
      final EbInterfaceUpgradeContext aCtx = _createContext ();
      _upgradeAndValidate30 (aRes, aCtx);
      assertFalse (aCtx.hasCarryOverElements ());
    }
  }

  @Test
  public void testSeveralCustomElementsFrom30 ()
  {
    // Two Custom elements per list line item and the invalid TaxCode "String"
    for (final String sPath : new String [] { "external/ebinterface/v30/InvoiceExample1.xml",
                                              "external/ebinterface/v30/ebInterface_Instance_withExtension.xml" })
    {
      final EbInterfaceUpgradeContext aCtx = _createContext ();
      final Ebi40InvoiceType aResult = _upgradeAndValidate30 (new ClassPathResource (sPath), aCtx);
      assertTrue (_contains (aCtx, "Invoice/Details/ItemList[1]/ListLineItem[1]/TaxRate/@TaxCode", false));

      final Ebi40ListLineItemType aItem = _getFirstLineItem (aResult);
      assertNotNull (aItem.getListLineItemExtension ().getCustom ().getAny ());
      final ICommonsList <Element> aCarryOver = aCtx.removeCarryOverElements (aItem);
      assertEquals (1, aCarryOver.size ());
      assertEquals (CEbInterface.EBINTERFACE_302_NS, aCarryOver.getFirstOrNull ().getNamespaceURI ());
      assertEquals ("Custom", aCarryOver.getFirstOrNull ().getLocalName ());
    }
  }

  @Test
  public void testReductionRate ()
  {
    // Base amount 3 x 1.005 = 3.015 is rounded half up
    Ebi302InvoiceType aSrc = _createInvoiceWithLineItem (_createLineItem ("3", "1.005", "5"));
    EbInterfaceUpgradeContext aCtx = _createContext ();
    Ebi40InvoiceType aResult = new EbInterface302To40Upgrader (aCtx).convert (aSrc);
    assertFalse (aCtx.hasErrors ());
    assertTrue (_contains (aCtx, "Invoice/Details/ItemList[1]/ListLineItem[1]/ReductionRate", false));
    final Ebi40ReductionAndSurchargeBaseType aReduction = _getFirstLineItem (aResult).getReductionAndSurchargeListLineItemDetails ()
                                                                                    .getReductionListLineItemAtIndex (0);
    assertEquals (new BigDecimal ("3.02"), aReduction.getBaseAmount ());
    assertEquals (new BigDecimal ("5"), aReduction.getPercentage ());
    assertNull (aReduction.getAmount ());
    assertTrue (_getFirstLineItem (aResult).getReductionAndSurchargeListLineItemDetails ()
                                           .getSurchargeListLineItem ()
                                           .isEmpty ());

    // A reduction rate of 0 is dropped without a warning
    aSrc = _createInvoiceWithLineItem (_createLineItem ("3", "1.005", "0.00"));
    aCtx = _createContext ();
    aResult = new EbInterface302To40Upgrader (aCtx).convert (aSrc);
    assertNull (_getFirstLineItem (aResult).getReductionAndSurchargeListLineItemDetails ());
    assertTrue (aCtx.errorList ().isEmpty ());
  }

  @Test
  public void testArticleNumbers ()
  {
    final Ebi302ListLineItemType aItem = _createLineItem ("1", "1", "0");
    aItem.setBillersArticleNumber ("B1");
    aItem.setInvoiceRecipientsArticleNumber ("R1");
    final Ebi40InvoiceType aResult = new EbInterface302To40Upgrader (_createContext ()).convert (_createInvoiceWithLineItem (aItem));
    final Ebi40ListLineItemType aDstItem = _getFirstLineItem (aResult);
    assertEquals (2, aDstItem.getArticleNumberCount ());
    assertEquals ("B1", aDstItem.getArticleNumberAtIndex (0).getContent ());
    assertSame (Ebi40ArticleNumberTypeType.BILLERS_ARTICLE_NUMBER,
                aDstItem.getArticleNumberAtIndex (0).getArticleNumberType ());
    assertEquals ("R1", aDstItem.getArticleNumberAtIndex (1).getContent ());
    assertSame (Ebi40ArticleNumberTypeType.INVOICE_RECIPIENTS_ARTICLE_NUMBER,
                aDstItem.getArticleNumberAtIndex (1).getArticleNumberType ());
  }

  @Test
  public void testTaxCode ()
  {
    final Ebi302TaxRateType aValidTaxRate = new Ebi302TaxRateType ();
    aValidTaxRate.setValue (new BigDecimal ("20"));
    aValidTaxRate.setTaxCode ("AT022");
    final Ebi302TaxRateType aInvalidTaxRate = new Ebi302TaxRateType ();
    aInvalidTaxRate.setValue (new BigDecimal ("10"));
    aInvalidTaxRate.setTaxCode ("at022");

    final Ebi302ReductionType aReduction1 = new Ebi302ReductionType ();
    aReduction1.setBaseAmount (new BigDecimal ("100"));
    aReduction1.setTaxRate (aValidTaxRate);
    aReduction1.setPercentage (new BigDecimal ("2"));
    aReduction1.setAmount (new BigDecimal ("2"));
    final Ebi302ReductionType aReduction2 = new Ebi302ReductionType ();
    aReduction2.setBaseAmount (new BigDecimal ("50"));
    aReduction2.setTaxRate (aInvalidTaxRate);
    aReduction2.setPercentage (new BigDecimal ("3"));
    final Ebi302ReductionDetailsType aReductionDetails = new Ebi302ReductionDetailsType ();
    aReductionDetails.addReduction (aReduction1);
    aReductionDetails.addReduction (aReduction2);
    final Ebi302InvoiceType aSrc = new Ebi302InvoiceType ();
    aSrc.setReductionDetails (aReductionDetails);

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi40InvoiceType aResult = new EbInterface302To40Upgrader (aCtx).convert (aSrc);
    assertFalse (aCtx.hasErrors ());
    assertEquals (1, aCtx.errorList ().size ());
    assertTrue (_contains (aCtx, "Invoice/ReductionDetails/Reduction[2]/TaxRate/@TaxCode", false));

    assertEquals (2, aResult.getReductionAndSurchargeDetails ().getReductionOrSurchargeCount ());
    final Ebi40ReductionAndSurchargeType aDst1 = aResult.getReductionAndSurchargeDetails ()
                                                        .getReductionOrSurchargeAtIndex (0)
                                                        .getValue ();
    assertEquals ("Reduction",
                  aResult.getReductionAndSurchargeDetails ()
                         .getReductionOrSurchargeAtIndex (0)
                         .getName ()
                         .getLocalPart ());
    assertEquals (new BigDecimal ("100"), aDst1.getBaseAmount ());
    assertEquals (new BigDecimal ("2"), aDst1.getPercentage ());
    assertEquals (new BigDecimal ("2"), aDst1.getAmount ());
    assertEquals ("AT022", aDst1.getTaxRate ().getTaxCode ());
    final Ebi40ReductionAndSurchargeType aDst2 = aResult.getReductionAndSurchargeDetails ()
                                                        .getReductionOrSurchargeAtIndex (1)
                                                        .getValue ();
    assertEquals (new BigDecimal ("10"), aDst2.getTaxRate ().getValue ());
    assertNull (aDst2.getTaxRate ().getTaxCode ());
  }

  @Test
  public void testPaymentReference ()
  {
    final Ebi302UniversalBankTransactionType aUBT = new Ebi302UniversalBankTransactionType ();
    aUBT.setPaymentReference (BigInteger.valueOf (123));
    final Ebi302InvoiceType aSrc = new Ebi302InvoiceType ();
    aSrc.setPaymentMethod (aUBT);
    EbInterfaceUpgradeContext aCtx = _createContext ();
    Ebi40InvoiceType aResult = new EbInterface302To40Upgrader (aCtx).convert (aSrc);
    assertTrue (aCtx.errorList ().isEmpty ());
    assertEquals ("123",
                  ((Ebi40UniversalBankTransactionType) aResult.getPaymentMethod ()).getPaymentReference ().getValue ());

    // Negative values are valid in 3.02 but cannot be represented in 4.0
    aUBT.setPaymentReference (BigInteger.valueOf (-5));
    aCtx = _createContext ();
    aResult = new EbInterface302To40Upgrader (aCtx).convert (aSrc);
    assertFalse (aCtx.hasErrors ());
    assertTrue (_contains (aCtx, "Invoice/PaymentMethod/PaymentReference", false));
    assertNull (((Ebi40UniversalBankTransactionType) aResult.getPaymentMethod ()).getPaymentReference ());
  }

  @Test
  public void testRemovedCodes ()
  {
    final Ebi302BankCodeCType aBankCode = new Ebi302BankCodeCType ();
    aBankCode.setValue (BigInteger.valueOf (12000));
    aBankCode.setBankCodeType (Ebi302CountryCodeType.AT);
    final Ebi302AccountType aAccount = new Ebi302AccountType ();
    aAccount.setBankCode (aBankCode);
    final Ebi302UniversalBankTransactionType aUBT = new Ebi302UniversalBankTransactionType ();
    aUBT.addBeneficiaryAccount (aAccount);
    final Ebi302InvoiceType aSrc = new Ebi302InvoiceType ();
    aSrc.setPaymentMethod (aUBT);
    aSrc.setInvoiceCurrency (Ebi302CurrencyType.EUR);

    EbInterfaceUpgradeContext aCtx = _createContext ();
    Ebi40InvoiceType aResult = new EbInterface302To40Upgrader (aCtx).convert (aSrc);
    assertTrue (aCtx.errorList ().isEmpty ());
    assertSame (Ebi40CurrencyType.EUR, aResult.getInvoiceCurrency ());
    assertSame (Ebi40CountryCodeType.AT,
                ((Ebi40UniversalBankTransactionType) aResult.getPaymentMethod ()).getBeneficiaryAccountAtIndex (0)
                                                                                 .getBankCode ()
                                                                                 .getBankCodeType ());

    // Removed in 4.0
    aBankCode.setBankCodeType (Ebi302CountryCodeType.YU);
    aSrc.setInvoiceCurrency (Ebi302CurrencyType.SIT);
    aCtx = _createContext ();
    aResult = new EbInterface302To40Upgrader (aCtx).convert (aSrc);
    assertTrue (_contains (aCtx, "Invoice/@InvoiceCurrency", true));
    assertTrue (_contains (aCtx, "Invoice/PaymentMethod/BeneficiaryAccount[1]/BankCode/@BankCodeType", true));
    assertNull (aResult.getInvoiceCurrency ());
  }

  @Test
  public void testSignatureIsRemoved ()
  {
    final Ebi302InvoiceType aSrc = new Ebi302InvoiceType ();
    aSrc.setSignature (new SignatureType ());
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi40InvoiceType aResult = new EbInterface302To40Upgrader (aCtx).convert (aSrc);
    assertNull (aResult.getSignature ());
    assertFalse (aCtx.hasErrors ());
    assertTrue (_contains (aCtx, "Invoice/Signature", false));
  }

  @Test
  public void testInvoiceCustom ()
  {
    final Ebi302CustomType aCustom1 = _createCustom (NS_EXAMPLE, "First");
    final Ebi302InvoiceType aSrc = new Ebi302InvoiceType ();
    aSrc.addCustom (aCustom1);
    aSrc.addCustom (_createCustom (NS_EXAMPLE, "Second"));
    aSrc.addCustom (_createCustom (NS_EXAMPLE, "Third"));

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi40InvoiceType aResult = new EbInterface302To40Upgrader (aCtx).convert (aSrc);
    assertTrue (aCtx.errorList ().isEmpty ());
    final Element aAny = (Element) aResult.getInvoiceRootExtension ().getCustom ().getAny ();
    assertNotSame (aCustom1.getAny (), aAny);
    assertEquals ("First", aAny.getLocalName ());

    final ICommonsList <Element> aCarryOver = aCtx.removeCarryOverElements (aResult);
    assertEquals (2, aCarryOver.size ());
    for (final Element aElement : aCarryOver)
    {
      assertEquals (CEbInterface.EBINTERFACE_302_NS, aElement.getNamespaceURI ());
      assertEquals ("Custom", aElement.getLocalName ());
    }
    assertEquals ("Second", aCarryOver.getAtIndex (0).getFirstChild ().getLocalName ());
    assertEquals ("Third", aCarryOver.getAtIndex (1).getFirstChild ().getLocalName ());
  }

  @Test
  public void testCustomWithJAXBContent ()
  {
    // Lax content of a namespace known to the JAXB context is unmarshalled to a JAXB object
    final Ebi302CustomType aCustom = new Ebi302CustomType ();
    aCustom.setAny (new ObjectFactory ().createKeyName ("key"));
    final Ebi302InvoiceType aSrc = new Ebi302InvoiceType ();
    aSrc.addCustom (aCustom);

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi40InvoiceType aResult = new EbInterface302To40Upgrader (aCtx).convert (aSrc);
    assertTrue (aCtx.errorList ().toString (), aCtx.errorList ().isEmpty ());
    final Element aAny = (Element) aResult.getInvoiceRootExtension ().getCustom ().getAny ();
    assertEquals (CXMLDSig.NAMESPACE_URI, aAny.getNamespaceURI ());
    assertEquals ("KeyName", aAny.getLocalName ());
    assertEquals ("key", aAny.getTextContent ());
  }

  @Test
  public void testCustomNotFittingTheExtension ()
  {
    // Content in the 4.0 extension namespace is not allowed in ext:Custom
    final Ebi302ListLineItemType aItem = _createLineItem ("1", "1", "0");
    aItem.addCustom (_createCustom (CEbInterface.EBINTERFACE_40_NS_EXT, "Foo"));
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi40InvoiceType aResult = new EbInterface302To40Upgrader (aCtx).convert (_createInvoiceWithLineItem (aItem));
    final Ebi40ListLineItemType aDstItem = _getFirstLineItem (aResult);
    assertNull (aDstItem.getListLineItemExtension ());
    final ICommonsList <Element> aCarryOver = aCtx.removeCarryOverElements (aDstItem);
    assertEquals (1, aCarryOver.size ());
    assertEquals ("Custom", aCarryOver.getFirstOrNull ().getLocalName ());
    assertFalse (aCtx.hasCarryOverElements ());
  }

  @Test
  public void testCarryOverIsTransferred ()
  {
    final Ebi302ListLineItemType aSrcItem = _createLineItem ("1", "1", "0");
    final Ebi302InvoiceType aSrc = _createInvoiceWithLineItem (aSrcItem);
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    aCtx.addCarryOverElement (aSrc, _createElement (NS_EXAMPLE, "Invoice"));
    aCtx.addCarryOverElement (aSrcItem, _createElement (NS_EXAMPLE, "Item"));

    final Ebi40InvoiceType aResult = new EbInterface302To40Upgrader (aCtx).convert (aSrc);
    assertEquals (1, aCtx.removeCarryOverElements (aResult).size ());
    assertEquals (1, aCtx.removeCarryOverElements (_getFirstLineItem (aResult)).size ());
    assertFalse (aCtx.hasCarryOverElements ());
  }
}
