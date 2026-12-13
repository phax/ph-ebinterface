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

import java.util.function.Function;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.w3c.dom.Element;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.ebinterface.v30.Ebi30AccountType;
import com.helger.ebinterface.v30.Ebi30AdditionalInformationType;
import com.helger.ebinterface.v30.Ebi30AddressType;
import com.helger.ebinterface.v30.Ebi30BankCodeCType;
import com.helger.ebinterface.v30.Ebi30BillerType;
import com.helger.ebinterface.v30.Ebi30ClassificationType;
import com.helger.ebinterface.v30.Ebi30CustomType;
import com.helger.ebinterface.v30.Ebi30DeliveryType;
import com.helger.ebinterface.v30.Ebi30DetailsType;
import com.helger.ebinterface.v30.Ebi30DirectDebitType;
import com.helger.ebinterface.v30.Ebi30DiscountType;
import com.helger.ebinterface.v30.Ebi30FurtherIdentificationType;
import com.helger.ebinterface.v30.Ebi30InvoiceRecipientType;
import com.helger.ebinterface.v30.Ebi30InvoiceType;
import com.helger.ebinterface.v30.Ebi30ItemListType;
import com.helger.ebinterface.v30.Ebi30ItemType;
import com.helger.ebinterface.v30.Ebi30ListLineItemType;
import com.helger.ebinterface.v30.Ebi30NoPaymentType;
import com.helger.ebinterface.v30.Ebi30OrderReferenceDetailType;
import com.helger.ebinterface.v30.Ebi30OrderReferenceType;
import com.helger.ebinterface.v30.Ebi30OrderingPartyType;
import com.helger.ebinterface.v30.Ebi30OtherTaxType;
import com.helger.ebinterface.v30.Ebi30PaymentConditionsType;
import com.helger.ebinterface.v30.Ebi30PaymentMethodType;
import com.helger.ebinterface.v30.Ebi30PeriodType;
import com.helger.ebinterface.v30.Ebi30PresentationDetailsType;
import com.helger.ebinterface.v30.Ebi30ReductionDetailsType;
import com.helger.ebinterface.v30.Ebi30ReductionType;
import com.helger.ebinterface.v30.Ebi30TaxRateType;
import com.helger.ebinterface.v30.Ebi30TaxType;
import com.helger.ebinterface.v30.Ebi30UnitType;
import com.helger.ebinterface.v30.Ebi30UniversalBankTransactionType;
import com.helger.ebinterface.v30.Ebi30VATType;
import com.helger.ebinterface.v30.ObjectFactory;
import com.helger.ebinterface.v302.Ebi302AccountType;
import com.helger.ebinterface.v302.Ebi302AdditionalInformationType;
import com.helger.ebinterface.v302.Ebi302AddressType;
import com.helger.ebinterface.v302.Ebi302BankCodeCType;
import com.helger.ebinterface.v302.Ebi302BillerType;
import com.helger.ebinterface.v302.Ebi302ClassificationType;
import com.helger.ebinterface.v302.Ebi302CountryCodeType;
import com.helger.ebinterface.v302.Ebi302CurrencyType;
import com.helger.ebinterface.v302.Ebi302CustomType;
import com.helger.ebinterface.v302.Ebi302DeliveryType;
import com.helger.ebinterface.v302.Ebi302DetailsType;
import com.helger.ebinterface.v302.Ebi302DirectDebitType;
import com.helger.ebinterface.v302.Ebi302DiscountType;
import com.helger.ebinterface.v302.Ebi302DocumentTypeType;
import com.helger.ebinterface.v302.Ebi302FurtherIdentificationType;
import com.helger.ebinterface.v302.Ebi302InvoiceRecipientType;
import com.helger.ebinterface.v302.Ebi302InvoiceType;
import com.helger.ebinterface.v302.Ebi302ItemListType;
import com.helger.ebinterface.v302.Ebi302ItemType;
import com.helger.ebinterface.v302.Ebi302LanguageType;
import com.helger.ebinterface.v302.Ebi302ListLineItemType;
import com.helger.ebinterface.v302.Ebi302NoPaymentType;
import com.helger.ebinterface.v302.Ebi302OrderReferenceDetailType;
import com.helger.ebinterface.v302.Ebi302OrderReferenceType;
import com.helger.ebinterface.v302.Ebi302OrderingPartyType;
import com.helger.ebinterface.v302.Ebi302OtherTaxType;
import com.helger.ebinterface.v302.Ebi302PaymentConditionsType;
import com.helger.ebinterface.v302.Ebi302PaymentMethodType;
import com.helger.ebinterface.v302.Ebi302PeriodType;
import com.helger.ebinterface.v302.Ebi302PresentationDetailsType;
import com.helger.ebinterface.v302.Ebi302ReductionDetailsType;
import com.helger.ebinterface.v302.Ebi302ReductionType;
import com.helger.ebinterface.v302.Ebi302TaxRateType;
import com.helger.ebinterface.v302.Ebi302TaxType;
import com.helger.ebinterface.v302.Ebi302UnitType;
import com.helger.ebinterface.v302.Ebi302UniversalBankTransactionType;
import com.helger.ebinterface.v302.Ebi302VATType;
import com.helger.xml.XMLHelper;

