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
import static org.junit.Assert.assertTrue;

import java.math.BigDecimal;
import java.util.Locale;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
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
import com.helger.ebinterface.CEbInterface;
import com.helger.ebinterface.EEbInterfaceTestFiles;
import com.helger.ebinterface.EbInterface43Marshaller;
import com.helger.ebinterface.EbInterface61Marshaller;
import com.helger.ebinterface.v43.Ebi43InvoiceType;
import com.helger.ebinterface.v43.Ebi43NoPaymentType;
import com.helger.ebinterface.v43.Ebi43OtherVATableTaxType;
import com.helger.ebinterface.v43.Ebi43ReductionAndSurchargeType;
import com.helger.ebinterface.v43.Ebi43TaxExemptionType;
import com.helger.ebinterface.v43.Ebi43VATRateType;
import com.helger.ebinterface.v61.Ebi61AdditionalInformationType;
import com.helger.ebinterface.v61.Ebi61BelowTheLineItemType;
import com.helger.ebinterface.v61.Ebi61CustomType;
import com.helger.ebinterface.v61.Ebi61ExtensionType;
import com.helger.ebinterface.v61.Ebi61InvoiceType;
import com.helger.ebinterface.v61.Ebi61ListLineItemType;
import com.helger.ebinterface.v61.Ebi61OtherVATableTaxType;
import com.helger.ebinterface.v61.Ebi61ReductionAndSurchargeType;
import com.helger.ebinterface.v61.Ebi61TaxItemType;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.xml.XMLFactory;
import com.helger.xml.serialize.read.DOMReader;
import com.helger.xsds.xmldsig.SignatureType;

/**
 * Test class for class {@link EbInterface43To61Upgrader}.
 *
 * @author Philip Helger
 */
public final class EbInterface43To61UpgraderTest
{
  private static final Logger LOGGER = LoggerFactory.getLogger (EbInterface43To61UpgraderTest.class);
  private static final String STEP = "4.3 -> 6.1";
  private static final String UPGRADE_FULL = "external/ebinterface/v43/upgrade/testinstance-upgrade-full.xml";
  private static final String UPGRADE_DIRECT_DEBIT_USD = "external/ebinterface/v43/upgrade/testinstance-upgrade-directdebit-usd.xml";

  @NonNull
  private static Ebi43InvoiceType _read (@NonNull final IReadableResource aRes)
  {
    final Document aDoc = DOMReader.readXMLDOM (aRes);
    assertNotNull (aRes.getPath (), aDoc);
    final ErrorList aErrorList = new ErrorList ();
    final Ebi43InvoiceType ret = new EbInterface43Marshaller ().setCollectErrors (aErrorList).read (aDoc);
    // Source must be valid according to the 4.3 XSD
    assertTrue (aRes.getPath () + ": " + aErrorList, aErrorList.isEmpty ());
    assertNotNull (aRes.getPath (), ret);
    return ret;
  }

  @NonNull
  private static Ebi43InvoiceType _read (@NonNull final String sPath)
  {
    return _read (new ClassPathResource (sPath));
  }

  @NonNull
  private static EbInterfaceUpgradeContext _createContext ()
  {
    final EbInterfaceUpgradeContext ret = new EbInterfaceUpgradeContext (null);
    ret.setCurrentStep (STEP);
    return ret;
  }

  private static void _log (@NonNull final String sName, @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    for (final IError aError : aCtx.errorList ())
      LOGGER.info ("  " + sName + ": " + aError.getAsString (Locale.US));
  }

  private static void _assertValid61 (@NonNull final String sName, @NonNull final Ebi61InvoiceType aInvoice)
  {
    final ErrorList aErrorList = new ErrorList ();
    final Document aDoc = new EbInterface61Marshaller ().setCollectErrors (aErrorList).getAsDocument (aInvoice);
    assertTrue (sName + ": " + aErrorList, aErrorList.isEmpty ());
    assertNotNull (sName, aDoc);
  }

