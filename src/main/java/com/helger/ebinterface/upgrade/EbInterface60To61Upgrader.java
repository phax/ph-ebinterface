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
import org.w3c.dom.Element;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.ebinterface.CEbInterface;
import com.helger.ebinterface.v60.Ebi60AbstractPartyType;
import com.helger.ebinterface.v60.Ebi60AccountType;
import com.helger.ebinterface.v60.Ebi60AccountingCurrencyAmountType;
import com.helger.ebinterface.v60.Ebi60AdditionalInformationType;
import com.helger.ebinterface.v60.Ebi60AddressIdentifierType;
import com.helger.ebinterface.v60.Ebi60AddressType;
import com.helger.ebinterface.v60.Ebi60ArticleNumberType;
import com.helger.ebinterface.v60.Ebi60BankCodeType;
import com.helger.ebinterface.v60.Ebi60BillerType;
import com.helger.ebinterface.v60.Ebi60CancelledOriginalDocumentType;
import com.helger.ebinterface.v60.Ebi60ClassificationType;
import com.helger.ebinterface.v60.Ebi60ContactType;
import com.helger.ebinterface.v60.Ebi60CountryType;
import com.helger.ebinterface.v60.Ebi60CurrencyExchangeInformationType;
import com.helger.ebinterface.v60.Ebi60CustomType;
import com.helger.ebinterface.v60.Ebi60DeliveryType;
import com.helger.ebinterface.v60.Ebi60DetailsType;
import com.helger.ebinterface.v60.Ebi60DiscountType;
import com.helger.ebinterface.v60.Ebi60DocumentTypeType;
import com.helger.ebinterface.v60.Ebi60ExtensionType;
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
import com.helger.ebinterface.v60.Ebi60TaxItemType;
import com.helger.ebinterface.v60.Ebi60TaxPercentType;
import com.helger.ebinterface.v60.Ebi60TaxType;
import com.helger.ebinterface.v60.Ebi60UnitPriceType;
import com.helger.ebinterface.v60.Ebi60UnitType;
import com.helger.ebinterface.v60.Ebi60UniversalBankTransactionType;
import com.helger.ebinterface.v61.Ebi61AbstractPartyType;
import com.helger.ebinterface.v61.Ebi61AccountType;
import com.helger.ebinterface.v61.Ebi61AccountingCurrencyAmountType;
import com.helger.ebinterface.v61.Ebi61AdditionalInformationType;
import com.helger.ebinterface.v61.Ebi61AddressIdentifierType;
import com.helger.ebinterface.v61.Ebi61AddressType;
import com.helger.ebinterface.v61.Ebi61ArticleNumberType;
import com.helger.ebinterface.v61.Ebi61ArticleNumberTypeType;
import com.helger.ebinterface.v61.Ebi61BankCodeType;
import com.helger.ebinterface.v61.Ebi61BillerType;
import com.helger.ebinterface.v61.Ebi61CancelledOriginalDocumentType;
import com.helger.ebinterface.v61.Ebi61ClassificationType;
import com.helger.ebinterface.v61.Ebi61ContactType;
import com.helger.ebinterface.v61.Ebi61CountryType;
import com.helger.ebinterface.v61.Ebi61CurrencyExchangeInformationType;
import com.helger.ebinterface.v61.Ebi61CustomType;
import com.helger.ebinterface.v61.Ebi61DeliveryType;
import com.helger.ebinterface.v61.Ebi61DetailsType;
import com.helger.ebinterface.v61.Ebi61DiscountType;
import com.helger.ebinterface.v61.Ebi61DocumentTypeType;
import com.helger.ebinterface.v61.Ebi61ExtensionType;
import com.helger.ebinterface.v61.Ebi61FurtherIdentificationType;
import com.helger.ebinterface.v61.Ebi61InvoiceRecipientType;
import com.helger.ebinterface.v61.Ebi61InvoiceType;
import com.helger.ebinterface.v61.Ebi61ItemListType;
import com.helger.ebinterface.v61.Ebi61ListLineItemType;
import com.helger.ebinterface.v61.Ebi61NoPaymentType;
import com.helger.ebinterface.v61.Ebi61OrderReferenceDetailType;
import com.helger.ebinterface.v61.Ebi61OrderReferenceType;
import com.helger.ebinterface.v61.Ebi61OrderingPartyType;
import com.helger.ebinterface.v61.Ebi61OtherPaymentType;
import com.helger.ebinterface.v61.Ebi61OtherTaxType;
import com.helger.ebinterface.v61.Ebi61OtherVATableTaxType;
import com.helger.ebinterface.v61.Ebi61PaymentCardType;
import com.helger.ebinterface.v61.Ebi61PaymentConditionsType;
import com.helger.ebinterface.v61.Ebi61PaymentMethodType;
import com.helger.ebinterface.v61.Ebi61PaymentReferenceType;
import com.helger.ebinterface.v61.Ebi61PeriodType;
import com.helger.ebinterface.v61.Ebi61ReductionAndSurchargeBaseType;
import com.helger.ebinterface.v61.Ebi61ReductionAndSurchargeDetailsType;
import com.helger.ebinterface.v61.Ebi61ReductionAndSurchargeListLineItemDetailsType;
import com.helger.ebinterface.v61.Ebi61ReductionAndSurchargeType;
import com.helger.ebinterface.v61.Ebi61RelatedDocumentType;
import com.helger.ebinterface.v61.Ebi61SEPADirectDebitType;
import com.helger.ebinterface.v61.Ebi61SEPADirectDebitTypeType;
import com.helger.ebinterface.v61.Ebi61TaxItemType;
import com.helger.ebinterface.v61.Ebi61TaxPercentType;
import com.helger.ebinterface.v61.Ebi61TaxType;
import com.helger.ebinterface.v61.Ebi61UnitPriceType;
import com.helger.ebinterface.v61.Ebi61UnitType;
import com.helger.ebinterface.v61.Ebi61UniversalBankTransactionType;
import com.helger.ebinterface.v61.ObjectFactory;
import com.helger.xsds.xmldsig.CXMLDSig;