/**
 * Upgrade step from ebInterface 3.0 to 3.02. The structure of both versions is identical. Only the
 * language code <code>ski</code> was removed in 3.02.
 *
 * @author Philip Helger
 * @since 8.2.0
 */
@NotThreadSafe
final class EbInterface30To302Upgrader
{
  private final EbInterfaceUpgradeContext m_aCtx;

  EbInterface30To302Upgrader (@NonNull final EbInterfaceUpgradeContext aCtx)
  {
    ValueEnforcer.notNull (aCtx, "Ctx");
    m_aCtx = aCtx;
  }

  /**
   * Convert an enumeration value by its XML value.
   *
   * @param sValue
   *        The XML value of the source enumeration. May be <code>null</code>.
   * @param aFromValue
   *        The <code>fromValue</code> method of the target enumeration. May not be
   *        <code>null</code>.
   * @return <code>null</code> if the source value is <code>null</code> or not supported by the
   *         target enumeration.
   */
  @Nullable
  private static <T> T _getEnum (@Nullable final String sValue, @NonNull final Function <String, T> aFromValue)
  {
    if (sValue == null)
      return null;
    try
    {
      return aFromValue.apply (sValue);
    }
    catch (final IllegalArgumentException ex)
    {
      return null;
    }
  }

  /**
   * Create a deep copy of the <code>xs:any</code> content of a <code>Custom</code> element. DOM
   * elements are cloned. Content that was unmarshalled into a JAXB object (because its namespace
   * is known to the JAXB context) is serialised to DOM.
   *
   * @param aSrc
   *        The source custom element. May not be <code>null</code>.
   * @return <code>null</code> if the content is missing or could not be copied.
   */
  @Nullable
  private static Element _copyAny (@NonNull final Ebi30CustomType aSrc)
  {
    final Object aAny = aSrc.getAny ();
    if (aAny == null)
      return null;
    if (aAny instanceof final Element aElement)
      return (Element) aElement.cloneNode (true);
    final Element aCustom = EbInterfaceUpgradeContext.getAsElement (Ebi30CustomType.class,
                                                                    new ObjectFactory ()::createCustom,
                                                                    aSrc);
    return aCustom == null ? null : XMLHelper.getFirstChildElement (aCustom);
  }

  /**
   * Convert a <code>Custom</code> element. Its <code>xs:any</code> content is copied verbatim,
   * without changing any namespace inside it. If the content cannot be copied, the element is
   * removed and a warning is emitted.
   *
   * @param aSrc
   *        The source custom element. May not be <code>null</code>.
   * @param sPath
   *        The path of the custom element. May not be <code>null</code>.
   * @return <code>null</code> if the content could not be copied.
   */
  @Nullable
  private Ebi302CustomType _convertCustom (@NonNull final Ebi30CustomType aSrc, @NonNull final String sPath)
  {
    final Element aAny = _copyAny (aSrc);
    if (aAny == null)
    {
      // Without content the element would be invalid (exactly one child element is required)
      m_aCtx.addWarning (sPath, "The element was removed, because its content could not be copied");
      return null;
    }
    final Ebi302CustomType ret = new Ebi302CustomType ();
    ret.setAny (aAny);
    return ret;
  }

  @Nullable
  private static Ebi302TaxRateType _convertTaxRate (@Nullable final Ebi30TaxRateType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302TaxRateType ret = new Ebi302TaxRateType ();
    ret.setValue (aSrc.getValue ());
    ret.setTaxCode (aSrc.getTaxCode ());
    return ret;
  }

