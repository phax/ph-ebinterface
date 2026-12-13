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

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.function.Function;
import java.util.regex.Pattern;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.w3c.dom.Element;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.base.string.StringHelper;
import com.helger.ebinterface.CEbInterface;
import com.helger.ebinterface.v302.Ebi302AccountType;
import com.helger.ebinterface.v302.Ebi302AdditionalInformationType;
import com.helger.ebinterface.v302.Ebi302AddressType;
import com.helger.ebinterface.v302.Ebi302BankCodeCType;
import com.helger.ebinterface.v302.Ebi302BillerType;
import com.helger.ebinterface.v302.Ebi302ClassificationType;
import com.helger.ebinterface.v302.Ebi302CustomType;
import com.helger.ebinterface.v302.Ebi302DeliveryType;
import com.helger.ebinterface.v302.Ebi302DetailsType;
import com.helger.ebinterface.v302.Ebi302DirectDebitType;
import com.helger.ebinterface.v302.Ebi302DiscountType;
import com.helger.ebinterface.v302.Ebi302FurtherIdentificationType;
import com.helger.ebinterface.v302.Ebi302InvoiceRecipientType;
import com.helger.ebinterface.v302.Ebi302InvoiceType;
import com.helger.ebinterface.v302.Ebi302ItemListType;
import com.helger.ebinterface.v302.Ebi302ItemType;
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
import com.helger.ebinterface.v302.ObjectFactory;
import com.helger.ebinterface.v40.Ebi40AccountType;
import com.helger.ebinterface.v40.Ebi40AdditionalInformationType;
import com.helger.ebinterface.v40.Ebi40AddressType;
import com.helger.ebinterface.v40.Ebi40ArticleNumberType;
import com.helger.ebinterface.v40.Ebi40ArticleNumberTypeType;
import com.helger.ebinterface.v40.Ebi40BankCodeCType;
import com.helger.ebinterface.v40.Ebi40BillerType;
import com.helger.ebinterface.v40.Ebi40ClassificationType;
import com.helger.ebinterface.v40.Ebi40CountryCodeType;
import com.helger.ebinterface.v40.Ebi40CountryType;
import com.helger.ebinterface.v40.Ebi40CurrencyType;
import com.helger.ebinterface.v40.Ebi40DeliveryType;
import com.helger.ebinterface.v40.Ebi40DetailsType;
import com.helger.ebinterface.v40.Ebi40DirectDebitType;
import com.helger.ebinterface.v40.Ebi40DiscountType;
import com.helger.ebinterface.v40.Ebi40DocumentTypeType;
import com.helger.ebinterface.v40.Ebi40FurtherIdentificationType;
import com.helger.ebinterface.v40.Ebi40InvoiceRecipientType;
import com.helger.ebinterface.v40.Ebi40InvoiceType;
import com.helger.ebinterface.v40.Ebi40ItemListType;
import com.helger.ebinterface.v40.Ebi40ItemType;
import com.helger.ebinterface.v40.Ebi40LanguageType;
import com.helger.ebinterface.v40.Ebi40ListLineItemType;
import com.helger.ebinterface.v40.Ebi40NoPaymentType;
import com.helger.ebinterface.v40.Ebi40OrderReferenceDetailType;
import com.helger.ebinterface.v40.Ebi40OrderReferenceType;
import com.helger.ebinterface.v40.Ebi40OrderingPartyType;
import com.helger.ebinterface.v40.Ebi40OtherTaxType;
import com.helger.ebinterface.v40.Ebi40PaymentConditionsType;
import com.helger.ebinterface.v40.Ebi40PaymentMethodType;
import com.helger.ebinterface.v40.Ebi40PaymentReferenceType;
import com.helger.ebinterface.v40.Ebi40PeriodType;
import com.helger.ebinterface.v40.Ebi40PresentationDetailsType;
import com.helger.ebinterface.v40.Ebi40ReductionAndSurchargeBaseType;
import com.helger.ebinterface.v40.Ebi40ReductionAndSurchargeDetailsType;
import com.helger.ebinterface.v40.Ebi40ReductionAndSurchargeListLineItemDetailsType;
import com.helger.ebinterface.v40.Ebi40ReductionAndSurchargeType;
import com.helger.ebinterface.v40.Ebi40TaxRateType;
import com.helger.ebinterface.v40.Ebi40TaxType;
import com.helger.ebinterface.v40.Ebi40UnitType;
import com.helger.ebinterface.v40.Ebi40UniversalBankTransactionType;
import com.helger.ebinterface.v40.Ebi40VATType;
import com.helger.ebinterface.v40.extensions.Ebi40CustomType;
import com.helger.ebinterface.v40.extensions.Ebi40InvoiceRootExtensionType;
import com.helger.ebinterface.v40.extensions.Ebi40ListLineItemExtensionType;
import com.helger.xml.XMLHelper;

/**
 * Upgrade step from ebInterface 3.02 to 4.0.
 *
 * @author Philip Helger
 * @since 8.2.0
 */
@NotThreadSafe
final class EbInterface302To40Upgrader
{
  /** The pattern of <code>TaxCodeType</code> in ebInterface 4.0 */
  private static final Pattern TAX_CODE_PATTERN = Pattern.compile ("AT(XXX|[0-9]{3})");
  /** The maximum length of <code>Digit12Type</code> in ebInterface 4.0 */
  private static final int PAYMENT_REFERENCE_MAX_LENGTH = 12;