  @NonNull
  private static Ebi61InvoiceType _convertValid (@NonNull final String sName,
                                                 @NonNull final Ebi43InvoiceType aSrc,
                                                 @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    // Compare the XML, because the JAXB list getters create empty lists on the fly
    final String sSrcXML = new EbInterface43Marshaller ().getAsString (aSrc);
    assertNotNull (sSrcXML);
    final Ebi61InvoiceType ret = new EbInterface43To61Upgrader (aCtx).convert (aSrc);
    _log (sName, aCtx);
    assertNotNull (ret);
    // The source may not be modified
    assertEquals (sSrcXML, new EbInterface43Marshaller ().getAsString (aSrc));
    assertFalse (sName + ": " + aCtx.errorList (), aCtx.hasErrors ());
    assertFalse (aCtx.hasCarryOverElements ());
    _assertValid61 (sName, ret);
    return ret;
  }

  @Nullable
  private static Element _getCustom (@Nullable final Ebi61ExtensionType aExt, @NonNull final String sID)
  {
    if (aExt != null)
      for (final Ebi61CustomType aCustom : aExt.getCustom ())
        if (sID.equals (aCustom.getID ()) && aCustom.getAny () instanceof final Element aElement)
          return aElement;
    return null;
  }

  @NonNull
  private static String _getTaxCategoryCode (@NonNull final Ebi61TaxItemType aTaxItem)
  {
    return aTaxItem.getTaxPercent ().getTaxCategoryCode ();
  }

  private static boolean _hasWarning (@NonNull final EbInterfaceUpgradeContext aCtx, @NonNull final String sField)
  {
    return aCtx.errorList ().hasEntryForField (sField, EErrorLevel.WARN);
  }

  @Test
  public void testAllTestFiles ()
  {
    final ICommonsList <IReadableResource> aResources = new CommonsArrayList <> (EEbInterfaceTestFiles.V43.getTestResources ());
    aResources.add (new ClassPathResource (UPGRADE_FULL));
    aResources.add (new ClassPathResource (UPGRADE_DIRECT_DEBIT_USD));
    for (final IReadableResource aRes : aResources)
    {
      LOGGER.info ("Upgrading " + aRes.getPath ());
      _convertValid (aRes.getPath (), _read (aRes), _createContext ());
    }
  }

  @Test
  public void testTaxCategoryCode ()
  {
    final Ebi43VATRateType aRate = new Ebi43VATRateType ();
    aRate.setValue (BigDecimal.valueOf (20));
    assertEquals ("S", EbInterface43To61Upgrader.getTaxCategoryCode (aRate, null));
    aRate.setTaxCode ("AT022");
    assertEquals ("S", EbInterface43To61Upgrader.getTaxCategoryCode (aRate, null));
    aRate.setValue (new BigDecimal ("20.00"));
    assertEquals ("S", EbInterface43To61Upgrader.getTaxCategoryCode (aRate, null));

    aRate.setTaxCode (null);
    aRate.setValue (BigDecimal.TEN);
    assertEquals ("AA", EbInterface43To61Upgrader.getTaxCategoryCode (aRate, null));
    aRate.setValue (BigDecimal.valueOf (19));
    assertEquals ("AA", EbInterface43To61Upgrader.getTaxCategoryCode (aRate, null));
    aRate.setValue (new BigDecimal ("0.01"));
    assertEquals ("AA", EbInterface43To61Upgrader.getTaxCategoryCode (aRate, null));

    aRate.setValue (BigDecimal.ZERO);
    assertEquals ("Z", EbInterface43To61Upgrader.getTaxCategoryCode (aRate, null));
    aRate.setTaxCode ("ATXXX");
    assertEquals ("O", EbInterface43To61Upgrader.getTaxCategoryCode (aRate, null));

    final Ebi43TaxExemptionType aExemption = new Ebi43TaxExemptionType ();
    aExemption.setValue ("Exempt");
    assertEquals ("E", EbInterface43To61Upgrader.getTaxCategoryCode (null, aExemption));
    aExemption.setTaxExemptionCode ("RCH");
    assertEquals ("AE", EbInterface43To61Upgrader.getTaxCategoryCode (null, aExemption));
    aExemption.setTaxExemptionCode ("IGL");
    assertEquals ("K", EbInterface43To61Upgrader.getTaxCategoryCode (null, aExemption));
    aExemption.setTaxExemptionCode ("SA7");
    assertEquals ("G", EbInterface43To61Upgrader.getTaxCategoryCode (null, aExemption));
    aExemption.setTaxExemptionCode ("IGLDE");
    assertEquals ("K", EbInterface43To61Upgrader.getTaxCategoryCode (null, aExemption));
    aExemption.setTaxExemptionCode ("S67");
    assertEquals ("E", EbInterface43To61Upgrader.getTaxCategoryCode (null, aExemption));
    aExemption.setTaxExemptionCode ("DB");
    assertEquals ("E", EbInterface43To61Upgrader.getTaxCategoryCode (null, aExemption));
  }