  @Nullable
  private static Ebi302UnitType _convertUnit (@Nullable final Ebi30UnitType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302UnitType ret = new Ebi302UnitType ();
    ret.setValue (aSrc.getValue ());
    ret.setUnit (aSrc.getUnit ());
    return ret;
  }

  @Nullable
  private static Ebi302AddressType _convertAddress (@Nullable final Ebi30AddressType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302AddressType ret = new Ebi302AddressType ();
    ret.setSalutation (aSrc.getSalutation ());
    ret.setName (aSrc.getName ());
    ret.setStreet (aSrc.getStreet ());
    ret.setPOBox (aSrc.getPOBox ());
    ret.setTown (aSrc.getTown ());
    ret.setZIP (aSrc.getZIP ());
    ret.setCountry (aSrc.getCountry ());
    ret.setPhone (aSrc.getPhone ());
    ret.setEmail (aSrc.getEmail ());
    ret.setContact (aSrc.getContact ());
    for (final String s : aSrc.getAddressExtension ())
      ret.addAddressExtension (s);
    return ret;
  }

  @Nullable
  private static Ebi302PeriodType _convertPeriod (@Nullable final Ebi30PeriodType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302PeriodType ret = new Ebi302PeriodType ();
    ret.setFromDate (aSrc.getFromDate ());
    ret.setToDate (aSrc.getToDate ());
    return ret;
  }

  @Nullable
  private static Ebi302OrderReferenceType _convertOrderReference (@Nullable final Ebi30OrderReferenceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302OrderReferenceType ret = new Ebi302OrderReferenceType ();
    ret.setOrderID (aSrc.getOrderID ());
    ret.setReferenceDate (aSrc.getReferenceDate ());
    ret.setDescription (aSrc.getDescription ());
    return ret;
  }

  @Nullable
  private static Ebi302OrderReferenceDetailType _convertOrderReferenceDetail (@Nullable final Ebi30OrderReferenceDetailType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302OrderReferenceDetailType ret = new Ebi302OrderReferenceDetailType ();
    ret.setOrderID (aSrc.getOrderID ());
    ret.setOrderPositionNumber (aSrc.getOrderPositionNumber ());
    return ret;
  }

  @NonNull
  private static Ebi302FurtherIdentificationType _convertFurtherIdentification (@NonNull final Ebi30FurtherIdentificationType aSrc)
  {
    final Ebi302FurtherIdentificationType ret = new Ebi302FurtherIdentificationType ();
    ret.setValue (aSrc.getValue ());
    ret.setIdentificationType (aSrc.getIdentificationType ());
    return ret;
  }

  @NonNull
  private static Ebi302ClassificationType _convertClassification (@NonNull final Ebi30ClassificationType aSrc)
  {
    final Ebi302ClassificationType ret = new Ebi302ClassificationType ();
    ret.setValue (aSrc.getValue ());
    ret.setClassificationSchema (aSrc.getClassificationSchema ());
    return ret;
  }

  @Nullable
  private static Ebi302DeliveryType _convertDelivery (@Nullable final Ebi30DeliveryType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302DeliveryType ret = new Ebi302DeliveryType ();
    ret.setDeliveryID (aSrc.getDeliveryID ());
    ret.setDate (aSrc.getDate ());
    ret.setPeriod (_convertPeriod (aSrc.getPeriod ()));
    ret.setAddress (_convertAddress (aSrc.getAddress ()));
    ret.setDescription (aSrc.getDescription ());
    return ret;
  }

  @Nullable
  private static Ebi302BillerType _convertBiller (@Nullable final Ebi30BillerType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302BillerType ret = new Ebi302BillerType ();
    ret.setVATIdentificationNumber (aSrc.getVATIdentificationNumber ());
    for (final Ebi30FurtherIdentificationType aItem : aSrc.getFurtherIdentification ())
      ret.addFurtherIdentification (_convertFurtherIdentification (aItem));
    ret.setConsolidatorsBillerID (aSrc.getConsolidatorsBillerID ());
    ret.setInvoiceRecipientsBillerID (aSrc.getInvoiceRecipientsBillerID ());
    ret.setOrderReference (_convertOrderReference (aSrc.getOrderReference ()));
    ret.setAddress (_convertAddress (aSrc.getAddress ()));
    return ret;
  }