  // The 3.02 ObjectFactory is imported, so the 4.0 one is the less frequent one and needs to be
  // qualified because of the same simple name
  private static final com.helger.ebinterface.v40.ObjectFactory OF_40 = new com.helger.ebinterface.v40.ObjectFactory ();

  private final EbInterfaceUpgradeContext m_aCtx;

  EbInterface302To40Upgrader (@NonNull final EbInterfaceUpgradeContext aCtx)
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
  private static Element _copyAny (@NonNull final Ebi302CustomType aSrc)
  {
    final Object aAny = aSrc.getAny ();
    if (aAny == null)
      return null;
    if (aAny instanceof final Element aElement)
      return (Element) aElement.cloneNode (true);
    final Element aCustom = EbInterfaceUpgradeContext.getAsElement (Ebi302CustomType.class,
                                                                    new ObjectFactory ()::createCustom,
                                                                    aSrc);
    return aCustom == null ? null : XMLHelper.getFirstChildElement (aCustom);
  }

  /**
   * Check if the passed element is allowed as the content of <code>ext:Custom</code> in
   * ebInterface 4.0 (<code>xs:any namespace="##other"</code> relative to the extension
   * namespace).
   *
   * @param aElement
   *        The element to check. May be <code>null</code>.
   * @return <code>true</code> if it is allowed.
   */
  private static boolean _isValidExtensionCustomContent (@Nullable final Element aElement)
  {
    if (aElement == null)
      return false;
    final String sNamespaceURI = aElement.getNamespaceURI ();
    return StringHelper.isNotEmpty (sNamespaceURI) && !CEbInterface.EBINTERFACE_40_NS_EXT.equals (sNamespaceURI);
  }

  /**
   * Create the 4.0 <code>ext:Custom</code> element. In 4.0 the <code>Custom</code> element of the
   * main namespace is no longer used; custom content lives in <code>ext:Custom</code> inside the
   * structured extension elements.
   *
   * @param aAny
   *        The custom content. May not be <code>null</code>.
   * @return The new element. Never <code>null</code>.
   */
  @NonNull
  private static Ebi40CustomType _createExtensionCustom (@NonNull final Element aAny)
  {
    final Ebi40CustomType ret = new Ebi40CustomType ();
    ret.setAny (aAny);
    return ret;
  }

  /**
   * Remember the whole 3.02 <code>Custom</code> element as carry over content of the passed 4.0
   * owner. This is needed, because 4.0 allows only a single <code>ext:Custom</code> per extension
   * element, so further <code>Custom</code> elements cannot be represented directly.
   *
   * @param aOwner
   *        The 4.0 invoice or list line item. May not be <code>null</code>.
   * @param aSrc
   *        The 3.02 custom element. May not be <code>null</code>.
   * @param sPath
   *        The path of the custom element. May not be <code>null</code>.
   */
  private void _carryOverCustom (@NonNull final Object aOwner,
                                 @NonNull final Ebi302CustomType aSrc,
                                 @NonNull final String sPath)
  {
    final Element aElement = EbInterfaceUpgradeContext.getAsElement (Ebi302CustomType.class,
                                                                     new ObjectFactory ()::createCustom,
                                                                     aSrc);
    if (aElement == null)
      m_aCtx.addWarning (sPath, "The element was removed, because it could not be serialised");
    else
      m_aCtx.addCarryOverElement (aOwner, aElement);
  }

  /**
   * Convert the list of 3.02 <code>Custom</code> elements. The first one is returned as the
   * content of the 4.0 extension element, if it fits. All others are carried over.
   *
   * @param aOwner
   *        The 4.0 invoice or list line item. May not be <code>null</code>.
   * @param aCustoms
   *        The 3.02 custom elements. May not be <code>null</code>.
   * @param sPath
   *        The path of the parent element. May not be <code>null</code>.
   * @return <code>null</code> if no custom element can be put into the extension.
   */
  @Nullable
  private Ebi40CustomType _convertCustoms (@NonNull final Object aOwner,
                                           @NonNull final Iterable <Ebi302CustomType> aCustoms,
                                           @NonNull final String sPath)
  {
    Ebi40CustomType ret = null;
    int nIndex = 0;
    for (final Ebi302CustomType aItem : aCustoms)
    {
      final String sCustomPath = EbInterfaceUpgradeContext.getPath (sPath, "Custom", nIndex);
      if (nIndex == 0)
      {
        // Only the first Custom element can become the single ext:Custom of 4.0
        final Element aAny = _copyAny (aItem);
        // Content that ext:Custom does not allow (no namespace or the extension namespace) is
        // carried over instead
        if (_isValidExtensionCustomContent (aAny))
          ret = _createExtensionCustom (aAny);
        else
          _carryOverCustom (aOwner, aItem, sCustomPath);
      }
      else
        // 4.0 has no room for a second Custom element, so it is carried over
        _carryOverCustom (aOwner, aItem, sCustomPath);
      nIndex++;
    }
    return ret;
  }

