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

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.ebinterface.v50.Ebi50AbstractPartyType;
import com.helger.ebinterface.v50.Ebi50AccountType;
import com.helger.ebinterface.v50.Ebi50AccountingCurrencyAmountType;
import com.helger.ebinterface.v50.Ebi50AdditionalInformationType;
import com.helger.ebinterface.v50.Ebi50AddressIdentifierType;
import com.helger.ebinterface.v50.Ebi50AddressType;
import com.helger.ebinterface.v50.Ebi50ArticleNumberType;
import com.helger.ebinterface.v50.Ebi50BankCodeType;
import com.helger.ebinterface.v50.Ebi50BillerType;
import com.helger.ebinterface.v50.Ebi50CancelledOriginalDocumentType;
import com.helger.ebinterface.v50.Ebi50ClassificationType;
import com.helger.ebinterface.v50.Ebi50ContactType;
import com.helger.ebinterface.v50.Ebi50CountryType;
import com.helger.ebinterface.v50.Ebi50DeliveryType;
import com.helger.ebinterface.v50.Ebi50DetailsType;
import com.helger.ebinterface.v50.Ebi50DiscountType;
import com.helger.ebinterface.v50.Ebi50DocumentTypeType;
import com.helger.ebinterface.v50.Ebi50FurtherIdentificationType;
import com.helger.ebinterface.v50.Ebi50InvoiceRecipientType;
import com.helger.ebinterface.v50.Ebi50InvoiceType;
import com.helger.ebinterface.v50.Ebi50ItemListType;
import com.helger.ebinterface.v50.Ebi50ListLineItemType;
import com.helger.ebinterface.v50.Ebi50NoPaymentType;
import com.helger.ebinterface.v50.Ebi50OrderReferenceDetailType;
import com.helger.ebinterface.v50.Ebi50OrderReferenceType;
import com.helger.ebinterface.v50.Ebi50OrderingPartyType;
import com.helger.ebinterface.v50.Ebi50OtherPaymentType;
import com.helger.ebinterface.v50.Ebi50OtherTaxType;
import com.helger.ebinterface.v50.Ebi50OtherVATableTaxType;
import com.helger.ebinterface.v50.Ebi50PaymentCardType;
import com.helger.ebinterface.v50.Ebi50PaymentConditionsType;
import com.helger.ebinterface.v50.Ebi50PaymentMethodType;
import com.helger.ebinterface.v50.Ebi50PaymentReferenceType;
import com.helger.ebinterface.v50.Ebi50PeriodType;
import com.helger.ebinterface.v50.Ebi50ReductionAndSurchargeBaseType;
import com.helger.ebinterface.v50.Ebi50ReductionAndSurchargeDetailsType;
import com.helger.ebinterface.v50.Ebi50ReductionAndSurchargeListLineItemDetailsType;
import com.helger.ebinterface.v50.Ebi50ReductionAndSurchargeType;
import com.helger.ebinterface.v50.Ebi50RelatedDocumentType;
import com.helger.ebinterface.v50.Ebi50SEPADirectDebitType;
import com.helger.ebinterface.v50.Ebi50TaxItemType;
import com.helger.ebinterface.v50.Ebi50TaxPercentType;
import com.helger.ebinterface.v50.Ebi50TaxType;
import com.helger.ebinterface.v50.Ebi50UnitPriceType;
import com.helger.ebinterface.v50.Ebi50UnitType;
import com.helger.ebinterface.v50.Ebi50UniversalBankTransactionType;
import com.helger.ebinterface.v60.Ebi60AbstractPartyType;
import com.helger.ebinterface.v60.Ebi60AccountType;
import com.helger.ebinterface.v60.Ebi60AccountingCurrencyAmountType;
import com.helger.ebinterface.v60.Ebi60AdditionalInformationType;
import com.helger.ebinterface.v60.Ebi60AddressIdentifierType;
import com.helger.ebinterface.v60.Ebi60AddressType;
import com.helger.ebinterface.v60.Ebi60ArticleNumberType;
import com.helger.ebinterface.v60.Ebi60ArticleNumberTypeType;
import com.helger.ebinterface.v60.Ebi60BankCodeType;
import com.helger.ebinterface.v60.Ebi60BillerType;
import com.helger.ebinterface.v60.Ebi60CancelledOriginalDocumentType;
import com.helger.ebinterface.v60.Ebi60ClassificationType;
import com.helger.ebinterface.v60.Ebi60ContactType;
import com.helger.ebinterface.v60.Ebi60CountryType;
import com.helger.ebinterface.v60.Ebi60DeliveryType;
import com.helger.ebinterface.v60.Ebi60DetailsType;
import com.helger.ebinterface.v60.Ebi60DiscountType;
import com.helger.ebinterface.v60.Ebi60DocumentTypeType;
import com.helger.ebinterface.v60.Ebi60FurtherIdentificationType;
import com.helger.ebinterface.v60.Ebi60InvoiceRecipientType;
import com.helger.ebinterface.v60.Ebi60InvoiceType;
import com.helger.ebinterface.v60.Ebi60ItemListType;
import com.helger.ebinterface.v60.Ebi60ListLineItemType;
import com.helger.ebinterface.v60.Ebi60NoPaymentType;
import com.helger.ebinterface.v60.Ebi60OrderReferenceDetailType;
import com.helger.ebinterface.v60.Ebi60OrderReferenceType;
import com.helger.ebinterface.v60.Ebi60OrderingPartyType;
import com.helger.ebinterface.v60.Ebi60OtherPaymentType;
import com.helger.ebinterface.v60.Ebi60OtherTaxType;
import com.helger.ebinterface.v60.Ebi60OtherVATableTaxType;
import com.helger.ebinterface.v60.Ebi60PaymentCardType;
import com.helger.ebinterface.v60.Ebi60PaymentConditionsType;
import com.helger.ebinterface.v60.Ebi60PaymentMethodType;
import com.helger.ebinterface.v60.Ebi60PaymentReferenceType;
import com.helger.ebinterface.v60.Ebi60PeriodType;
import com.helger.ebinterface.v60.Ebi60ReductionAndSurchargeBaseType;
import com.helger.ebinterface.v60.Ebi60ReductionAndSurchargeDetailsType;
import com.helger.ebinterface.v60.Ebi60ReductionAndSurchargeListLineItemDetailsType;
import com.helger.ebinterface.v60.Ebi60ReductionAndSurchargeType;
import com.helger.ebinterface.v60.Ebi60RelatedDocumentType;
import com.helger.ebinterface.v60.Ebi60SEPADirectDebitType;
import com.helger.ebinterface.v60.Ebi60SEPADirectDebitTypeType;
import com.helger.ebinterface.v60.Ebi60TaxItemType;
import com.helger.ebinterface.v60.Ebi60TaxPercentType;
import com.helger.ebinterface.v60.Ebi60TaxType;
import com.helger.ebinterface.v60.Ebi60UnitPriceType;
import com.helger.ebinterface.v60.Ebi60UnitType;
import com.helger.ebinterface.v60.Ebi60UniversalBankTransactionType;
import com.helger.ebinterface.v60.ObjectFactory;

