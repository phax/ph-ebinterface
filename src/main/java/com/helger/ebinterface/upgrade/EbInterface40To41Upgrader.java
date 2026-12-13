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
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.function.Function;
import java.util.regex.Pattern;

import javax.xml.namespace.QName;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.w3c.dom.Element;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.datetime.xml.XMLOffsetDate;
import com.helger.ebinterface.v40.Ebi40AccountType;
import com.helger.ebinterface.v40.Ebi40AdditionalInformationType;
import com.helger.ebinterface.v40.Ebi40AddressIdentifierType;
import com.helger.ebinterface.v40.Ebi40AddressType;
import com.helger.ebinterface.v40.Ebi40ArticleNumberType;
import com.helger.ebinterface.v40.Ebi40BankCodeCType;
import com.helger.ebinterface.v40.Ebi40BillerType;
import com.helger.ebinterface.v40.Ebi40ClassificationType;
import com.helger.ebinterface.v40.Ebi40CountryType;
import com.helger.ebinterface.v40.Ebi40DeliveryType;
import com.helger.ebinterface.v40.Ebi40DetailsType;
import com.helger.ebinterface.v40.Ebi40DirectDebitType;
import com.helger.ebinterface.v40.Ebi40DiscountType;
import com.helger.ebinterface.v40.Ebi40FurtherIdentificationType;
import com.helger.ebinterface.v40.Ebi40InvoiceRecipientType;
import com.helger.ebinterface.v40.Ebi40InvoiceType;
import com.helger.ebinterface.v40.Ebi40ItemListType;
import com.helger.ebinterface.v40.Ebi40ItemType;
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
import com.helger.ebinterface.v40.extensions.Ebi40BillerExtensionType;
import com.helger.ebinterface.v40.extensions.Ebi40CustomType;
import com.helger.ebinterface.v40.extensions.Ebi40DeliveryExtensionType;
import com.helger.ebinterface.v40.extensions.Ebi40InvoiceRecipientExtensionType;
import com.helger.ebinterface.v40.extensions.Ebi40InvoiceRootExtensionType;
import com.helger.ebinterface.v40.extensions.Ebi40ListLineItemExtensionType;
import com.helger.ebinterface.v40.extensions.Ebi40OrderingPartyExtensionType;
import com.helger.ebinterface.v40.extensions.Ebi40PaymentConditionsExtensionType;
import com.helger.ebinterface.v40.extensions.Ebi40PaymentMethodExtensionType;
import com.helger.ebinterface.v40.extensions.Ebi40PresentationDetailsExtensionType;
import com.helger.ebinterface.v40.extensions.Ebi40ReductionAndSurchargeDetailsExtensionType;
import com.helger.ebinterface.v40.extensions.Ebi40TaxExtensionType;
import com.helger.ebinterface.v41.Ebi41AccountType;
import com.helger.ebinterface.v41.Ebi41AdditionalInformationType;
import com.helger.ebinterface.v41.Ebi41AddressIdentifierType;
import com.helger.ebinterface.v41.Ebi41AddressIdentifierTypeType;
import com.helger.ebinterface.v41.Ebi41AddressType;
import com.helger.ebinterface.v41.Ebi41ArticleNumberType;
import com.helger.ebinterface.v41.Ebi41ArticleNumberTypeType;
import com.helger.ebinterface.v41.Ebi41BankCodeType;
import com.helger.ebinterface.v41.Ebi41BillerType;
import com.helger.ebinterface.v41.Ebi41CancelledOriginalDocumentType;
import com.helger.ebinterface.v41.Ebi41ClassificationType;
import com.helger.ebinterface.v41.Ebi41CountryCodeType;
import com.helger.ebinterface.v41.Ebi41CountryType;
import com.helger.ebinterface.v41.Ebi41CurrencyType;
import com.helger.ebinterface.v41.Ebi41DeliveryType;
import com.helger.ebinterface.v41.Ebi41DetailsType;
import com.helger.ebinterface.v41.Ebi41DirectDebitType;
import com.helger.ebinterface.v41.Ebi41DiscountType;
import com.helger.ebinterface.v41.Ebi41DocumentTypeType;
import com.helger.ebinterface.v41.Ebi41FurtherIdentificationType;
import com.helger.ebinterface.v41.Ebi41InvoiceRecipientType;
import com.helger.ebinterface.v41.Ebi41InvoiceType;
import com.helger.ebinterface.v41.Ebi41ItemListType;
import com.helger.ebinterface.v41.Ebi41LanguageType;
import com.helger.ebinterface.v41.Ebi41ListLineItemType;
import com.helger.ebinterface.v41.Ebi41NoPaymentType;
import com.helger.ebinterface.v41.Ebi41OrderReferenceDetailType;
import com.helger.ebinterface.v41.Ebi41OrderReferenceType;
import com.helger.ebinterface.v41.Ebi41OrderingPartyType;
import com.helger.ebinterface.v41.Ebi41OtherTaxType;
import com.helger.ebinterface.v41.Ebi41PaymentConditionsType;
import com.helger.ebinterface.v41.Ebi41PaymentMethodType;
import com.helger.ebinterface.v41.Ebi41PaymentReferenceType;
import com.helger.ebinterface.v41.Ebi41PeriodType;
import com.helger.ebinterface.v41.Ebi41PresentationDetailsType;
import com.helger.ebinterface.v41.Ebi41ReductionAndSurchargeBaseType;
import com.helger.ebinterface.v41.Ebi41ReductionAndSurchargeDetailsType;
import com.helger.ebinterface.v41.Ebi41ReductionAndSurchargeListLineItemDetailsType;
import com.helger.ebinterface.v41.Ebi41ReductionAndSurchargeType;
import com.helger.ebinterface.v41.Ebi41TaxExemptionType;
import com.helger.ebinterface.v41.Ebi41TaxType;
import com.helger.ebinterface.v41.Ebi41UnitPriceType;
import com.helger.ebinterface.v41.Ebi41UnitType;
import com.helger.ebinterface.v41.Ebi41UniversalBankTransactionType;
import com.helger.ebinterface.v41.Ebi41VATItemType;
import com.helger.ebinterface.v41.Ebi41VATRateType;
import com.helger.ebinterface.v41.Ebi41VATType;
import com.helger.ebinterface.v41.ObjectFactory;
import com.helger.ebinterface.v41.extensions.Ebi41BillerExtensionType;
import com.helger.ebinterface.v41.extensions.Ebi41CustomType;
import com.helger.ebinterface.v41.extensions.Ebi41DeliveryExtensionType;
import com.helger.ebinterface.v41.extensions.Ebi41InvoiceRecipientExtensionType;
import com.helger.ebinterface.v41.extensions.Ebi41InvoiceRootExtensionType;
import com.helger.ebinterface.v41.extensions.Ebi41ListLineItemExtensionType;
import com.helger.ebinterface.v41.extensions.Ebi41OrderingPartyExtensionType;
import com.helger.ebinterface.v41.extensions.Ebi41PaymentConditionsExtensionType;
import com.helger.ebinterface.v41.extensions.Ebi41PaymentMethodExtensionType;
import com.helger.ebinterface.v41.extensions.Ebi41PresentationDetailsExtensionType;
import com.helger.ebinterface.v41.extensions.Ebi41ReductionAndSurchargeDetailsExtensionType;
import com.helger.ebinterface.v41.extensions.Ebi41TaxExtensionType;