  /**
   * Convert a tax rate. <code>@TaxCode</code> was a plain <code>xs:string</code> in 3.02, but
   * ebInterface 4.0 restricts it to the pattern <code>AT(XXX|[0-9]{3})</code>. As the attribute is
   * optional and only informative, a value not matching the pattern is removed with a warning.
   *
   * @param aSrc
   *        The source tax rate. May be <code>null</code>.
   * @param sPath
   *        The path of the tax rate. May not be <code>null</code>.
   * @return <code>null</code> if the source is <code>null</code>.
   */
  @Nullable
  private Ebi40TaxRateType _convertTaxRate (@Nullable final Ebi302TaxRateType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi40TaxRateType ret = new Ebi40TaxRateType ();
    ret.setValue (aSrc.getValue ());
    final String sTaxCode = aSrc.getTaxCode ();
    if (sTaxCode != null)
    {
      // 4.0 introduced the pattern AT(XXX|[0-9]{3}) for TaxCode; other values are dropped
      if (TAX_CODE_PATTERN.matcher (sTaxCode).matches ())
        ret.setTaxCode (sTaxCode);
      else
        m_aCtx.addWarning (sPath + "/@TaxCode",
                           "The tax code '" +
                                                sTaxCode +
                                                "' does not match the pattern 'AT(XXX|[0-9]{3})' required by ebInterface 4.0 and was removed");
    }
    return ret;
  }

  @Nullable
  private static Ebi40UnitType _convertUnit (@Nullable final Ebi302UnitType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi40UnitType ret = new Ebi40UnitType ();
    ret.setValue (aSrc.getValue ());
    ret.setUnit (aSrc.getUnit ());
    return ret;
  }

  /**
   * Convert a country. <code>Country</code> was an <code>xs:string</code> in 3.02 and is the mixed
   * complex type <code>CountryType</code> with the optional attribute <code>@CountryCode</code> in
   * 4.0. Only the text is copied; the country code is not derived from it.
   *
   * @param sSrc
   *        The source country text. May be <code>null</code>.
   * @return <code>null</code> if the source is <code>null</code>.
   */
  @Nullable
  private static Ebi40CountryType _convertCountry (@Nullable final String sSrc)
  {
    if (sSrc == null)
      return null;
    final Ebi40CountryType ret = new Ebi40CountryType ();
    // The free text becomes the content of the new complex type; CountryCode stays empty
    ret.setContent (sSrc);
    return ret;
  }

  @Nullable
  private static Ebi40AddressType _convertAddress (@Nullable final Ebi302AddressType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi40AddressType ret = new Ebi40AddressType ();
    ret.setSalutation (aSrc.getSalutation ());
    ret.setName (aSrc.getName ());
    ret.setStreet (aSrc.getStreet ());
    ret.setPOBox (aSrc.getPOBox ());
    ret.setTown (aSrc.getTown ());
    ret.setZIP (aSrc.getZIP ());
    // Country changed from xs:string to CountryType in 4.0
    ret.setCountry (_convertCountry (aSrc.getCountry ()));
    ret.setPhone (aSrc.getPhone ());
    ret.setEmail (aSrc.getEmail ());
    ret.setContact (aSrc.getContact ());
    for (final String s : aSrc.getAddressExtension ())
      ret.addAddressExtension (s);
    return ret;
  }

  @Nullable
  private static Ebi40PeriodType _convertPeriod (@Nullable final Ebi302PeriodType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi40PeriodType ret = new Ebi40PeriodType ();
    ret.setFromDate (aSrc.getFromDate ());
    ret.setToDate (aSrc.getToDate ());
    return ret;
  }

  @Nullable
  private static Ebi40OrderReferenceType _convertOrderReference (@Nullable final Ebi302OrderReferenceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi40OrderReferenceType ret = new Ebi40OrderReferenceType ();
    ret.setOrderID (aSrc.getOrderID ());
    ret.setReferenceDate (aSrc.getReferenceDate ());
    ret.setDescription (aSrc.getDescription ());
    return ret;
  }

  @Nullable
  private static Ebi40OrderReferenceDetailType _convertOrderReferenceDetail (@Nullable final Ebi302OrderReferenceDetailType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi40OrderReferenceDetailType ret = new Ebi40OrderReferenceDetailType ();
    ret.setOrderID (aSrc.getOrderID ());
    ret.setOrderPositionNumber (aSrc.getOrderPositionNumber ());
    return ret;
  }

  @NonNull
  private static Ebi40FurtherIdentificationType _convertFurtherIdentification (@NonNull final Ebi302FurtherIdentificationType aSrc)
  {
    final Ebi40FurtherIdentificationType ret = new Ebi40FurtherIdentificationType ();
    ret.setValue (aSrc.getValue ());
    ret.setIdentificationType (aSrc.getIdentificationType ());
    return ret;
  }

  @NonNull
  private static Ebi40ClassificationType _convertClassification (@NonNull final Ebi302ClassificationType aSrc)
  {
    final Ebi40ClassificationType ret = new Ebi40ClassificationType ();
    ret.setValue (aSrc.getValue ());
    ret.setClassificationSchema (aSrc.getClassificationSchema ());
    return ret;
  }

  @Nullable
  private static Ebi40DeliveryType _convertDelivery (@Nullable final Ebi302DeliveryType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi40DeliveryType ret = new Ebi40DeliveryType ();
    ret.setDeliveryID (aSrc.getDeliveryID ());
    ret.setDate (aSrc.getDate ());
    ret.setPeriod (_convertPeriod (aSrc.getPeriod ()));
    ret.setAddress (_convertAddress (aSrc.getAddress ()));
    ret.setDescription (aSrc.getDescription ());
    return ret;
  }