import jakarta.xml.bind.JAXBElement;


/**
 * Upgrade step from ebInterface 6.0 to 6.1. Changes:
 * <ul>
 * <li>The VAT identification number placeholder <code>00000000</code> becomes
 * <code>ATU00000000</code>.</li>
 * <li>The content of <code>Extension/Custom</code> is copied unchanged (deep clone), unless it is an
 * XML signature or uses the ebInterface 6.1 namespace.</li>
 * </ul>
 * Everything else is copied unchanged.
 *
 * @author Philip Helger
 * @since 8.2.0
 */
@NotThreadSafe
final class EbInterface60To61Upgrader
{
  /** The VAT identification number placeholder up to ebInterface 6.0 */
  private static final String VAT_ID_PLACEHOLDER_60 = "00000000";
  /** The VAT identification number placeholder since ebInterface 6.1 */
  private static final String VAT_ID_PLACEHOLDER_61 = "ATU00000000";

  private static final ObjectFactory OF = new ObjectFactory ();

  private final EbInterfaceUpgradeContext m_aCtx;

  EbInterface60To61Upgrader (@NonNull final EbInterfaceUpgradeContext aCtx)
  {
    ValueEnforcer.notNull (aCtx, "Ctx");
    m_aCtx = aCtx;
  }

  /**
   * The content of <code>Custom</code> is <code>xs:any namespace="##other"</code> and is therefore
   * copied unchanged (deep clone) without namespace rewriting. An XML signature is removed with a
   * warning, because the namespace change of all ebInterface elements invalidates it. Content in the
   * ebInterface 6.1 namespace is removed with a warning, because it was allowed as foreign content in
   * 6.0 but is the target namespace (and therefore not "##other") in 6.1.
   */
  @Nullable
  private Ebi61CustomType _custom (@NonNull final Ebi60CustomType aSrc, @NonNull final String sPath)
  {
    Object aNewAny = aSrc.getAny ();
    if (aNewAny instanceof final Element aElement)
    {
      // A signature over the ebInterface content can no longer be verified after the namespace change
      if (CXMLDSig.NAMESPACE_URI.equals (aElement.getNamespaceURI ()) && "Signature".equals (aElement.getLocalName ()))
      {
        m_aCtx.addWarning (sPath,
                           "The XML signature was removed, because it is invalid after the upgrade");
        return null;
      }
      // "##other" excludes the target namespace, so 6.1 content is valid in 6.0 but invalid in 6.1
      if (CEbInterface.EBINTERFACE_61_NS.equals (aElement.getNamespaceURI ()))
      {
        m_aCtx.addWarning (sPath,
                           "The custom content element '" +
                                  aElement.getLocalName () +
                                  "' was removed, because ebInterface 6.1 does not allow custom content in its own namespace");
        return null;
      }
      // Copy unchanged - never rewrite the namespace
      aNewAny = aElement.cloneNode (true);
    }
    // Other objects than DOM elements can only occur if the source was created programmatically.
    // They are kept as they are.

    final Ebi61CustomType ret = new Ebi61CustomType ();
    ret.setAny (aNewAny);
    ret.setID (aSrc.getID ());
    ret.setName (aSrc.getName ());
    return ret;
  }

  /**
   * Copy all <code>Custom</code> elements that are still valid in ebInterface 6.1 (see
   * {@link #_custom(Ebi60CustomType, String)}). As <code>Extension</code> requires at least one
   * <code>Custom</code> element, it is removed with a warning if no <code>Custom</code> is left.
   */
  @Nullable
  private Ebi61ExtensionType _extension (@Nullable final Ebi60ExtensionType aSrc, @NonNull final String sParentPath)
  {
    if (aSrc == null)
      return null;
    final String sPath = sParentPath + "/Extension";
    final Ebi61ExtensionType ret = new Ebi61ExtensionType ();
    int nIndex = 0;
    for (final Ebi60CustomType aItem : aSrc.getCustom ())
    {
      final Ebi61CustomType aCustom = _custom (aItem, EbInterfaceUpgradeContext.getPath (sPath, "Custom", nIndex));
      if (aCustom != null)
        ret.addCustom (aCustom);
      ++nIndex;
    }
    // Extension requires at least one Custom element
    if (ret.hasNoCustomEntries ())
    {
      if (aSrc.hasCustomEntries ())
        m_aCtx.addWarning (sPath, "The Extension element was removed, because no Custom element is left");
      return null;
    }
    return ret;
  }

  @Nullable
  private static Ebi61DocumentTypeType _documentType (@Nullable final Ebi60DocumentTypeType eSrc)
  {
    return eSrc == null ? null : Ebi61DocumentTypeType.fromValue (eSrc.value ());
  }