import jakarta.xml.bind.JAXBElement;

/**
 * Upgrade step from ebInterface 5.0 to 6.0. Changes:
 * <ul>
 * <li>The invoice language changes from ISO 639-2 (3 letters) to ISO 639-1 (2 letters).</li>
 * <li><code>Address/AddressExtension</code> becomes <code>Address/AdditionalInformation</code>
 * (without key).</li>
 * <li><code>Tax/OtherTax/Amount</code> becomes <code>Tax/OtherTax/TaxAmount</code>.</li>
 * </ul>
 * Everything else is copied unchanged.
 *
 * @author Philip Helger
 * @since 8.2.0
 */
@NotThreadSafe
final class EbInterface50To60Upgrader
{
  private static final ObjectFactory OF = new ObjectFactory ();

  private final EbInterfaceUpgradeContext m_aCtx;

  EbInterface50To60Upgrader (@NonNull final EbInterfaceUpgradeContext aCtx)
  {
    ValueEnforcer.notNull (aCtx, "Ctx");
    m_aCtx = aCtx;
  }

  @Nullable
  private static Ebi60DocumentTypeType _documentType (@Nullable final Ebi50DocumentTypeType eSrc)
  {
    return eSrc == null ? null : Ebi60DocumentTypeType.fromValue (eSrc.value ());
  }

  @NonNull
  private static Ebi60AdditionalInformationType _additionalInformation (@NonNull final Ebi50AdditionalInformationType aSrc)
  {
    final Ebi60AdditionalInformationType ret = new Ebi60AdditionalInformationType ();
    ret.setValue (aSrc.getValue ());
    ret.setKey (aSrc.getKey ());
    return ret;
  }

  @NonNull
  private static Ebi60AddressIdentifierType _addressIdentifier (@NonNull final Ebi50AddressIdentifierType aSrc)
  {
    final Ebi60AddressIdentifierType ret = new Ebi60AddressIdentifierType ();
    ret.setValue (aSrc.getValue ());
    ret.setAddressIdentifierType (aSrc.getAddressIdentifierType ());
    return ret;
  }

  @Nullable
  private static Ebi60CountryType _country (@Nullable final Ebi50CountryType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60CountryType ret = new Ebi60CountryType ();
    ret.setValue (aSrc.getValue ());
    ret.setCountryCode (aSrc.getCountryCode ());
    return ret;
  }