  @Nullable
  private static Ebi40BillerType _convertBiller (@Nullable final Ebi302BillerType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi40BillerType ret = new Ebi40BillerType ();
    ret.setVATIdentificationNumber (aSrc.getVATIdentificationNumber ());
    for (final Ebi302FurtherIdentificationType aItem : aSrc.getFurtherIdentification ())
      ret.addFurtherIdentification (_convertFurtherIdentification (aItem));
    ret.setConsolidatorsBillerID (aSrc.getConsolidatorsBillerID ());
    ret.setInvoiceRecipientsBillerID (aSrc.getInvoiceRecipientsBillerID ());
    ret.setOrderReference (_convertOrderReference (aSrc.getOrderReference ()));
    ret.setAddress (_convertAddress (aSrc.getAddress ()));
    return ret;
  }

  @Nullable
  private static Ebi40InvoiceRecipientType _convertInvoiceRecipient (@Nullable final Ebi302InvoiceRecipientType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi40InvoiceRecipientType ret = new Ebi40InvoiceRecipientType ();
    ret.setVATIdentificationNumber (aSrc.getVATIdentificationNumber ());
    ret.setBillersInvoiceRecipientID (aSrc.getBillersInvoiceRecipientID ());
    ret.setOrderReference (_convertOrderReference (aSrc.getOrderReference ()));
    ret.setAddress (_convertAddress (aSrc.getAddress ()));
    return ret;
  }

  @Nullable
  private static Ebi40OrderingPartyType _convertOrderingParty (@Nullable final Ebi302OrderingPartyType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi40OrderingPartyType ret = new Ebi40OrderingPartyType ();
    ret.setVATIdentificationNumber (aSrc.getVATIdentificationNumber ());
    ret.setBillersOrderingPartyID (aSrc.getBillersOrderingPartyID ());
    ret.setOrderReference (_convertOrderReference (aSrc.getOrderReference ()));
    ret.setAddress (_convertAddress (aSrc.getAddress ()));
    return ret;
  }

  @Nullable
  private static Ebi40AdditionalInformationType _convertAdditionalInformation (@Nullable final Ebi302AdditionalInformationType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi40AdditionalInformationType ret = new Ebi40AdditionalInformationType ();
    for (final String s : aSrc.getSerialNumber ())
      ret.addSerialNumber (s);
    for (final String s : aSrc.getChargeNumber ())
      ret.addChargeNumber (s);
    for (final Ebi302ClassificationType aItem : aSrc.getClassification ())
      ret.addClassification (_convertClassification (aItem));
    ret.setAlternativeQuantity (_convertUnit (aSrc.getAlternativeQuantity ()));
    ret.setSize (aSrc.getSize ());
    ret.setWeight (_convertUnit (aSrc.getWeight ()));
    ret.setBoxes (aSrc.getBoxes ());
    ret.setColor (aSrc.getColor ());
    return ret;
  }

  /**
   * Create a 4.0 <code>ArticleNumber</code>. ebInterface 4.0 replaced the elements
   * <code>BillersArticleNumber</code> and <code>InvoiceRecipientsArticleNumber</code> with the
   * element <code>ArticleNumber</code>, whose kind is given by the attribute
   * <code>@ArticleNumberType</code>.
   *
   * @param sValue
   *        The article number. May not be <code>null</code>.
   * @param eType
   *        The article number type. May not be <code>null</code>.
   * @return The new element. Never <code>null</code>.
   */
  @NonNull
  private static Ebi40ArticleNumberType _createArticleNumber (@NonNull final String sValue,
                                                             @NonNull final Ebi40ArticleNumberTypeType eType)
  {
    final Ebi40ArticleNumberType ret = new Ebi40ArticleNumberType ();
    ret.setContent (sValue);
    ret.setArticleNumberType (eType);
    return ret;
  }

