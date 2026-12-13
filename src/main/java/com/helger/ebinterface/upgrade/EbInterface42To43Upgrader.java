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
import com.helger.ebinterface.v42.Ebi42AbstractPartyType;
import com.helger.ebinterface.v42.Ebi42AccountType;
import com.helger.ebinterface.v42.Ebi42AdditionalInformationType;
import com.helger.ebinterface.v42.Ebi42AddressIdentifierType;
import com.helger.ebinterface.v42.Ebi42AddressType;
import com.helger.ebinterface.v42.Ebi42ArticleNumberType;
import com.helger.ebinterface.v42.Ebi42BankCodeType;
import com.helger.ebinterface.v42.Ebi42BelowTheLineItemType;
import com.helger.ebinterface.v42.Ebi42BillerType;
import com.helger.ebinterface.v42.Ebi42CancelledOriginalDocumentType;
import com.helger.ebinterface.v42.Ebi42ClassificationType;
import com.helger.ebinterface.v42.Ebi42CountryType;
import com.helger.ebinterface.v42.Ebi42DeliveryType;
import com.helger.ebinterface.v42.Ebi42DetailsType;
import com.helger.ebinterface.v42.Ebi42DiscountType;
import com.helger.ebinterface.v42.Ebi42FurtherIdentificationType;
import com.helger.ebinterface.v42.Ebi42InvoiceRecipientType;
import com.helger.ebinterface.v42.Ebi42InvoiceType;
import com.helger.ebinterface.v42.Ebi42ItemListType;
import com.helger.ebinterface.v42.Ebi42ListLineItemType;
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
import com.helger.ebinterface.v42.Ebi42TaxExemptionType;
import com.helger.ebinterface.v42.Ebi42TaxType;
import com.helger.ebinterface.v42.Ebi42UnitPriceType;
import com.helger.ebinterface.v42.Ebi42UnitType;
import com.helger.ebinterface.v42.Ebi42UniversalBankTransactionType;
import com.helger.ebinterface.v42.Ebi42VATItemType;
import com.helger.ebinterface.v42.Ebi42VATRateType;
import com.helger.ebinterface.v42.Ebi42VATType;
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
import com.helger.ebinterface.v43.Ebi43AbstractPartyType;
import com.helger.ebinterface.v43.Ebi43AccountType;
import com.helger.ebinterface.v43.Ebi43AdditionalInformationType;
import com.helger.ebinterface.v43.Ebi43AddressIdentifierType;
import com.helger.ebinterface.v43.Ebi43AddressIdentifierTypeType;
import com.helger.ebinterface.v43.Ebi43AddressType;
import com.helger.ebinterface.v43.Ebi43ArticleNumberType;
import com.helger.ebinterface.v43.Ebi43ArticleNumberTypeType;
import com.helger.ebinterface.v43.Ebi43BankCodeType;
import com.helger.ebinterface.v43.Ebi43BelowTheLineItemType;
import com.helger.ebinterface.v43.Ebi43BillerType;
import com.helger.ebinterface.v43.Ebi43CancelledOriginalDocumentType;
import com.helger.ebinterface.v43.Ebi43ClassificationType;
import com.helger.ebinterface.v43.Ebi43CountryType;
import com.helger.ebinterface.v43.Ebi43DeliveryType;
import com.helger.ebinterface.v43.Ebi43DetailsType;
import com.helger.ebinterface.v43.Ebi43DirectDebitType;
import com.helger.ebinterface.v43.Ebi43DiscountType;
import com.helger.ebinterface.v43.Ebi43DocumentTypeType;
import com.helger.ebinterface.v43.Ebi43FurtherIdentificationType;
import com.helger.ebinterface.v43.Ebi43InvoiceRecipientType;
import com.helger.ebinterface.v43.Ebi43InvoiceType;
import com.helger.ebinterface.v43.Ebi43ItemListType;
import com.helger.ebinterface.v43.Ebi43ListLineItemType;
import com.helger.ebinterface.v43.Ebi43NoPaymentType;
import com.helger.ebinterface.v43.Ebi43OrderReferenceDetailType;
import com.helger.ebinterface.v43.Ebi43OrderReferenceType;
import com.helger.ebinterface.v43.Ebi43OrderingPartyType;
import com.helger.ebinterface.v43.Ebi43OtherTaxType;
import com.helger.ebinterface.v43.Ebi43OtherVATableTaxBaseType;
import com.helger.ebinterface.v43.Ebi43OtherVATableTaxType;
import com.helger.ebinterface.v43.Ebi43PaymentConditionsType;
import com.helger.ebinterface.v43.Ebi43PaymentMethodType;
import com.helger.ebinterface.v43.Ebi43PaymentReferenceType;
import com.helger.ebinterface.v43.Ebi43PeriodType;
import com.helger.ebinterface.v43.Ebi43PresentationDetailsType;
import com.helger.ebinterface.v43.Ebi43ReasonType;
import com.helger.ebinterface.v43.Ebi43ReductionAndSurchargeBaseType;
import com.helger.ebinterface.v43.Ebi43ReductionAndSurchargeDetailsType;
import com.helger.ebinterface.v43.Ebi43ReductionAndSurchargeListLineItemDetailsType;
import com.helger.ebinterface.v43.Ebi43ReductionAndSurchargeType;
import com.helger.ebinterface.v43.Ebi43RelatedDocumentType;
import com.helger.ebinterface.v43.Ebi43SEPADirectDebitType;
import com.helger.ebinterface.v43.Ebi43SEPADirectDebitTypeType;
import com.helger.ebinterface.v43.Ebi43TaxExemptionType;
import com.helger.ebinterface.v43.Ebi43TaxType;
import com.helger.ebinterface.v43.Ebi43UnitPriceType;
import com.helger.ebinterface.v43.Ebi43UnitType;
import com.helger.ebinterface.v43.Ebi43UniversalBankTransactionType;
import com.helger.ebinterface.v43.Ebi43VATItemType;
import com.helger.ebinterface.v43.Ebi43VATRateType;
import com.helger.ebinterface.v43.Ebi43VATType;
import com.helger.ebinterface.v43.ObjectFactory;
import com.helger.ebinterface.v43.extensions.Ebi43BillerExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43CustomType;
import com.helger.ebinterface.v43.extensions.Ebi43DeliveryExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43InvoiceRecipientExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43InvoiceRootExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43ListLineItemExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43OrderingPartyExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43PaymentConditionsExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43PaymentMethodExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43PresentationDetailsExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43ReductionAndSurchargeDetailsExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43TaxExtensionType;