  @NonNull
  private static Ebi61AdditionalInformationType _additionalInformation (@NonNull final Ebi60AdditionalInformationType aSrc)
  {
    final Ebi61AdditionalInformationType ret = new Ebi61AdditionalInformationType ();
    ret.setValue (aSrc.getValue ());
    ret.setKey (aSrc.getKey ());
    return ret;
  }

  @NonNull
  private static Ebi61AddressIdentifierType _addressIdentifier (@NonNull final Ebi60AddressIdentifierType aSrc)
  {
    final Ebi61AddressIdentifierType ret = new Ebi61AddressIdentifierType ();
    ret.setValue (aSrc.getValue ());
    ret.setAddressIdentifierType (aSrc.getAddressIdentifierType ());
    return ret;
  }

  @Nullable
  private static Ebi61CountryType _country (@Nullable final Ebi60CountryType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61CountryType ret = new Ebi61CountryType ();
    ret.setValue (aSrc.getValue ());
    ret.setCountryCode (aSrc.getCountryCode ());
    return ret;
  }

  @Nullable
  private static Ebi61AddressType _address (@Nullable final Ebi60AddressType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61AddressType ret = new Ebi61AddressType ();
    for (final Ebi60AddressIdentifierType aItem : aSrc.getAddressIdentifier ())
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
    for (final Ebi60AdditionalInformationType aItem : aSrc.getAdditionalInformation ())
      ret.addAdditionalInformation (_additionalInformation (aItem));
    return ret;
  }

  @Nullable
  private static Ebi61ContactType _contact (@Nullable final Ebi60ContactType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61ContactType ret = new Ebi61ContactType ();
    ret.setSalutation (aSrc.getSalutation ());
    ret.setName (aSrc.getName ());
    for (final String sPhone : aSrc.getPhone ())
      ret.addPhone (sPhone);
    for (final String sEmail : aSrc.getEmail ())
      ret.addEmail (sEmail);
    for (final Ebi60AdditionalInformationType aItem : aSrc.getAdditionalInformation ())
      ret.addAdditionalInformation (_additionalInformation (aItem));
    return ret;
  }

  @NonNull
  private static Ebi61FurtherIdentificationType _furtherIdentification (@NonNull final Ebi60FurtherIdentificationType aSrc)
  {
    final Ebi61FurtherIdentificationType ret = new Ebi61FurtherIdentificationType ();
    ret.setValue (aSrc.getValue ());
    ret.setIdentificationType (aSrc.getIdentificationType ());
    return ret;
  }

  private static void _fillOrderReference (@NonNull final Ebi60OrderReferenceType aSrc,
                                           @NonNull final Ebi61OrderReferenceType aDst)
  {
    aDst.setOrderID (aSrc.getOrderID ());
    aDst.setReferenceDate (aSrc.getReferenceDate ());
    aDst.setDescription (aSrc.getDescription ());
  }

  @Nullable
  private static Ebi61OrderReferenceType _orderReference (@Nullable final Ebi60OrderReferenceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61OrderReferenceType ret = new Ebi61OrderReferenceType ();
    _fillOrderReference (aSrc, ret);
    return ret;
  }

  @Nullable
  private static Ebi61OrderReferenceDetailType _orderReferenceDetail (@Nullable final Ebi60OrderReferenceDetailType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61OrderReferenceDetailType ret = new Ebi61OrderReferenceDetailType ();
    _fillOrderReference (aSrc, ret);
    ret.setOrderPositionNumber (aSrc.getOrderPositionNumber ());
    return ret;
  }

  /**
   * The 5.0 and 6.0 specifications define <code>00000000</code> as the placeholder if no VAT
   * identification number exists, whereas the 6.1 specification requires <code>ATU00000000</code>.
   * The old placeholder is therefore replaced with a warning. Both values are schema valid.
   */
  private void _fillAbstractParty (@NonNull final Ebi60AbstractPartyType aSrc,
                                   @NonNull final Ebi61AbstractPartyType aDst,
                                   @NonNull final String sPath)
  {
    String sVATIN = aSrc.getVATIdentificationNumber ();
    // The VAT identification number placeholder changed from 00000000 to ATU00000000 in 6.1
    if (VAT_ID_PLACEHOLDER_60.equals (sVATIN))
    {
      sVATIN = VAT_ID_PLACEHOLDER_61;
      m_aCtx.addWarning (sPath + "/VATIdentificationNumber",
                         "The VAT identification number placeholder '" +
                                                             VAT_ID_PLACEHOLDER_60 +
                                                             "' was replaced with '" +
                                                             VAT_ID_PLACEHOLDER_61 +
                                                             "' as required by ebInterface 6.1");
    }
    aDst.setVATIdentificationNumber (sVATIN);
    for (final Ebi60FurtherIdentificationType aItem : aSrc.getFurtherIdentification ())
      aDst.addFurtherIdentification (_furtherIdentification (aItem));
    aDst.setOrderReference (_orderReference (aSrc.getOrderReference ()));
    aDst.setAddress (_address (aSrc.getAddress ()));
    aDst.setContact (_contact (aSrc.getContact ()));
  }

  @Nullable
  private Ebi61BillerType _biller (@Nullable final Ebi60BillerType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi61BillerType ret = new Ebi61BillerType ();
    _fillAbstractParty (aSrc, ret, sPath);
    ret.setInvoiceRecipientsBillerID (aSrc.getInvoiceRecipientsBillerID ());
    ret.setExtension (_extension (aSrc.getExtension (), sPath));
    return ret;
  }