  /**
   * Convert the 3.02 <code>ReductionRate</code> of a list line item to the 4.0
   * <code>ReductionAndSurchargeListLineItemDetails</code>. 3.02 only had a percentage, but the 4.0
   * <code>ReductionListLineItem</code> requires a <code>BaseAmount</code>, for which the
   * specification gives no default. It is calculated as <code>Quantity x UnitPrice</code>, rounded
   * to 2 fraction digits. The optional <code>Amount</code> is not set, because 3.02 uses
   * <code>LineItemAmount</code> inconsistently (before or after the reduction).
   *
   * @param aSrc
   *        The source list line item. May not be <code>null</code>.
   * @param sPath
   *        The path of the list line item. May not be <code>null</code>.
   * @return <code>null</code> if there is no reduction rate, if it is 0 or if the base amount
   *         cannot be calculated.
   */
  @Nullable
  private Ebi40ReductionAndSurchargeListLineItemDetailsType _convertReductionRate (@NonNull final Ebi302ListLineItemType aSrc,
                                                                                  @NonNull final String sPath)
  {
    final BigDecimal aReductionRate = aSrc.getReductionRate ();
    if (aReductionRate == null || aReductionRate.signum () == 0)
    {
      // Nothing to express - a 0 % reduction carries no information and is dropped
      return null;
    }

    final BigDecimal aQuantity = aSrc.getQuantityValue ();
    final BigDecimal aUnitPrice = aSrc.getUnitPrice ();
    if (aQuantity == null || aUnitPrice == null)
    {
      // BaseAmount is mandatory in 4.0, so without it the reduction cannot be expressed
      m_aCtx.addError (sPath + "/ReductionRate",
                       "The reduction rate cannot be converted, because the base amount cannot be calculated without quantity and unit price");
      return null;
    }

    // BaseAmount is new and mandatory in 4.0: calculated from Quantity x UnitPrice (both
    // Decimal4Type), rounded half-up because Decimal2Type allows only 2 fraction digits
    final BigDecimal aBaseAmount = aQuantity.multiply (aUnitPrice).setScale (2, RoundingMode.HALF_UP);
    final Ebi40ReductionAndSurchargeBaseType aReduction = new Ebi40ReductionAndSurchargeBaseType ();
    aReduction.setBaseAmount (aBaseAmount);
    // The 3.02 ReductionRate becomes the Percentage; Amount is left empty
    aReduction.setPercentage (aReductionRate);
    // Inform about the calculated value
    m_aCtx.addInfo (sPath + "/ReductionRate",
                    "The reduction rate was converted to a reduction with the percentage " +
                                              aReductionRate.toPlainString () +
                                              " and the base amount " +
                                              aBaseAmount.toPlainString () +
                                              ", calculated as Quantity x UnitPrice");

    final Ebi40ReductionAndSurchargeListLineItemDetailsType ret = new Ebi40ReductionAndSurchargeListLineItemDetailsType ();
    ret.addReductionListLineItem (aReduction);
    return ret;
  }

  /**
   * Convert a list line item. In 4.0 the two article number elements became
   * <code>ArticleNumber</code> elements, <code>ReductionRate</code> became
   * <code>ReductionAndSurchargeListLineItemDetails</code> and the <code>Custom</code> elements moved
   * into <code>ext:ListLineItemExtension</code> after <code>LineItemAmount</code>.
   *
   * @param aSrc
   *        The source list line item. May not be <code>null</code>.
   * @param sPath
   *        The path of the list line item. May not be <code>null</code>.
   * @return The converted list line item. Never <code>null</code>.
   */
  @NonNull
  private Ebi40ListLineItemType _convertListLineItem (@NonNull final Ebi302ListLineItemType aSrc,
                                                      @NonNull final String sPath)
  {
    final Ebi40ListLineItemType ret = new Ebi40ListLineItemType ();
    // Pass on elements that an earlier step could not represent
    m_aCtx.transferCarryOver (aSrc, ret);
    ret.setPositionNumber (aSrc.getPositionNumber ());
    for (final String s : aSrc.getDescription ())
      ret.addDescription (s);
    // 3.02 BillersArticleNumber and InvoiceRecipientsArticleNumber were replaced in 4.0 by
    // ArticleNumber with the matching ArticleNumberType (Billers one first)
    if (aSrc.getBillersArticleNumber () != null)
      ret.addArticleNumber (_createArticleNumber (aSrc.getBillersArticleNumber (),
                                                  Ebi40ArticleNumberTypeType.BILLERS_ARTICLE_NUMBER));
    if (aSrc.getInvoiceRecipientsArticleNumber () != null)
      ret.addArticleNumber (_createArticleNumber (aSrc.getInvoiceRecipientsArticleNumber (),
                                                  Ebi40ArticleNumberTypeType.INVOICE_RECIPIENTS_ARTICLE_NUMBER));
    ret.setQuantity (_convertUnit (aSrc.getQuantity ()));
    ret.setUnitPrice (aSrc.getUnitPrice ());
    ret.setTaxRate (_convertTaxRate (aSrc.getTaxRate (), sPath + "/TaxRate"));
    ret.setDiscountFlag (aSrc.isDiscountFlag ());
    // 3.02 ReductionRate was replaced in 4.0 by ReductionAndSurchargeListLineItemDetails
    ret.setReductionAndSurchargeListLineItemDetails (_convertReductionRate (aSrc, sPath));
    ret.setDelivery (_convertDelivery (aSrc.getDelivery ()));
    ret.setBillersOrderReference (_convertOrderReferenceDetail (aSrc.getBillersOrderReference ()));
    ret.setInvoiceRecipientsOrderReference (_convertOrderReferenceDetail (aSrc.getInvoiceRecipientsOrderReference ()));
    ret.setAdditionalInformation (_convertAdditionalInformation (aSrc.getAdditionalInformation ()));
    ret.setLineItemAmount (aSrc.getLineItemAmount ());
    // 3.02 Custom (before LineItemAmount) moved to ext:ListLineItemExtension/ext:Custom (after
    // LineItemAmount) in 4.0
    final Ebi40CustomType aCustom = _convertCustoms (ret, aSrc.getCustom (), sPath);
    if (aCustom != null)
    {
      final Ebi40ListLineItemExtensionType aExt = new Ebi40ListLineItemExtensionType ();
      aExt.setCustom (aCustom);
      ret.setListLineItemExtension (aExt);
    }
    return ret;
  }