  @Test
  public void testFullSample ()
  {
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi61InvoiceType aInvoice = _convertValid ("full", _read (UPGRADE_FULL), aCtx);

    // Root
    assertEquals ("de", aInvoice.getLanguage ());
    assertEquals ("Upgrade test file", aInvoice.getGeneratingSystem ());
    assertEquals (Boolean.FALSE, aInvoice.isManualProcessing ());
    assertEquals (Boolean.FALSE, aInvoice.isIsDuplicate ());
    assertNotNull (aInvoice.getCancelledOriginalDocument ());
    assertEquals (1, aInvoice.getRelatedDocumentCount ());
    assertNull (aInvoice.getPrepaidAmount ());
    assertNull (aInvoice.getRoundingAmount ());
    assertEquals (new BigDecimal ("918.07"), aInvoice.getPayableAmount ());
    assertNotNull (_getCustom (aInvoice.getExtension (), "ebInterface-4.3-PresentationDetails"));
    assertNotNull (_getCustom (aInvoice.getExtension (), "ebInterface-4.3-ReductionAndSurchargeDetailsExtension"));
    assertNotNull (_getCustom (aInvoice.getExtension (), "ebInterface-4.3-InvoiceRootExtension"));
    assertEquals (3, aInvoice.getExtension ().getCustomCount ());
    assertTrue (_hasWarning (aCtx, "Invoice/PresentationDetails"));
    assertTrue (_hasWarning (aCtx, "Invoice/InvoiceRootExtension"));

    // Kept elements must be unchanged
    final Element aPD = _getCustom (aInvoice.getExtension (), "ebInterface-4.3-PresentationDetails");
    assertEquals (CEbInterface.EBINTERFACE_43_NS, aPD.getNamespaceURI ());
    assertEquals ("Layout-1", aPD.getElementsByTagNameNS (CEbInterface.EBINTERFACE_43_NS, "LayoutID").item (0).getTextContent ());
    assertEquals ("Custom layout data", aPD.getElementsByTagNameNS ("urn:example:custom", "LayoutInfo").item (0).getTextContent ());

    // Delivery: salutation without contact
    assertNull (aInvoice.getDelivery ().getContact ());
    assertNull (_getCustom (aInvoice.getDelivery ().getExtension (), "ebInterface-4.3-Salutation"));
    assertTrue (_hasWarning (aCtx, "Invoice/Delivery/Address/Salutation"));
    assertNotNull (_getCustom (aInvoice.getDelivery ().getExtension (), "ebInterface-4.3-DeliveryExtension"));
    assertNotNull (aInvoice.getDelivery ().getPeriod ());

    // Biller
    assertEquals ("Erika Muster", aInvoice.getBiller ().getContact ().getName ());
    assertNull (aInvoice.getBiller ().getContact ().getSalutation ());
    assertEquals ("GLN", aInvoice.getBiller ().getAddress ().getAddressIdentifierAtIndex (0).getAddressIdentifierType ());
    assertEquals ("+43 316 123456", aInvoice.getBiller ().getAddress ().getPhoneAtIndex (0));
    assertEquals ("office@biller.example.org", aInvoice.getBiller ().getAddress ().getEmailAtIndex (0));
    assertEquals (2, aInvoice.getBiller ().getAddress ().getAdditionalInformationCount ());
    assertEquals ("Tür 7", aInvoice.getBiller ().getAddress ().getAdditionalInformationAtIndex (1).getValue ());
    final Element aBillerExt = _getCustom (aInvoice.getBiller ().getExtension (), "ebInterface-4.3-BillerExtension");
    assertNotNull (aBillerExt);
    assertEquals (CEbInterface.EBINTERFACE_43_NS_EXT, aBillerExt.getNamespaceURI ());
    assertEquals ("123456",
                  aBillerExt.getElementsByTagNameNS (CEbInterface.EBINTERFACE_43_NS_SV, "BillersContractPartnerNumber")
                            .item (0)
                            .getTextContent ());
    assertEquals ("Custom biller data",
                  aBillerExt.getElementsByTagNameNS ("urn:example:custom", "BillerInfo").item (0).getTextContent ());

    // Invoice recipient
    assertEquals ("ATU00000000", aInvoice.getInvoiceRecipient ().getVATIdentificationNumber ());
    assertTrue (_hasWarning (aCtx, "Invoice/InvoiceRecipient/VATIdentificationNumber"));
    assertEquals ("Frau", aInvoice.getInvoiceRecipient ().getContact ().getSalutation ());
    assertEquals ("Maria Empfänger", aInvoice.getInvoiceRecipient ().getContact ().getName ());
    assertEquals ("AA-1", aInvoice.getInvoiceRecipient ().getAccountingArea ());
    assertNotNull (_getCustom (aInvoice.getInvoiceRecipient ().getExtension (),
                               "ebInterface-4.3-InvoiceRecipientExtension"));

    // Ordering party
    assertEquals ("OP-1", aInvoice.getOrderingParty ().getBillersOrderingPartyID ());
    assertNotNull (_getCustom (aInvoice.getOrderingParty ().getExtension (), "ebInterface-4.3-OrderingPartyExtension"));

    // Line 1
    final Ebi61ListLineItemType aLine1 = aInvoice.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (0);
    assertEquals (2, aLine1.getDescriptionCount ());
    assertEquals (2, aLine1.getArticleNumberCount ());
    assertEquals ("S", _getTaxCategoryCode (aLine1.getTaxItem ()));
    assertEquals (new BigDecimal ("100.00"), aLine1.getTaxItem ().getTaxableAmount ());
    assertNull (aLine1.getTaxItem ().getTaxAmount ());
    final Element aVATRate = _getCustom (aLine1.getTaxItem ().getExtension (), "ebInterface-4.3-VATRate");
    assertNotNull (aVATRate);
    assertEquals ("AT022", aVATRate.getAttributeNS (CEbInterface.EBINTERFACE_43_NS, "TaxCode"));
    assertEquals ("true", _getCustom (aLine1.getExtension (), "ebInterface-4.3-DiscountFlag").getTextContent ());
    final Element aLineExt = _getCustom (aLine1.getExtension (), "ebInterface-4.3-ListLineItemExtension");
    assertEquals ("1234010180",
                  aLineExt.getElementsByTagNameNS (CEbInterface.EBINTERFACE_43_NS_SV,
                                                   "BeneficiarySocialInsuranceNumber")
                          .item (0)
                          .getTextContent ());
    assertEquals ("Line contact", aLine1.getDelivery ().getContact ().getName ());
    assertEquals ("10", aLine1.getBillersOrderReference ().getOrderPositionNumber ());
    assertEquals (1, aLine1.getClassificationCount ());
    final ICommonsList <String> aKeys = new CommonsArrayList <> ();
    final ICommonsList <String> aValues = new CommonsArrayList <> ();
    for (final Ebi61AdditionalInformationType aAI : aLine1.getAdditionalInformation ())
    {
      aKeys.add (aAI.getKey ());
      aValues.add (aAI.getValue ());
    }
    assertEquals (new CommonsArrayList <> ("SerialNumber",
                                           "SerialNumber",
                                           "ChargeNumber",
                                           "AlternativeQuantity",
                                           "AlternativeQuantityUnit",
                                           "Size",
                                           "Weight",
                                           "WeightUnit",
                                           "Boxes",
                                           "Color"),
                  aKeys);
    assertEquals (new CommonsArrayList <> ("SN-1", "SN-2", "CN-1", "12.5", "KGM", "XL", "13.25", "KGM", "3", "blue"),
                  aValues);
    // Line reductions etc. - same order
    final ICommonsList <String> aRSNames = new CommonsArrayList <> ();
    aLine1.getReductionAndSurchargeListLineItemDetails ()
          .getReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem ()
          .forEach (x -> aRSNames.add (x.getName ().getLocalPart ()));
    assertEquals (new CommonsArrayList <> ("ReductionListLineItem", "SurchargeListLineItem", "OtherVATableTaxListLineItem"),
                  aRSNames);
    final Ebi61OtherVATableTaxType aLineOVT = (Ebi61OtherVATableTaxType) aLine1.getReductionAndSurchargeListLineItemDetails ()
                                                                               .getReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItemAtIndex (2)
                                                                               .getValue ();
    // Percentage was missing and calculated
    assertEquals (new BigDecimal ("5.00"), aLineOVT.getTaxPercent ().getValue ());
    assertEquals ("O", aLineOVT.getTaxPercent ().getTaxCategoryCode ());
    assertEquals (new BigDecimal ("5.00"), aLineOVT.getTaxAmount ());
    assertEquals ("WA", aLineOVT.getTaxID ());
    assertTrue (_hasWarning (aCtx,
                             "Invoice/Details/ItemList[1]/ListLineItem[1]/ReductionAndSurchargeListLineItemDetails/OtherVATableTaxListLineItem[1]/Percentage"));

    // Tax category codes of all lines
    final ICommonsList <String> aCategories = new CommonsArrayList <> ();
    aInvoice.getDetails ()
            .getItemList ()
            .forEach (x -> x.getListLineItem ().forEach (y -> aCategories.add (_getTaxCategoryCode (y.getTaxItem ()))));
    assertEquals (new CommonsArrayList <> ("S", "AE", "K", "G", "E", "AA", "O", "Z"), aCategories);
    final Ebi61ListLineItemType aLine2 = aInvoice.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (1);
    assertEquals ("Reverse Charge", aLine2.getTaxItem ().getComment ());
    assertEquals (BigDecimal.ZERO, aLine2.getTaxItem ().getTaxPercent ().getValue ());
    assertEquals ("RCH",
                  _getCustom (aLine2.getTaxItem ().getExtension (), "ebInterface-4.3-TaxExemption").getAttributeNS (CEbInterface.EBINTERFACE_43_NS,
                                                                                                                  "TaxExemptionCode"));
    final Ebi61ListLineItemType aLine5 = aInvoice.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (4);
    assertNull (aLine5.getTaxItem ().getExtension ());
    assertNull (aLine5.getExtension ());

    // Below the line items
    assertEquals (2, aInvoice.getDetails ().getBelowTheLineItemCount ());
    final Ebi61BelowTheLineItemType aBTL = aInvoice.getDetails ().getBelowTheLineItemAtIndex (0);
    assertEquals ("Advance payment", aBTL.getDescription ());
    assertEquals (new BigDecimal ("-100.00"), aBTL.getLineItemAmount ());
    assertEquals ("Advance payment invoice 2016-4600", aBTL.getReason ().getValue ());
    assertNotNull (aBTL.getReason ().getDate ());
    assertNull (aInvoice.getDetails ().getBelowTheLineItemAtIndex (1).getReason ());

    // Root reductions and surcharges
    final Ebi61ReductionAndSurchargeType aReduction = (Ebi61ReductionAndSurchargeType) aInvoice.getReductionAndSurchargeDetails ()
                                                                                                 .getReductionOrSurchargeOrOtherVATableTaxAtIndex (0)
                                                                                                 .getValue ();
    assertEquals (new BigDecimal ("2.00"), aReduction.getTaxItem ().getTaxableAmount ());
    assertEquals ("S", _getTaxCategoryCode (aReduction.getTaxItem ()));
    assertNotNull (_getCustom (aReduction.getTaxItem ().getExtension (), "ebInterface-4.3-VATRate"));
    assertEquals ("Pauschalrabatt", aReduction.getClassification ().getValue ());
    final Ebi61ReductionAndSurchargeType aSurcharge = (Ebi61ReductionAndSurchargeType) aInvoice.getReductionAndSurchargeDetails ()
                                                                                                 .getReductionOrSurchargeOrOtherVATableTaxAtIndex (1)
                                                                                                 .getValue ();
    // 100.00 * 0.50 / 100
    assertEquals (new BigDecimal ("0.50"), aSurcharge.getTaxItem ().getTaxableAmount ());
    assertEquals ("AA", _getTaxCategoryCode (aSurcharge.getTaxItem ()));
    assertNull (aSurcharge.getTaxItem ().getExtension ());
    final Ebi61OtherVATableTaxType aOVT = (Ebi61OtherVATableTaxType) aInvoice.getReductionAndSurchargeDetails ()
                                                                             .getReductionOrSurchargeOrOtherVATableTaxAtIndex (2)
                                                                             .getValue ();
    assertEquals (new BigDecimal ("200.00"), aOVT.getTaxableAmount ());
    assertEquals (new BigDecimal ("5.00"), aOVT.getTaxPercent ().getValue ());
    assertEquals ("O", aOVT.getTaxPercent ().getTaxCategoryCode ());
    assertEquals (new BigDecimal ("10.00"), aOVT.getTaxAmount ());
    assertEquals ("Werbeabgabe", aOVT.getComment ());
    assertEquals ("WA", aOVT.getTaxID ());
    assertNotNull (_getCustom (aOVT.getExtension (), "ebInterface-4.3-VATRate"));

    // Tax
    assertEquals (8, aInvoice.getTax ().getTaxItemCount ());
    final ICommonsList <String> aTaxCategories = new CommonsArrayList <> ();
    aInvoice.getTax ().getTaxItem ().forEach (x -> aTaxCategories.add (_getTaxCategoryCode (x)));
    assertEquals (new CommonsArrayList <> ("S", "AA", "O", "Z", "AE", "K", "G", "E"), aTaxCategories);
    final Ebi61TaxItemType aTaxItem1 = aInvoice.getTax ().getTaxItemAtIndex (0);
    assertEquals (new BigDecimal ("208.00"), aTaxItem1.getTaxableAmount ());
    assertEquals (new BigDecimal ("41.60"), aTaxItem1.getTaxAmount ());
    assertEquals ("EUR", aTaxItem1.getAccountingCurrencyAmount ().getCurrency ());
    assertEquals ("Kleinunternehmerregelung", aInvoice.getTax ().getTaxItemAtIndex (7).getComment ());
    assertEquals (new BigDecimal ("4.42"), aInvoice.getTax ().getOtherTaxAtIndex (0).getTaxAmount ());
    assertEquals ("Ortstaxe", aInvoice.getTax ().getOtherTaxAtIndex (0).getComment ());
    assertNotNull (_getCustom (aInvoice.getTax ().getExtension (), "ebInterface-4.3-TaxExtension"));

    // Payment
    assertEquals ("B2B", aInvoice.getPaymentMethod ().getSEPADirectDebit ().getType ().value ());
    assertEquals ("M-1", aInvoice.getPaymentMethod ().getSEPADirectDebit ().getMandateReference ());
    assertNotNull (_getCustom (aInvoice.getPaymentMethod ().getExtension (), "ebInterface-4.3-PaymentMethodExtension"));
    assertEquals (new BigDecimal ("18.36"), aInvoice.getPaymentConditions ().getDiscountAtIndex (0).getAmount ());
    assertNotNull (_getCustom (aInvoice.getPaymentConditions ().getExtension (),
                               "ebInterface-4.3-PaymentConditionsExtension"));

    // The amounts must not be changed
    assertEquals (new BigDecimal ("1014.57"), aInvoice.getTotalGrossAmount ());
  }