import jakarta.xml.bind.JAXBElement;

/**
 * Upgrade step from ebInterface 4.2 to 4.3.<br>
 * Note: the classes of the "sv" extension namespace have the same simple names as the classes of
 * the "ext" extension namespace. The "ext" classes are imported, the less frequently used "sv"
 * classes are referenced with their fully qualified names.
 *
 * @author Philip Helger
 * @since 8.2.0
 */
@NotThreadSafe
final class EbInterface42To43Upgrader
{
  private static final String TARGET_VERSION = "ebInterface 4.3";

  private final EbInterfaceUpgradeContext m_aCtx;
  private final ObjectFactory m_aOF = new ObjectFactory ();

  EbInterface42To43Upgrader (@NonNull final EbInterfaceUpgradeContext aCtx)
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
  private Ebi43CustomType _convertCustom (@Nullable final Ebi42CustomType aSrc, @NonNull final String sPath)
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
    final Ebi43CustomType aDst = new Ebi43CustomType ();
    aDst.setAny (aElement);
    return aDst;
  }

  @Nullable
  private Ebi43BillerExtensionType _convertBillerExtension (@Nullable final Ebi42BillerExtensionType aSrc,
                                                            @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43BillerExtensionType aDst = new Ebi43BillerExtensionType ();
    final com.helger.ebinterface.v42.extensions.sv.Ebi42BillerExtensionType aSrcSV = aSrc.getBillerExtension ();
    if (aSrcSV != null)
    {
      final com.helger.ebinterface.v43.extensions.sv.Ebi43BillerExtensionType aDstSV = new com.helger.ebinterface.v43.extensions.sv.Ebi43BillerExtensionType ();
      aDstSV.setBillersContractPartnerNumber (aSrcSV.getBillersContractPartnerNumber ());
      aDst.setBillerExtension (aDstSV);
    }
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi43DeliveryExtensionType _convertDeliveryExtension (@Nullable final Ebi42DeliveryExtensionType aSrc,
                                                                @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43DeliveryExtensionType aDst = new Ebi43DeliveryExtensionType ();
    if (aSrc.getDeliveryExtension () != null)
      aDst.setDeliveryExtension (new com.helger.ebinterface.v43.extensions.sv.Ebi43DeliveryExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi43InvoiceRecipientExtensionType _convertInvoiceRecipientExtension (@Nullable final Ebi42InvoiceRecipientExtensionType aSrc,
                                                                                @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43InvoiceRecipientExtensionType aDst = new Ebi43InvoiceRecipientExtensionType ();
    if (aSrc.getInvoiceRecipientExtension () != null)
      aDst.setInvoiceRecipientExtension (new com.helger.ebinterface.v43.extensions.sv.Ebi43InvoiceRecipientExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi43InvoiceRootExtensionType _convertInvoiceRootExtension (@Nullable final Ebi42InvoiceRootExtensionType aSrc,
                                                                      @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43InvoiceRootExtensionType aDst = new Ebi43InvoiceRootExtensionType ();
    if (aSrc.getInvoiceRootExtension () != null)
      aDst.setInvoiceRootExtension (new com.helger.ebinterface.v43.extensions.sv.Ebi43InvoiceRootExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi43ListLineItemExtensionType _convertListLineItemExtension (@Nullable final Ebi42ListLineItemExtensionType aSrc,
                                                                        @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43ListLineItemExtensionType aDst = new Ebi43ListLineItemExtensionType ();
    final com.helger.ebinterface.v42.extensions.sv.Ebi42ListLineItemExtensionType aSrcSV = aSrc.getListLineItemExtension ();
    if (aSrcSV != null)
    {
      final com.helger.ebinterface.v43.extensions.sv.Ebi43ListLineItemExtensionType aDstSV = new com.helger.ebinterface.v43.extensions.sv.Ebi43ListLineItemExtensionType ();
      aDstSV.setBeneficiarySocialInsuranceNumber (aSrcSV.getBeneficiarySocialInsuranceNumber ());
      aDst.setListLineItemExtension (aDstSV);
    }
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi43OrderingPartyExtensionType _convertOrderingPartyExtension (@Nullable final Ebi42OrderingPartyExtensionType aSrc,
                                                                          @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43OrderingPartyExtensionType aDst = new Ebi43OrderingPartyExtensionType ();
    if (aSrc.getOrderingPartyExtension () != null)
      aDst.setOrderingPartyExtension (new com.helger.ebinterface.v43.extensions.sv.Ebi43OrderingPartyExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi43PaymentConditionsExtensionType _convertPaymentConditionsExtension (@Nullable final Ebi42PaymentConditionsExtensionType aSrc,
                                                                                  @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43PaymentConditionsExtensionType aDst = new Ebi43PaymentConditionsExtensionType ();
    if (aSrc.getPaymentConditionsExtension () != null)
      aDst.setPaymentConditionsExtension (new com.helger.ebinterface.v43.extensions.sv.Ebi43PaymentConditionsExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi43PaymentMethodExtensionType _convertPaymentMethodExtension (@Nullable final Ebi42PaymentMethodExtensionType aSrc,
                                                                          @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43PaymentMethodExtensionType aDst = new Ebi43PaymentMethodExtensionType ();
    if (aSrc.getPaymentMethodExtension () != null)
      aDst.setPaymentMethodExtension (new com.helger.ebinterface.v43.extensions.sv.Ebi43PaymentMethodExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi43PresentationDetailsExtensionType _convertPresentationDetailsExtension (@Nullable final Ebi42PresentationDetailsExtensionType aSrc,
                                                                                      @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43PresentationDetailsExtensionType aDst = new Ebi43PresentationDetailsExtensionType ();
    if (aSrc.getPresentationDetailsExtension () != null)
      aDst.setPresentationDetailsExtension (new com.helger.ebinterface.v43.extensions.sv.Ebi43PresentationDetailsExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi43ReductionAndSurchargeDetailsExtensionType _convertReductionAndSurchargeDetailsExtension (@Nullable final Ebi42ReductionAndSurchargeDetailsExtensionType aSrc,
                                                                                                        @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43ReductionAndSurchargeDetailsExtensionType aDst = new Ebi43ReductionAndSurchargeDetailsExtensionType ();
    if (aSrc.getReductionAndSurchargeDetailsExtension () != null)
      aDst.setReductionAndSurchargeDetailsExtension (new com.helger.ebinterface.v43.extensions.sv.Ebi43ReductionAndSurchargeDetailsExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @Nullable
  private Ebi43TaxExtensionType _convertTaxExtension (@Nullable final Ebi42TaxExtensionType aSrc,
                                                      @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43TaxExtensionType aDst = new Ebi43TaxExtensionType ();
    if (aSrc.getTaxExtension () != null)
      aDst.setTaxExtension (new com.helger.ebinterface.v43.extensions.sv.Ebi43TaxExtensionType ());
    aDst.setCustom (_convertCustom (aSrc.getCustom (), sPath + "/Custom"));
    return aDst;
  }

  @NonNull
  private Ebi43AddressIdentifierType _convertAddressIdentifier (@NonNull final Ebi42AddressIdentifierType aSrc,
                                                                @NonNull final String sPath)
  {
    final Ebi43AddressIdentifierType aDst = new Ebi43AddressIdentifierType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setAddressIdentifierType (_getEnum (aSrc.getAddressIdentifierType () == null ? null
                                                                                      : aSrc.getAddressIdentifierType ()
                                                                                            .value (),
                                             Ebi43AddressIdentifierTypeType::fromValue,
                                             sPath + "/@AddressIdentifierType",
                                             false));
    return aDst;
  }

  @Nullable
  private static Ebi43CountryType _convertCountry (@Nullable final Ebi42CountryType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi43CountryType aDst = new Ebi43CountryType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setCountryCode (aSrc.getCountryCode ());
    return aDst;
  }

  @Nullable
  private Ebi43AddressType _convertAddress (@Nullable final Ebi42AddressType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43AddressType aDst = new Ebi43AddressType ();
    int nIndex = 0;
    for (final Ebi42AddressIdentifierType aItem : aSrc.getAddressIdentifier ())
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
  private static Ebi43OrderReferenceType _convertOrderReference (@Nullable final Ebi42OrderReferenceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi43OrderReferenceType aDst;
    if (aSrc instanceof final Ebi42OrderReferenceDetailType aSrcDetail)
    {
      // Derived type, either declared or used via xsi:type
      final Ebi43OrderReferenceDetailType aDstDetail = new Ebi43OrderReferenceDetailType ();
      aDstDetail.setOrderPositionNumber (aSrcDetail.getOrderPositionNumber ());
      aDst = aDstDetail;
    }
    else
      aDst = new Ebi43OrderReferenceType ();
    aDst.setOrderID (aSrc.getOrderID ());
    aDst.setReferenceDate (aSrc.getReferenceDate ());
    aDst.setDescription (aSrc.getDescription ());
    return aDst;
  }

  @Nullable
  private static Ebi43OrderReferenceDetailType _convertOrderReferenceDetail (@Nullable final Ebi42OrderReferenceDetailType aSrc)
  {
    return (Ebi43OrderReferenceDetailType) _convertOrderReference (aSrc);
  }

  @NonNull
  private static Ebi43FurtherIdentificationType _convertFurtherIdentification (@NonNull final Ebi42FurtherIdentificationType aSrc)
  {
    final Ebi43FurtherIdentificationType aDst = new Ebi43FurtherIdentificationType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setIdentificationType (aSrc.getIdentificationType ());
    return aDst;
  }

  private void _convertAbstractParty (@NonNull final Ebi42AbstractPartyType aSrc,
                                      @NonNull final Ebi43AbstractPartyType aDst,
                                      @NonNull final String sPath)
  {
    aDst.setVATIdentificationNumber (aSrc.getVATIdentificationNumber ());
    for (final Ebi42FurtherIdentificationType aItem : aSrc.getFurtherIdentification ())
      aDst.addFurtherIdentification (_convertFurtherIdentification (aItem));
    aDst.setOrderReference (_convertOrderReference (aSrc.getOrderReference ()));
    aDst.setAddress (_convertAddress (aSrc.getAddress (), sPath + "/Address"));
  }

  @Nullable
  private Ebi43BillerType _convertBiller (@Nullable final Ebi42BillerType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43BillerType aDst = new Ebi43BillerType ();
    _convertAbstractParty (aSrc, aDst, sPath);
    aDst.setInvoiceRecipientsBillerID (aSrc.getInvoiceRecipientsBillerID ());
    aDst.setBillerExtension (_convertBillerExtension (aSrc.getBillerExtension (), sPath + "/BillerExtension"));
    return aDst;
  }

  @Nullable
  private Ebi43InvoiceRecipientType _convertInvoiceRecipient (@Nullable final Ebi42InvoiceRecipientType aSrc,
                                                              @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43InvoiceRecipientType aDst = new Ebi43InvoiceRecipientType ();
    _convertAbstractParty (aSrc, aDst, sPath);
    aDst.setBillersInvoiceRecipientID (aSrc.getBillersInvoiceRecipientID ());
    aDst.setAccountingArea (aSrc.getAccountingArea ());
    aDst.setSubOrganizationID (aSrc.getSubOrganizationID ());
    aDst.setInvoiceRecipientExtension (_convertInvoiceRecipientExtension (aSrc.getInvoiceRecipientExtension (),
                                                                          sPath + "/InvoiceRecipientExtension"));
    return aDst;
  }

  @Nullable
  private Ebi43OrderingPartyType _convertOrderingParty (@Nullable final Ebi42OrderingPartyType aSrc,
                                                        @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43OrderingPartyType aDst = new Ebi43OrderingPartyType ();
    _convertAbstractParty (aSrc, aDst, sPath);
    aDst.setBillersOrderingPartyID (aSrc.getBillersOrderingPartyID ());
    aDst.setOrderingPartyExtension (_convertOrderingPartyExtension (aSrc.getOrderingPartyExtension (),
                                                                    sPath + "/OrderingPartyExtension"));
    return aDst;
  }

  @NonNull
  private Ebi43CancelledOriginalDocumentType _convertCancelledOriginalDocument (@NonNull final Ebi42CancelledOriginalDocumentType aSrc,
                                                                                @NonNull final String sPath)
  {
    final Ebi43CancelledOriginalDocumentType aDst = new Ebi43CancelledOriginalDocumentType ();
    aDst.setInvoiceNumber (aSrc.getInvoiceNumber ());
    aDst.setInvoiceDate (aSrc.getInvoiceDate ());
    aDst.setDocumentType (_getEnum (aSrc.getDocumentType () == null ? null : aSrc.getDocumentType ().value (),
                                    Ebi43DocumentTypeType::fromValue,
                                    sPath + "/DocumentType",
                                    false));
    aDst.setComment (aSrc.getComment ());
    return aDst;
  }

  @NonNull
  private Ebi43RelatedDocumentType _convertRelatedDocument (@NonNull final Ebi42RelatedDocumentType aSrc,
                                                            @NonNull final String sPath)
  {
    final Ebi43RelatedDocumentType aDst = new Ebi43RelatedDocumentType ();
    aDst.setInvoiceNumber (aSrc.getInvoiceNumber ());
    aDst.setInvoiceDate (aSrc.getInvoiceDate ());
    aDst.setDocumentType (_getEnum (aSrc.getDocumentType () == null ? null : aSrc.getDocumentType ().value (),
                                    Ebi43DocumentTypeType::fromValue,
                                    sPath + "/DocumentType",
                                    false));
    aDst.setComment (aSrc.getComment ());
    return aDst;
  }

  @Nullable
  private static Ebi43PeriodType _convertPeriod (@Nullable final Ebi42PeriodType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi43PeriodType aDst = new Ebi43PeriodType ();
    aDst.setFromDate (aSrc.getFromDate ());
    aDst.setToDate (aSrc.getToDate ());
    return aDst;
  }

  @Nullable
  private Ebi43DeliveryType _convertDelivery (@Nullable final Ebi42DeliveryType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43DeliveryType aDst = new Ebi43DeliveryType ();
    aDst.setDeliveryID (aSrc.getDeliveryID ());
    aDst.setDate (aSrc.getDate ());
    aDst.setPeriod (_convertPeriod (aSrc.getPeriod ()));
    aDst.setAddress (_convertAddress (aSrc.getAddress (), sPath + "/Address"));
    aDst.setDescription (aSrc.getDescription ());
    aDst.setDeliveryExtension (_convertDeliveryExtension (aSrc.getDeliveryExtension (), sPath + "/DeliveryExtension"));
    return aDst;
  }

  @Nullable
  private static Ebi43UnitType _convertUnit (@Nullable final Ebi42UnitType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi43UnitType aDst = new Ebi43UnitType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setUnit (aSrc.getUnit ());
    return aDst;
  }

  @Nullable
  private static Ebi43UnitPriceType _convertUnitPrice (@Nullable final Ebi42UnitPriceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi43UnitPriceType aDst = new Ebi43UnitPriceType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setBaseQuantity (aSrc.getBaseQuantity ());
    return aDst;
  }

  @NonNull
  private static Ebi43ClassificationType _convertClassification (@NonNull final Ebi42ClassificationType aSrc)
  {
    final Ebi43ClassificationType aDst = new Ebi43ClassificationType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setClassificationSchema (aSrc.getClassificationSchema ());
    return aDst;
  }

  @Nullable
  private static Ebi43AdditionalInformationType _convertAdditionalInformation (@Nullable final Ebi42AdditionalInformationType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi43AdditionalInformationType aDst = new Ebi43AdditionalInformationType ();
    aDst.getSerialNumber ().addAll (aSrc.getSerialNumber ());
    aDst.getChargeNumber ().addAll (aSrc.getChargeNumber ());
    for (final Ebi42ClassificationType aItem : aSrc.getClassification ())
      aDst.addClassification (_convertClassification (aItem));
    aDst.setAlternativeQuantity (_convertUnit (aSrc.getAlternativeQuantity ()));
    aDst.setSize (aSrc.getSize ());
    aDst.setWeight (_convertUnit (aSrc.getWeight ()));
    aDst.setBoxes (aSrc.getBoxes ());
    aDst.setColor (aSrc.getColor ());
    return aDst;
  }

  @NonNull
  private Ebi43ArticleNumberType _convertArticleNumber (@NonNull final Ebi42ArticleNumberType aSrc,
                                                        @NonNull final String sPath)
  {
    final Ebi43ArticleNumberType aDst = new Ebi43ArticleNumberType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setArticleNumberType (_getEnum (aSrc.getArticleNumberType () == null ? null
                                                                              : aSrc.getArticleNumberType ().value (),
                                         Ebi43ArticleNumberTypeType::fromValue,
                                         sPath + "/@ArticleNumberType",
                                         false));
    return aDst;
  }

  @Nullable
  private static Ebi43VATRateType _convertVATRate (@Nullable final Ebi42VATRateType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi43VATRateType aDst = new Ebi43VATRateType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setTaxCode (aSrc.getTaxCode ());
    return aDst;
  }

  @Nullable
  private static Ebi43TaxExemptionType _convertTaxExemption (@Nullable final Ebi42TaxExemptionType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi43TaxExemptionType aDst = new Ebi43TaxExemptionType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setTaxExemptionCode (aSrc.getTaxExemptionCode ());
    return aDst;
  }

  /**
   * 4.3 added the optional element <code>Classification</code> at the end of
   * <code>ReductionAndSurchargeBaseType</code>. 4.2 has no source for it, so it stays empty.
   */
  @NonNull
  private static Ebi43ReductionAndSurchargeBaseType _convertReductionAndSurchargeBase (@NonNull final Ebi42ReductionAndSurchargeBaseType aSrc)
  {
    final Ebi43ReductionAndSurchargeBaseType aDst;
    if (aSrc instanceof final Ebi42ReductionAndSurchargeType aSrcRS)
    {
      // Derived type, either declared or used via xsi:type
      final Ebi43ReductionAndSurchargeType aDstRS = new Ebi43ReductionAndSurchargeType ();
      aDstRS.setVATRate (_convertVATRate (aSrcRS.getVATRate ()));
      aDst = aDstRS;
    }
    else
      aDst = new Ebi43ReductionAndSurchargeBaseType ();
    aDst.setBaseAmount (aSrc.getBaseAmount ());
    aDst.setPercentage (aSrc.getPercentage ());
    aDst.setAmount (aSrc.getAmount ());
    aDst.setComment (aSrc.getComment ());
    return aDst;
  }

  @NonNull
  private static Ebi43ReductionAndSurchargeType _convertReductionAndSurcharge (@NonNull final Ebi42ReductionAndSurchargeType aSrc)
  {
    return (Ebi43ReductionAndSurchargeType) _convertReductionAndSurchargeBase (aSrc);
  }

  @NonNull
  private static Ebi43OtherVATableTaxBaseType _convertOtherVATableTaxBase (@NonNull final Ebi42OtherVATableTaxBaseType aSrc)
  {
    final Ebi43OtherVATableTaxBaseType aDst;
    if (aSrc instanceof final Ebi42OtherVATableTaxType aSrcOVT)
    {
      // Derived type, either declared or used via xsi:type
      final Ebi43OtherVATableTaxType aDstOVT = new Ebi43OtherVATableTaxType ();
      aDstOVT.setVATRate (_convertVATRate (aSrcOVT.getVATRate ()));
      aDst = aDstOVT;
    }
    else
      aDst = new Ebi43OtherVATableTaxBaseType ();
    aDst.setBaseAmount (aSrc.getBaseAmount ());
    aDst.setPercentage (aSrc.getPercentage ());
    aDst.setAmount (aSrc.getAmount ());
    aDst.setTaxID (aSrc.getTaxID ());
    aDst.setComment (aSrc.getComment ());
    return aDst;
  }

  @NonNull
  private static Ebi43OtherVATableTaxType _convertOtherVATableTax (@NonNull final Ebi42OtherVATableTaxType aSrc)
  {
    return (Ebi43OtherVATableTaxType) _convertOtherVATableTaxBase (aSrc);
  }

  @Nullable
  private Ebi43ReductionAndSurchargeListLineItemDetailsType _convertReductionAndSurchargeListLineItemDetails (@Nullable final Ebi42ReductionAndSurchargeListLineItemDetailsType aSrc,
                                                                                                              @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43ReductionAndSurchargeListLineItemDetailsType aDst = new Ebi43ReductionAndSurchargeListLineItemDetailsType ();
    for (final JAXBElement <?> aItem : aSrc.getReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem ())
    {
      final String sName = aItem.getName ().getLocalPart ();
      final Object aValue = aItem.getValue ();
      if (aValue instanceof final Ebi42ReductionAndSurchargeBaseType aRS && "ReductionListLineItem".equals (sName))
        aDst.addReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem (m_aOF.createReductionListLineItem (_convertReductionAndSurchargeBase (aRS)));
      else
        if (aValue instanceof final Ebi42ReductionAndSurchargeBaseType aRS && "SurchargeListLineItem".equals (sName))
          aDst.addReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem (m_aOF.createSurchargeListLineItem (_convertReductionAndSurchargeBase (aRS)));
        else
          if (aValue instanceof final Ebi42OtherVATableTaxBaseType aOVT && "OtherVATableTaxListLineItem".equals (sName))
            aDst.addReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem (m_aOF.createOtherVATableTaxListLineItem (_convertOtherVATableTaxBase (aOVT)));
          else
            // Defensive only: the choice contains no other elements, so this does not happen for
            // schema valid input
            m_aCtx.addWarning (sPath + "/" + sName, "The unsupported element was removed");
    }
    return aDst;
  }

  @NonNull
  private Ebi43ListLineItemType _convertListLineItem (@NonNull final Ebi42ListLineItemType aSrc,
                                                      @NonNull final String sPath)
  {
    final Ebi43ListLineItemType aDst = new Ebi43ListLineItemType ();
    aDst.setPositionNumber (aSrc.getPositionNumber ());
    aDst.getDescription ().addAll (aSrc.getDescription ());
    int nIndex = 0;
    for (final Ebi42ArticleNumberType aItem : aSrc.getArticleNumber ())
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
  private Ebi43ItemListType _convertItemList (@NonNull final Ebi42ItemListType aSrc, @NonNull final String sPath)
  {
    final Ebi43ItemListType aDst = new Ebi43ItemListType ();
    aDst.setHeaderDescription (aSrc.getHeaderDescription ());
    int nIndex = 0;
    for (final Ebi42ListLineItemType aItem : aSrc.getListLineItem ())
    {
      aDst.addListLineItem (_convertListLineItem (aItem,
                                                  EbInterfaceUpgradeContext.getPath (sPath, "ListLineItem", nIndex)));
      nIndex++;
    }
    aDst.setFooterDescription (aSrc.getFooterDescription ());
    return aDst;
  }

  @Nullable
  private static Ebi43ReasonType _convertReason (@Nullable final Ebi42ReasonType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi43ReasonType aDst = new Ebi43ReasonType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setDate (aSrc.getDate ());
    return aDst;
  }

  @NonNull
  private static Ebi43BelowTheLineItemType _convertBelowTheLineItem (@NonNull final Ebi42BelowTheLineItemType aSrc)
  {
    final Ebi43BelowTheLineItemType aDst = new Ebi43BelowTheLineItemType ();
    aDst.setDescription (aSrc.getDescription ());
    aDst.setLineItemAmount (aSrc.getLineItemAmount ());
    aDst.setReason (_convertReason (aSrc.getReason ()));
    return aDst;
  }

  @Nullable
  private Ebi43DetailsType _convertDetails (@Nullable final Ebi42DetailsType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43DetailsType aDst = new Ebi43DetailsType ();
    aDst.setHeaderDescription (aSrc.getHeaderDescription ());
    int nIndex = 0;
    for (final Ebi42ItemListType aItem : aSrc.getItemList ())
    {
      aDst.addItemList (_convertItemList (aItem, EbInterfaceUpgradeContext.getPath (sPath, "ItemList", nIndex)));
      nIndex++;
    }
    aDst.setFooterDescription (aSrc.getFooterDescription ());
    for (final Ebi42BelowTheLineItemType aItem : aSrc.getBelowTheLineItem ())
      aDst.addBelowTheLineItem (_convertBelowTheLineItem (aItem));
    return aDst;
  }

  @Nullable
  private Ebi43ReductionAndSurchargeDetailsType _convertReductionAndSurchargeDetails (@Nullable final Ebi42ReductionAndSurchargeDetailsType aSrc,
                                                                                      @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43ReductionAndSurchargeDetailsType aDst = new Ebi43ReductionAndSurchargeDetailsType ();
    for (final JAXBElement <?> aItem : aSrc.getReductionOrSurchargeOrOtherVATableTax ())
    {
      final String sName = aItem.getName ().getLocalPart ();
      final Object aValue = aItem.getValue ();
      if (aValue instanceof final Ebi42ReductionAndSurchargeType aRS && "Reduction".equals (sName))
        aDst.addReductionOrSurchargeOrOtherVATableTax (m_aOF.createReduction (_convertReductionAndSurcharge (aRS)));
      else
        if (aValue instanceof final Ebi42ReductionAndSurchargeType aRS && "Surcharge".equals (sName))
          aDst.addReductionOrSurchargeOrOtherVATableTax (m_aOF.createSurcharge (_convertReductionAndSurcharge (aRS)));
        else
          if (aValue instanceof final Ebi42OtherVATableTaxType aOVT && "OtherVATableTax".equals (sName))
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

  /**
   * 4.3 added the optional element <code>AccountingCurrencyAmount</code> (VAT amount in EUR for
   * invoices in a different currency). 4.2 contains no exchange rate, so it stays empty.
   */
  @NonNull
  private static Ebi43VATItemType _convertVATItem (@NonNull final Ebi42VATItemType aSrc)
  {
    final Ebi43VATItemType aDst = new Ebi43VATItemType ();
    aDst.setTaxedAmount (aSrc.getTaxedAmount ());
    aDst.setTaxExemption (_convertTaxExemption (aSrc.getTaxExemption ()));
    aDst.setVATRate (_convertVATRate (aSrc.getVATRate ()));
    aDst.setAmount (aSrc.getAmount ());
    return aDst;
  }

  @NonNull
  private static Ebi43OtherTaxType _convertOtherTax (@NonNull final Ebi42OtherTaxType aSrc)
  {
    final Ebi43OtherTaxType aDst = new Ebi43OtherTaxType ();
    aDst.setComment (aSrc.getComment ());
    aDst.setAmount (aSrc.getAmount ());
    return aDst;
  }

  @Nullable
  private Ebi43TaxType _convertTax (@Nullable final Ebi42TaxType aSrc, @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43TaxType aDst = new Ebi43TaxType ();
    final Ebi42VATType aSrcVAT = aSrc.getVAT ();
    if (aSrcVAT != null)
    {
      final Ebi43VATType aDstVAT = new Ebi43VATType ();
      for (final Ebi42VATItemType aItem : aSrcVAT.getVATItem ())
        aDstVAT.addVATItem (_convertVATItem (aItem));
      aDst.setVAT (aDstVAT);
    }
    for (final Ebi42OtherTaxType aItem : aSrc.getOtherTax ())
      aDst.addOtherTax (_convertOtherTax (aItem));
    aDst.setTaxExtension (_convertTaxExtension (aSrc.getTaxExtension (), sPath + "/TaxExtension"));
    return aDst;
  }

  @Nullable
  private static Ebi43BankCodeType _convertBankCode (@Nullable final Ebi42BankCodeType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi43BankCodeType aDst = new Ebi43BankCodeType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setBankCodeType (aSrc.getBankCodeType ());
    return aDst;
  }

  @NonNull
  private static Ebi43AccountType _convertAccount (@NonNull final Ebi42AccountType aSrc)
  {
    final Ebi43AccountType aDst = new Ebi43AccountType ();
    aDst.setBankName (aSrc.getBankName ());
    aDst.setBankCode (_convertBankCode (aSrc.getBankCode ()));
    aDst.setBIC (aSrc.getBIC ());
    aDst.setBankAccountNr (aSrc.getBankAccountNr ());
    aDst.setIBAN (aSrc.getIBAN ());
    aDst.setBankAccountOwner (aSrc.getBankAccountOwner ());
    return aDst;
  }

  @Nullable
  private static Ebi43PaymentReferenceType _convertPaymentReference (@Nullable final Ebi42PaymentReferenceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi43PaymentReferenceType aDst = new Ebi43PaymentReferenceType ();
    aDst.setValue (aSrc.getValue ());
    aDst.setCheckSum (aSrc.getCheckSum ());
    return aDst;
  }

  @Nullable
  private static Ebi43UniversalBankTransactionType _convertUniversalBankTransaction (@Nullable final Ebi42UniversalBankTransactionType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi43UniversalBankTransactionType aDst = new Ebi43UniversalBankTransactionType ();
    for (final Ebi42AccountType aItem : aSrc.getBeneficiaryAccount ())
      aDst.addBeneficiaryAccount (_convertAccount (aItem));
    aDst.setPaymentReference (_convertPaymentReference (aSrc.getPaymentReference ()));
    aDst.setConsolidatorPayable (aSrc.isConsolidatorPayable ());
    return aDst;
  }

  @Nullable
  private Ebi43SEPADirectDebitType _convertSEPADirectDebit (@Nullable final Ebi42SEPADirectDebitType aSrc,
                                                            @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43SEPADirectDebitType aDst = new Ebi43SEPADirectDebitType ();
    aDst.setType (_getEnum (aSrc.getType () == null ? null : aSrc.getType ().value (),
                            Ebi43SEPADirectDebitTypeType::fromValue,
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
  private Ebi43PaymentMethodType _convertPaymentMethod (@Nullable final Ebi42PaymentMethodType aSrc,
                                                        @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43PaymentMethodType aDst = new Ebi43PaymentMethodType ();
    aDst.setComment (aSrc.getComment ());
    if (aSrc.getNoPayment () != null)
      aDst.setNoPayment (new Ebi43NoPaymentType ());
    if (aSrc.getDirectDebit () != null)
      aDst.setDirectDebit (new Ebi43DirectDebitType ());
    aDst.setSEPADirectDebit (_convertSEPADirectDebit (aSrc.getSEPADirectDebit (), sPath + "/SEPADirectDebit"));
    aDst.setUniversalBankTransaction (_convertUniversalBankTransaction (aSrc.getUniversalBankTransaction ()));
    aDst.setPaymentMethodExtension (_convertPaymentMethodExtension (aSrc.getPaymentMethodExtension (),
                                                                    sPath + "/PaymentMethodExtension"));
    return aDst;
  }

  @NonNull
  private static Ebi43DiscountType _convertDiscount (@NonNull final Ebi42DiscountType aSrc)
  {
    final Ebi43DiscountType aDst = new Ebi43DiscountType ();
    aDst.setPaymentDate (aSrc.getPaymentDate ());
    aDst.setBaseAmount (aSrc.getBaseAmount ());
    aDst.setPercentage (aSrc.getPercentage ());
    aDst.setAmount (aSrc.getAmount ());
    return aDst;
  }

  @Nullable
  private Ebi43PaymentConditionsType _convertPaymentConditions (@Nullable final Ebi42PaymentConditionsType aSrc,
                                                                @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43PaymentConditionsType aDst = new Ebi43PaymentConditionsType ();
    aDst.setDueDate (aSrc.getDueDate ());
    for (final Ebi42DiscountType aItem : aSrc.getDiscount ())
      aDst.addDiscount (_convertDiscount (aItem));
    aDst.setMinimumPayment (aSrc.getMinimumPayment ());
    aDst.setComment (aSrc.getComment ());
    aDst.setPaymentConditionsExtension (_convertPaymentConditionsExtension (aSrc.getPaymentConditionsExtension (),
                                                                            sPath + "/PaymentConditionsExtension"));
    return aDst;
  }

  @Nullable
  private Ebi43PresentationDetailsType _convertPresentationDetails (@Nullable final Ebi42PresentationDetailsType aSrc,
                                                                    @NonNull final String sPath)
  {
    if (aSrc == null)
      return null;
    final Ebi43PresentationDetailsType aDst = new Ebi43PresentationDetailsType ();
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
  Ebi43InvoiceType convert (@NonNull final Ebi42InvoiceType aSrc)
  {
    final String sPath = "Invoice";
    final Ebi43InvoiceType aDst = new Ebi43InvoiceType ();

    // Any change of the signed content invalidates the signature, so it is not copied
    if (aSrc.getSignature () != null)
      m_aCtx.addWarning (sPath + "/Signature", "The XML signature was removed, because it is invalid after the upgrade");

    aDst.setInvoiceNumber (aSrc.getInvoiceNumber ());
    aDst.setInvoiceDate (aSrc.getInvoiceDate ());
    if (aSrc.getCancelledOriginalDocument () != null)
      aDst.setCancelledOriginalDocument (_convertCancelledOriginalDocument (aSrc.getCancelledOriginalDocument (),
                                                                            sPath + "/CancelledOriginalDocument"));
    int nIndex = 0;
    for (final Ebi42RelatedDocumentType aItem : aSrc.getRelatedDocument ())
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
                                    Ebi43DocumentTypeType::fromValue,
                                    sPath + "/@DocumentType",
                                    true));
    aDst.setInvoiceCurrency (aSrc.getInvoiceCurrency ());
    aDst.setManualProcessing (aSrc.isManualProcessing ());
    aDst.setDocumentTitle (aSrc.getDocumentTitle ());
    aDst.setLanguage (aSrc.getLanguage ());
    aDst.setIsDuplicate (aSrc.isIsDuplicate ());

    // Elements of earlier versions that are only added as Custom extension by the last step move
    // along to the new object
    m_aCtx.transferCarryOver (aSrc, aDst);
    return aDst;
  }
}