  @Nullable
  private static Ebi302InvoiceRecipientType _convertInvoiceRecipient (@Nullable final Ebi30InvoiceRecipientType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302InvoiceRecipientType ret = new Ebi302InvoiceRecipientType ();
    ret.setVATIdentificationNumber (aSrc.getVATIdentificationNumber ());
    ret.setBillersInvoiceRecipientID (aSrc.getBillersInvoiceRecipientID ());
    ret.setOrderReference (_convertOrderReference (aSrc.getOrderReference ()));
    ret.setAddress (_convertAddress (aSrc.getAddress ()));
    return ret;
  }

  @Nullable
  private static Ebi302OrderingPartyType _convertOrderingParty (@Nullable final Ebi30OrderingPartyType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302OrderingPartyType ret = new Ebi302OrderingPartyType ();
    ret.setVATIdentificationNumber (aSrc.getVATIdentificationNumber ());
    ret.setBillersOrderingPartyID (aSrc.getBillersOrderingPartyID ());
    ret.setOrderReference (_convertOrderReference (aSrc.getOrderReference ()));
    ret.setAddress (_convertAddress (aSrc.getAddress ()));
    return ret;
  }

  @Nullable
  private static Ebi302AdditionalInformationType _convertAdditionalInformation (@Nullable final Ebi30AdditionalInformationType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302AdditionalInformationType ret = new Ebi302AdditionalInformationType ();
    for (final String s : aSrc.getSerialNumber ())
      ret.addSerialNumber (s);
    for (final String s : aSrc.getChargeNumber ())
      ret.addChargeNumber (s);
    for (final Ebi30ClassificationType aItem : aSrc.getClassification ())
      ret.addClassification (_convertClassification (aItem));
    ret.setAlternativeQuantity (_convertUnit (aSrc.getAlternativeQuantity ()));
    ret.setSize (aSrc.getSize ());
    ret.setWeight (_convertUnit (aSrc.getWeight ()));
    ret.setBoxes (aSrc.getBoxes ());
    ret.setColor (aSrc.getColor ());
    return ret;
  }

  @NonNull
  private Ebi302ListLineItemType _convertListLineItem (@NonNull final Ebi30ListLineItemType aSrc,
                                                       @NonNull final String sPath)
  {
    final Ebi302ListLineItemType ret = new Ebi302ListLineItemType ();
    // Pass on elements that an earlier step could not represent
    m_aCtx.transferCarryOver (aSrc, ret);
    ret.setPositionNumber (aSrc.getPositionNumber ());
    for (final String s : aSrc.getDescription ())
      ret.addDescription (s);
    ret.setBillersArticleNumber (aSrc.getBillersArticleNumber ());
    ret.setInvoiceRecipientsArticleNumber (aSrc.getInvoiceRecipientsArticleNumber ());
    ret.setQuantity (_convertUnit (aSrc.getQuantity ()));
    ret.setUnitPrice (aSrc.getUnitPrice ());
    ret.setTaxRate (_convertTaxRate (aSrc.getTaxRate ()));
    ret.setDiscountFlag (aSrc.isDiscountFlag ());
    ret.setReductionRate (aSrc.getReductionRate ());
    ret.setDelivery (_convertDelivery (aSrc.getDelivery ()));
    ret.setBillersOrderReference (_convertOrderReferenceDetail (aSrc.getBillersOrderReference ()));
    ret.setInvoiceRecipientsOrderReference (_convertOrderReferenceDetail (aSrc.getInvoiceRecipientsOrderReference ()));
    ret.setAdditionalInformation (_convertAdditionalInformation (aSrc.getAdditionalInformation ()));
    int nIndex = 0;
    for (final Ebi30CustomType aItem : aSrc.getCustom ())
    {
      final Ebi302CustomType aCustom = _convertCustom (aItem, EbInterfaceUpgradeContext.getPath (sPath, "Custom", nIndex));
      if (aCustom != null)
        ret.addCustom (aCustom);
      nIndex++;
    }
    ret.setLineItemAmount (aSrc.getLineItemAmount ());
    return ret;
  }

