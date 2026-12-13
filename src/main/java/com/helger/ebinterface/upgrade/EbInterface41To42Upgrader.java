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

import javax.xml.namespace.QName;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.w3c.dom.Element;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.ebinterface.v41.Ebi41AbstractPartyType;
import com.helger.ebinterface.v41.Ebi41AccountType;
import com.helger.ebinterface.v41.Ebi41AdditionalInformationType;
import com.helger.ebinterface.v41.Ebi41AddressIdentifierType;
import com.helger.ebinterface.v41.Ebi41AddressType;
import com.helger.ebinterface.v41.Ebi41ArticleNumberType;
import com.helger.ebinterface.v41.Ebi41BankCodeType;
import com.helger.ebinterface.v41.Ebi41BelowTheLineItemType;
import com.helger.ebinterface.v41.Ebi41BillerType;
import com.helger.ebinterface.v41.Ebi41CancelledOriginalDocumentType;
import com.helger.ebinterface.v41.Ebi41ClassificationType;
import com.helger.ebinterface.v41.Ebi41CountryType;
import com.helger.ebinterface.v41.Ebi41DeliveryType;
import com.helger.ebinterface.v41.Ebi41DetailsType;
import com.helger.ebinterface.v41.Ebi41DiscountType;
import com.helger.ebinterface.v41.Ebi41FurtherIdentificationType;
import com.helger.ebinterface.v41.Ebi41InvoiceRecipientType;
import com.helger.ebinterface.v41.Ebi41InvoiceType;
import com.helger.ebinterface.v41.Ebi41ItemListType;
import com.helger.ebinterface.v41.Ebi41ListLineItemType;
import com.helger.ebinterface.v41.Ebi41OrderReferenceDetailType;
import com.helger.ebinterface.v41.Ebi41OrderReferenceType;
import com.helger.ebinterface.v41.Ebi41OrderingPartyType;
import com.helger.ebinterface.v41.Ebi41OtherTaxType;
import com.helger.ebinterface.v41.Ebi41OtherVATableTaxBaseType;
import com.helger.ebinterface.v41.Ebi41OtherVATableTaxType;
import com.helger.ebinterface.v41.Ebi41PaymentConditionsType;
import com.helger.ebinterface.v41.Ebi41PaymentMethodType;
import com.helger.ebinterface.v41.Ebi41PaymentReferenceType;
import com.helger.ebinterface.v41.Ebi41PeriodType;
import com.helger.ebinterface.v41.Ebi41PresentationDetailsType;
import com.helger.ebinterface.v41.Ebi41ReasonType;
import com.helger.ebinterface.v41.Ebi41ReductionAndSurchargeBaseType;
import com.helger.ebinterface.v41.Ebi41ReductionAndSurchargeDetailsType;
import com.helger.ebinterface.v41.Ebi41ReductionAndSurchargeListLineItemDetailsType;
import com.helger.ebinterface.v41.Ebi41ReductionAndSurchargeType;
import com.helger.ebinterface.v41.Ebi41RelatedDocumentType;
import com.helger.ebinterface.v41.Ebi41SEPADirectDebitType;
import com.helger.ebinterface.v41.Ebi41TaxExemptionType;
import com.helger.ebinterface.v41.Ebi41TaxType;
import com.helger.ebinterface.v41.Ebi41UnitPriceType;
import com.helger.ebinterface.v41.Ebi41UnitType;
import com.helger.ebinterface.v41.Ebi41UniversalBankTransactionType;
import com.helger.ebinterface.v41.Ebi41VATItemType;
import com.helger.ebinterface.v41.Ebi41VATRateType;
import com.helger.ebinterface.v41.Ebi41VATType;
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
import com.helger.ebinterface.v42.Ebi42AbstractPartyType;
import com.helger.ebinterface.v42.Ebi42AccountType;
import com.helger.ebinterface.v42.Ebi42AdditionalInformationType;
import com.helger.ebinterface.v42.Ebi42AddressIdentifierType;
import com.helger.ebinterface.v42.Ebi42AddressIdentifierTypeType;
import com.helger.ebinterface.v42.Ebi42AddressType;
import com.helger.ebinterface.v42.Ebi42ArticleNumberType;
import com.helger.ebinterface.v42.Ebi42ArticleNumberTypeType;
import com.helger.ebinterface.v42.Ebi42BankCodeType;
import com.helger.ebinterface.v42.Ebi42BelowTheLineItemType;
import com.helger.ebinterface.v42.Ebi42BillerType;
import com.helger.ebinterface.v42.Ebi42CancelledOriginalDocumentType;
import com.helger.ebinterface.v42.Ebi42ClassificationType;
import com.helger.ebinterface.v42.Ebi42CountryType;
import com.helger.ebinterface.v42.Ebi42DeliveryType;
import com.helger.ebinterface.v42.Ebi42DetailsType;
import com.helger.ebinterface.v42.Ebi42DirectDebitType;
import com.helger.ebinterface.v42.Ebi42DiscountType;
import com.helger.ebinterface.v42.Ebi42DocumentTypeType;
import com.helger.ebinterface.v42.Ebi42FurtherIdentificationType;
import com.helger.ebinterface.v42.Ebi42InvoiceRecipientType;
import com.helger.ebinterface.v42.Ebi42InvoiceType;
import com.helger.ebinterface.v42.Ebi42ItemListType;
import com.helger.ebinterface.v42.Ebi42ListLineItemType;
import com.helger.ebinterface.v42.Ebi42NoPaymentType;
import com.helger.ebinterface.v42.Ebi42OrderReferenceDetailType;
import com.helger.ebinterface.v42.Ebi42OrderReferenceType;
import com.helger.ebinterface.v42.Ebi42OrderingPartyType;
import com.helger.ebinterface.v42.Ebi42OtherTaxType;
import com.helger.ebinterface.v42.Ebi42OtherVATableTaxBaseType;
import com.helger.ebinterface.v42.Ebi42OtherVATableTaxType;
import com.helger.ebinterface.v42.Ebi42PaymentConditionsType;
import com.helger.ebinterface.v42.Ebi42PaymentMethodType;
import com.helger.ebinterface.v42.Ebi42PaymentReferenceType;
import com.helger.ebinterface.v42.Ebi42PeriodType;
import com.helger.ebinterface.v42.Ebi42PresentationDetailsType;
import com.helger.ebinterface.v42.Ebi42ReasonType;
import com.helger.ebinterface.v42.Ebi42ReductionAndSurchargeBaseType;
import com.helger.ebinterface.v42.Ebi42ReductionAndSurchargeDetailsType;
import com.helger.ebinterface.v42.Ebi42ReductionAndSurchargeListLineItemDetailsType;
import com.helger.ebinterface.v42.Ebi42ReductionAndSurchargeType;
import com.helger.ebinterface.v42.Ebi42RelatedDocumentType;
import com.helger.ebinterface.v42.Ebi42SEPADirectDebitType;
import com.helger.ebinterface.v42.Ebi42SEPADirectDebitTypeType;
import com.helger.ebinterface.v42.Ebi42TaxExemptionType;
import com.helger.ebinterface.v42.Ebi42TaxType;
import com.helger.ebinterface.v42.Ebi42UnitPriceType;
import com.helger.ebinterface.v42.Ebi42UnitType;
import com.helger.ebinterface.v42.Ebi42UniversalBankTransactionType;
import com.helger.ebinterface.v42.Ebi42VATItemType;
import com.helger.ebinterface.v42.Ebi42VATRateType;
import com.helger.ebinterface.v42.Ebi42VATType;
import com.helger.ebinterface.v42.ObjectFactory;
import com.helger.ebinterface.v42.extensions.Ebi42BillerExtensionType;
import com.helger.ebinterface.v42.extensions.Ebi42CustomType;
import com.helger.ebinterface.v42.extensions.Ebi42DeliveryExtensionType;
import com.helger.ebinterface.v42.extensions.Ebi42InvoiceRecipientExtensionType;
import com.helger.ebinterface.v42.extensions.Ebi42InvoiceRootExtensionType;
import com.helger.ebinterface.v42.extensions.Ebi42ListLineItemExtensionType;
import com.helger.ebinterface.v42.extensions.Ebi42OrderingPartyExtensionType;
import com.helger.ebinterface.v42.extensions.Ebi42PaymentConditionsExtensionType;
import com.helger.ebinterface.v42.extensions.Ebi42PaymentMethodExtensionType;
import com.helger.ebinterface.v42.extensions.Ebi42PresentationDetailsExtensionType;
import com.helger.ebinterface.v42.extensions.Ebi42ReductionAndSurchargeDetailsExtensionType;
import com.helger.ebinterface.v42.extensions.Ebi42TaxExtensionType;