  @Test
  public void testDirectDebitAndForeignCurrency ()
  {
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi61InvoiceType aInvoice = _convertValid ("direct debit", _read (UPGRADE_DIRECT_DEBIT_USD), aCtx);
    assertNotNull (aInvoice.getPaymentMethod ().getSEPADirectDebit ());
    assertNull (aInvoice.getPaymentMethod ().getSEPADirectDebit ().getIBAN ());
    assertTrue (_hasWarning (aCtx, "Invoice/PaymentMethod/DirectDebit"));
    // Language "mul" has no two letter code
    assertNull (aInvoice.getLanguage ());
    assertTrue (_hasWarning (aCtx, "Invoice/@Language"));
    // Only the second VAT item has no accounting currency amount
    assertFalse (_hasWarning (aCtx, "Invoice/Tax/VAT/VATItem[1]"));
    assertTrue (_hasWarning (aCtx, "Invoice/Tax/VAT/VATItem[2]"));
    assertEquals ("USD", aInvoice.getInvoiceCurrency ());
    assertEquals ("AA", _getTaxCategoryCode (aInvoice.getTax ().getTaxItemAtIndex (1)));
    assertEquals ("CreditMemo", aInvoice.getDocumentType ().value ());
    // No contact without Address/Contact
    assertNull (aInvoice.getBiller ().getContact ());
    assertNull (aInvoice.getBiller ().getExtension ());
  }