  /**
   * ebInterface 6.0 replaced the element <code>AddressExtension</code> with
   * <code>AdditionalInformation</code> (same position at the end of the address, with an optional
   * <code>Key</code> attribute). Each <code>AddressExtension</code> becomes an
   * <code>AdditionalInformation</code> without key, in the same order.
   */
  @Nullable
  private static Ebi60AddressType _address (@Nullable final Ebi50AddressType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60AddressType ret = new Ebi60AddressType ();
    for (final Ebi50AddressIdentifierType aItem : aSrc.getAddressIdentifier ())
      ret.addAddressIdentifier (_addressIdentifier (aItem));
    ret.setName (aSrc.getName ());
    ret.setTradingName (aSrc.getTradingName ());
    ret.setStreet (aSrc.getStreet ());
    ret.setPOBox (aSrc.getPOBox ());
    ret.setTown (aSrc.getTown ());
    ret.setZIP (aSrc.getZIP ());
    ret.setCountry (_country (aSrc.getCountry ()));
    for (final String sPhone : aSrc.getPhone ())
      ret.addPhone (sPhone);
    for (final String sEmail : aSrc.getEmail ())
      ret.addEmail (sEmail);
    // 5.0 AddressExtension was replaced by AdditionalInformation in 6.0 - no key is available
    for (final String sAddressExtension : aSrc.getAddressExtension ())
    {
      final Ebi60AdditionalInformationType aAI = new Ebi60AdditionalInformationType ();
      aAI.setValue (sAddressExtension);
      ret.addAdditionalInformation (aAI);
    }
    return ret;
  }

  @Nullable
  private static Ebi60ContactType _contact (@Nullable final Ebi50ContactType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60ContactType ret = new Ebi60ContactType ();
    ret.setSalutation (aSrc.getSalutation ());
    ret.setName (aSrc.getName ());
    for (final String sPhone : aSrc.getPhone ())
      ret.addPhone (sPhone);
    for (final String sEmail : aSrc.getEmail ())
      ret.addEmail (sEmail);
    return ret;
  }

  @NonNull
  private static Ebi60FurtherIdentificationType _furtherIdentification (@NonNull final Ebi50FurtherIdentificationType aSrc)
  {
    final Ebi60FurtherIdentificationType ret = new Ebi60FurtherIdentificationType ();
    ret.setValue (aSrc.getValue ());
    ret.setIdentificationType (aSrc.getIdentificationType ());
    return ret;
  }

  private static void _fillOrderReference (@NonNull final Ebi50OrderReferenceType aSrc,
                                           @NonNull final Ebi60OrderReferenceType aDst)
  {
    aDst.setOrderID (aSrc.getOrderID ());
    aDst.setReferenceDate (aSrc.getReferenceDate ());
    aDst.setDescription (aSrc.getDescription ());
  }

  @Nullable
  private static Ebi60OrderReferenceType _orderReference (@Nullable final Ebi50OrderReferenceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60OrderReferenceType ret = new Ebi60OrderReferenceType ();
    _fillOrderReference (aSrc, ret);
    return ret;
  }

  @Nullable
  private static Ebi60OrderReferenceDetailType _orderReferenceDetail (@Nullable final Ebi50OrderReferenceDetailType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60OrderReferenceDetailType ret = new Ebi60OrderReferenceDetailType ();
    _fillOrderReference (aSrc, ret);
    ret.setOrderPositionNumber (aSrc.getOrderPositionNumber ());
    return ret;
  }

  private static void _fillAbstractParty (@NonNull final Ebi50AbstractPartyType aSrc,
                                          @NonNull final Ebi60AbstractPartyType aDst)
  {
    aDst.setVATIdentificationNumber (aSrc.getVATIdentificationNumber ());
    for (final Ebi50FurtherIdentificationType aItem : aSrc.getFurtherIdentification ())
      aDst.addFurtherIdentification (_furtherIdentification (aItem));
    aDst.setOrderReference (_orderReference (aSrc.getOrderReference ()));
    aDst.setAddress (_address (aSrc.getAddress ()));
    aDst.setContact (_contact (aSrc.getContact ()));
  }

  @Nullable
  private static Ebi60BillerType _biller (@Nullable final Ebi50BillerType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60BillerType ret = new Ebi60BillerType ();
    _fillAbstractParty (aSrc, ret);
    ret.setInvoiceRecipientsBillerID (aSrc.getInvoiceRecipientsBillerID ());
    return ret;
  }

  @Nullable
  private static Ebi60InvoiceRecipientType _invoiceRecipient (@Nullable final Ebi50InvoiceRecipientType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60InvoiceRecipientType ret = new Ebi60InvoiceRecipientType ();
    _fillAbstractParty (aSrc, ret);
    ret.setBillersInvoiceRecipientID (aSrc.getBillersInvoiceRecipientID ());
    ret.setAccountingArea (aSrc.getAccountingArea ());
    ret.setSubOrganizationID (aSrc.getSubOrganizationID ());
    return ret;
  }

  @Nullable
  private static Ebi60OrderingPartyType _orderingParty (@Nullable final Ebi50OrderingPartyType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60OrderingPartyType ret = new Ebi60OrderingPartyType ();
    _fillAbstractParty (aSrc, ret);
    ret.setBillersOrderingPartyID (aSrc.getBillersOrderingPartyID ());
    return ret;
  }

  @Nullable
  private static Ebi60PeriodType _period (@Nullable final Ebi50PeriodType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60PeriodType ret = new Ebi60PeriodType ();
    ret.setFromDate (aSrc.getFromDate ());
    ret.setToDate (aSrc.getToDate ());
    return ret;
  }