  @Nullable
  private Ebi61InvoiceRecipientType _invoiceRecipient (@Nullable final Ebi60InvoiceRecipientType aSrc,
                                                       @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi61InvoiceRecipientType ret = new Ebi61InvoiceRecipientType ();
    _fillAbstractParty (aSrc, ret, sPath);
    ret.setBillersInvoiceRecipientID (aSrc.getBillersInvoiceRecipientID ());
    ret.setAccountingArea (aSrc.getAccountingArea ());
    ret.setSubOrganizationID (aSrc.getSubOrganizationID ());
    ret.setExtension (_extension (aSrc.getExtension (), sPath));
    return ret;
  }

  @Nullable
  private Ebi61OrderingPartyType _orderingParty (@Nullable final Ebi60OrderingPartyType aSrc,
                                                 @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi61OrderingPartyType ret = new Ebi61OrderingPartyType ();
    _fillAbstractParty (aSrc, ret, sPath);
    ret.setBillersOrderingPartyID (aSrc.getBillersOrderingPartyID ());
    ret.setExtension (_extension (aSrc.getExtension (), sPath));
    return ret;
  }

  @Nullable
  private static Ebi61PeriodType _period (@Nullable final Ebi60PeriodType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61PeriodType ret = new Ebi61PeriodType ();
    ret.setFromDate (aSrc.getFromDate ());
    ret.setToDate (aSrc.getToDate ());
    return ret;
  }

  @Nullable
  private Ebi61DeliveryType _delivery (@Nullable final Ebi60DeliveryType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi61DeliveryType ret = new Ebi61DeliveryType ();
    ret.setDeliveryID (aSrc.getDeliveryID ());
    ret.setDate (aSrc.getDate ());
    ret.setPeriod (_period (aSrc.getPeriod ()));
    ret.setAddress (_address (aSrc.getAddress ()));
    ret.setContact (_contact (aSrc.getContact ()));
    ret.setDescription (aSrc.getDescription ());
    ret.setExtension (_extension (aSrc.getExtension (), sPath));
    return ret;
  }

  @Nullable
  private static Ebi61CancelledOriginalDocumentType _cancelledOriginalDocument (@Nullable final Ebi60CancelledOriginalDocumentType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61CancelledOriginalDocumentType ret = new Ebi61CancelledOriginalDocumentType ();
    ret.setInvoiceNumber (aSrc.getInvoiceNumber ());
    ret.setInvoiceDate (aSrc.getInvoiceDate ());
    ret.setDocumentType (_documentType (aSrc.getDocumentType ()));
    ret.setComment (aSrc.getComment ());
    return ret;
  }

  @NonNull
  private Ebi61RelatedDocumentType _relatedDocument (@NonNull final Ebi60RelatedDocumentType aSrc,
                                                     @NonNull final String sPath)
  {
    final Ebi61RelatedDocumentType ret = new Ebi61RelatedDocumentType ();
    ret.setInvoiceNumber (aSrc.getInvoiceNumber ());
    ret.setInvoiceDate (aSrc.getInvoiceDate ());
    ret.setDocumentType (_documentType (aSrc.getDocumentType ()));
    ret.setComment (aSrc.getComment ());
    ret.setExtension (_extension (aSrc.getExtension (), sPath));
    return ret;
  }

  @Nullable
  private Ebi61CurrencyExchangeInformationType _currencyExchangeInformation (@Nullable final Ebi60CurrencyExchangeInformationType aSrc,
                                                                             @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi61CurrencyExchangeInformationType ret = new Ebi61CurrencyExchangeInformationType ();
    ret.setCurrency (aSrc.getCurrency ());
    ret.setExchangeRate (aSrc.getExchangeRate ());
    ret.setExchangeRateDate (aSrc.getExchangeRateDate ());
    ret.setComment (aSrc.getComment ());
    ret.setExtension (_extension (aSrc.getExtension (), sPath));
    return ret;
  }

  @NonNull
  private static Ebi61ArticleNumberType _articleNumber (@NonNull final Ebi60ArticleNumberType aSrc)
  {
    final Ebi61ArticleNumberType ret = new Ebi61ArticleNumberType ();
    ret.setValue (aSrc.getValue ());
    if (aSrc.getArticleNumberType () != null)
      ret.setArticleNumberType (Ebi61ArticleNumberTypeType.fromValue (aSrc.getArticleNumberType ().value ()));
    return ret;
  }

  @Nullable
  private static Ebi61UnitType _unit (@Nullable final Ebi60UnitType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61UnitType ret = new Ebi61UnitType ();
    ret.setValue (aSrc.getValue ());
    ret.setUnit (aSrc.getUnit ());
    return ret;
  }

  @Nullable
  private static Ebi61UnitPriceType _unitPrice (@Nullable final Ebi60UnitPriceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61UnitPriceType ret = new Ebi61UnitPriceType ();
    ret.setValue (aSrc.getValue ());
    ret.setBaseQuantity (aSrc.getBaseQuantity ());
    return ret;
  }

  @Nullable
  private static Ebi61ClassificationType _classification (@Nullable final Ebi60ClassificationType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61ClassificationType ret = new Ebi61ClassificationType ();
    ret.setValue (aSrc.getValue ());
    ret.setClassificationSchema (aSrc.getClassificationSchema ());
    return ret;
  }

  @Nullable
  private static Ebi61TaxPercentType _taxPercent (@Nullable final Ebi60TaxPercentType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61TaxPercentType ret = new Ebi61TaxPercentType ();
    ret.setValue (aSrc.getValue ());
    ret.setTaxCategoryCode (aSrc.getTaxCategoryCode ());
    return ret;
  }