  @NonNull
  private Ebi40ItemListType _convertItemList (@NonNull final Ebi302ItemListType aSrc, @NonNull final String sPath)
  {
    final Ebi40ItemListType ret = new Ebi40ItemListType ();
    ret.setHeaderDescription (aSrc.getHeaderDescription ());
    int nIndex = 0;
    for (final Ebi302ListLineItemType aItem : aSrc.getListLineItem ())
    {
      ret.addListLineItem (_convertListLineItem (aItem,
                                                 EbInterfaceUpgradeContext.getPath (sPath, "ListLineItem", nIndex)));
      nIndex++;
    }
    ret.setFooterDescription (aSrc.getFooterDescription ());
    return ret;
  }

  @Nullable
  private Ebi40DetailsType _convertDetails (@Nullable final Ebi302DetailsType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi40DetailsType ret = new Ebi40DetailsType ();
    ret.setHeaderDescription (aSrc.getHeaderDescription ());
    int nIndex = 0;
    for (final Ebi302ItemListType aItem : aSrc.getItemList ())
    {
      ret.addItemList (_convertItemList (aItem, EbInterfaceUpgradeContext.getPath (sPath, "ItemList", nIndex)));
      nIndex++;
    }
    ret.setFooterDescription (aSrc.getFooterDescription ());
    return ret;
  }

  /**
   * Convert a document level reduction. In 4.0 <code>Reduction</code> is of type
   * <code>ReductionAndSurchargeType</code>, where <code>TaxRate</code> moved from the second
   * position to the end (after <code>Amount</code>) and <code>Percentage</code> became optional.
   *
   * @param aSrc
   *        The source reduction. May not be <code>null</code>.
   * @param sPath
   *        The path of the reduction. May not be <code>null</code>.
   * @return The converted reduction. Never <code>null</code>.
   */
  @NonNull
  private Ebi40ReductionAndSurchargeType _convertReduction (@NonNull final Ebi302ReductionType aSrc,
                                                            @NonNull final String sPath)
  {
    final Ebi40ReductionAndSurchargeType ret = new Ebi40ReductionAndSurchargeType ();
    ret.setBaseAmount (aSrc.getBaseAmount ());
    ret.setPercentage (aSrc.getPercentage ());
    ret.setAmount (aSrc.getAmount ());
    // TaxRate moved after Amount in 4.0; the element order is defined by the JAXB class
    ret.setTaxRate (_convertTaxRate (aSrc.getTaxRate (), sPath + "/TaxRate"));
    return ret;
  }

  /**
   * Convert the document level reduction details. ebInterface 4.0 renamed
   * <code>ReductionDetails</code> to <code>ReductionAndSurchargeDetails</code>, which contains a
   * choice of <code>Reduction</code> and the new <code>Surcharge</code>.
   *
   * @param aSrc
   *        The source reduction details. May be <code>null</code>.
   * @param sPath
   *        The path of the reduction details. May not be <code>null</code>.
   * @return <code>null</code> if the source is <code>null</code>.
   */
  @Nullable
  private Ebi40ReductionAndSurchargeDetailsType _convertReductionDetails (@Nullable final Ebi302ReductionDetailsType aSrc,
                                                                          @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi40ReductionAndSurchargeDetailsType ret = new Ebi40ReductionAndSurchargeDetailsType ();
    int nIndex = 0;
    for (final Ebi302ReductionType aItem : aSrc.getReduction ())
    {
      // Because of the Reduction/Surcharge choice, each entry must be wrapped as a Reduction
      // JAXBElement
      ret.addReductionOrSurcharge (OF_40.createReduction (_convertReduction (aItem,
                                                                             EbInterfaceUpgradeContext.getPath (sPath,
                                                                                                                "Reduction",
                                                                                                                nIndex))));
      nIndex++;
    }
    return ret;
  }

  @NonNull
  private Ebi40ItemType _convertItem (@NonNull final Ebi302ItemType aSrc, @NonNull final String sPath)
  {
    final Ebi40ItemType ret = new Ebi40ItemType ();
    ret.setTaxedAmount (aSrc.getTaxedAmount ());
    ret.setTaxRate (_convertTaxRate (aSrc.getTaxRate (), sPath + "/TaxRate"));
    ret.setAmount (aSrc.getAmount ());
    return ret;
  }

  @Nullable
  private Ebi40VATType _convertVAT (@Nullable final Ebi302VATType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi40VATType ret = new Ebi40VATType ();
    ret.setTaxExemption (aSrc.getTaxExemption ());
    int nIndex = 0;
    for (final Ebi302ItemType aItem : aSrc.getItem ())
    {
      ret.addItem (_convertItem (aItem, EbInterfaceUpgradeContext.getPath (sPath, "Item", nIndex)));
      nIndex++;
    }
    return ret;
  }

  @NonNull
  private static Ebi40OtherTaxType _convertOtherTax (@NonNull final Ebi302OtherTaxType aSrc)
  {
    final Ebi40OtherTaxType ret = new Ebi40OtherTaxType ();
    ret.setComment (aSrc.getComment ());
    ret.setAmount (aSrc.getAmount ());
    return ret;
  }

  @Nullable
  private Ebi40TaxType _convertTax (@Nullable final Ebi302TaxType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi40TaxType ret = new Ebi40TaxType ();
    ret.setVAT (_convertVAT (aSrc.getVAT (), sPath + "/VAT"));
    for (final Ebi302OtherTaxType aItem : aSrc.getOtherTax ())
      ret.addOtherTax (_convertOtherTax (aItem));
    return ret;
  }