  @Nullable
  private static Ebi60DeliveryType _delivery (@Nullable final Ebi50DeliveryType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60DeliveryType ret = new Ebi60DeliveryType ();
    ret.setDeliveryID (aSrc.getDeliveryID ());
    ret.setDate (aSrc.getDate ());
    ret.setPeriod (_period (aSrc.getPeriod ()));
    ret.setAddress (_address (aSrc.getAddress ()));
    ret.setContact (_contact (aSrc.getContact ()));
    ret.setDescription (aSrc.getDescription ());
    return ret;
  }

  @Nullable
  private static Ebi60CancelledOriginalDocumentType _cancelledOriginalDocument (@Nullable final Ebi50CancelledOriginalDocumentType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60CancelledOriginalDocumentType ret = new Ebi60CancelledOriginalDocumentType ();
    ret.setInvoiceNumber (aSrc.getInvoiceNumber ());
    ret.setInvoiceDate (aSrc.getInvoiceDate ());
    ret.setDocumentType (_documentType (aSrc.getDocumentType ()));
    ret.setComment (aSrc.getComment ());
    return ret;
  }

  @NonNull
  private static Ebi60RelatedDocumentType _relatedDocument (@NonNull final Ebi50RelatedDocumentType aSrc)
  {
    final Ebi60RelatedDocumentType ret = new Ebi60RelatedDocumentType ();
    ret.setInvoiceNumber (aSrc.getInvoiceNumber ());
    ret.setInvoiceDate (aSrc.getInvoiceDate ());
    ret.setDocumentType (_documentType (aSrc.getDocumentType ()));
    ret.setComment (aSrc.getComment ());
    return ret;
  }

  @NonNull
  private static Ebi60ArticleNumberType _articleNumber (@NonNull final Ebi50ArticleNumberType aSrc)
  {
    final Ebi60ArticleNumberType ret = new Ebi60ArticleNumberType ();
    ret.setValue (aSrc.getValue ());
    if (aSrc.getArticleNumberType () != null)
      ret.setArticleNumberType (Ebi60ArticleNumberTypeType.fromValue (aSrc.getArticleNumberType ().value ()));
    return ret;
  }

  @Nullable
  private static Ebi60UnitType _unit (@Nullable final Ebi50UnitType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60UnitType ret = new Ebi60UnitType ();
    ret.setValue (aSrc.getValue ());
    ret.setUnit (aSrc.getUnit ());
    return ret;
  }

  @Nullable
  private static Ebi60UnitPriceType _unitPrice (@Nullable final Ebi50UnitPriceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60UnitPriceType ret = new Ebi60UnitPriceType ();
    ret.setValue (aSrc.getValue ());
    ret.setBaseQuantity (aSrc.getBaseQuantity ());
    return ret;
  }

  @Nullable
  private static Ebi60ClassificationType _classification (@Nullable final Ebi50ClassificationType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60ClassificationType ret = new Ebi60ClassificationType ();
    ret.setValue (aSrc.getValue ());
    ret.setClassificationSchema (aSrc.getClassificationSchema ());
    return ret;
  }

  /**
   * The base type of <code>TaxPercent</code> was widened from <code>PercentageType</code> (0 to 100)
   * to <code>Decimal2Type</code> in ebInterface 6.0, so every 5.0 value stays valid and is copied
   * unchanged.
   */
  @Nullable
  private static Ebi60TaxPercentType _taxPercent (@Nullable final Ebi50TaxPercentType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60TaxPercentType ret = new Ebi60TaxPercentType ();
    // PercentageType (0 to 100) was widened to Decimal2Type in 6.0 - no conversion needed
    ret.setValue (aSrc.getValue ());
    ret.setTaxCategoryCode (aSrc.getTaxCategoryCode ());
    return ret;
  }

  @Nullable
  private static Ebi60AccountingCurrencyAmountType _accountingCurrencyAmount (@Nullable final Ebi50AccountingCurrencyAmountType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60AccountingCurrencyAmountType ret = new Ebi60AccountingCurrencyAmountType ();
    ret.setValue (aSrc.getValue ());
    ret.setCurrency (aSrc.getCurrency ());
    return ret;
  }

  private static void _fillTaxItem (@NonNull final Ebi50TaxItemType aSrc, @NonNull final Ebi60TaxItemType aDst)
  {
    aDst.setTaxableAmount (aSrc.getTaxableAmount ());
    aDst.setTaxPercent (_taxPercent (aSrc.getTaxPercent ()));
    aDst.setTaxAmount (aSrc.getTaxAmount ());
    aDst.setAccountingCurrencyAmount (_accountingCurrencyAmount (aSrc.getAccountingCurrencyAmount ()));
    aDst.setComment (aSrc.getComment ());
  }

  @Nullable
  private static Ebi60TaxItemType _taxItem (@Nullable final Ebi50TaxItemType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60TaxItemType ret = new Ebi60TaxItemType ();
    _fillTaxItem (aSrc, ret);
    return ret;
  }