  @NonNull
  private Ebi302ItemListType _convertItemList (@NonNull final Ebi30ItemListType aSrc, @NonNull final String sPath)
  {
    final Ebi302ItemListType ret = new Ebi302ItemListType ();
    ret.setHeaderDescription (aSrc.getHeaderDescription ());
    int nIndex = 0;
    for (final Ebi30ListLineItemType aItem : aSrc.getListLineItem ())
    {
      ret.addListLineItem (_convertListLineItem (aItem,
                                                 EbInterfaceUpgradeContext.getPath (sPath, "ListLineItem", nIndex)));
      nIndex++;
    }
    ret.setFooterDescription (aSrc.getFooterDescription ());
    return ret;
  }

  @Nullable
  private Ebi302DetailsType _convertDetails (@Nullable final Ebi30DetailsType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi302DetailsType ret = new Ebi302DetailsType ();
    ret.setHeaderDescription (aSrc.getHeaderDescription ());
    int nIndex = 0;
    for (final Ebi30ItemListType aItem : aSrc.getItemList ())
    {
      ret.addItemList (_convertItemList (aItem, EbInterfaceUpgradeContext.getPath (sPath, "ItemList", nIndex)));
      nIndex++;
    }
    ret.setFooterDescription (aSrc.getFooterDescription ());
    return ret;
  }

  @NonNull
  private static Ebi302ReductionType _convertReduction (@NonNull final Ebi30ReductionType aSrc)
  {
    final Ebi302ReductionType ret = new Ebi302ReductionType ();
    ret.setBaseAmount (aSrc.getBaseAmount ());
    ret.setTaxRate (_convertTaxRate (aSrc.getTaxRate ()));
    ret.setPercentage (aSrc.getPercentage ());
    ret.setAmount (aSrc.getAmount ());
    return ret;
  }

  @Nullable
  private static Ebi302ReductionDetailsType _convertReductionDetails (@Nullable final Ebi30ReductionDetailsType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302ReductionDetailsType ret = new Ebi302ReductionDetailsType ();
    for (final Ebi30ReductionType aItem : aSrc.getReduction ())
      ret.addReduction (_convertReduction (aItem));
    return ret;
  }

  @NonNull
  private static Ebi302ItemType _convertItem (@NonNull final Ebi30ItemType aSrc)
  {
    final Ebi302ItemType ret = new Ebi302ItemType ();
    ret.setTaxedAmount (aSrc.getTaxedAmount ());
    ret.setTaxRate (_convertTaxRate (aSrc.getTaxRate ()));
    ret.setAmount (aSrc.getAmount ());
    return ret;
  }

  @Nullable
  private static Ebi302VATType _convertVAT (@Nullable final Ebi30VATType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302VATType ret = new Ebi302VATType ();
    ret.setTaxExemption (aSrc.getTaxExemption ());
    for (final Ebi30ItemType aItem : aSrc.getItem ())
      ret.addItem (_convertItem (aItem));
    return ret;
  }

  @NonNull
  private static Ebi302OtherTaxType _convertOtherTax (@NonNull final Ebi30OtherTaxType aSrc)
  {
    final Ebi302OtherTaxType ret = new Ebi302OtherTaxType ();
    ret.setComment (aSrc.getComment ());
    ret.setAmount (aSrc.getAmount ());
    return ret;
  }

  @Nullable
  private static Ebi302TaxType _convertTax (@Nullable final Ebi30TaxType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302TaxType ret = new Ebi302TaxType ();
    ret.setVAT (_convertVAT (aSrc.getVAT ()));
    for (final Ebi30OtherTaxType aItem : aSrc.getOtherTax ())
      ret.addOtherTax (_convertOtherTax (aItem));
    return ret;
  }

  /**
   * Convert a bank code. The <code>CountryCodeType</code> enumeration of
   * <code>@BankCodeType</code> has the same value set in 3.0 and 3.02, but the JAXB enumeration
   * classes differ, so the value is converted by its XML value.
   *
   * @param aSrc
   *        The source bank code. May be <code>null</code>.
   * @param sPath
   *        The path of the bank code. May not be <code>null</code>.
   * @return <code>null</code> if the source is <code>null</code>.
   */
  @Nullable
  private Ebi302BankCodeCType _convertBankCode (@Nullable final Ebi30BankCodeCType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi302BankCodeCType ret = new Ebi302BankCodeCType ();
    ret.setValue (aSrc.getValue ());
    if (aSrc.getBankCodeType () != null)
    {
      // Map by XML value; the value sets are identical, so the error is only a safeguard
      final Ebi302CountryCodeType eCountry = _getEnum (aSrc.getBankCodeType ().value (),
                                                       Ebi302CountryCodeType::fromValue);
      if (eCountry == null)
        m_aCtx.addError (sPath + "/@BankCodeType",
                         "The country code '" +
                                                   aSrc.getBankCodeType ().value () +
                                                   "' is not supported by ebInterface 3.02");
      ret.setBankCodeType (eCountry);
    }
    return ret;
  }