  /**
   * Convert a bank code. ebInterface 4.0 updated the <code>CountryCodeType</code> enumeration of
   * <code>@BankCodeType</code>: the codes <code>AN</code>, <code>TP</code> and <code>YU</code> were
   * removed. They are not mapped to a successor (not unambiguous), so they lead to an error.
   *
   * @param aSrc
   *        The source bank code. May be <code>null</code>.
   * @param sPath
   *        The path of the bank code. May not be <code>null</code>.
   * @return <code>null</code> if the source is <code>null</code>.
   */
  @Nullable
  private Ebi40BankCodeCType _convertBankCode (@Nullable final Ebi302BankCodeCType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi40BankCodeCType ret = new Ebi40BankCodeCType ();
    ret.setValue (aSrc.getValue ());
    if (aSrc.getBankCodeType () != null)
    {
      // The attribute is required, so a code removed in 4.0 cannot simply be dropped and is an
      // error
      final Ebi40CountryCodeType eCountry = _getEnum (aSrc.getBankCodeType ().value (), Ebi40CountryCodeType::fromValue);
      if (eCountry == null)
        m_aCtx.addError (sPath + "/@BankCodeType",
                         "The country code '" +
                                                   aSrc.getBankCodeType ().value () +
                                                   "' is no longer supported by ebInterface 4.0");
      ret.setBankCodeType (eCountry);
    }
    return ret;
  }

  @NonNull
  private Ebi40AccountType _convertAccount (@NonNull final Ebi302AccountType aSrc, @NonNull final String sPath)
  {
    final Ebi40AccountType ret = new Ebi40AccountType ();
    ret.setBankName (aSrc.getBankName ());
    ret.setBankCode (_convertBankCode (aSrc.getBankCode (), sPath + "/BankCode"));
    ret.setBIC (aSrc.getBIC ());
    ret.setBankAccountNr (aSrc.getBankAccountNr ());
    ret.setIBAN (aSrc.getIBAN ());
    ret.setBankAccountOwner (aSrc.getBankAccountOwner ());
    return ret;
  }

  /**
   * Convert a payment reference. In 3.02 it was an <code>xs:integer</code> (at most
   * 999999999999, no lower bound); in 4.0 it is a string of 1 to 12 digits
   * (<code>Digit12Type</code>) with the optional attribute <code>@CheckSum</code>, which has no
   * source. Values that cannot be represented are removed with a warning.
   *
   * @param aSrc
   *        The source payment reference. May be <code>null</code>.
   * @param sPath
   *        The path of the payment reference. May not be <code>null</code>.
   * @return <code>null</code> if the source is <code>null</code> or cannot be represented.
   */
  @Nullable
  private Ebi40PaymentReferenceType _convertPaymentReference (@Nullable final BigInteger aSrc,
                                                              @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    // Leading zeros of the source document are already lost by the JAXB unmarshalling as an
    // integer
    final String sValue = aSrc.toString ();
    // A negative value (no sign allowed) or more than 12 digits does not match Digit12Type
    if (aSrc.signum () < 0 || sValue.length () > PAYMENT_REFERENCE_MAX_LENGTH)
    {
      // The element is optional
      m_aCtx.addWarning (sPath,
                         "The payment reference '" +
                                sValue +
                                "' cannot be represented in ebInterface 4.0 (1 to 12 digits) and was removed");
      return null;
    }
    final Ebi40PaymentReferenceType ret = new Ebi40PaymentReferenceType ();
    // The integer becomes the string content of the new complex type; CheckSum stays empty
    ret.setValue (sValue);
    return ret;
  }

  @Nullable
  private Ebi40PaymentMethodType _convertPaymentMethod (@Nullable final Ebi302PaymentMethodType aSrc,
                                                        @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi40PaymentMethodType ret;
    if (aSrc instanceof final Ebi302UniversalBankTransactionType aSrcUBT)
    {
      final Ebi40UniversalBankTransactionType aUBT = new Ebi40UniversalBankTransactionType ();
      int nIndex = 0;
      for (final Ebi302AccountType aItem : aSrcUBT.getBeneficiaryAccount ())
      {
        aUBT.addBeneficiaryAccount (_convertAccount (aItem,
                                                     EbInterfaceUpgradeContext.getPath (sPath,
                                                                                        "BeneficiaryAccount",
                                                                                        nIndex)));
        nIndex++;
      }
      // PaymentReference changed from xs:integer to Digit12Type in 4.0
      aUBT.setPaymentReference (_convertPaymentReference (aSrcUBT.getPaymentReference (), sPath + "/PaymentReference"));
      aUBT.setConsolidatorPayable (aSrcUBT.isConsolidatorPayable ());
      ret = aUBT;
    }
    else
      if (aSrc instanceof Ebi302DirectDebitType)
        ret = new Ebi40DirectDebitType ();
      else
        if (aSrc instanceof Ebi302NoPaymentType)
          ret = new Ebi40NoPaymentType ();
        else
          ret = new Ebi40PaymentMethodType ();
    ret.setComment (aSrc.getComment ());
    return ret;
  }

  @NonNull
  private static Ebi40DiscountType _convertDiscount (@NonNull final Ebi302DiscountType aSrc)
  {
    final Ebi40DiscountType ret = new Ebi40DiscountType ();
    ret.setPaymentDate (aSrc.getPaymentDate ());
    ret.setBaseAmount (aSrc.getBaseAmount ());
    ret.setPercentage (aSrc.getPercentage ());
    ret.setAmount (aSrc.getAmount ());
    return ret;
  }