  @Nullable
  private static Ebi61AccountingCurrencyAmountType _accountingCurrencyAmount (@Nullable final Ebi60AccountingCurrencyAmountType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61AccountingCurrencyAmountType ret = new Ebi61AccountingCurrencyAmountType ();
    ret.setValue (aSrc.getValue ());
    ret.setCurrency (aSrc.getCurrency ());
    return ret;
  }

  private void _fillTaxItem (@NonNull final Ebi60TaxItemType aSrc,
                             @NonNull final Ebi61TaxItemType aDst,
                             @NonNull final String sPath)
  {
    aDst.setTaxableAmount (aSrc.getTaxableAmount ());
    aDst.setTaxPercent (_taxPercent (aSrc.getTaxPercent ()));
    aDst.setTaxAmount (aSrc.getTaxAmount ());
    aDst.setAccountingCurrencyAmount (_accountingCurrencyAmount (aSrc.getAccountingCurrencyAmount ()));
    aDst.setComment (aSrc.getComment ());
    aDst.setExtension (_extension (aSrc.getExtension (), sPath));
  }

  @Nullable
  private Ebi61TaxItemType _taxItem (@Nullable final Ebi60TaxItemType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi61TaxItemType ret = new Ebi61TaxItemType ();
    _fillTaxItem (aSrc, ret, sPath);
    return ret;
  }

  @NonNull
  private Ebi61OtherVATableTaxType _otherVATableTax (@NonNull final Ebi60OtherVATableTaxType aSrc,
                                                     @NonNull final String sPath)
  {
    final Ebi61OtherVATableTaxType ret = new Ebi61OtherVATableTaxType ();
    _fillTaxItem (aSrc, ret, sPath);
    ret.setTaxID (aSrc.getTaxID ());
    return ret;
  }

  private void _fillReductionAndSurchargeBase (@NonNull final Ebi60ReductionAndSurchargeBaseType aSrc,
                                               @NonNull final Ebi61ReductionAndSurchargeBaseType aDst,
                                               @NonNull final String sPath)
  {
    aDst.setBaseAmount (aSrc.getBaseAmount ());
    aDst.setPercentage (aSrc.getPercentage ());
    aDst.setAmount (aSrc.getAmount ());
    aDst.setComment (aSrc.getComment ());
    aDst.setClassification (_classification (aSrc.getClassification ()));
    aDst.setExtension (_extension (aSrc.getExtension (), sPath));
  }

  @NonNull
  private Ebi61ReductionAndSurchargeBaseType _reductionAndSurchargeBase (@NonNull final Ebi60ReductionAndSurchargeBaseType aSrc,
                                                                         @NonNull final String sPath)
  {
    final Ebi61ReductionAndSurchargeBaseType ret = new Ebi61ReductionAndSurchargeBaseType ();
    _fillReductionAndSurchargeBase (aSrc, ret, sPath);
    return ret;
  }

  @NonNull
  private Ebi61ReductionAndSurchargeType _reductionAndSurcharge (@NonNull final Ebi60ReductionAndSurchargeType aSrc,
                                                                 @NonNull final String sPath)
  {
    final Ebi61ReductionAndSurchargeType ret = new Ebi61ReductionAndSurchargeType ();
    _fillReductionAndSurchargeBase (aSrc, ret, sPath);
    ret.setTaxItem (_taxItem (aSrc.getTaxItem (), sPath + "/TaxItem"));
    return ret;
  }

  /**
   * The choice of <code>ReductionListLineItem</code>, <code>SurchargeListLineItem</code> and
   * <code>OtherVATableTaxListLineItem</code> is copied in the original order. Any other element is
   * removed with a warning.
   */
  @Nullable
  private Ebi61ReductionAndSurchargeListLineItemDetailsType _reductionAndSurchargeListLineItemDetails (@Nullable final Ebi60ReductionAndSurchargeListLineItemDetailsType aSrc,
                                                                                                      @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi61ReductionAndSurchargeListLineItemDetailsType ret = new Ebi61ReductionAndSurchargeListLineItemDetailsType ();
    int nReduction = 0;
    int nSurcharge = 0;
    int nOtherVATableTax = 0;
    int nIndex = 0;
    for (final JAXBElement <?> aElement : aSrc.getReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem ())
    {
      final String sName = aElement.getName ().getLocalPart ();
      final Object aValue = aElement.getValue ();
      if ("ReductionListLineItem".equals (sName) && aValue instanceof final Ebi60ReductionAndSurchargeBaseType aRS)
      {
        ret.addReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem (OF.createReductionListLineItem (_reductionAndSurchargeBase (aRS, EbInterfaceUpgradeContext.getPath (sPath, sName, nReduction))));
        ++nReduction;
      }
      else
        if ("SurchargeListLineItem".equals (sName) && aValue instanceof final Ebi60ReductionAndSurchargeBaseType aRS)
        {
          ret.addReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem (OF.createSurchargeListLineItem (_reductionAndSurchargeBase (aRS, EbInterfaceUpgradeContext.getPath (sPath, sName, nSurcharge))));
          ++nSurcharge;
        }
        else
          if ("OtherVATableTaxListLineItem".equals (sName) && aValue instanceof final Ebi60OtherVATableTaxType aOVT)
          {
            ret.addReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem (OF.createOtherVATableTaxListLineItem (_otherVATableTax (aOVT, EbInterfaceUpgradeContext.getPath (sPath, sName, nOtherVATableTax))));
            ++nOtherVATableTax;
          }
          else
            // Cannot occur in schema valid 6.0 input - removed instead of failing
            m_aCtx.addWarning (EbInterfaceUpgradeContext.getPath (sPath, sName, nIndex),
                               "The unsupported element '" + sName + "' was removed");
      ++nIndex;
    }
    return ret;
  }