  @NonNull
  private static Ebi60OtherVATableTaxType _otherVATableTax (@NonNull final Ebi50OtherVATableTaxType aSrc)
  {
    final Ebi60OtherVATableTaxType ret = new Ebi60OtherVATableTaxType ();
    _fillTaxItem (aSrc, ret);
    ret.setTaxID (aSrc.getTaxID ());
    return ret;
  }

  /**
   * The type of <code>Percentage</code> was widened from <code>PercentageType</code> (0 to 100) to
   * <code>Decimal2Type</code> in ebInterface 6.0, so every 5.0 value stays valid and is copied
   * unchanged.
   */
  private static void _fillReductionAndSurchargeBase (@NonNull final Ebi50ReductionAndSurchargeBaseType aSrc,
                                                      @NonNull final Ebi60ReductionAndSurchargeBaseType aDst)
  {
    aDst.setBaseAmount (aSrc.getBaseAmount ());
    // PercentageType (0 to 100) was widened to Decimal2Type in 6.0 - no conversion needed
    aDst.setPercentage (aSrc.getPercentage ());
    aDst.setAmount (aSrc.getAmount ());
    aDst.setComment (aSrc.getComment ());
    aDst.setClassification (_classification (aSrc.getClassification ()));
  }

  @NonNull
  private static Ebi60ReductionAndSurchargeBaseType _reductionAndSurchargeBase (@NonNull final Ebi50ReductionAndSurchargeBaseType aSrc)
  {
    final Ebi60ReductionAndSurchargeBaseType ret = new Ebi60ReductionAndSurchargeBaseType ();
    _fillReductionAndSurchargeBase (aSrc, ret);
    return ret;
  }

  @NonNull
  private static Ebi60ReductionAndSurchargeType _reductionAndSurcharge (@NonNull final Ebi50ReductionAndSurchargeType aSrc)
  {
    final Ebi60ReductionAndSurchargeType ret = new Ebi60ReductionAndSurchargeType ();
    _fillReductionAndSurchargeBase (aSrc, ret);
    ret.setTaxItem (_taxItem (aSrc.getTaxItem ()));
    return ret;
  }

  /**
   * The choice of <code>ReductionListLineItem</code>, <code>SurchargeListLineItem</code> and
   * <code>OtherVATableTaxListLineItem</code> is copied in the original order. Any other element is
   * removed with a warning.
   */
  @Nullable
  private Ebi60ReductionAndSurchargeListLineItemDetailsType _reductionAndSurchargeListLineItemDetails (@Nullable final Ebi50ReductionAndSurchargeListLineItemDetailsType aSrc,
                                                                                                      @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi60ReductionAndSurchargeListLineItemDetailsType ret = new Ebi60ReductionAndSurchargeListLineItemDetailsType ();
    int nIndex = 0;
    for (final JAXBElement <?> aElement : aSrc.getReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem ())
    {
      final String sName = aElement.getName ().getLocalPart ();
      final Object aValue = aElement.getValue ();
      if ("ReductionListLineItem".equals (sName) && aValue instanceof final Ebi50ReductionAndSurchargeBaseType aRS)
        ret.addReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem (OF.createReductionListLineItem (_reductionAndSurchargeBase (aRS)));
      else
        if ("SurchargeListLineItem".equals (sName) && aValue instanceof final Ebi50ReductionAndSurchargeBaseType aRS)
          ret.addReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem (OF.createSurchargeListLineItem (_reductionAndSurchargeBase (aRS)));
        else
          if ("OtherVATableTaxListLineItem".equals (sName) && aValue instanceof final Ebi50OtherVATableTaxType aOVT)
            ret.addReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem (OF.createOtherVATableTaxListLineItem (_otherVATableTax (aOVT)));
          else
            // Cannot occur in schema valid 5.0 input - removed instead of failing
            m_aCtx.addWarning (EbInterfaceUpgradeContext.getPath (sPath, sName, nIndex),
                               "The unsupported element '" + sName + "' was removed");
      ++nIndex;
    }
    return ret;
  }