  @NonNull
  private Ebi302AccountType _convertAccount (@NonNull final Ebi30AccountType aSrc, @NonNull final String sPath)
  {
    final Ebi302AccountType ret = new Ebi302AccountType ();
    ret.setBankName (aSrc.getBankName ());
    ret.setBankCode (_convertBankCode (aSrc.getBankCode (), sPath + "/BankCode"));
    ret.setBIC (aSrc.getBIC ());
    ret.setBankAccountNr (aSrc.getBankAccountNr ());
    ret.setIBAN (aSrc.getIBAN ());
    ret.setBankAccountOwner (aSrc.getBankAccountOwner ());
    return ret;
  }

  @Nullable
  private Ebi302PaymentMethodType _convertPaymentMethod (@Nullable final Ebi30PaymentMethodType aSrc,
                                                         @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi302PaymentMethodType ret;
    if (aSrc instanceof final Ebi30UniversalBankTransactionType aSrcUBT)
    {
      final Ebi302UniversalBankTransactionType aUBT = new Ebi302UniversalBankTransactionType ();
      int nIndex = 0;
      for (final Ebi30AccountType aItem : aSrcUBT.getBeneficiaryAccount ())
      {
        aUBT.addBeneficiaryAccount (_convertAccount (aItem,
                                                     EbInterfaceUpgradeContext.getPath (sPath,
                                                                                        "BeneficiaryAccount",
                                                                                        nIndex)));
        nIndex++;
      }
      aUBT.setPaymentReference (aSrcUBT.getPaymentReference ());
      aUBT.setConsolidatorPayable (aSrcUBT.isConsolidatorPayable ());
      ret = aUBT;
    }
    else
      if (aSrc instanceof Ebi30DirectDebitType)
        ret = new Ebi302DirectDebitType ();
      else
        if (aSrc instanceof Ebi30NoPaymentType)
          ret = new Ebi302NoPaymentType ();
        else
          ret = new Ebi302PaymentMethodType ();
    ret.setComment (aSrc.getComment ());
    return ret;
  }

  @NonNull
  private static Ebi302DiscountType _convertDiscount (@NonNull final Ebi30DiscountType aSrc)
  {
    final Ebi302DiscountType ret = new Ebi302DiscountType ();
    ret.setPaymentDate (aSrc.getPaymentDate ());
    ret.setBaseAmount (aSrc.getBaseAmount ());
    ret.setPercentage (aSrc.getPercentage ());
    ret.setAmount (aSrc.getAmount ());
    return ret;
  }

  @Nullable
  private static Ebi302PaymentConditionsType _convertPaymentConditions (@Nullable final Ebi30PaymentConditionsType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302PaymentConditionsType ret = new Ebi302PaymentConditionsType ();
    ret.setDueDate (aSrc.getDueDate ());
    for (final Ebi30DiscountType aItem : aSrc.getDiscount ())
      ret.addDiscount (_convertDiscount (aItem));
    ret.setMinimumPayment (aSrc.getMinimumPayment ());
    ret.setComment (aSrc.getComment ());
    return ret;
  }

  @Nullable
  private static Ebi302PresentationDetailsType _convertPresentationDetails (@Nullable final Ebi30PresentationDetailsType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi302PresentationDetailsType ret = new Ebi302PresentationDetailsType ();
    ret.setURL (aSrc.getURL ());
    ret.setLogoURL (aSrc.getLogoURL ());
    ret.setLayoutID (aSrc.getLayoutID ());
    ret.setSuppressZero (aSrc.isSuppressZero ());
    return ret;
  }