import jakarta.xml.bind.JAXBElement;

/**
 * Upgrade step from ebInterface 4.1 to 4.2.<br>
 * Note: the classes of the "sv" extension namespace have the same simple names as the classes of
 * the "ext" extension namespace. The "ext" classes are imported, the less frequently used "sv"
 * classes are referenced with their fully qualified names.
 *
 * @author Philip Helger
 * @since 8.2.0
 */
@NotThreadSafe
final class EbInterface41To42Upgrader
{
  private static final String TARGET_VERSION = "ebInterface 4.2";

  private final EbInterfaceUpgradeContext m_aCtx;
  private final ObjectFactory m_aOF = new ObjectFactory ();

  EbInterface41To42Upgrader (@NonNull final EbInterfaceUpgradeContext aCtx)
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
   *        The path of the source element or attribute.
   * @param bRequired
   *        <code>true</code> if the target value is required (error) or optional (warning)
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
  private Ebi42CustomType _convertCustom (@Nullable final Ebi41CustomType aSrc, @NonNull final String sPath)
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
    final Ebi42CustomType aDst = new Ebi42CustomType ();
    aDst.setAny (aElement);
    return aDst;
  }

  @Nullable
  private Ebi42BillerExtensionType _convertBillerExtension (@Nullable final Ebi41BillerExtensionType aSrc,
                                                            @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42BillerExtensionType aDst = new Ebi42BillerExtensionType ();
    final com.helger.ebinterface.v41.extensions.sv.Ebi41BillerExtensionType aSrcSV = aSrc.getBillerExtension ();
    if (aSrcSV != null)
    {
      final com.helger.ebinterface.v42.extensions.sv.Ebi42BillerExtensionType aDstSV = new com.helger.ebinterface.v42.extensions.sv.Ebi42BillerExtensionType ();
      aDstSV.setBillersContractPartnerNumber (aSrcSV.getBillersContractPartnerNumber ());
      aDst.setBillerExtension (aDstSV);
    }
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi42DeliveryExtensionType _convertDeliveryExtension (@Nullable final Ebi41DeliveryExtensionType aSrc,
                                                                @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42DeliveryExtensionType aDst = new Ebi42DeliveryExtensionType ();
    if (aSrc.getDeliveryExtension () != null)
      aDst.setDeliveryExtension (new com.helger.ebinterface.v42.extensions.sv.Ebi42DeliveryExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi42InvoiceRecipientExtensionType _convertInvoiceRecipientExtension (@Nullable final Ebi41InvoiceRecipientExtensionType aSrc,
                                                                                @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42InvoiceRecipientExtensionType aDst = new Ebi42InvoiceRecipientExtensionType ();
    if (aSrc.getInvoiceRecipientExtension () != null)
      aDst.setInvoiceRecipientExtension (new com.helger.ebinterface.v42.extensions.sv.Ebi42InvoiceRecipientExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi42InvoiceRootExtensionType _convertInvoiceRootExtension (@Nullable final Ebi41InvoiceRootExtensionType aSrc,
                                                                      @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42InvoiceRootExtensionType aDst = new Ebi42InvoiceRootExtensionType ();
    if (aSrc.getInvoiceRootExtension () != null)
      aDst.setInvoiceRootExtension (new com.helger.ebinterface.v42.extensions.sv.Ebi42InvoiceRootExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi42ListLineItemExtensionType _convertListLineItemExtension (@Nullable final Ebi41ListLineItemExtensionType aSrc,
                                                                        @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42ListLineItemExtensionType aDst = new Ebi42ListLineItemExtensionType ();
    final com.helger.ebinterface.v41.extensions.sv.Ebi41ListLineItemExtensionType aSrcSV = aSrc.getListLineItemExtension ();
    if (aSrcSV != null)
    {
      final com.helger.ebinterface.v42.extensions.sv.Ebi42ListLineItemExtensionType aDstSV = new com.helger.ebinterface.v42.extensions.sv.Ebi42ListLineItemExtensionType ();
      aDstSV.setBeneficiarySocialInsuranceNumber (aSrcSV.getBeneficiarySocialInsuranceNumber ());
      aDst.setListLineItemExtension (aDstSV);
    }
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi42OrderingPartyExtensionType _convertOrderingPartyExtension (@Nullable final Ebi41OrderingPartyExtensionType aSrc,
                                                                          @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42OrderingPartyExtensionType aDst = new Ebi42OrderingPartyExtensionType ();
    if (aSrc.getOrderingPartyExtension () != null)
      aDst.setOrderingPartyExtension (new com.helger.ebinterface.v42.extensions.sv.Ebi42OrderingPartyExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi42PaymentConditionsExtensionType _convertPaymentConditionsExtension (@Nullable final Ebi41PaymentConditionsExtensionType aSrc,
                                                                                  @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42PaymentConditionsExtensionType aDst = new Ebi42PaymentConditionsExtensionType ();
    if (aSrc.getPaymentConditionsExtension () != null)
      aDst.setPaymentConditionsExtension (new com.helger.ebinterface.v42.extensions.sv.Ebi42PaymentConditionsExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi42PaymentMethodExtensionType _convertPaymentMethodExtension (@Nullable final Ebi41PaymentMethodExtensionType aSrc,
                                                                          @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42PaymentMethodExtensionType aDst = new Ebi42PaymentMethodExtensionType ();
    if (aSrc.getPaymentMethodExtension () != null)
      aDst.setPaymentMethodExtension (new com.helger.ebinterface.v42.extensions.sv.Ebi42PaymentMethodExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi42PresentationDetailsExtensionType _convertPresentationDetailsExtension (@Nullable final Ebi41PresentationDetailsExtensionType aSrc,
                                                                                      @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42PresentationDetailsExtensionType aDst = new Ebi42PresentationDetailsExtensionType ();
    if (aSrc.getPresentationDetailsExtension () != null)
      aDst.setPresentationDetailsExtension (new com.helger.ebinterface.v42.extensions.sv.Ebi42PresentationDetailsExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi42ReductionAndSurchargeDetailsExtensionType _convertReductionAndSurchargeDetailsExtension (@Nullable final Ebi41ReductionAndSurchargeDetailsExtensionType aSrc,
                                                                                                        @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42ReductionAndSurchargeDetailsExtensionType aDst = new Ebi42ReductionAndSurchargeDetailsExtensionType ();
    if (aSrc.getReductionAndSurchargeDetailsExtension () != null)
      aDst.setReductionAndSurchargeDetailsExtension (new com.helger.ebinterface.v42.extensions.sv.Ebi42ReductionAndSurchargeDetailsExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi42TaxExtensionType _convertTaxExtension (@Nullable final Ebi41TaxExtensionType aSrc,
                                                      @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42TaxExtensionType aDst = new Ebi42TaxExtensionType ();
    if (aSrc.getTaxExtension () != null)
      aDst.setTaxExtension (new com.helger.ebinterface.v42.extensions.sv.Ebi42TaxExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @NonNull
  private Ebi42AddressIdentifierType _convertAddressIdentifier (@NonNull final Ebi41AddressIdentifierType aSrc,
                                                                @NonNull final String sPath)
  {
    final Ebi42AddressIdentifierType aDst = new Ebi42AddressIdentifierType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setAddressIdentifierType (_getEnum (aSrc.getAddressIdentifierType () == null ? null
                                                                                      : aSrc.getAddressIdentifierType ()
                                                                                            .value (),
                                             Ebi42AddressIdentifierTypeType::fromValue,
                                             sPath + "/@AddressIdentifierType",
                                             false));
    return aDst;
  }

  /**
   * In 4.2 <code>Country</code> changed from a mixed type to simple content, and the country code
   * list enumeration was replaced by a string of length 2. All 4.1 values remain valid.
   */
  @Nullable
  private static Ebi42CountryType _convertCountry (@Nullable final Ebi41CountryType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi42CountryType aDst = new Ebi42CountryType ();
    // Mixed content in 4.1 became simple content in 4.2
    aDst.setValue (aSrc.getContent ());
    // Enumeration in 4.1, string of length 2 in 4.2
    aDst.setCountryCode (aSrc.getCountryCode () == null ? null : aSrc.getCountryCode ().value ());
    return aDst;
  }

  @Nullable
  private Ebi42AddressType _convertAddress (@Nullable final Ebi41AddressType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42AddressType aDst = new Ebi42AddressType ();
    int nIndex = 0;
    for (final Ebi41AddressIdentifierType aItem : aSrc.getAddressIdentifier ())
    {
      aDst.addAddressIdentifier (_convertAddressIdentifier (aItem,
                                                            EbInterfaceUpgradeContext.getPath (sPath,
                                                                                               "AddressIdentifier",
                                                                                               nIndex)));
      nIndex++;
    }
    aDst.setSalutation (aSrc.getSalutation ());
    aDst.setName (aSrc.getName ());
    aDst.setStreet (aSrc.getStreet ());
    aDst.setPOBox (aSrc.getPOBox ());
    aDst.setTown (aSrc.getTown ());
    aDst.setZIP (aSrc.getZIP ());
    aDst.setCountry (_convertCountry (aSrc.getCountry ()));
    aDst.setPhone (aSrc.getPhone ());
    aDst.setEmail (aSrc.getEmail ());
    aDst.setContact (aSrc.getContact ());
    aDst.getAddressExtension ().addAll (aSrc.getAddressExtension ());
    return aDst;
  }

  @Nullable
  private static Ebi42OrderReferenceType _convertOrderReference (@Nullable final Ebi41OrderReferenceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi42OrderReferenceType aDst;
    if (aSrc instanceof final Ebi41OrderReferenceDetailType aSrcDetail)
    {
      // Derived type, either declared or used via xsi:type
      final Ebi42OrderReferenceDetailType aDstDetail = new Ebi42OrderReferenceDetailType ();
      aDstDetail.setOrderPositionNumber (aSrcDetail.getOrderPositionNumber ());
      aDst = aDstDetail;
    }
    else
      aDst = new Ebi42OrderReferenceType ();
    aDst.setOrderID (aSrc.getOrderID ());
    aDst.setReferenceDate (aSrc.getReferenceDate ());
    aDst.setDescription (aSrc.getDescription ());
    return aDst;
  }

  @Nullable
  private static Ebi42OrderReferenceDetailType _convertOrderReferenceDetail (@Nullable final Ebi41OrderReferenceDetailType aSrc)
  {
    return (Ebi42OrderReferenceDetailType) _convertOrderReference (aSrc);
  }

  @NonNull
  private static Ebi42FurtherIdentificationType _convertFurtherIdentification (@NonNull final Ebi41FurtherIdentificationType aSrc)
  {
    final Ebi42FurtherIdentificationType aDst = new Ebi42FurtherIdentificationType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setIdentificationType (aSrc.getIdentificationType ());
    return aDst;
  }

  private void _convertAbstractParty (@NonNull final Ebi41AbstractPartyType aSrc,
                                      @NonNull final Ebi42AbstractPartyType aDst,
                                      @NonNull final String sPath)
  {
    aDst.setVATIdentificationNumber (aSrc.getVATIdentificationNumber ());
    for (final Ebi41FurtherIdentificationType aItem : aSrc.getFurtherIdentification ())
      aDst.addFurtherIdentification (_convertFurtherIdentification (aItem));
    aDst.setOrderReference (_convertOrderReference (aSrc.getOrderReference ()));
    aDst.setAddress (_convertAddress (aSrc.getAddress (), sPath + "/Address"));
  }

  @Nullable
  private Ebi42BillerType _convertBiller (@Nullable final Ebi41BillerType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42BillerType aDst = new Ebi42BillerType ();
    _convertAbstractParty (aSrc, aDst, sPath);
    aDst.setInvoiceRecipientsBillerID (aSrc.getInvoiceRecipientsBillerID ());
    aDst.setBillerExtension (_convertBillerExtension (aSrc.getBillerExtension (), sPath + "/BillerExtension"));
    return aDst;
  }

  @Nullable
  private Ebi42InvoiceRecipientType _convertInvoiceRecipient (@Nullable final Ebi41InvoiceRecipientType aSrc,
                                                              @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42InvoiceRecipientType aDst = new Ebi42InvoiceRecipientType ();
    _convertAbstractParty (aSrc, aDst, sPath);
    aDst.setBillersInvoiceRecipientID (aSrc.getBillersInvoiceRecipientID ());
    aDst.setAccountingArea (aSrc.getAccountingArea ());
    aDst.setSubOrganizationID (aSrc.getSubOrganizationID ());
    aDst.setInvoiceRecipientExtension (_convertInvoiceRecipientExtension (aSrc.getInvoiceRecipientExtension (),
                                                                          sPath + "/InvoiceRecipientExtension"));
    return aDst;
  }

  @Nullable
  private Ebi42OrderingPartyType _convertOrderingParty (@Nullable final Ebi41OrderingPartyType aSrc,
                                                        @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42OrderingPartyType aDst = new Ebi42OrderingPartyType ();
    _convertAbstractParty (aSrc, aDst, sPath);
    aDst.setBillersOrderingPartyID (aSrc.getBillersOrderingPartyID ());
    aDst.setOrderingPartyExtension (_convertOrderingPartyExtension (aSrc.getOrderingPartyExtension (),
                                                                    sPath + "/OrderingPartyExtension"));
    return aDst;
  }

  @NonNull
  private Ebi42CancelledOriginalDocumentType _convertCancelledOriginalDocument (@NonNull final Ebi41CancelledOriginalDocumentType aSrc,
                                                                                @NonNull final String sPath)
  {
    final Ebi42CancelledOriginalDocumentType aDst = new Ebi42CancelledOriginalDocumentType ();
    aDst.setInvoiceNumber (aSrc.getInvoiceNumber ());
    aDst.setInvoiceDate (aSrc.getInvoiceDate ());
    aDst.setDocumentType (_getEnum (aSrc.getDocumentType () == null ? null : aSrc.getDocumentType ().value (),
                                    Ebi42DocumentTypeType::fromValue,
                                    sPath + "/DocumentType",
                                    false));
    aDst.setComment (aSrc.getComment ());
    return aDst;
  }

  @NonNull
  private Ebi42RelatedDocumentType _convertRelatedDocument (@NonNull final Ebi41RelatedDocumentType aSrc,
                                                            @NonNull final String sPath)
  {
    final Ebi42RelatedDocumentType aDst = new Ebi42RelatedDocumentType ();
    aDst.setInvoiceNumber (aSrc.getInvoiceNumber ());
    aDst.setInvoiceDate (aSrc.getInvoiceDate ());
    aDst.setDocumentType (_getEnum (aSrc.getDocumentType () == null ? null : aSrc.getDocumentType ().value (),
                                    Ebi42DocumentTypeType::fromValue,
                                    sPath + "/DocumentType",
                                    false));
    aDst.setComment (aSrc.getComment ());
    return aDst;
  }

  @Nullable
  private static Ebi42PeriodType _convertPeriod (@Nullable final Ebi41PeriodType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi42PeriodType aDst = new Ebi42PeriodType ();
    aDst.setFromDate (aSrc.getFromDate ());
    aDst.setToDate (aSrc.getToDate ());
    return aDst;
  }

  @Nullable
  private Ebi42DeliveryType _convertDelivery (@Nullable final Ebi41DeliveryType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42DeliveryType aDst = new Ebi42DeliveryType ();
    aDst.setDeliveryID (aSrc.getDeliveryID ());
    aDst.setDate (aSrc.getDate ());
    aDst.setPeriod (_convertPeriod (aSrc.getPeriod ()));
    aDst.setAddress (_convertAddress (aSrc.getAddress (), sPath + "/Address"));
    aDst.setDescription (aSrc.getDescription ());
    aDst.setDeliveryExtension (_convertDeliveryExtension (aSrc.getDeliveryExtension (), sPath + "/DeliveryExtension"));
    return aDst;
  }

  @Nullable
  private static Ebi42UnitType _convertUnit (@Nullable final Ebi41UnitType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi42UnitType aDst = new Ebi42UnitType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setUnit (aSrc.getUnit ());
    return aDst;
  }

  @Nullable
  private static Ebi42UnitPriceType _convertUnitPrice (@Nullable final Ebi41UnitPriceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi42UnitPriceType aDst = new Ebi42UnitPriceType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setBaseQuantity (aSrc.getBaseQuantity ());
    return aDst;
  }

  @NonNull
  private static Ebi42ClassificationType _convertClassification (@NonNull final Ebi41ClassificationType aSrc)
  {
    final Ebi42ClassificationType aDst = new Ebi42ClassificationType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setClassificationSchema (aSrc.getClassificationSchema ());
    return aDst;
  }

  @Nullable
  private static Ebi42AdditionalInformationType _convertAdditionalInformation (@Nullable final Ebi41AdditionalInformationType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi42AdditionalInformationType aDst = new Ebi42AdditionalInformationType ();
    aDst.getSerialNumber ().addAll (aSrc.getSerialNumber ());
    aDst.getChargeNumber ().addAll (aSrc.getChargeNumber ());
    for (final Ebi41ClassificationType aItem : aSrc.getClassification ())
      aDst.addClassification (_convertClassification (aItem));
    aDst.setAlternativeQuantity (_convertUnit (aSrc.getAlternativeQuantity ()));
    aDst.setSize (aSrc.getSize ());
    aDst.setWeight (_convertUnit (aSrc.getWeight ()));
    aDst.setBoxes (aSrc.getBoxes ());
    aDst.setColor (aSrc.getColor ());
    return aDst;
  }

  /**
   * In 4.2 <code>ArticleNumber</code> changed from a mixed type to simple content. The text
   * content is copied.
   */
  @NonNull
  private Ebi42ArticleNumberType _convertArticleNumber (@NonNull final Ebi41ArticleNumberType aSrc,
                                                        @NonNull final String sPath)
  {
    final Ebi42ArticleNumberType aDst = new Ebi42ArticleNumberType ();
    // Mixed content in 4.1 became simple content in 4.2
    aDst.setValue (aSrc.getContent ());
    aDst.setArticleNumberType (_getEnum (aSrc.getArticleNumberType () == null ? null
                                                                              : aSrc.getArticleNumberType ().value (),
                                         Ebi42ArticleNumberTypeType::fromValue,
                                         sPath + "/@ArticleNumberType",
                                         false));
    return aDst;
  }

  @Nullable
  private static Ebi42VATRateType _convertVATRate (@Nullable final Ebi41VATRateType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi42VATRateType aDst = new Ebi42VATRateType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setTaxCode (aSrc.getTaxCode ());
    return aDst;
  }

  @Nullable
  private static Ebi42TaxExemptionType _convertTaxExemption (@Nullable final Ebi41TaxExemptionType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi42TaxExemptionType aDst = new Ebi42TaxExemptionType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setTaxExemptionCode (aSrc.getTaxExemptionCode ());
    return aDst;
  }

  @NonNull
  private static Ebi42ReductionAndSurchargeBaseType _convertReductionAndSurchargeBase (@NonNull final Ebi41ReductionAndSurchargeBaseType aSrc)
  {
    final Ebi42ReductionAndSurchargeBaseType aDst;
    if (aSrc instanceof final Ebi41ReductionAndSurchargeType aSrcRS)
    {
      // Derived type, either declared or used via xsi:type
      final Ebi42ReductionAndSurchargeType aDstRS = new Ebi42ReductionAndSurchargeType ();
      aDstRS.setVATRate (_convertVATRate (aSrcRS.getVATRate ()));
      aDst = aDstRS;
    }
    else
      aDst = new Ebi42ReductionAndSurchargeBaseType ();
    aDst.setBaseAmount (aSrc.getBaseAmount ());
    aDst.setPercentage (aSrc.getPercentage ());
    aDst.setAmount (aSrc.getAmount ());
    aDst.setComment (aSrc.getComment ());
    return aDst;
  }

  @NonNull
  private static Ebi42ReductionAndSurchargeType _convertReductionAndSurcharge (@NonNull final Ebi41ReductionAndSurchargeType aSrc)
  {
    return (Ebi42ReductionAndSurchargeType) _convertReductionAndSurchargeBase (aSrc);
  }

  @NonNull
  private static Ebi42OtherVATableTaxBaseType _convertOtherVATableTaxBase (@NonNull final Ebi41OtherVATableTaxBaseType aSrc)
  {
    final Ebi42OtherVATableTaxBaseType aDst;
    if (aSrc instanceof final Ebi41OtherVATableTaxType aSrcOVT)
    {
      // Derived type, either declared or used via xsi:type
      final Ebi42OtherVATableTaxType aDstOVT = new Ebi42OtherVATableTaxType ();
      aDstOVT.setVATRate (_convertVATRate (aSrcOVT.getVATRate ()));
      aDst = aDstOVT;
    }
    else
      aDst = new Ebi42OtherVATableTaxBaseType ();
    aDst.setBaseAmount (aSrc.getBaseAmount ());
    aDst.setPercentage (aSrc.getPercentage ());
    aDst.setAmount (aSrc.getAmount ());
    aDst.setTaxID (aSrc.getTaxID ());
    aDst.setComment (aSrc.getComment ());
    return aDst;
  }

  @NonNull
  private static Ebi42OtherVATableTaxType _convertOtherVATableTax (@NonNull final Ebi41OtherVATableTaxType aSrc)
  {
    return (Ebi42OtherVATableTaxType) _convertOtherVATableTaxBase (aSrc);
  }

  @Nullable
  private Ebi42ReductionAndSurchargeListLineItemDetailsType _convertReductionAndSurchargeListLineItemDetails (@Nullable final Ebi41ReductionAndSurchargeListLineItemDetailsType aSrc,
                                                                                                              @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42ReductionAndSurchargeListLineItemDetailsType aDst = new Ebi42ReductionAndSurchargeListLineItemDetailsType ();
    for (final JAXBElement <?> aItem : aSrc.getReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem ())
    {
      final String sName = aItem.getName ().getLocalPart ();
      final Object aValue = aItem.getValue ();
      if (aValue instanceof final Ebi41ReductionAndSurchargeBaseType aRS && "ReductionListLineItem".equals (sName))
        aDst.addReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem (m_aOF.createReductionListLineItem (_convertReductionAndSurchargeBase (aRS)));
      else
        if (aValue instanceof final Ebi41ReductionAndSurchargeBaseType aRS && "SurchargeListLineItem".equals (sName))
          aDst.addReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem (m_aOF.createSurchargeListLineItem (_convertReductionAndSurchargeBase (aRS)));
        else
          if (aValue instanceof final Ebi41OtherVATableTaxBaseType aOVT && "OtherVATableTaxListLineItem".equals (sName))
            aDst.addReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem (m_aOF.createOtherVATableTaxListLineItem (_convertOtherVATableTaxBase (aOVT)));
          else
            // Defensive only: the choice contains no other elements, so this does not happen for
            // schema valid input
            m_aCtx.addWarning (sPath + "/" + sName, "The unsupported element was removed");
    }
    return aDst;
  }

  @NonNull
  private Ebi42ListLineItemType _convertListLineItem (@NonNull final Ebi41ListLineItemType aSrc,
                                                      @NonNull final String sPath)
  {
    final Ebi42ListLineItemType aDst = new Ebi42ListLineItemType ();
    aDst.setPositionNumber (aSrc.getPositionNumber ());
    aDst.getDescription ().addAll (aSrc.getDescription ());
    int nIndex = 0;
    for (final Ebi41ArticleNumberType aItem : aSrc.getArticleNumber ())
    {
      aDst.addArticleNumber (_convertArticleNumber (aItem,
                                                    EbInterfaceUpgradeContext.getPath (sPath, "ArticleNumber", nIndex)));
      nIndex++;
    }
    aDst.setQuantity (_convertUnit (aSrc.getQuantity ()));
    aDst.setUnitPrice (_convertUnitPrice (aSrc.getUnitPrice ()));
    aDst.setTaxExemption (_convertTaxExemption (aSrc.getTaxExemption ()));
    aDst.setVATRate (_convertVATRate (aSrc.getVATRate ()));
    aDst.setDiscountFlag (aSrc.isDiscountFlag ());
    aDst.setReductionAndSurchargeListLineItemDetails (_convertReductionAndSurchargeListLineItemDetails (aSrc.getReductionAndSurchargeListLineItemDetails (),
                                                                                                        sPath + "/ReductionAndSurchargeListLineItemDetails"));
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
  private Ebi42ItemListType _convertItemList (@NonNull final Ebi41ItemListType aSrc, @NonNull final String sPath)
  {
    final Ebi42ItemListType aDst = new Ebi42ItemListType ();
    aDst.setHeaderDescription (aSrc.getHeaderDescription ());
    int nIndex = 0;
    for (final Ebi41ListLineItemType aItem : aSrc.getListLineItem ())
    {
      aDst.addListLineItem (_convertListLineItem (aItem,
                                                  EbInterfaceUpgradeContext.getPath (sPath, "ListLineItem", nIndex)));
      nIndex++;
    }
    aDst.setFooterDescription (aSrc.getFooterDescription ());
    return aDst;
  }

  @Nullable
  private static Ebi42ReasonType _convertReason (@Nullable final Ebi41ReasonType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi42ReasonType aDst = new Ebi42ReasonType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setDate (aSrc.getDate ());
    return aDst;
  }

  @NonNull
  private static Ebi42BelowTheLineItemType _convertBelowTheLineItem (@NonNull final Ebi41BelowTheLineItemType aSrc)
  {
    final Ebi42BelowTheLineItemType aDst = new Ebi42BelowTheLineItemType ();
    aDst.setDescription (aSrc.getDescription ());
    aDst.setLineItemAmount (aSrc.getLineItemAmount ());
    aDst.setReason (_convertReason (aSrc.getReason ()));
    return aDst;
  }

  @Nullable
  private Ebi42DetailsType _convertDetails (@Nullable final Ebi41DetailsType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42DetailsType aDst = new Ebi42DetailsType ();
    aDst.setHeaderDescription (aSrc.getHeaderDescription ());
    int nIndex = 0;
    for (final Ebi41ItemListType aItem : aSrc.getItemList ())
    {
      aDst.addItemList (_convertItemList (aItem, EbInterfaceUpgradeContext.getPath (sPath, "ItemList", nIndex)));
      nIndex++;
    }
    aDst.setFooterDescription (aSrc.getFooterDescription ());
    for (final Ebi41BelowTheLineItemType aItem : aSrc.getBelowTheLineItem ())
      aDst.addBelowTheLineItem (_convertBelowTheLineItem (aItem));
    return aDst;
  }

  @Nullable
  private Ebi42ReductionAndSurchargeDetailsType _convertReductionAndSurchargeDetails (@Nullable final Ebi41ReductionAndSurchargeDetailsType aSrc,
                                                                                      @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42ReductionAndSurchargeDetailsType aDst = new Ebi42ReductionAndSurchargeDetailsType ();
    for (final JAXBElement <?> aItem : aSrc.getReductionOrSurchargeOrOtherVATableTax ())
    {
      final String sName = aItem.getName ().getLocalPart ();
      final Object aValue = aItem.getValue ();
      if (aValue instanceof final Ebi41ReductionAndSurchargeType aRS && "Reduction".equals (sName))
        aDst.addReductionOrSurchargeOrOtherVATableTax (m_aOF.createReduction (_convertReductionAndSurcharge (aRS)));
      else
        if (aValue instanceof final Ebi41ReductionAndSurchargeType aRS && "Surcharge".equals (sName))
          aDst.addReductionOrSurchargeOrOtherVATableTax (m_aOF.createSurcharge (_convertReductionAndSurcharge (aRS)));
        else
          if (aValue instanceof final Ebi41OtherVATableTaxType aOVT && "OtherVATableTax".equals (sName))
            aDst.addReductionOrSurchargeOrOtherVATableTax (m_aOF.createOtherVATableTax (_convertOtherVATableTax (aOVT)));
          else
            // Defensive only: the choice contains no other elements, so this does not happen for
            // schema valid input
            m_aCtx.addWarning (sPath + "/" + sName, "The unsupported element was removed");
    }
    aDst.setReductionAndSurchargeDetailsExtension (_convertReductionAndSurchargeDetailsExtension (aSrc.getReductionAndSurchargeDetailsExtension (),
                                                                                                  sPath + "/ReductionAndSurchargeDetailsExtension"));
    return aDst;
  }

  @NonNull
  private static Ebi42VATItemType _convertVATItem (@NonNull final Ebi41VATItemType aSrc)
  {
    final Ebi42VATItemType aDst = new Ebi42VATItemType ();
    aDst.setTaxedAmount (aSrc.getTaxedAmount ());
    aDst.setTaxExemption (_convertTaxExemption (aSrc.getTaxExemption ()));
    aDst.setVATRate (_convertVATRate (aSrc.getVATRate ()));
    aDst.setAmount (aSrc.getAmount ());
    return aDst;
  }

  @NonNull
  private static Ebi42OtherTaxType _convertOtherTax (@NonNull final Ebi41OtherTaxType aSrc)
  {
    final Ebi42OtherTaxType aDst = new Ebi42OtherTaxType ();
    aDst.setComment (aSrc.getComment ());
    aDst.setAmount (aSrc.getAmount ());
    return aDst;
  }

  @Nullable
  private Ebi42TaxType _convertTax (@Nullable final Ebi41TaxType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42TaxType aDst = new Ebi42TaxType ();
    final Ebi41VATType aSrcVAT = aSrc.getVAT ();
    if (aSrcVAT != null)
    {
      final Ebi42VATType aDstVAT = new Ebi42VATType ();
      for (final Ebi41VATItemType aItem : aSrcVAT.getVATItem ())
        aDstVAT.addVATItem (_convertVATItem (aItem));
      aDst.setVAT (aDstVAT);
    }
    for (final Ebi41OtherTaxType aItem : aSrc.getOtherTax ())
      aDst.addOtherTax (_convertOtherTax (aItem));
    aDst.setTaxExtension (_convertTaxExtension (aSrc.getTaxExtension (), sPath + "/TaxExtension"));
    return aDst;
  }

  /**
   * In 4.2 the country code list enumeration of the <code>BankCodeType</code> attribute was
   * replaced by a string of length 2. All 4.1 values remain valid.
   */
  @Nullable
  private static Ebi42BankCodeType _convertBankCode (@Nullable final Ebi41BankCodeType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi42BankCodeType aDst = new Ebi42BankCodeType ();
    aDst.setValue (aSrc.getValue ());
    // Enumeration in 4.1, string of length 2 in 4.2
    aDst.setBankCodeType (aSrc.getBankCodeType () == null ? null : aSrc.getBankCodeType ().value ());
    return aDst;
  }

  @NonNull
  private static Ebi42AccountType _convertAccount (@NonNull final Ebi41AccountType aSrc)
  {
    final Ebi42AccountType aDst = new Ebi42AccountType ();
    aDst.setBankName (aSrc.getBankName ());
    aDst.setBankCode (_convertBankCode (aSrc.getBankCode ()));
    aDst.setBIC (aSrc.getBIC ());
    aDst.setBankAccountNr (aSrc.getBankAccountNr ());
    aDst.setIBAN (aSrc.getIBAN ());
    aDst.setBankAccountOwner (aSrc.getBankAccountOwner ());
    return aDst;
  }

  @Nullable
  private static Ebi42PaymentReferenceType _convertPaymentReference (@Nullable final Ebi41PaymentReferenceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi42PaymentReferenceType aDst = new Ebi42PaymentReferenceType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setCheckSum (aSrc.getCheckSum ());
    return aDst;
  }

  @Nullable
  private static Ebi42UniversalBankTransactionType _convertUniversalBankTransaction (@Nullable final Ebi41UniversalBankTransactionType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi42UniversalBankTransactionType aDst = new Ebi42UniversalBankTransactionType ();
    for (final Ebi41AccountType aItem : aSrc.getBeneficiaryAccount ())
      aDst.addBeneficiaryAccount (_convertAccount (aItem));
    aDst.setPaymentReference (_convertPaymentReference (aSrc.getPaymentReference ()));
    aDst.setConsolidatorPayable (aSrc.isConsolidatorPayable ());
    return aDst;
  }

  @Nullable
  private Ebi42SEPADirectDebitType _convertSEPADirectDebit (@Nullable final Ebi41SEPADirectDebitType aSrc,
                                                            @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42SEPADirectDebitType aDst = new Ebi42SEPADirectDebitType ();
    aDst.setType (_getEnum (aSrc.getType () == null ? null : aSrc.getType ().value (),
                            Ebi42SEPADirectDebitTypeType::fromValue,
                            sPath + "/Type",
                            true));
    aDst.setBIC (aSrc.getBIC ());
    aDst.setIBAN (aSrc.getIBAN ());
    aDst.setBankAccountOwner (aSrc.getBankAccountOwner ());
    aDst.setCreditorID (aSrc.getCreditorID ());
    aDst.setMandateReference (aSrc.getMandateReference ());
    aDst.setDebitCollectionDate (aSrc.getDebitCollectionDate ());
    return aDst;
  }

  @Nullable
  private Ebi42PaymentMethodType _convertPaymentMethod (@Nullable final Ebi41PaymentMethodType aSrc,
                                                        @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42PaymentMethodType aDst = new Ebi42PaymentMethodType ();
    aDst.setComment (aSrc.getComment ());
    if (aSrc.getNoPayment () != null)
      aDst.setNoPayment (new Ebi42NoPaymentType ());
    if (aSrc.getDirectDebit () != null)
      aDst.setDirectDebit (new Ebi42DirectDebitType ());
    aDst.setSEPADirectDebit (_convertSEPADirectDebit (aSrc.getSEPADirectDebit (), sPath + "/SEPADirectDebit"));
    aDst.setUniversalBankTransaction (_convertUniversalBankTransaction (aSrc.getUniversalBankTransaction ()));
    aDst.setPaymentMethodExtension (_convertPaymentMethodExtension (aSrc.getPaymentMethodExtension (),
                                                                    sPath + "/PaymentMethodExtension"));
    return aDst;
  }

  @NonNull
  private static Ebi42DiscountType _convertDiscount (@NonNull final Ebi41DiscountType aSrc)
  {
    final Ebi42DiscountType aDst = new Ebi42DiscountType ();
    aDst.setPaymentDate (aSrc.getPaymentDate ());
    aDst.setBaseAmount (aSrc.getBaseAmount ());
    aDst.setPercentage (aSrc.getPercentage ());
    aDst.setAmount (aSrc.getAmount ());
    return aDst;
  }

  @Nullable
  private Ebi42PaymentConditionsType _convertPaymentConditions (@Nullable final Ebi41PaymentConditionsType aSrc,
                                                                @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42PaymentConditionsType aDst = new Ebi42PaymentConditionsType ();
    aDst.setDueDate (aSrc.getDueDate ());
    for (final Ebi41DiscountType aItem : aSrc.getDiscount ())
      aDst.addDiscount (_convertDiscount (aItem));
    aDst.setMinimumPayment (aSrc.getMinimumPayment ());
    aDst.setComment (aSrc.getComment ());
    aDst.setPaymentConditionsExtension (_convertPaymentConditionsExtension (aSrc.getPaymentConditionsExtension (),
                                                                            sPath + "/PaymentConditionsExtension"));
    return aDst;
  }

  @Nullable
  private Ebi42PresentationDetailsType _convertPresentationDetails (@Nullable final Ebi41PresentationDetailsType aSrc,
                                                                    @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi42PresentationDetailsType aDst = new Ebi42PresentationDetailsType ();
    aDst.setURL (aSrc.getURL ());
    aDst.setLogoURL (aSrc.getLogoURL ());
    aDst.setLayoutID (aSrc.getLayoutID ());
    aDst.setSuppressZero (aSrc.isSuppressZero ());
    aDst.setPresentationDetailsExtension (_convertPresentationDetailsExtension (aSrc.getPresentationDetailsExtension (),
                                                                                sPath + "/PresentationDetailsExtension"));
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
  Ebi42InvoiceType convert (@NonNull final Ebi41InvoiceType aSrc)
  {
    final String sPath = "Invoice";
    final Ebi42InvoiceType aDst = new Ebi42InvoiceType ();

    // Any change of the signed content invalidates the signature, so it is not copied
    if (aSrc.getSignature () != null)
      m_aCtx.addWarning (sPath + "/Signature", "The XML signature was removed, because it is invalid after the upgrade");

    aDst.setInvoiceNumber (aSrc.getInvoiceNumber ());
    aDst.setInvoiceDate (aSrc.getInvoiceDate ());
    if (aSrc.getCancelledOriginalDocument () != null)
      aDst.setCancelledOriginalDocument (_convertCancelledOriginalDocument (aSrc.getCancelledOriginalDocument (),
                                                                            sPath + "/CancelledOriginalDocument"));
    int nIndex = 0;
    for (final Ebi41RelatedDocumentType aItem : aSrc.getRelatedDocument ())
    {
      aDst.addRelatedDocument (_convertRelatedDocument (aItem,
                                                        EbInterfaceUpgradeContext.getPath (sPath,
                                                                                           "RelatedDocument",
                                                                                           nIndex)));
      nIndex++;
    }
    aDst.setDelivery (_convertDelivery (aSrc.getDelivery (), sPath + "/Delivery"));
    aDst.setBiller (_convertBiller (aSrc.getBiller (), sPath + "/Biller"));
    aDst.setInvoiceRecipient (_convertInvoiceRecipient (aSrc.getInvoiceRecipient (), sPath + "/InvoiceRecipient"));
    aDst.setOrderingParty (_convertOrderingParty (aSrc.getOrderingParty (), sPath + "/OrderingParty"));
    aDst.setDetails (_convertDetails (aSrc.getDetails (), sPath + "/Details"));
    aDst.setReductionAndSurchargeDetails (_convertReductionAndSurchargeDetails (aSrc.getReductionAndSurchargeDetails (),
                                                                                sPath + "/ReductionAndSurchargeDetails"));
    aDst.setTax (_convertTax (aSrc.getTax (), sPath + "/Tax"));
    aDst.setTotalGrossAmount (aSrc.getTotalGrossAmount ());
    aDst.setPayableAmount (aSrc.getPayableAmount ());
    aDst.setPaymentMethod (_convertPaymentMethod (aSrc.getPaymentMethod (), sPath + "/PaymentMethod"));
    aDst.setPaymentConditions (_convertPaymentConditions (aSrc.getPaymentConditions (), sPath + "/PaymentConditions"));
    aDst.setPresentationDetails (_convertPresentationDetails (aSrc.getPresentationDetails (),
                                                              sPath + "/PresentationDetails"));
    aDst.setComment (aSrc.getComment ());
    aDst.setInvoiceRootExtension (_convertInvoiceRootExtension (aSrc.getInvoiceRootExtension (),
                                                                sPath + "/InvoiceRootExtension"));

    aDst.setGeneratingSystem (aSrc.getGeneratingSystem ());
    aDst.setDocumentType (_getEnum (aSrc.getDocumentType () == null ? null : aSrc.getDocumentType ().value (),
                                    Ebi42DocumentTypeType::fromValue,
                                    sPath + "/@DocumentType",
                                    true));
    // Currency code list enumeration in 4.1, string of length 3 in 4.2
    aDst.setInvoiceCurrency (aSrc.getInvoiceCurrency () == null ? null : aSrc.getInvoiceCurrency ().value ());
    aDst.setManualProcessing (aSrc.isManualProcessing ());
    aDst.setDocumentTitle (aSrc.getDocumentTitle ());
    // Language code list enumeration in 4.1, string of length 3 in 4.2
    aDst.setLanguage (aSrc.getLanguage () == null ? null : aSrc.getLanguage ().value ());
    aDst.setIsDuplicate (aSrc.isIsDuplicate ());

    // Elements of earlier versions that are only added as Custom extension by the last step move
    // along to the new object
    m_aCtx.transferCarryOver (aSrc, aDst);
    return aDst;
  }
}