import jakarta.xml.bind.JAXBElement;

/**
 * Upgrade step from ebInterface 4.0 to 4.1.<br>
 * Note: the classes of the "sv" extension namespace have the same simple names as the classes of
 * the "ext" extension namespace. The "ext" classes are imported, the less frequently used "sv"
 * classes are referenced with their fully qualified names.
 *
 * @author Philip Helger
 * @since 8.2.0
 */
@NotThreadSafe
final class EbInterface40To41Upgrader
{
  private static final String TARGET_VERSION = "ebInterface 4.1";
  private static final Pattern PATTERN_BIC = Pattern.compile ("[0-9A-Za-z]{8}([0-9A-Za-z]{3})?");
  private static final Pattern PATTERN_CHECKSUM = Pattern.compile ("([0-9]{1,4}|X)");
  private static final BigDecimal HUNDRED = BigDecimal.valueOf (100);

  private final EbInterfaceUpgradeContext m_aCtx;
  private final ObjectFactory m_aOF = new ObjectFactory ();

  EbInterface40To41Upgrader (@NonNull final EbInterfaceUpgradeContext aCtx)
  {
    ValueEnforcer.notNull (aCtx, "Ctx");
    m_aCtx = aCtx;
  }

  /**
   * Map an enumeration value by its XML value.
   *
   * @param sValue
   *        The XML value of the source enumeration constant. May be <code>null</code>.
   * @param aFromValue
   *        The function to resolve the target enumeration constant.
   * @param sPath
   *        The path of the source attribute.
   * @param bRequired
   *        <code>true</code> if the target attribute is required (error) or optional (warning)
   * @return <code>null</code> if the source value is <code>null</code> or not supported by the
   *         target version.
   */
  @Nullable
  private <T> T _getEnum (@Nullable final String sValue,
                          @NonNull final Function <String, T> aFromValue,
                          @NonNull final String sPath,
                          final boolean bRequired)
  {
    if (sValue == null)
      return null;
    try
    {
      return aFromValue.apply (sValue);
    }
    catch (final IllegalArgumentException ex)
    {
      if (bRequired)
        m_aCtx.addError (sPath, "The value '" + sValue + "' is not supported by " + TARGET_VERSION);
      else
        m_aCtx.addWarning (sPath, "The value '" + sValue + "' is not supported by " + TARGET_VERSION + " and was removed");
      return null;
    }
  }

  /**
   * Convert a JAXB element, that was created by the lax processing of <code>xs:any</code> for known
   * content, back to a DOM element, so that it can be put into the <code>Custom</code> extension of
   * the target version unchanged.
   */
  @Nullable
  private static <T> Element _getJAXBElementAsElement (@NonNull final JAXBElement <T> aJAXBElement)
  {
    final QName aName = aJAXBElement.getName ();
    final Class <T> aClass = aJAXBElement.getDeclaredType ();
    return EbInterfaceUpgradeContext.getAsElement (aClass,
                                                   x -> new JAXBElement <> (aName, aClass, x),
                                                   aJAXBElement.getValue ());
  }

  /**
   * The content of <code>Custom</code> (<code>xs:any</code>) is foreign content and is copied
   * verbatim, including its namespaces. Content that cannot be copied is removed with a warning.
   */
  @Nullable
  private Ebi41CustomType _convertCustom (@Nullable final Ebi40CustomType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;

    Element aElement = null;
    final Object aAny = aSrc.getAny ();
    // Unknown content is a DOM element (deep copy); known content was unmarshalled lax as JAXB
    // element and is converted back to DOM
    if (aAny instanceof final Element aSrcElement)
      aElement = (Element) aSrcElement.cloneNode (true);
    else
      if (aAny instanceof final JAXBElement <?> aJAXBElement)
        aElement = _getJAXBElementAsElement (aJAXBElement);

    if (aElement == null)
    {
      // Neither DOM nor convertible JAXB content: removed
      m_aCtx.addWarning (sPath, "The content of the custom extension could not be copied and was removed");
      return null;
    }
    final Ebi41CustomType aDst = new Ebi41CustomType ();
    aDst.setAny (aElement);
    return aDst;
  }