  /**
   * The <code>LineItemAmount</code> is copied and never recalculated, although the 6.0 specification
   * additionally includes the sum of <code>OtherVATableTaxListLineItem/TaxAmount</code> in its
   * calculation rule (not mentioned in the change history). Carry over content of older versions is
   * passed on to the new object.
   */
  @NonNull
  private Ebi60ListLineItemType _listLineItem (@NonNull final Ebi50ListLineItemType aSrc, @NonNull final String sPath)
  {
    final Ebi60ListLineItemType ret = new Ebi60ListLineItemType ();
    ret.setPositionNumber (aSrc.getPositionNumber ());
    for (final String sDescription : aSrc.getDescription ())
      ret.addDescription (sDescription);
    for (final Ebi50ArticleNumberType aItem : aSrc.getArticleNumber ())
      ret.addArticleNumber (_articleNumber (aItem));
    ret.setQuantity (_unit (aSrc.getQuantity ()));
    ret.setUnitPrice (_unitPrice (aSrc.getUnitPrice ()));
    ret.setReductionAndSurchargeListLineItemDetails (_reductionAndSurchargeListLineItemDetails (aSrc.getReductionAndSurchargeListLineItemDetails (),
                                                                                               sPath +
                                                                                                       "/ReductionAndSurchargeListLineItemDetails"));
    ret.setDelivery (_delivery (aSrc.getDelivery ()));
    ret.setBillersOrderReference (_orderReferenceDetail (aSrc.getBillersOrderReference ()));
    ret.setInvoiceRecipientsOrderReference (_orderReferenceDetail (aSrc.getInvoiceRecipientsOrderReference ()));
    for (final Ebi50ClassificationType aItem : aSrc.getClassification ())
      ret.addClassification (_classification (aItem));
    for (final Ebi50AdditionalInformationType aItem : aSrc.getAdditionalInformation ())
      ret.addAdditionalInformation (_additionalInformation (aItem));
    ret.setTaxItem (_taxItem (aSrc.getTaxItem ()));
    // Never recompute the amount - the 6.0 rule additionally adds OtherVATableTaxListLineItem/TaxAmount
    ret.setLineItemAmount (aSrc.getLineItemAmount ());
    // Pass on the carry over content of older versions to the new object
    m_aCtx.transferCarryOver (aSrc, ret);
    return ret;
  }

  @NonNull
  private Ebi60ItemListType _itemList (@NonNull final Ebi50ItemListType aSrc, @NonNull final String sPath)
  {
    final Ebi60ItemListType ret = new Ebi60ItemListType ();
    ret.setHeaderDescription (aSrc.getHeaderDescription ());
    int nIndex = 0;
    for (final Ebi50ListLineItemType aItem : aSrc.getListLineItem ())
    {
      ret.addListLineItem (_listLineItem (aItem, EbInterfaceUpgradeContext.getPath (sPath, "ListLineItem", nIndex)));
      ++nIndex;
    }
    ret.setFooterDescription (aSrc.getFooterDescription ());
    return ret;
  }

  @Nullable
  private Ebi60DetailsType _details (@Nullable final Ebi50DetailsType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi60DetailsType ret = new Ebi60DetailsType ();
    ret.setHeaderDescription (aSrc.getHeaderDescription ());
    int nIndex = 0;
    for (final Ebi50ItemListType aItem : aSrc.getItemList ())
    {
      ret.addItemList (_itemList (aItem, EbInterfaceUpgradeContext.getPath (sPath, "ItemList", nIndex)));
      ++nIndex;
    }
    ret.setFooterDescription (aSrc.getFooterDescription ());
    return ret;
  }

  /**
   * The choice of <code>Reduction</code>, <code>Surcharge</code> and <code>OtherVATableTax</code> is
   * copied in the original order. Any other element is removed with a warning.
   */
  @Nullable
  private Ebi60ReductionAndSurchargeDetailsType _reductionAndSurchargeDetails (@Nullable final Ebi50ReductionAndSurchargeDetailsType aSrc,
                                                                               @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi60ReductionAndSurchargeDetailsType ret = new Ebi60ReductionAndSurchargeDetailsType ();
    int nIndex = 0;
    for (final JAXBElement <?> aElement : aSrc.getReductionOrSurchargeOrOtherVATableTax ())
    {
      final String sName = aElement.getName ().getLocalPart ();
      final Object aValue = aElement.getValue ();
      if ("Reduction".equals (sName) && aValue instanceof final Ebi50ReductionAndSurchargeType aRS)
        ret.addReductionOrSurchargeOrOtherVATableTax (OF.createReduction (_reductionAndSurcharge (aRS)));
      else
        if ("Surcharge".equals (sName) && aValue instanceof final Ebi50ReductionAndSurchargeType aRS)
          ret.addReductionOrSurchargeOrOtherVATableTax (OF.createSurcharge (_reductionAndSurcharge (aRS)));
        else
          if ("OtherVATableTax".equals (sName) && aValue instanceof final Ebi50OtherVATableTaxType aOVT)
            ret.addReductionOrSurchargeOrOtherVATableTax (OF.createOtherVATableTax (_otherVATableTax (aOVT)));
          else
            // Cannot occur in schema valid 5.0 input - removed instead of failing
            m_aCtx.addWarning (EbInterfaceUpgradeContext.getPath (sPath, sName, nIndex),
                               "The unsupported element '" + sName + "' was removed");
      ++nIndex;
    }
    return ret;
  }

  /**
   * ebInterface 6.0 renamed the element <code>Amount</code> of <code>OtherTax</code> to
   * <code>TaxAmount</code> and moved it before <code>Comment</code> (the order is handled by the JAXB
   * model). The new optional elements <code>TaxableAmount</code> and <code>TaxPercent</code> cannot
   * be derived and stay empty.
   */
  @NonNull
  private static Ebi60OtherTaxType _otherTax (@NonNull final Ebi50OtherTaxType aSrc)
  {
    final Ebi60OtherTaxType ret = new Ebi60OtherTaxType ();
    // TaxableAmount and TaxPercent are new and optional - they cannot be derived
    // 5.0 Amount was renamed to TaxAmount in 6.0 and is now located before Comment
    ret.setTaxAmount (aSrc.getAmount ());
    ret.setComment (aSrc.getComment ());
    return ret;
  }