  @Test
  public void testSignatureAndNoPayment ()
  {
    final Ebi43InvoiceType aSrc = _read (UPGRADE_DIRECT_DEBIT_USD);
    aSrc.setSignature (new SignatureType ());
    aSrc.getPaymentMethod ().setDirectDebit (null);
    aSrc.getPaymentMethod ().setNoPayment (new Ebi43NoPaymentType ());

    // The empty signature is not XSD valid, so the source cannot be serialised for the comparison
    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi61InvoiceType aInvoice = new EbInterface43To61Upgrader (aCtx).convert (aSrc);
    _log ("signature", aCtx);
    assertFalse (aCtx.errorList ().toString (), aCtx.hasErrors ());
    _assertValid61 ("signature", aInvoice);
    assertTrue (_hasWarning (aCtx, "Invoice/Signature"));
    assertNotNull (aInvoice.getPaymentMethod ().getNoPayment ());
    assertNull (aInvoice.getPaymentMethod ().getSEPADirectDebit ());
  }

  @Test
  public void testCarryOver ()
  {
    final Ebi43InvoiceType aSrc = _read (UPGRADE_DIRECT_DEBIT_USD);
    final EbInterfaceUpgradeContext aCtx = _createContext ();

    final Document aDoc = XMLFactory.newDocument ();
    final Element aOld = aDoc.createElementNS (CEbInterface.EBINTERFACE_302_NS, "eb:Custom");
    aOld.setTextContent ("Old data");
    final Element aForeign = aDoc.createElementNS ("urn:example:foreign", "Foreign");
    final Element aLineElement = aDoc.createElementNS (CEbInterface.EBINTERFACE_30_NS, "eb:SomeLineData");
    aCtx.addCarryOverElement (aSrc, aOld);
    aCtx.addCarryOverElement (aSrc, aForeign);
    aCtx.addCarryOverElement (aSrc.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (1), aLineElement);

    final Ebi61InvoiceType aInvoice = _convertValid ("carry over", aSrc, aCtx);
    final Element aCustomOld = _getCustom (aInvoice.getExtension (), "ebInterface-3.0.2-Custom");
    assertNotNull (aCustomOld);
    assertEquals ("Old data", aCustomOld.getTextContent ());
    assertNotNull (_getCustom (aInvoice.getExtension (), "ebInterface-older-Foreign"));
    assertNotNull (_getCustom (aInvoice.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (1).getExtension (),
                               "ebInterface-3.0-SomeLineData"));
    assertNull (aInvoice.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (0).getExtension ());
    assertTrue (_hasWarning (aCtx, "Invoice"));
    assertTrue (_hasWarning (aCtx, "Invoice/Details/ItemList[1]/ListLineItem[2]"));
  }