  /**
   * Convert the passed invoice. All problems are reported to the context. Apart from the namespace,
   * the XML signature is removed (it is invalid after any change) and the language code
   * <code>ski</code>, which no longer exists in 3.02, is removed.
   *
   * @param aSrc
   *        The source invoice. May not be <code>null</code>. It is not modified.
   * @return The converted invoice. Never <code>null</code>. Only valid if the context contains no
   *         error.
   */
  @NonNull
  Ebi302InvoiceType convert (@NonNull final Ebi30InvoiceType aSrc)
  {
    final String sPath = "Invoice";
    final Ebi302InvoiceType ret = new Ebi302InvoiceType ();
    // Pass on elements that an earlier step could not represent
    m_aCtx.transferCarryOver (aSrc, ret);

    // The digest of an enveloped signature breaks with any change (even the namespace), so the
    // signature is not copied
    if (aSrc.getSignature () != null)
      m_aCtx.addWarning (sPath + "/Signature",
                         "The XML signature was removed, because it is invalid after the upgrade");
    ret.setInvoiceNumber (aSrc.getInvoiceNumber ());
    ret.setInvoiceDate (aSrc.getInvoiceDate ());
    ret.setDelivery (_convertDelivery (aSrc.getDelivery ()));
    ret.setBiller (_convertBiller (aSrc.getBiller ()));
    ret.setInvoiceRecipient (_convertInvoiceRecipient (aSrc.getInvoiceRecipient ()));
    ret.setOrderingParty (_convertOrderingParty (aSrc.getOrderingParty ()));
    ret.setDetails (_convertDetails (aSrc.getDetails (), sPath + "/Details"));
    ret.setReductionDetails (_convertReductionDetails (aSrc.getReductionDetails ()));
    ret.setTax (_convertTax (aSrc.getTax ()));
    ret.setTotalGrossAmount (aSrc.getTotalGrossAmount ());
    ret.setPaymentMethod (_convertPaymentMethod (aSrc.getPaymentMethod (), sPath + "/PaymentMethod"));
    ret.setPaymentConditions (_convertPaymentConditions (aSrc.getPaymentConditions ()));
    ret.setPresentationDetails (_convertPresentationDetails (aSrc.getPresentationDetails ()));
    int nIndex = 0;
    for (final Ebi30CustomType aItem : aSrc.getCustom ())
    {
      final Ebi302CustomType aCustom = _convertCustom (aItem, EbInterfaceUpgradeContext.getPath (sPath, "Custom", nIndex));
      if (aCustom != null)
        ret.addCustom (aCustom);
      nIndex++;
    }

    ret.setGeneratingSystem (aSrc.getGeneratingSystem ());
    ret.setCancelledOriginalDocument (aSrc.getCancelledOriginalDocument ());
    if (aSrc.getDocumentType () != null)
    {
      // Map by XML value; the value sets are identical, so the error is only a safeguard
      final Ebi302DocumentTypeType eDocType = _getEnum (aSrc.getDocumentType ().value (),
                                                        Ebi302DocumentTypeType::fromValue);
      if (eDocType == null)
        m_aCtx.addError (sPath + "/@DocumentType",
                         "The document type '" + aSrc.getDocumentType ().value () + "' is not supported by ebInterface 3.02");
      ret.setDocumentType (eDocType);
    }
    if (aSrc.getInvoiceCurrency () != null)
    {
      // Map by XML value; the value sets are identical, so the error is only a safeguard
      final Ebi302CurrencyType eCurrency = _getEnum (aSrc.getInvoiceCurrency ().value (),
                                                     Ebi302CurrencyType::fromValue);
      if (eCurrency == null)
        m_aCtx.addError (sPath + "/@InvoiceCurrency",
                         "The currency code '" +
                                                      aSrc.getInvoiceCurrency ().value () +
                                                      "' is not supported by ebInterface 3.02");
      ret.setInvoiceCurrency (eCurrency);
    }
    ret.setManualProcessing (aSrc.isManualProcessing ());
    ret.setDocumentTitle (aSrc.getDocumentTitle ());
    if (aSrc.getLanguage () != null)
    {
      // 3.02 removed the code "ski" from LanguageType (and added "sqi"). As this is not documented,
      // there is no mapping: the optional attribute is removed with a warning
      final Ebi302LanguageType eLanguage = _getEnum (aSrc.getLanguage ().value (), Ebi302LanguageType::fromValue);
      if (eLanguage == null)
        m_aCtx.addWarning (sPath + "/@Language",
                           "The language code '" +
                                                 aSrc.getLanguage ().value () +
                                                 "' is not supported by ebInterface 3.02 and was removed");
      ret.setLanguage (eLanguage);
    }
    return ret;
  }
}