  @Nullable
  private static Ebi60TaxType _tax (@Nullable final Ebi50TaxType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60TaxType ret = new Ebi60TaxType ();
    for (final Ebi50TaxItemType aItem : aSrc.getTaxItem ())
      ret.addTaxItem (_taxItem (aItem));
    for (final Ebi50OtherTaxType aItem : aSrc.getOtherTax ())
      ret.addOtherTax (_otherTax (aItem));
    return ret;
  }

  /**
   * The type of <code>Percentage</code> was widened from <code>PercentageType</code> (0 to 100) to
   * <code>Decimal2Type</code> in ebInterface 6.0, so every 5.0 value stays valid and is copied
   * unchanged.
   */
  @NonNull
  private static Ebi60DiscountType _discount (@NonNull final Ebi50DiscountType aSrc)
  {
    final Ebi60DiscountType ret = new Ebi60DiscountType ();
    ret.setPaymentDate (aSrc.getPaymentDate ());
    ret.setBaseAmount (aSrc.getBaseAmount ());
    // PercentageType (0 to 100) was widened to Decimal2Type in 6.0 - no conversion needed
    ret.setPercentage (aSrc.getPercentage ());
    ret.setAmount (aSrc.getAmount ());
    ret.setComment (aSrc.getComment ());
    return ret;
  }

  @Nullable
  private static Ebi60PaymentConditionsType _paymentConditions (@Nullable final Ebi50PaymentConditionsType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60PaymentConditionsType ret = new Ebi60PaymentConditionsType ();
    ret.setDueDate (aSrc.getDueDate ());
    for (final Ebi50DiscountType aItem : aSrc.getDiscount ())
      ret.addDiscount (_discount (aItem));
    ret.setMinimumPayment (aSrc.getMinimumPayment ());
    ret.setComment (aSrc.getComment ());
    return ret;
  }

  @Nullable
  private static Ebi60BankCodeType _bankCode (@Nullable final Ebi50BankCodeType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60BankCodeType ret = new Ebi60BankCodeType ();
    ret.setValue (aSrc.getValue ());
    ret.setBankCodeType (aSrc.getBankCodeType ());
    return ret;
  }

  @NonNull
  private static Ebi60AccountType _account (@NonNull final Ebi50AccountType aSrc)
  {
    final Ebi60AccountType ret = new Ebi60AccountType ();
    ret.setBankName (aSrc.getBankName ());
    ret.setBankCode (_bankCode (aSrc.getBankCode ()));
    ret.setBIC (aSrc.getBIC ());
    ret.setBankAccountNr (aSrc.getBankAccountNr ());
    ret.setIBAN (aSrc.getIBAN ());
    ret.setBankAccountOwner (aSrc.getBankAccountOwner ());
    return ret;
  }

  @Nullable
  private static Ebi60PaymentReferenceType _paymentReference (@Nullable final Ebi50PaymentReferenceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60PaymentReferenceType ret = new Ebi60PaymentReferenceType ();
    ret.setValue (aSrc.getValue ());
    ret.setCheckSum (aSrc.getCheckSum ());
    return ret;
  }

  @Nullable
  private static Ebi60UniversalBankTransactionType _universalBankTransaction (@Nullable final Ebi50UniversalBankTransactionType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60UniversalBankTransactionType ret = new Ebi60UniversalBankTransactionType ();
    for (final Ebi50AccountType aItem : aSrc.getBeneficiaryAccount ())
      ret.addBeneficiaryAccount (_account (aItem));
    ret.setPaymentReference (_paymentReference (aSrc.getPaymentReference ()));
    ret.setConsolidatorPayable (aSrc.isConsolidatorPayable ());
    return ret;
  }

  @Nullable
  private static Ebi60SEPADirectDebitType _sepaDirectDebit (@Nullable final Ebi50SEPADirectDebitType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60SEPADirectDebitType ret = new Ebi60SEPADirectDebitType ();
    if (aSrc.getType () != null)
      ret.setType (Ebi60SEPADirectDebitTypeType.fromValue (aSrc.getType ().value ()));
    ret.setBIC (aSrc.getBIC ());
    ret.setIBAN (aSrc.getIBAN ());
    ret.setBankAccountOwner (aSrc.getBankAccountOwner ());
    ret.setCreditorID (aSrc.getCreditorID ());
    ret.setMandateReference (aSrc.getMandateReference ());
    ret.setDebitCollectionDate (aSrc.getDebitCollectionDate ());
    return ret;
  }

  @Nullable
  private static Ebi60PaymentCardType _paymentCard (@Nullable final Ebi50PaymentCardType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60PaymentCardType ret = new Ebi60PaymentCardType ();
    ret.setPrimaryAccountNumber (aSrc.getPrimaryAccountNumber ());
    ret.setCardHolderName (aSrc.getCardHolderName ());
    return ret;
  }