  @NonNull
  private Ebi61ListLineItemType _listLineItem (@NonNull final Ebi60ListLineItemType aSrc, @NonNull final String sPath)
  {
    final Ebi61ListLineItemType ret = new Ebi61ListLineItemType ();
    ret.setPositionNumber (aSrc.getPositionNumber ());
    for (final String sDescription : aSrc.getDescription ())
      ret.addDescription (sDescription);
    for (final Ebi60ArticleNumberType aItem : aSrc.getArticleNumber ())
      ret.addArticleNumber (_articleNumber (aItem));
    ret.setQuantity (_unit (aSrc.getQuantity ()));
    ret.setUnitPrice (_unitPrice (aSrc.getUnitPrice ()));
    ret.setReductionAndSurchargeListLineItemDetails (_reductionAndSurchargeListLineItemDetails (aSrc.getReductionAndSurchargeListLineItemDetails (),
                                                                                               sPath +
                                                                                                       "/ReductionAndSurchargeListLineItemDetails"));
    ret.setDelivery (_delivery (aSrc.getDelivery (), sPath + "/Delivery"));
    ret.setBillersOrderReference (_orderReferenceDetail (aSrc.getBillersOrderReference ()));
    ret.setInvoiceRecipientsOrderReference (_orderReferenceDetail (aSrc.getInvoiceRecipientsOrderReference ()));
    for (final Ebi60ClassificationType aItem : aSrc.getClassification ())
      ret.addClassification (_classification (aItem));
    for (final Ebi60AdditionalInformationType aItem : aSrc.getAdditionalInformation ())
      ret.addAdditionalInformation (_additionalInformation (aItem));
    ret.setTaxItem (_taxItem (aSrc.getTaxItem (), sPath + "/TaxItem"));
    // Never recompute the amount
    ret.setLineItemAmount (aSrc.getLineItemAmount ());
    ret.setExtension (_extension (aSrc.getExtension (), sPath));
    // Pass on the carry over content of older versions to the new object
    m_aCtx.transferCarryOver (aSrc, ret);
    return ret;
  }

  @NonNull
  private Ebi61ItemListType _itemList (@NonNull final Ebi60ItemListType aSrc, @NonNull final String sPath)
  {
    final Ebi61ItemListType ret = new Ebi61ItemListType ();
    ret.setHeaderDescription (aSrc.getHeaderDescription ());
    int nIndex = 0;
    for (final Ebi60ListLineItemType aItem : aSrc.getListLineItem ())
    {
      ret.addListLineItem (_listLineItem (aItem, EbInterfaceUpgradeContext.getPath (sPath, "ListLineItem", nIndex)));
      ++nIndex;
    }
    ret.setFooterDescription (aSrc.getFooterDescription ());
    return ret;
  }

  @Nullable
  private Ebi61DetailsType _details (@Nullable final Ebi60DetailsType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi61DetailsType ret = new Ebi61DetailsType ();
    ret.setHeaderDescription (aSrc.getHeaderDescription ());
    int nIndex = 0;
    for (final Ebi60ItemListType aItem : aSrc.getItemList ())
    {
      ret.addItemList (_itemList (aItem, EbInterfaceUpgradeContext.getPath (sPath, "ItemList", nIndex)));
      ++nIndex;
    }
    ret.setFooterDescription (aSrc.getFooterDescription ());
    // BelowTheLineItem is new in 6.1 and cannot be derived
    return ret;
  }

  /**
   * The choice of <code>Reduction</code>, <code>Surcharge</code> and <code>OtherVATableTax</code> is
   * copied in the original order. Any other element is removed with a warning.
   */
  @Nullable
  private Ebi61ReductionAndSurchargeDetailsType _reductionAndSurchargeDetails (@Nullable final Ebi60ReductionAndSurchargeDetailsType aSrc,
                                                                               @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi61ReductionAndSurchargeDetailsType ret = new Ebi61ReductionAndSurchargeDetailsType ();
    int nReduction = 0;
    int nSurcharge = 0;
    int nOtherVATableTax = 0;
    int nIndex = 0;
    for (final JAXBElement <?> aElement : aSrc.getReductionOrSurchargeOrOtherVATableTax ())
    {
      final String sName = aElement.getName ().getLocalPart ();
      final Object aValue = aElement.getValue ();
      if ("Reduction".equals (sName) && aValue instanceof final Ebi60ReductionAndSurchargeType aRS)
      {
        ret.addReductionOrSurchargeOrOtherVATableTax (OF.createReduction (_reductionAndSurcharge (aRS, EbInterfaceUpgradeContext.getPath (sPath, sName, nReduction))));
        ++nReduction;
      }
      else
        if ("Surcharge".equals (sName) && aValue instanceof final Ebi60ReductionAndSurchargeType aRS)
        {
          ret.addReductionOrSurchargeOrOtherVATableTax (OF.createSurcharge (_reductionAndSurcharge (aRS, EbInterfaceUpgradeContext.getPath (sPath, sName, nSurcharge))));
          ++nSurcharge;
        }
        else
          if ("OtherVATableTax".equals (sName) && aValue instanceof final Ebi60OtherVATableTaxType aOVT)
          {
            ret.addReductionOrSurchargeOrOtherVATableTax (OF.createOtherVATableTax (_otherVATableTax (aOVT, EbInterfaceUpgradeContext.getPath (sPath, sName, nOtherVATableTax))));
            ++nOtherVATableTax;
          }
          else
            // Cannot occur in schema valid 6.0 input - removed instead of failing
            m_aCtx.addWarning (EbInterfaceUpgradeContext.getPath (sPath, sName, nIndex),
                               "The unsupported element '" + sName + "' was removed");
      ++nIndex;
    }
    return ret;
  }