  @Nullable
  private static Ebi40PaymentConditionsType _convertPaymentConditions (@Nullable final Ebi302PaymentConditionsType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi40PaymentConditionsType ret = new Ebi40PaymentConditionsType ();
    ret.setDueDate (aSrc.getDueDate ());
    for (final Ebi302DiscountType aItem : aSrc.getDiscount ())
      ret.addDiscount (_convertDiscount (aItem));
    ret.setMinimumPayment (aSrc.getMinimumPayment ());
    ret.setComment (aSrc.getComment ());
    return ret;
  }

  @Nullable
  private static Ebi40PresentationDetailsType _convertPresentationDetails (@Nullable final Ebi302PresentationDetailsType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi40PresentationDetailsType ret = new Ebi40PresentationDetailsType ();
    ret.setURL (aSrc.getURL ());
    ret.setLogoURL (aSrc.getLogoURL ());
    ret.setLayoutID (aSrc.getLayoutID ());
    ret.setSuppressZero (aSrc.isSuppressZero ());
    return ret;
  }

  /**
   * Convert the passed invoice. All problems are reported to the context. Apart from the namespace,
   * the XML signature is removed, <code>ReductionDetails</code> becomes
   * <code>ReductionAndSurchargeDetails</code>, <code>Custom</code> moves into
   * <code>ext:InvoiceRootExtension</code> and currency codes removed in 4.0 are reported as errors.
   *
   * @param aSrc
   *        The source invoice. May not be <code>null</code>. It is not modified.
   * @return The converted invoice. Never <code>null</code>. Only valid if the context contains no
   *         error.
   */
  @NonNull
  Ebi40InvoiceType convert (@NonNull final Ebi302InvoiceType aSrc)
  {
    final String sPath = "Invoice";
    final Ebi40InvoiceType ret = new Ebi40InvoiceType ();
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
    // ReductionDetails was renamed to ReductionAndSurchargeDetails in 4.0
    ret.setReductionAndSurchargeDetails (_convertReductionDetails (aSrc.getReductionDetails (),
                                                                   sPath + "/ReductionDetails"));
    ret.setTax (_convertTax (aSrc.getTax (), sPath + "/Tax"));
    ret.setTotalGrossAmount (aSrc.getTotalGrossAmount ());
    ret.setPaymentMethod (_convertPaymentMethod (aSrc.getPaymentMethod (), sPath + "/PaymentMethod"));
    ret.setPaymentConditions (_convertPaymentConditions (aSrc.getPaymentConditions ()));
    ret.setPresentationDetails (_convertPresentationDetails (aSrc.getPresentationDetails ()));
    // 3.02 Invoice/Custom was replaced in 4.0 by ext:InvoiceRootExtension/ext:Custom
    final Ebi40CustomType aCustom = _convertCustoms (ret, aSrc.getCustom (), sPath);
    if (aCustom != null)
    {
      final Ebi40InvoiceRootExtensionType aExt = new Ebi40InvoiceRootExtensionType ();
      aExt.setCustom (aCustom);
      ret.setInvoiceRootExtension (aExt);
    }

    ret.setGeneratingSystem (aSrc.getGeneratingSystem ());
    ret.setCancelledOriginalDocument (aSrc.getCancelledOriginalDocument ());
    if (aSrc.getDocumentType () != null)
    {
      // Map by XML value; the value sets are identical, so the error is only a safeguard
      final Ebi40DocumentTypeType eDocType = _getEnum (aSrc.getDocumentType ().value (),
                                                       Ebi40DocumentTypeType::fromValue);
      if (eDocType == null)
        m_aCtx.addError (sPath + "/@DocumentType",
                         "The document type '" + aSrc.getDocumentType ().value () + "' is not supported by ebInterface 4.0");
      ret.setDocumentType (eDocType);
    }
    if (aSrc.getInvoiceCurrency () != null)
    {
      // 4.0 aligned CurrencyType with the current ISO 4217 and removed 25 codes. They are not
      // mapped, because a successor currency would require converting all amounts
      final Ebi40CurrencyType eCurrency = _getEnum (aSrc.getInvoiceCurrency ().value (), Ebi40CurrencyType::fromValue);
      if (eCurrency == null)
        m_aCtx.addError (sPath + "/@InvoiceCurrency",
                         "The currency code '" +
                                                      aSrc.getInvoiceCurrency ().value () +
                                                      "' is no longer supported by ebInterface 4.0");
      ret.setInvoiceCurrency (eCurrency);
    }
    ret.setManualProcessing (aSrc.isManualProcessing ());
    ret.setDocumentTitle (aSrc.getDocumentTitle ());
    if (aSrc.getLanguage () != null)
    {
      // Map by XML value; the value sets are identical, so the warning is only a safeguard
      final Ebi40LanguageType eLanguage = _getEnum (aSrc.getLanguage ().value (), Ebi40LanguageType::fromValue);
      if (eLanguage == null)
        m_aCtx.addWarning (sPath + "/@Language",
                           "The language code '" +
                                                 aSrc.getLanguage ().value () +
                                                 "' is not supported by ebInterface 4.0 and was removed");
      ret.setLanguage (eLanguage);
    }
    return ret;
  }
}