  @Nullable
  private Ebi41BillerExtensionType _convertBillerExtension (@Nullable final Ebi40BillerExtensionType aSrc,
                                                            @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41BillerExtensionType aDst = new Ebi41BillerExtensionType ();
    if (aSrc.getBillerExtension () != null)
      aDst.setBillerExtension (new com.helger.ebinterface.v41.extensions.sv.Ebi41BillerExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi41DeliveryExtensionType _convertDeliveryExtension (@Nullable final Ebi40DeliveryExtensionType aSrc,
                                                                @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41DeliveryExtensionType aDst = new Ebi41DeliveryExtensionType ();
    if (aSrc.getDeliveryExtension () != null)
      aDst.setDeliveryExtension (new com.helger.ebinterface.v41.extensions.sv.Ebi41DeliveryExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi41InvoiceRecipientExtensionType _convertInvoiceRecipientExtension (@Nullable final Ebi40InvoiceRecipientExtensionType aSrc,
                                                                                @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41InvoiceRecipientExtensionType aDst = new Ebi41InvoiceRecipientExtensionType ();
    if (aSrc.getInvoiceRecipientExtension () != null)
      aDst.setInvoiceRecipientExtension (new com.helger.ebinterface.v41.extensions.sv.Ebi41InvoiceRecipientExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi41InvoiceRootExtensionType _convertInvoiceRootExtension (@Nullable final Ebi40InvoiceRootExtensionType aSrc,
                                                                      @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41InvoiceRootExtensionType aDst = new Ebi41InvoiceRootExtensionType ();
    if (aSrc.getInvoiceRootExtension () != null)
      aDst.setInvoiceRootExtension (new com.helger.ebinterface.v41.extensions.sv.Ebi41InvoiceRootExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  /**
   * The SV extension element <code>SozVersNrLeistEmpf</code> of 4.0 was renamed to
   * <code>BeneficiarySocialInsuranceNumber</code> in 4.1 (same type <code>DigitExact10Type</code>).
   */
  @Nullable
  private Ebi41ListLineItemExtensionType _convertListLineItemExtension (@Nullable final Ebi40ListLineItemExtensionType aSrc,
                                                                        @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41ListLineItemExtensionType aDst = new Ebi41ListLineItemExtensionType ();
    final com.helger.ebinterface.v40.extensions.sv.Ebi40ListLineItemExtensionType aSrcSV = aSrc.getListLineItemExtension ();
    if (aSrcSV != null)
    {
      final com.helger.ebinterface.v41.extensions.sv.Ebi41ListLineItemExtensionType aDstSV = new com.helger.ebinterface.v41.extensions.sv.Ebi41ListLineItemExtensionType ();
      // 4.0 SozVersNrLeistEmpf was renamed to BeneficiarySocialInsuranceNumber in 4.1, same type
      aDstSV.setBeneficiarySocialInsuranceNumber (aSrcSV.getSozVersNrLeistEmpf ());
      aDst.setListLineItemExtension (aDstSV);
    }
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi41OrderingPartyExtensionType _convertOrderingPartyExtension (@Nullable final Ebi40OrderingPartyExtensionType aSrc,
                                                                          @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41OrderingPartyExtensionType aDst = new Ebi41OrderingPartyExtensionType ();
    if (aSrc.getOrderingPartyExtension () != null)
      aDst.setOrderingPartyExtension (new com.helger.ebinterface.v41.extensions.sv.Ebi41OrderingPartyExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi41PaymentConditionsExtensionType _convertPaymentConditionsExtension (@Nullable final Ebi40PaymentConditionsExtensionType aSrc,
                                                                                  @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41PaymentConditionsExtensionType aDst = new Ebi41PaymentConditionsExtensionType ();
    if (aSrc.getPaymentConditionsExtension () != null)
      aDst.setPaymentConditionsExtension (new com.helger.ebinterface.v41.extensions.sv.Ebi41PaymentConditionsExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi41PaymentMethodExtensionType _convertPaymentMethodExtension (@Nullable final Ebi40PaymentMethodExtensionType aSrc,
                                                                          @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41PaymentMethodExtensionType aDst = new Ebi41PaymentMethodExtensionType ();
    if (aSrc.getPaymentMethodExtension () != null)
      aDst.setPaymentMethodExtension (new com.helger.ebinterface.v41.extensions.sv.Ebi41PaymentMethodExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi41PresentationDetailsExtensionType _convertPresentationDetailsExtension (@Nullable final Ebi40PresentationDetailsExtensionType aSrc,
                                                                                      @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41PresentationDetailsExtensionType aDst = new Ebi41PresentationDetailsExtensionType ();
    if (aSrc.getPresentationDetailsExtension () != null)
      aDst.setPresentationDetailsExtension (new com.helger.ebinterface.v41.extensions.sv.Ebi41PresentationDetailsExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi41ReductionAndSurchargeDetailsExtensionType _convertReductionAndSurchargeDetailsExtension (@Nullable final Ebi40ReductionAndSurchargeDetailsExtensionType aSrc,
                                                                                                        @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41ReductionAndSurchargeDetailsExtensionType aDst = new Ebi41ReductionAndSurchargeDetailsExtensionType ();
    if (aSrc.getReductionAndSurchargeDetailsExtension () != null)
      aDst.setReductionAndSurchargeDetailsExtension (new com.helger.ebinterface.v41.extensions.sv.Ebi41ReductionAndSurchargeDetailsExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi41TaxExtensionType _convertTaxExtension (@Nullable final Ebi40TaxExtensionType aSrc,
                                                      @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41TaxExtensionType aDst = new Ebi41TaxExtensionType ();
    if (aSrc.getTaxExtension () != null)
      aDst.setTaxExtension (new com.helger.ebinterface.v41.extensions.sv.Ebi41TaxExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  /**
   * 4.0 <code>AddressIdentifier</code> is a mixed type without child elements, 4.1 uses simple
   * content. The text content is copied.
   */
  @Nullable
  private Ebi41AddressIdentifierType _convertAddressIdentifier (@Nullable final Ebi40AddressIdentifierType aSrc,
                                                                @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41AddressIdentifierType aDst = new Ebi41AddressIdentifierType ();
    // Mixed content in 4.0 became simple content in 4.1
    aDst.setValue (aSrc.getContent ());
    aDst.setAddressIdentifierType (_getEnum (aSrc.getAddressIdentifierType () == null ? null
                                                                                      : aSrc.getAddressIdentifierType ()
                                                                                            .value (),
                                             Ebi41AddressIdentifierTypeType::fromValue,
                                             sPath + "/@AddressIdentifierType",
                                             false));
    return aDst;
  }

  @Nullable
  private Ebi41CountryType _convertCountry (@Nullable final Ebi40CountryType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41CountryType aDst = new Ebi41CountryType ();
    aDst.setContent (aSrc.getContent ());
    aDst.setCountryCode (_getEnum (aSrc.getCountryCode () == null ? null : aSrc.getCountryCode ().value (),
                                   Ebi41CountryCodeType::fromValue,
                                   sPath + "/@CountryCode",
                                   false));
    return aDst;
  }

  /**
   * <code>AddressIdentifier</code> is 0..1 in 4.0 and 0..n in 4.1, so the single source value
   * becomes the only list entry.
   */
  @Nullable
  private Ebi41AddressType _convertAddress (@Nullable final Ebi40AddressType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41AddressType aDst = new Ebi41AddressType ();
    // 4.0 has at most one AddressIdentifier, 4.1 allows a list
    final Ebi41AddressIdentifierType aAddressIdentifier = _convertAddressIdentifier (aSrc.getAddressIdentifier (),
                                                                                     sPath + "/AddressIdentifier");
    if (aAddressIdentifier != null)
      aDst.addAddressIdentifier (aAddressIdentifier);
    aDst.setSalutation (aSrc.getSalutation ());
    aDst.setName (aSrc.getName ());
    aDst.setStreet (aSrc.getStreet ());
    aDst.setPOBox (aSrc.getPOBox ());
    aDst.setTown (aSrc.getTown ());
    aDst.setZIP (aSrc.getZIP ());
    aDst.setCountry (_convertCountry (aSrc.getCountry (), sPath + "/Country"));
    aDst.setPhone (aSrc.getPhone ());
    aDst.setEmail (aSrc.getEmail ());
    aDst.setContact (aSrc.getContact ());
    aDst.getAddressExtension ().addAll (aSrc.getAddressExtension ());
    return aDst;
  }

  @Nullable
  private static Ebi41OrderReferenceType _convertOrderReference (@Nullable final Ebi40OrderReferenceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi41OrderReferenceType aDst = new Ebi41OrderReferenceType ();
    aDst.setOrderID (aSrc.getOrderID ());
    aDst.setReferenceDate (aSrc.getReferenceDate ());
    aDst.setDescription (aSrc.getDescription ());
    return aDst;
  }

  @Nullable
  private static Ebi41OrderReferenceDetailType _convertOrderReferenceDetail (@Nullable final Ebi40OrderReferenceDetailType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi41OrderReferenceDetailType aDst = new Ebi41OrderReferenceDetailType ();
    aDst.setOrderID (aSrc.getOrderID ());
    aDst.setOrderPositionNumber (aSrc.getOrderPositionNumber ());
    return aDst;
  }

  @NonNull
  private static Ebi41FurtherIdentificationType _convertFurtherIdentification (@NonNull final Ebi40FurtherIdentificationType aSrc)
  {
    final Ebi41FurtherIdentificationType aDst = new Ebi41FurtherIdentificationType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setIdentificationType (aSrc.getIdentificationType ());
    return aDst;
  }

  /**
   * 4.1 removed <code>ConsolidatorsBillerID</code> from the biller; it is mapped to a
   * <code>FurtherIdentification</code> with the type <code>Consolidator</code> as recommended by
   * the 4.1 specification. <code>InvoiceRecipientsBillerID</code> moved after <code>Address</code>
   * (the order is handled by JAXB).
   */
  @Nullable
  private Ebi41BillerType _convertBiller (@Nullable final Ebi40BillerType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41BillerType aDst = new Ebi41BillerType ();
    aDst.setVATIdentificationNumber (aSrc.getVATIdentificationNumber ());
    for (final Ebi40FurtherIdentificationType aItem : aSrc.getFurtherIdentification ())
      aDst.addFurtherIdentification (_convertFurtherIdentification (aItem));
    if (aSrc.getConsolidatorsBillerID () != null)
    {
      // ConsolidatorsBillerID was removed in 4.1: as recommended by the ebInterface 4.1
      // specification it becomes FurtherIdentification with IdentificationType "Consolidator"
      final Ebi41FurtherIdentificationType aFI = new Ebi41FurtherIdentificationType ();
      aFI.setValue (aSrc.getConsolidatorsBillerID ());
      aFI.setIdentificationType ("Consolidator");
      aDst.addFurtherIdentification (aFI);
    }
    aDst.setOrderReference (_convertOrderReference (aSrc.getOrderReference ()));
    aDst.setAddress (_convertAddress (aSrc.getAddress (), sPath + "/Address"));
    aDst.setInvoiceRecipientsBillerID (aSrc.getInvoiceRecipientsBillerID ());
    aDst.setBillerExtension (_convertBillerExtension (aSrc.getBillerExtension (), sPath + "/BillerExtension"));
    return aDst;
  }

  /**
   * In 4.1 <code>BillersInvoiceRecipientID</code> (now optional), <code>AccountingArea</code> and
   * <code>SubOrganizationID</code> moved after <code>Address</code>. The values are copied, the
   * order is handled by JAXB.
   */
  @Nullable
  private Ebi41InvoiceRecipientType _convertInvoiceRecipient (@Nullable final Ebi40InvoiceRecipientType aSrc,
                                                              @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41InvoiceRecipientType aDst = new Ebi41InvoiceRecipientType ();
    aDst.setVATIdentificationNumber (aSrc.getVATIdentificationNumber ());
    aDst.setOrderReference (_convertOrderReference (aSrc.getOrderReference ()));
    aDst.setAddress (_convertAddress (aSrc.getAddress (), sPath + "/Address"));
    aDst.setBillersInvoiceRecipientID (aSrc.getBillersInvoiceRecipientID ());
    aDst.setAccountingArea (aSrc.getAccountingArea ());
    aDst.setSubOrganizationID (aSrc.getSubOrganizationID ());
    aDst.setInvoiceRecipientExtension (_convertInvoiceRecipientExtension (aSrc.getInvoiceRecipientExtension (),
                                                                          sPath + "/InvoiceRecipientExtension"));
    return aDst;
  }

  /**
   * In 4.1 <code>BillersOrderingPartyID</code> moved after <code>Address</code>. The value is
   * copied, the order is handled by JAXB.
   */
  @Nullable
  private Ebi41OrderingPartyType _convertOrderingParty (@Nullable final Ebi40OrderingPartyType aSrc,
                                                        @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41OrderingPartyType aDst = new Ebi41OrderingPartyType ();
    aDst.setVATIdentificationNumber (aSrc.getVATIdentificationNumber ());
    aDst.setOrderReference (_convertOrderReference (aSrc.getOrderReference ()));
    aDst.setAddress (_convertAddress (aSrc.getAddress (), sPath + "/Address"));
    aDst.setBillersOrderingPartyID (aSrc.getBillersOrderingPartyID ());
    aDst.setOrderingPartyExtension (_convertOrderingPartyExtension (aSrc.getOrderingPartyExtension (),
                                                                    sPath + "/OrderingPartyExtension"));
    return aDst;
  }

  @Nullable
  private static Ebi41PeriodType _convertPeriod (@Nullable final Ebi40PeriodType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi41PeriodType aDst = new Ebi41PeriodType ();
    aDst.setFromDate (aSrc.getFromDate ());
    aDst.setToDate (aSrc.getToDate ());
    return aDst;
  }

  @Nullable
  private Ebi41DeliveryType _convertDelivery (@Nullable final Ebi40DeliveryType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41DeliveryType aDst = new Ebi41DeliveryType ();
    aDst.setDeliveryID (aSrc.getDeliveryID ());
    aDst.setDate (aSrc.getDate ());
    aDst.setPeriod (_convertPeriod (aSrc.getPeriod ()));
    aDst.setAddress (_convertAddress (aSrc.getAddress (), sPath + "/Address"));
    aDst.setDescription (aSrc.getDescription ());
    aDst.setDeliveryExtension (_convertDeliveryExtension (aSrc.getDeliveryExtension (), sPath + "/DeliveryExtension"));
    return aDst;
  }

  @Nullable
  private static Ebi41UnitType _convertUnit (@Nullable final Ebi40UnitType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi41UnitType aDst = new Ebi41UnitType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setUnit (aSrc.getUnit ());
    return aDst;
  }

  @NonNull
  private static Ebi41ClassificationType _convertClassification (@NonNull final Ebi40ClassificationType aSrc)
  {
    final Ebi41ClassificationType aDst = new Ebi41ClassificationType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setClassificationSchema (aSrc.getClassificationSchema ());
    return aDst;
  }

  @Nullable
  private static Ebi41AdditionalInformationType _convertAdditionalInformation (@Nullable final Ebi40AdditionalInformationType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi41AdditionalInformationType aDst = new Ebi41AdditionalInformationType ();
    aDst.getSerialNumber ().addAll (aSrc.getSerialNumber ());
    aDst.getChargeNumber ().addAll (aSrc.getChargeNumber ());
    for (final Ebi40ClassificationType aItem : aSrc.getClassification ())
      aDst.addClassification (_convertClassification (aItem));
    aDst.setAlternativeQuantity (_convertUnit (aSrc.getAlternativeQuantity ()));
    aDst.setSize (aSrc.getSize ());
    aDst.setWeight (_convertUnit (aSrc.getWeight ()));
    aDst.setBoxes (aSrc.getBoxes ());
    aDst.setColor (aSrc.getColor ());
    return aDst;
  }

  @NonNull
  private Ebi41ArticleNumberType _convertArticleNumber (@NonNull final Ebi40ArticleNumberType aSrc,
                                                        @NonNull final String sPath)
  {
    final Ebi41ArticleNumberType aDst = new Ebi41ArticleNumberType ();
    aDst.setContent (aSrc.getContent ());
    aDst.setArticleNumberType (_getEnum (aSrc.getArticleNumberType () == null ? null
                                                                              : aSrc.getArticleNumberType ().value (),
                                         Ebi41ArticleNumberTypeType::fromValue,
                                         sPath + "/@ArticleNumberType",
                                         false));
    return aDst;
  }

  /**
   * The 4.0 element <code>TaxRate</code> was renamed to <code>VATRate</code> in 4.1 (same content
   * and <code>TaxCode</code> attribute).
   */
  @Nullable
  private static Ebi41VATRateType _convertVATRate (@Nullable final Ebi40TaxRateType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi41VATRateType aDst = new Ebi41VATRateType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setTaxCode (aSrc.getTaxCode ());
    return aDst;
  }

  /**
   * If the derived type <code>ReductionAndSurchargeType</code> is used via <code>xsi:type</code>,
   * the derived type is kept and its <code>TaxRate</code> becomes <code>VATRate</code> as in 4.1.
   */
  @NonNull
  private static Ebi41ReductionAndSurchargeBaseType _convertReductionAndSurchargeBase (@NonNull final Ebi40ReductionAndSurchargeBaseType aSrc)
  {
    final Ebi41ReductionAndSurchargeBaseType aDst;
    if (aSrc instanceof final Ebi40ReductionAndSurchargeType aSrcRS)
    {
      // Derived type used via xsi:type - keep the derived type; 4.0 TaxRate is VATRate in 4.1
      final Ebi41ReductionAndSurchargeType aDstRS = new Ebi41ReductionAndSurchargeType ();
      aDstRS.setVATRate (_convertVATRate (aSrcRS.getTaxRate ()));
      aDst = aDstRS;
    }
    else
      aDst = new Ebi41ReductionAndSurchargeBaseType ();
    aDst.setBaseAmount (aSrc.getBaseAmount ());
    aDst.setPercentage (aSrc.getPercentage ());
    aDst.setAmount (aSrc.getAmount ());
    return aDst;
  }

  /**
   * 4.0 allows either only <code>ReductionListLineItem</code> or only
   * <code>SurchargeListLineItem</code> elements per line, 4.1 has one unbounded choice that also
   * contains <code>OtherVATableTaxListLineItem</code>. The elements are added to the single choice
   * list.
   */
  @Nullable
  private Ebi41ReductionAndSurchargeListLineItemDetailsType _convertReductionAndSurchargeListLineItemDetails (@Nullable final Ebi40ReductionAndSurchargeListLineItemDetailsType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi41ReductionAndSurchargeListLineItemDetailsType aDst = new Ebi41ReductionAndSurchargeListLineItemDetailsType ();
    // Two separate lists in 4.0 become one mixed choice list in 4.1; as 4.0 allows only one kind
    // per line, the order is preserved
    for (final Ebi40ReductionAndSurchargeBaseType aItem : aSrc.getReductionListLineItem ())
      aDst.addReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem (m_aOF.createReductionListLineItem (_convertReductionAndSurchargeBase (aItem)));
    for (final Ebi40ReductionAndSurchargeBaseType aItem : aSrc.getSurchargeListLineItem ())
      aDst.addReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem (m_aOF.createSurchargeListLineItem (_convertReductionAndSurchargeBase (aItem)));
    return aDst;
  }

  /**
   * 4.1 wraps <code>UnitPrice</code> in a type with the optional <code>BaseQuantity</code> and
   * replaces <code>TaxRate</code> with the choice of <code>TaxExemption</code> or
   * <code>VATRate</code>. If the whole invoice is tax exempt, line items with VAT rate 0 get the
   * tax exemption text of the invoice on line level, as recommended by the 4.1 specification.
   */
  @NonNull
  private Ebi41ListLineItemType _convertListLineItem (@NonNull final Ebi40ListLineItemType aSrc,
                                                      @NonNull final String sPath,
                                                      @Nullable final String sInvoiceTaxExemption)
  {
    final Ebi41ListLineItemType aDst = new Ebi41ListLineItemType ();
    aDst.setPositionNumber (aSrc.getPositionNumber ());
    aDst.getDescription ().addAll (aSrc.getDescription ());
    int nIndex = 0;
    for (final Ebi40ArticleNumberType aItem : aSrc.getArticleNumber ())
    {
      aDst.addArticleNumber (_convertArticleNumber (aItem,
                                                    EbInterfaceUpgradeContext.getPath (sPath, "ArticleNumber", nIndex)));
      nIndex++;
    }
    aDst.setQuantity (_convertUnit (aSrc.getQuantity ()));
    if (aSrc.getUnitPrice () != null)
    {
      // 4.0 UnitPrice is a plain decimal, 4.1 UnitPriceType adds the optional BaseQuantity
      // (missing means 1)
      final Ebi41UnitPriceType aUnitPrice = new Ebi41UnitPriceType ();
      aUnitPrice.setValue (aSrc.getUnitPrice ());
      aDst.setUnitPrice (aUnitPrice);
    }

    final Ebi40TaxRateType aTaxRate = aSrc.getTaxRate ();
    if (sInvoiceTaxExemption != null && aTaxRate != null && aTaxRate.getValue () != null)
    {
      // The whole invoice is tax exempt
      if (aTaxRate.getValue ().signum () == 0)
      {
        // ebInterface 4.1 uses TaxExemption on line level for positions exempted from VAT
        final Ebi41TaxExemptionType aTaxExemption = new Ebi41TaxExemptionType ();
        aTaxExemption.setValue (sInvoiceTaxExemption);
        aDst.setTaxExemption (aTaxExemption);
        final String sTaxCode = aTaxRate.getTaxCode () == null ? "" : " with tax code '" + aTaxRate.getTaxCode () + "'";
        m_aCtx.addWarning (sPath + "/TaxRate",
                           "The VAT rate 0" + sTaxCode + " was replaced with the tax exemption of the invoice");
      }
      else
      {
        // Contradicting source: keep the VAT rate (TaxRate renamed to VATRate) and warn
        aDst.setVATRate (_convertVATRate (aTaxRate));
        m_aCtx.addWarning (sPath + "/TaxRate",
                           "The invoice is tax exempt, but the line item has the VAT rate " +
                                               aTaxRate.getValue ().toPlainString () +
                                               ". The VAT rate was kept unchanged.");
      }
    }
    else
      // 4.0 TaxRate was renamed to VATRate in 4.1
      aDst.setVATRate (_convertVATRate (aTaxRate));

    aDst.setDiscountFlag (aSrc.isDiscountFlag ());
    aDst.setReductionAndSurchargeListLineItemDetails (_convertReductionAndSurchargeListLineItemDetails (aSrc.getReductionAndSurchargeListLineItemDetails ()));
    aDst.setDelivery (_convertDelivery (aSrc.getDelivery (), sPath + "/Delivery"));
    aDst.setBillersOrderReference (_convertOrderReferenceDetail (aSrc.getBillersOrderReference ()));
    aDst.setInvoiceRecipientsOrderReference (_convertOrderReferenceDetail (aSrc.getInvoiceRecipientsOrderReference ()));
    aDst.setAdditionalInformation (_convertAdditionalInformation (aSrc.getAdditionalInformation ()));
    aDst.setLineItemAmount (aSrc.getLineItemAmount ());
    aDst.setListLineItemExtension (_convertListLineItemExtension (aSrc.getListLineItemExtension (),
                                                                  sPath + "/ListLineItemExtension"));
    // Elements of earlier versions that are only added as Custom extension by the last step move
    // along to the new object
    m_aCtx.transferCarryOver (aSrc, aDst);
    return aDst;
  }

  @NonNull
  private Ebi41ItemListType _convertItemList (@NonNull final Ebi40ItemListType aSrc,
                                              @NonNull final String sPath,
                                              @Nullable final String sInvoiceTaxExemption)
  {
    final Ebi41ItemListType aDst = new Ebi41ItemListType ();
    aDst.setHeaderDescription (aSrc.getHeaderDescription ());
    int nIndex = 0;
    for (final Ebi40ListLineItemType aItem : aSrc.getListLineItem ())
    {
      aDst.addListLineItem (_convertListLineItem (aItem,
                                                  EbInterfaceUpgradeContext.getPath (sPath, "ListLineItem", nIndex),
                                                  sInvoiceTaxExemption));
      nIndex++;
    }
    aDst.setFooterDescription (aSrc.getFooterDescription ());
    return aDst;
  }

  @Nullable
  private Ebi41DetailsType _convertDetails (@Nullable final Ebi40DetailsType aSrc,
                                            @NonNull final String sPath,
                                            @Nullable final String sInvoiceTaxExemption)
  {
    if (aSrc == null)
      return null;
    final Ebi41DetailsType aDst = new Ebi41DetailsType ();
    aDst.setHeaderDescription (aSrc.getHeaderDescription ());
    int nIndex = 0;
    for (final Ebi40ItemListType aItem : aSrc.getItemList ())
    {
      aDst.addItemList (_convertItemList (aItem,
                                          EbInterfaceUpgradeContext.getPath (sPath, "ItemList", nIndex),
                                          sInvoiceTaxExemption));
      nIndex++;
    }
    aDst.setFooterDescription (aSrc.getFooterDescription ());
    return aDst;
  }

  /**
   * The 4.0 element <code>TaxRate</code> of a document level reduction or surcharge was renamed to
   * <code>VATRate</code> in 4.1.
   */
  @NonNull
  private static Ebi41ReductionAndSurchargeType _convertReductionAndSurcharge (@NonNull final Ebi40ReductionAndSurchargeType aSrc)
  {
    final Ebi41ReductionAndSurchargeType aDst = new Ebi41ReductionAndSurchargeType ();
    aDst.setBaseAmount (aSrc.getBaseAmount ());
    aDst.setPercentage (aSrc.getPercentage ());
    aDst.setAmount (aSrc.getAmount ());
    // 4.0 TaxRate is VATRate in 4.1
    aDst.setVATRate (_convertVATRate (aSrc.getTaxRate ()));
    return aDst;
  }

  private static boolean _isReduction (@NonNull final JAXBElement <?> aElement)
  {
    return "Reduction".equals (aElement.getName ().getLocalPart ());
  }

  @Nullable
  private Ebi41ReductionAndSurchargeDetailsType _convertReductionAndSurchargeDetails (@Nullable final Ebi40ReductionAndSurchargeDetailsType aSrc,
                                                                                      @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41ReductionAndSurchargeDetailsType aDst = new Ebi41ReductionAndSurchargeDetailsType ();
    // The 4.1 choice additionally contains OtherVATableTax; Reduction and Surcharge keep their
    // element name
    for (final JAXBElement <Ebi40ReductionAndSurchargeType> aItem : aSrc.getReductionOrSurcharge ())
    {
      final Ebi41ReductionAndSurchargeType aValue = _convertReductionAndSurcharge (aItem.getValue ());
      aDst.addReductionOrSurchargeOrOtherVATableTax (_isReduction (aItem) ? m_aOF.createReduction (aValue)
                                                                          : m_aOF.createSurcharge (aValue));
    }
    aDst.setReductionAndSurchargeDetailsExtension (_convertReductionAndSurchargeDetailsExtension (aSrc.getReductionAndSurchargeDetailsExtension (),
                                                                                                  sPath + "/ReductionAndSurchargeDetailsExtension"));
    return aDst;
  }

  /**
   * Calculate the taxed amount of a tax exempt ebInterface 4.0 invoice: the sum of all line item
   * amounts plus all surcharges minus all reductions on document level. 4.0 has no taxed amount for
   * <code>TaxExemption</code>, but the 4.1 <code>VATItem</code> requires it. The 4.1 specification
   * defines it as the sum of the net amounts with the same VAT rate, but gives no default for a
   * migration, so this calculation is an approximation that depends on a consistent source.
   */
  @NonNull
  private static BigDecimal _getTaxExemptTaxedAmount (@NonNull final Ebi40InvoiceType aSrc)
  {
    BigDecimal aSum = BigDecimal.ZERO;
    if (aSrc.getDetails () != null)
      for (final Ebi40ItemListType aItemList : aSrc.getDetails ().getItemList ())
        for (final Ebi40ListLineItemType aItem : aItemList.getListLineItem ())
          if (aItem.getLineItemAmount () != null)
            aSum = aSum.add (aItem.getLineItemAmount ());
    if (aSrc.getReductionAndSurchargeDetails () != null)
      for (final JAXBElement <Ebi40ReductionAndSurchargeType> aItem : aSrc.getReductionAndSurchargeDetails ()
                                                                          .getReductionOrSurcharge ())
      {
        final Ebi40ReductionAndSurchargeType aRS = aItem.getValue ();
        BigDecimal aAmount = aRS.getAmount ();
        if (aAmount == null && aRS.getBaseAmount () != null && aRS.getPercentage () != null)
        {
          // Amount is optional in 4.0: calculate it from base amount and percentage
          aAmount = aRS.getBaseAmount ().multiply (aRS.getPercentage ()).divide (HUNDRED);
        }
        if (aAmount != null)
          aSum = _isReduction (aItem) ? aSum.subtract (aAmount) : aSum.add (aAmount);
      }
    return aSum.setScale (2, RoundingMode.HALF_UP);
  }

  @NonNull
  private static Ebi41OtherTaxType _convertOtherTax (@NonNull final Ebi40OtherTaxType aSrc)
  {
    final Ebi41OtherTaxType aDst = new Ebi41OtherTaxType ();
    aDst.setComment (aSrc.getComment ());
    aDst.setAmount (aSrc.getAmount ());
    return aDst;
  }

  /**
   * 4.0 <code>VAT</code> is a choice of <code>TaxExemption</code> or a list of <code>Item</code>,
   * 4.1 <code>VAT</code> is a list of <code>VATItem</code> that each contain either
   * <code>TaxExemption</code> or <code>VATRate</code>. A 4.0 tax exemption therefore becomes a
   * single <code>VATItem</code> with calculated taxed amount and VAT amount 0, each 4.0
   * <code>Item</code> becomes a <code>VATItem</code>.
   */
  @Nullable
  private Ebi41TaxType _convertTax (@NonNull final Ebi40InvoiceType aSrcInvoice, @NonNull final String sPath)
  {
    final Ebi40TaxType aSrc = aSrcInvoice.getTax ();
    if (aSrc == null)
      return null;
    final Ebi41TaxType aDst = new Ebi41TaxType ();
    final Ebi40VATType aSrcVAT = aSrc.getVAT ();
    if (aSrcVAT != null)
    {
      final Ebi41VATType aDstVAT = new Ebi41VATType ();
      if (aSrcVAT.getTaxExemption () != null)
      {
        // The 4.0 TaxExemption string becomes the TaxExemption of a VATItem (without
        // TaxExemptionCode)
        final Ebi41TaxExemptionType aTaxExemption = new Ebi41TaxExemptionType ();
        aTaxExemption.setValue (aSrcVAT.getTaxExemption ());

        // TaxedAmount is mandatory in 4.1 but not present in 4.0: calculated, reported as warning
        final BigDecimal aTaxedAmount = _getTaxExemptTaxedAmount (aSrcInvoice);
        final Ebi41VATItemType aVATItem = new Ebi41VATItemType ();
        aVATItem.setTaxedAmount (aTaxedAmount);
        aVATItem.setTaxExemption (aTaxExemption);
        // Defined by the 4.1 specification: in case of TaxExemption the VAT amount is always 0
        aVATItem.setAmount (BigDecimal.ZERO.setScale (2));
        aDstVAT.addVATItem (aVATItem);
        m_aCtx.addWarning (sPath + "/VAT/TaxExemption",
                           "The taxed amount " +
                                                         aTaxedAmount.toPlainString () +
                                                         " of the tax exemption was calculated from the line item amounts and the reductions and surcharges on document level");
      }
      // 4.0 Item was renamed to VATItem in 4.1
      for (final Ebi40ItemType aItem : aSrcVAT.getItem ())
      {
        final Ebi41VATItemType aVATItem = new Ebi41VATItemType ();
        aVATItem.setTaxedAmount (aItem.getTaxedAmount ());
        // 4.0 TaxRate was renamed to VATRate in 4.1
        aVATItem.setVATRate (_convertVATRate (aItem.getTaxRate ()));
        aVATItem.setAmount (aItem.getAmount ());
        aDstVAT.addVATItem (aVATItem);
      }
      aDst.setVAT (aDstVAT);
    }
    for (final Ebi40OtherTaxType aItem : aSrc.getOtherTax ())
      aDst.addOtherTax (_convertOtherTax (aItem));
    aDst.setTaxExtension (_convertTaxExtension (aSrc.getTaxExtension (), sPath + "/TaxExtension"));
    return aDst;
  }

  /**
   * The 4.0 type <code>BankCodeCType</code> was renamed to <code>BankCodeType</code> in 4.1. The
   * required <code>BankCodeType</code> attribute is mapped by its country code value; an unsupported
   * value is an error.
   */
  @Nullable
  private Ebi41BankCodeType _convertBankCode (@Nullable final Ebi40BankCodeCType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41BankCodeType aDst = new Ebi41BankCodeType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setBankCodeType (_getEnum (aSrc.getBankCodeType () == null ? null : aSrc.getBankCodeType ().value (),
                                    Ebi41CountryCodeType::fromValue,
                                    sPath + "/@BankCodeType",
                                    true));
    return aDst;
  }

  /**
   * ebInterface 4.1 corrected the erroneous regular expression of <code>BICType</code> (4.0 also
   * allowed spaces and <code>|</code>). A BIC that does not match the corrected pattern is removed
   * with a warning.
   */
  @NonNull
  private Ebi41AccountType _convertAccount (@NonNull final Ebi40AccountType aSrc, @NonNull final String sPath)
  {
    final Ebi41AccountType aDst = new Ebi41AccountType ();
    aDst.setBankName (aSrc.getBankName ());
    aDst.setBankCode (_convertBankCode (aSrc.getBankCode (), sPath + "/BankCode"));
    final String sBIC = aSrc.getBIC ();
    if (sBIC != null)
    {
      // BICType pattern was corrected in 4.1: drop values that are invalid now
      if (PATTERN_BIC.matcher (sBIC).matches ())
        aDst.setBIC (sBIC);
      else
        m_aCtx.addWarning (sPath + "/BIC",
                           "The BIC '" + sBIC + "' is invalid in " + TARGET_VERSION + " and was removed");
    }
    aDst.setBankAccountNr (aSrc.getBankAccountNr ());
    aDst.setIBAN (aSrc.getIBAN ());
    aDst.setBankAccountOwner (aSrc.getBankAccountOwner ());
    return aDst;
  }

  /**
   * The <code>CheckSum</code> pattern changed from <code>[0-9 | X]{1}</code> in 4.0 to
   * <code>([0-9]{1,4}|X)</code> in 4.1. A check sum that does not match the new pattern (a space or
   * <code>|</code>) is removed with a warning. The payment reference itself changed from 12 digits
   * to a string of up to 35 characters, which is a relaxation.
   */
  @Nullable
  private Ebi41PaymentReferenceType _convertPaymentReference (@Nullable final Ebi40PaymentReferenceType aSrc,
                                                              @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41PaymentReferenceType aDst = new Ebi41PaymentReferenceType ();
    aDst.setValue (aSrc.getValue ());
    final String sCheckSum = aSrc.getCheckSum ();
    if (sCheckSum != null)
    {
      // CheckSumType pattern changed in 4.1: drop values that are invalid now
      if (PATTERN_CHECKSUM.matcher (sCheckSum).matches ())
        aDst.setCheckSum (sCheckSum);
      else
        m_aCtx.addWarning (sPath + "/@CheckSum",
                           "The check sum '" + sCheckSum + "' is invalid in " + TARGET_VERSION + " and was removed");
    }
    return aDst;
  }

  /**
   * 4.0 selects the payment method with <code>xsi:type</code> on <code>PaymentMethod</code>, 4.1
   * uses a choice of child elements instead ("Instead of xsi:type the complexType PaymentMethod now
   * uses xs:choice"). The bank data of <code>UniversalBankTransactionType</code> and the
   * <code>ConsolidatorPayable</code> attribute move into the new
   * <code>UniversalBankTransaction</code> element, and <code>PaymentMethodExtension</code> moves
   * after it (the order is handled by JAXB). A payment method without a known
   * <code>xsi:type</code> cannot be represented in 4.1 and is removed with a warning.
   */
  @Nullable
  private Ebi41PaymentMethodType _convertPaymentMethod (@Nullable final Ebi40PaymentMethodType aSrc,
                                                        @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;

    final Ebi41PaymentMethodType aDst = new Ebi41PaymentMethodType ();
    // The 4.0 xsi:type becomes the matching choice element of 4.1
    if (aSrc instanceof Ebi40NoPaymentType)
      aDst.setNoPayment (new Ebi41NoPaymentType ());
    else
      if (aSrc instanceof Ebi40DirectDebitType)
        aDst.setDirectDebit (new Ebi41DirectDebitType ());
      else
        if (aSrc instanceof final Ebi40UniversalBankTransactionType aSrcUBT)
        {
          // BeneficiaryAccount, PaymentReference and ConsolidatorPayable are wrapped in the new
          // UniversalBankTransaction element
          final Ebi41UniversalBankTransactionType aDstUBT = new Ebi41UniversalBankTransactionType ();
          int nIndex = 0;
          for (final Ebi40AccountType aItem : aSrcUBT.getBeneficiaryAccount ())
          {
            aDstUBT.addBeneficiaryAccount (_convertAccount (aItem,
                                                            EbInterfaceUpgradeContext.getPath (sPath,
                                                                                               "BeneficiaryAccount",
                                                                                               nIndex)));
            nIndex++;
          }
          aDstUBT.setPaymentReference (_convertPaymentReference (aSrcUBT.getPaymentReference (),
                                                                 sPath + "/PaymentReference"));
          // Attribute moved from PaymentMethod to UniversalBankTransaction
          aDstUBT.setConsolidatorPayable (aSrcUBT.isConsolidatorPayable ());
          aDst.setUniversalBankTransaction (aDstUBT);
        }
        else
        {
          // No or an unknown xsi:type: 4.1 requires one of the choice elements and 4.0 gives no
          // indication of the payment means, so the optional payment method is removed
          m_aCtx.addWarning (sPath,
                             "The payment method has no payment type (xsi:type), which is required in " +
                                    TARGET_VERSION +
                                    ". The payment method was removed.");
          return null;
        }
    aDst.setComment (aSrc.getComment ());
    aDst.setPaymentMethodExtension (_convertPaymentMethodExtension (aSrc.getPaymentMethodExtension (),
                                                                    sPath + "/PaymentMethodExtension"));
    return aDst;
  }

  @NonNull
  private static Ebi41DiscountType _convertDiscount (@NonNull final Ebi40DiscountType aSrc)
  {
    final Ebi41DiscountType aDst = new Ebi41DiscountType ();
    aDst.setPaymentDate (aSrc.getPaymentDate ());
    aDst.setBaseAmount (aSrc.getBaseAmount ());
    aDst.setPercentage (aSrc.getPercentage ());
    aDst.setAmount (aSrc.getAmount ());
    return aDst;
  }

  @Nullable
  private Ebi41PaymentConditionsType _convertPaymentConditions (@Nullable final Ebi40PaymentConditionsType aSrc,
                                                                @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41PaymentConditionsType aDst = new Ebi41PaymentConditionsType ();
    aDst.setDueDate (aSrc.getDueDate ());
    for (final Ebi40DiscountType aItem : aSrc.getDiscount ())
      aDst.addDiscount (_convertDiscount (aItem));
    aDst.setMinimumPayment (aSrc.getMinimumPayment ());
    aDst.setComment (aSrc.getComment ());
    aDst.setPaymentConditionsExtension (_convertPaymentConditionsExtension (aSrc.getPaymentConditionsExtension (),
                                                                            sPath + "/PaymentConditionsExtension"));
    return aDst;
  }

  @Nullable
  private Ebi41PresentationDetailsType _convertPresentationDetails (@Nullable final Ebi40PresentationDetailsType aSrc,
                                                                    @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi41PresentationDetailsType aDst = new Ebi41PresentationDetailsType ();
    aDst.setURL (aSrc.getURL ());
    aDst.setLogoURL (aSrc.getLogoURL ());
    aDst.setLayoutID (aSrc.getLayoutID ());
    aDst.setSuppressZero (aSrc.isSuppressZero ());
    aDst.setPresentationDetailsExtension (_convertPresentationDetailsExtension (aSrc.getPresentationDetailsExtension (),
                                                                                sPath + "/PresentationDetailsExtension"));
    return aDst;
  }

  /**
   * ebInterface 4.1 replaced the attribute <code>CancelledOriginalDocument</code> (invoice number
   * only) with the element <code>CancelledOriginalDocument</code>, which also requires the invoice
   * date of the cancelled document. 4.0 has no such date and the specification defines no default,
   * so the date provided by the caller is used. Without such a date
   * {@link EbInterfaceUpgrader#DEFAULT_CANCELLED_ORIGINAL_DOCUMENT_DATE} is used and a warning is
   * reported.
   */
  @NonNull
  private Ebi41CancelledOriginalDocumentType _convertCancelledOriginalDocument (@NonNull final String sInvoiceNumber,
                                                                                @NonNull final String sPath)
  {
    final Ebi41CancelledOriginalDocumentType aDst = new Ebi41CancelledOriginalDocumentType ();
    // The attribute value becomes the InvoiceNumber child element
    aDst.setInvoiceNumber (sInvoiceNumber);
    // InvoiceDate is mandatory in 4.1 and not contained in 4.0: taken from the caller
    LocalDate aDate = m_aCtx.getCancelledOriginalDocumentDate ();
    if (aDate == null)
    {
      aDate = EbInterfaceUpgrader.DEFAULT_CANCELLED_ORIGINAL_DOCUMENT_DATE;
      m_aCtx.addWarning (sPath,
                         TARGET_VERSION +
                                " requires the invoice date of the cancelled original document '" +
                                sInvoiceNumber +
                                "', which is not contained in the source document. The placeholder date " +
                                aDate +
                                " was used instead. Provide the real date via EbInterfaceUpgrader.setCancelledOriginalDocumentDate.");
    }
    aDst.setInvoiceDate (XMLOffsetDate.of (aDate));
    return aDst;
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
  Ebi41InvoiceType convert (@NonNull final Ebi40InvoiceType aSrc)
  {
    final String sPath = "Invoice";
    final Ebi41InvoiceType aDst = new Ebi41InvoiceType ();

    // Any change of the signed content invalidates the signature, so it is not copied
    if (aSrc.getSignature () != null)
      m_aCtx.addWarning (sPath + "/Signature", "The XML signature was removed, because it is invalid after the upgrade");

    aDst.setInvoiceNumber (aSrc.getInvoiceNumber ());
    aDst.setInvoiceDate (aSrc.getInvoiceDate ());
    // The 4.0 attribute CancelledOriginalDocument became an element in 4.1
    if (aSrc.getCancelledOriginalDocument () != null)
      aDst.setCancelledOriginalDocument (_convertCancelledOriginalDocument (aSrc.getCancelledOriginalDocument (),
                                                                            sPath + "/@CancelledOriginalDocument"));
    aDst.setDelivery (_convertDelivery (aSrc.getDelivery (), sPath + "/Delivery"));
    aDst.setBiller (_convertBiller (aSrc.getBiller (), sPath + "/Biller"));
    aDst.setInvoiceRecipient (_convertInvoiceRecipient (aSrc.getInvoiceRecipient (), sPath + "/InvoiceRecipient"));
    aDst.setOrderingParty (_convertOrderingParty (aSrc.getOrderingParty (), sPath + "/OrderingParty"));

    // The invoice level tax exemption of 4.0 is needed to convert the VAT rate 0 of the line
    // items into a line level TaxExemption
    final String sInvoiceTaxExemption = aSrc.getTax () != null && aSrc.getTax ().getVAT () != null ? aSrc.getTax ()
                                                                                                         .getVAT ()
                                                                                                         .getTaxExemption ()
                                                                                                   : null;
    aDst.setDetails (_convertDetails (aSrc.getDetails (), sPath + "/Details", sInvoiceTaxExemption));
    aDst.setReductionAndSurchargeDetails (_convertReductionAndSurchargeDetails (aSrc.getReductionAndSurchargeDetails (),
                                                                                sPath + "/ReductionAndSurchargeDetails"));
    aDst.setTax (_convertTax (aSrc, sPath + "/Tax"));
    aDst.setTotalGrossAmount (aSrc.getTotalGrossAmount ());
    // PayableAmount is new and mandatory in 4.1. Without BelowTheLineItems (which do not exist
    // in 4.0) the 4.1 specification defines it as TotalGrossAmount
    aDst.setPayableAmount (aSrc.getTotalGrossAmount ());
    aDst.setPaymentMethod (_convertPaymentMethod (aSrc.getPaymentMethod (), sPath + "/PaymentMethod"));
    aDst.setPaymentConditions (_convertPaymentConditions (aSrc.getPaymentConditions (), sPath + "/PaymentConditions"));
    aDst.setPresentationDetails (_convertPresentationDetails (aSrc.getPresentationDetails (),
                                                              sPath + "/PresentationDetails"));
    aDst.setInvoiceRootExtension (_convertInvoiceRootExtension (aSrc.getInvoiceRootExtension (),
                                                                sPath + "/InvoiceRootExtension"));

    aDst.setGeneratingSystem (aSrc.getGeneratingSystem ());
    aDst.setDocumentType (_getEnum (aSrc.getDocumentType () == null ? null : aSrc.getDocumentType ().value (),
                                    Ebi41DocumentTypeType::fromValue,
                                    sPath + "/@DocumentType",
                                    true));
    aDst.setInvoiceCurrency (_getEnum (aSrc.getInvoiceCurrency () == null ? null : aSrc.getInvoiceCurrency ().value (),
                                       Ebi41CurrencyType::fromValue,
                                       sPath + "/@InvoiceCurrency",
                                       true));
    aDst.setManualProcessing (aSrc.isManualProcessing ());
    aDst.setDocumentTitle (aSrc.getDocumentTitle ());
    // 4.1 removed the empty string from the language code list: such a value is removed with a
    // warning
    aDst.setLanguage (_getEnum (aSrc.getLanguage () == null ? null : aSrc.getLanguage ().value (),
                                Ebi41LanguageType::fromValue,
                                sPath + "/@Language",
                                false));

    // Elements of earlier versions that are only added as Custom extension by the last step move
    // along to the new object
    m_aCtx.transferCarryOver (aSrc, aDst);
    return aDst;
  }
}