  @NonNull
  private Ebi61OtherTaxType _otherTax (@NonNull final Ebi60OtherTaxType aSrc, @NonNull final String sPath)
  {
    final Ebi61OtherTaxType ret = new Ebi61OtherTaxType ();
    ret.setTaxableAmount (aSrc.getTaxableAmount ());
    ret.setTaxPercent (_taxPercent (aSrc.getTaxPercent ()));
    ret.setTaxAmount (aSrc.getTaxAmount ());
    ret.setComment (aSrc.getComment ());
    ret.setExtension (_extension (aSrc.getExtension (), sPath));
    return ret;
  }

  @Nullable
  private Ebi61TaxType _tax (@Nullable final Ebi60TaxType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi61TaxType ret = new Ebi61TaxType ();
    int nIndex = 0;
    for (final Ebi60TaxItemType aItem : aSrc.getTaxItem ())
    {
      ret.addTaxItem (_taxItem (aItem, EbInterfaceUpgradeContext.getPath (sPath, "TaxItem", nIndex)));
      ++nIndex;
    }
    nIndex = 0;
    for (final Ebi60OtherTaxType aItem : aSrc.getOtherTax ())
    {
      ret.addOtherTax (_otherTax (aItem, EbInterfaceUpgradeContext.getPath (sPath, "OtherTax", nIndex)));
      ++nIndex;
    }
    ret.setExtension (_extension (aSrc.getExtension (), sPath));
    return ret;
  }

  @NonNull
  private static Ebi61DiscountType _discount (@NonNull final Ebi60DiscountType aSrc)
  {
    final Ebi61DiscountType ret = new Ebi61DiscountType ();
    ret.setPaymentDate (aSrc.getPaymentDate ());
    ret.setBaseAmount (aSrc.getBaseAmount ());
    ret.setPercentage (aSrc.getPercentage ());
    ret.setAmount (aSrc.getAmount ());
    ret.setComment (aSrc.getComment ());
    return ret;
  }

  @Nullable
  private Ebi61PaymentConditionsType _paymentConditions (@Nullable final Ebi60PaymentConditionsType aSrc,
                                                         @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi61PaymentConditionsType ret = new Ebi61PaymentConditionsType ();
    ret.setDueDate (aSrc.getDueDate ());
    for (final Ebi60DiscountType aItem : aSrc.getDiscount ())
      ret.addDiscount (_discount (aItem));
    ret.setMinimumPayment (aSrc.getMinimumPayment ());
    ret.setComment (aSrc.getComment ());
    ret.setExtension (_extension (aSrc.getExtension (), sPath));
    return ret;
  }

  @Nullable
  private static Ebi61BankCodeType _bankCode (@Nullable final Ebi60BankCodeType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61BankCodeType ret = new Ebi61BankCodeType ();
    ret.setValue (aSrc.getValue ());
    ret.setBankCodeType (aSrc.getBankCodeType ());
    return ret;
  }

  @NonNull
  private static Ebi61AccountType _account (@NonNull final Ebi60AccountType aSrc)
  {
    final Ebi61AccountType ret = new Ebi61AccountType ();
    ret.setBankName (aSrc.getBankName ());
    ret.setBankCode (_bankCode (aSrc.getBankCode ()));
    ret.setBIC (aSrc.getBIC ());
    ret.setBankAccountNr (aSrc.getBankAccountNr ());
    ret.setIBAN (aSrc.getIBAN ());
    ret.setBankAccountOwner (aSrc.getBankAccountOwner ());
    return ret;
  }

  @Nullable
  private static Ebi61PaymentReferenceType _paymentReference (@Nullable final Ebi60PaymentReferenceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61PaymentReferenceType ret = new Ebi61PaymentReferenceType ();
    ret.setValue (aSrc.getValue ());
    ret.setCheckSum (aSrc.getCheckSum ());
    return ret;
  }

  @Nullable
  private static Ebi61UniversalBankTransactionType _universalBankTransaction (@Nullable final Ebi60UniversalBankTransactionType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61UniversalBankTransactionType ret = new Ebi61UniversalBankTransactionType ();
    for (final Ebi60AccountType aItem : aSrc.getBeneficiaryAccount ())
      ret.addBeneficiaryAccount (_account (aItem));
    ret.setPaymentReference (_paymentReference (aSrc.getPaymentReference ()));
    ret.setConsolidatorPayable (aSrc.isConsolidatorPayable ());
    return ret;
  }