  @Nullable
  private static Ebi60PaymentMethodType _paymentMethod (@Nullable final Ebi50PaymentMethodType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi60PaymentMethodType ret = new Ebi60PaymentMethodType ();
    ret.setComment (aSrc.getComment ());
    final Ebi50NoPaymentType aNoPayment = aSrc.getNoPayment ();
    if (aNoPayment != null)
      ret.setNoPayment (new Ebi60NoPaymentType ());
    ret.setSEPADirectDebit (_sepaDirectDebit (aSrc.getSEPADirectDebit ()));
    ret.setUniversalBankTransaction (_universalBankTransaction (aSrc.getUniversalBankTransaction ()));
    ret.setPaymentCard (_paymentCard (aSrc.getPaymentCard ()));
    final Ebi50OtherPaymentType aOtherPayment = aSrc.getOtherPayment ();
    if (aOtherPayment != null)
      ret.setOtherPayment (new Ebi60OtherPaymentType ());
    return ret;
  }

  /**
   * ebInterface 6.0 uses two letter ISO 639-1 language codes instead of the three letter ISO 639-2
   * codes of 5.0. Bibliographic and terminologic ISO 639-2 codes are mapped. A code without ISO
   * 639-1 equivalent (e.g. <code>mul</code>) cannot be represented and is removed with a warning.
   */
  @Nullable
  private String _language (@Nullable final String sSrc, @NonNull final String sPath)
  {
    if (sSrc == null)
      return null;
    // Map ISO 639-2 (3 letters) to ISO 639-1 (2 letters)
    final String ret = EbInterfaceLanguageHelper.getTwoLetterCode (sSrc);
    // The 6.0 LanguageType requires exactly 2 characters - drop the attribute if there is no mapping
    if (ret == null)
      m_aCtx.addWarning (sPath,
                         "The language code '" +
                                sSrc +
                                "' has no ISO 639-1 two letter equivalent and was therefore removed");
    return ret;
  }

  /**
   * Convert the passed invoice. All problems are reported to the context.
   *
   * @param aSrc
   *        The source invoice. May not be <code>null</code>. It is not modified.
   * @return The converted invoice. Never <code>null</code>. Only valid if the context contains no
   *         error.
   */
  @NonNull
  Ebi60InvoiceType convert (@NonNull final Ebi50InvoiceType aSrc)
  {
    final String sPath = "Invoice";
    final Ebi60InvoiceType ret = new Ebi60InvoiceType ();
    ret.setInvoiceNumber (aSrc.getInvoiceNumber ());
    ret.setInvoiceDate (aSrc.getInvoiceDate ());
    ret.setCancelledOriginalDocument (_cancelledOriginalDocument (aSrc.getCancelledOriginalDocument ()));
    for (final Ebi50RelatedDocumentType aItem : aSrc.getRelatedDocument ())
      ret.addRelatedDocument (_relatedDocument (aItem));
    for (final Ebi50AdditionalInformationType aItem : aSrc.getAdditionalInformation ())
      ret.addAdditionalInformation (_additionalInformation (aItem));
    // CurrencyExchangeInformation is new in 6.0 and cannot be derived
    ret.setDelivery (_delivery (aSrc.getDelivery ()));
    ret.setBiller (_biller (aSrc.getBiller ()));
    ret.setInvoiceRecipient (_invoiceRecipient (aSrc.getInvoiceRecipient ()));
    ret.setOrderingParty (_orderingParty (aSrc.getOrderingParty ()));
    ret.setDetails (_details (aSrc.getDetails (), sPath + "/Details"));
    ret.setReductionAndSurchargeDetails (_reductionAndSurchargeDetails (aSrc.getReductionAndSurchargeDetails (),
                                                                        sPath + "/ReductionAndSurchargeDetails"));
    ret.setTax (_tax (aSrc.getTax ()));
    ret.setTotalGrossAmount (aSrc.getTotalGrossAmount ());
    ret.setPrepaidAmount (aSrc.getPrepaidAmount ());
    ret.setRoundingAmount (aSrc.getRoundingAmount ());
    ret.setPayableAmount (aSrc.getPayableAmount ());
    ret.setPaymentMethod (_paymentMethod (aSrc.getPaymentMethod ()));
    ret.setPaymentConditions (_paymentConditions (aSrc.getPaymentConditions ()));
    ret.setComment (aSrc.getComment ());
    ret.setGeneratingSystem (aSrc.getGeneratingSystem ());
    ret.setDocumentType (_documentType (aSrc.getDocumentType ()));
    ret.setInvoiceCurrency (aSrc.getInvoiceCurrency ());
    ret.setManualProcessing (aSrc.isManualProcessing ());
    ret.setDocumentTitle (aSrc.getDocumentTitle ());
    // 5.0 used ISO 639-2 language codes, 6.0 uses ISO 639-1
    ret.setLanguage (_language (aSrc.getLanguage (), sPath + "/@Language"));
    ret.setIsDuplicate (aSrc.isIsDuplicate ());
    // Pass on the carry over content of older versions to the new object
    m_aCtx.transferCarryOver (aSrc, ret);
    return ret;
  }
}