  @Test
  public void testReductionWithoutAmountAndPercentage ()
  {
    final Ebi43InvoiceType aSrc = _read (UPGRADE_FULL);
    final Ebi43ReductionAndSurchargeType aReduction = (Ebi43ReductionAndSurchargeType) aSrc.getReductionAndSurchargeDetails ()
                                                                                             .getReductionOrSurchargeOrOtherVATableTaxAtIndex (0)
                                                                                             .getValue ();
    aReduction.setAmount (null);
    aReduction.setPercentage (null);

    final EbInterfaceUpgradeContext aCtx = _createContext ();
    final Ebi61InvoiceType aInvoice = new EbInterface43To61Upgrader (aCtx).convert (aSrc);
    _log ("reduction", aCtx);
    assertNotNull (aInvoice);
    assertTrue (aCtx.errorList ().hasErrorForField ("Invoice/ReductionAndSurchargeDetails/Reduction[1]"));
    assertEquals (1, aCtx.errorList ().getAllErrors ().size ());
  }

  @Test
  public void testOtherVATableTaxWithoutPercentage ()
  {
    final Ebi43InvoiceType aSrc = _read (UPGRADE_FULL);
    final Ebi43OtherVATableTaxType aOVT = (Ebi43OtherVATableTaxType) aSrc.getReductionAndSurchargeDetails ()
                                                                         .getReductionOrSurchargeOrOtherVATableTaxAtIndex (2)
                                                                         .getValue ();
    aOVT.setPercentage (null);

    // Calculated from Amount and BaseAmount: 10.00 * 100 / 200.00
    EbInterfaceUpgradeContext aCtx = _createContext ();
    Ebi61InvoiceType aInvoice = _convertValid ("other VATable tax", aSrc, aCtx);
    final Ebi61OtherVATableTaxType aDstOVT = (Ebi61OtherVATableTaxType) aInvoice.getReductionAndSurchargeDetails ()
                                                                                .getReductionOrSurchargeOrOtherVATableTaxAtIndex (2)
                                                                                .getValue ();
    assertEquals (new BigDecimal ("5.00"), aDstOVT.getTaxPercent ().getValue ());
    assertTrue (_hasWarning (aCtx, "Invoice/ReductionAndSurchargeDetails/OtherVATableTax[1]/Percentage"));

    // Base amount 0 - cannot be calculated
    aOVT.setBaseAmount (BigDecimal.ZERO);
    aCtx = _createContext ();
    aInvoice = new EbInterface43To61Upgrader (aCtx).convert (aSrc);
    _log ("other VATable tax", aCtx);
    assertNotNull (aInvoice);
    assertTrue (aCtx.errorList ().hasErrorForField ("Invoice/ReductionAndSurchargeDetails/OtherVATableTax[1]/Percentage"));
  }
}