  @Nullable
  private static Ebi61SEPADirectDebitType _sepaDirectDebit (@Nullable final Ebi60SEPADirectDebitType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61SEPADirectDebitType ret = new Ebi61SEPADirectDebitType ();
    if (aSrc.getType () != null)
      ret.setType (Ebi61SEPADirectDebitTypeType.fromValue (aSrc.getType ().value ()));
    ret.setBIC (aSrc.getBIC ());
    ret.setIBAN (aSrc.getIBAN ());
    ret.setBankAccountOwner (aSrc.getBankAccountOwner ());
    ret.setCreditorID (aSrc.getCreditorID ());
    ret.setMandateReference (aSrc.getMandateReference ());
    ret.setDebitCollectionDate (aSrc.getDebitCollectionDate ());
    return ret;
  }

  @Nullable
  private static Ebi61PaymentCardType _paymentCard (@Nullable final Ebi60PaymentCardType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61PaymentCardType ret = new Ebi61PaymentCardType ();
    ret.setPrimaryAccountNumber (aSrc.getPrimaryAccountNumber ());
    ret.setCardHolderName (aSrc.getCardHolderName ());
    return ret;
  }

  @Nullable
  private Ebi61PaymentMethodType _paymentMethod (@Nullable final Ebi60PaymentMethodType aSrc,
                                                 @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi61PaymentMethodType ret = new Ebi61PaymentMethodType ();
    ret.setComment (aSrc.getComment ());
    final Ebi60NoPaymentType aNoPayment = aSrc.getNoPayment ();
    if (aNoPayment != null)
      ret.setNoPayment (new Ebi61NoPaymentType ());
    ret.setSEPADirectDebit (_sepaDirectDebit (aSrc.getSEPADirectDebit ()));
    ret.setUniversalBankTransaction (_universalBankTransaction (aSrc.getUniversalBankTransaction ()));
    ret.setPaymentCard (_paymentCard (aSrc.getPaymentCard ()));
    final Ebi60OtherPaymentType aOtherPayment = aSrc.getOtherPayment ();
    if (aOtherPayment != null)
      ret.setOtherPayment (new Ebi61OtherPaymentType ());
    ret.setExtension (_extension (aSrc.getExtension (), sPath));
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
  Ebi61InvoiceType convert (@NonNull final Ebi60InvoiceType aSrc)
  {
    final String sPath = "Invoice";
    final Ebi61InvoiceType ret = new Ebi61InvoiceType ();
    ret.setInvoiceNumber (aSrc.getInvoiceNumber ());
    ret.setInvoiceDate (aSrc.getInvoiceDate ());
    ret.setCancelledOriginalDocument (_cancelledOriginalDocument (aSrc.getCancelledOriginalDocument ()));
    int nIndex = 0;
    for (final Ebi60RelatedDocumentType aItem : aSrc.getRelatedDocument ())
    {
      ret.addRelatedDocument (_relatedDocument (aItem,
                                                EbInterfaceUpgradeContext.getPath (sPath, "RelatedDocument", nIndex)));
      ++nIndex;
    }
    for (final Ebi60AdditionalInformationType aItem : aSrc.getAdditionalInformation ())
      ret.addAdditionalInformation (_additionalInformation (aItem));
    ret.setCurrencyExchangeInformation (_currencyExchangeInformation (aSrc.getCurrencyExchangeInformation (),
                                                                      sPath + "/CurrencyExchangeInformation"));
    ret.setDelivery (_delivery (aSrc.getDelivery (), sPath + "/Delivery"));
    ret.setBiller (_biller (aSrc.getBiller (), sPath + "/Biller"));
    ret.setInvoiceRecipient (_invoiceRecipient (aSrc.getInvoiceRecipient (), sPath + "/InvoiceRecipient"));
    ret.setOrderingParty (_orderingParty (aSrc.getOrderingParty (), sPath + "/OrderingParty"));
    ret.setDetails (_details (aSrc.getDetails (), sPath + "/Details"));
    ret.setReductionAndSurchargeDetails (_reductionAndSurchargeDetails (aSrc.getReductionAndSurchargeDetails (),
                                                                        sPath + "/ReductionAndSurchargeDetails"));
    ret.setTax (_tax (aSrc.getTax (), sPath + "/Tax"));
    ret.setTotalGrossAmount (aSrc.getTotalGrossAmount ());
    ret.setPrepaidAmount (aSrc.getPrepaidAmount ());
    ret.setRoundingAmount (aSrc.getRoundingAmount ());
    // 6.1 adds the sum of BelowTheLineItem to the PayableAmount rule - there are none after the upgrade
    ret.setPayableAmount (aSrc.getPayableAmount ());
    ret.setPaymentMethod (_paymentMethod (aSrc.getPaymentMethod (), sPath + "/PaymentMethod"));
    ret.setPaymentConditions (_paymentConditions (aSrc.getPaymentConditions (), sPath + "/PaymentConditions"));
    ret.setComment (aSrc.getComment ());
    ret.setExtension (_extension (aSrc.getExtension (), sPath));
    ret.setGeneratingSystem (aSrc.getGeneratingSystem ());
    ret.setDocumentType (_documentType (aSrc.getDocumentType ()));
    ret.setInvoiceCurrency (aSrc.getInvoiceCurrency ());
    ret.setManualProcessing (aSrc.isManualProcessing ());
    ret.setDocumentTitle (aSrc.getDocumentTitle ());
    // Same ISO 639-1 language codes in 6.0 and 6.1
    ret.setLanguage (aSrc.getLanguage ());
    ret.setIsDuplicate (aSrc.isIsDuplicate ());
    // Pass on the carry over content of older versions to the new object
    m_aCtx.transferCarryOver (aSrc, ret);
    return ret;
  }
}
