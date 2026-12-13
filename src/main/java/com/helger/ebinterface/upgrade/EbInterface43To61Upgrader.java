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

import javax.xml.namespace.QName;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.annotation.style.VisibleForTesting;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.base.string.StringHelper;
import com.helger.ebinterface.EEbInterfaceVersion;
import com.helger.ebinterface.v43.Ebi43AbstractPartyType;
import com.helger.ebinterface.v43.Ebi43AccountType;
import com.helger.ebinterface.v43.Ebi43AdditionalInformationType;
import com.helger.ebinterface.v43.Ebi43AddressIdentifierType;
import com.helger.ebinterface.v43.Ebi43AddressType;
import com.helger.ebinterface.v43.Ebi43ArticleNumberType;
import com.helger.ebinterface.v43.Ebi43BelowTheLineItemType;
import com.helger.ebinterface.v43.Ebi43BillerType;
import com.helger.ebinterface.v43.Ebi43CancelledOriginalDocumentType;
import com.helger.ebinterface.v43.Ebi43ClassificationType;
import com.helger.ebinterface.v43.Ebi43CountryType;
import com.helger.ebinterface.v43.Ebi43DeliveryType;
import com.helger.ebinterface.v43.Ebi43DetailsType;
import com.helger.ebinterface.v43.Ebi43DiscountType;
import com.helger.ebinterface.v43.Ebi43DocumentTypeType;
import com.helger.ebinterface.v43.Ebi43FurtherIdentificationType;
import com.helger.ebinterface.v43.Ebi43InvoiceRecipientType;
import com.helger.ebinterface.v43.Ebi43InvoiceType;
import com.helger.ebinterface.v43.Ebi43ItemListType;
import com.helger.ebinterface.v43.Ebi43ListLineItemType;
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
import com.helger.ebinterface.v43.Ebi43TaxExemptionType;
import com.helger.ebinterface.v43.Ebi43TaxType;
import com.helger.ebinterface.v43.Ebi43UnitPriceType;
import com.helger.ebinterface.v43.Ebi43UnitType;
import com.helger.ebinterface.v43.Ebi43UniversalBankTransactionType;
import com.helger.ebinterface.v43.Ebi43VATItemType;
import com.helger.ebinterface.v43.Ebi43VATRateType;
import com.helger.ebinterface.v43.extensions.Ebi43BillerExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43DeliveryExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43InvoiceRecipientExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43InvoiceRootExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43ListLineItemExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43OrderingPartyExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43PaymentConditionsExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43PaymentMethodExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43ReductionAndSurchargeDetailsExtensionType;
import com.helger.ebinterface.v43.extensions.Ebi43TaxExtensionType;
import com.helger.ebinterface.v61.Ebi61AbstractPartyType;
import com.helger.ebinterface.v61.Ebi61AccountType;
import com.helger.ebinterface.v61.Ebi61AccountingCurrencyAmountType;
import com.helger.ebinterface.v61.Ebi61AdditionalInformationType;
import com.helger.ebinterface.v61.Ebi61AddressIdentifierType;
import com.helger.ebinterface.v61.Ebi61AddressType;
import com.helger.ebinterface.v61.Ebi61ArticleNumberType;
import com.helger.ebinterface.v61.Ebi61ArticleNumberTypeType;
import com.helger.ebinterface.v61.Ebi61BankCodeType;
import com.helger.ebinterface.v61.Ebi61BelowTheLineItemType;
import com.helger.ebinterface.v61.Ebi61BillerType;
import com.helger.ebinterface.v61.Ebi61CancelledOriginalDocumentType;
import com.helger.ebinterface.v61.Ebi61ClassificationType;
import com.helger.ebinterface.v61.Ebi61ContactType;
import com.helger.ebinterface.v61.Ebi61CountryType;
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
import com.helger.ebinterface.v61.Ebi61OtherTaxType;
import com.helger.ebinterface.v61.Ebi61OtherVATableTaxType;
import com.helger.ebinterface.v61.Ebi61PaymentConditionsType;
import com.helger.ebinterface.v61.Ebi61PaymentMethodType;
import com.helger.ebinterface.v61.Ebi61PaymentReferenceType;
import com.helger.ebinterface.v61.Ebi61PeriodType;
import com.helger.ebinterface.v61.Ebi61ReasonType;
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
import com.helger.xml.XMLFactory;

import jakarta.xml.bind.JAXBElement;

/**
 * Upgrade step from ebInterface 4.3 directly to 6.1. ebInterface 5.0 is skipped, because it cannot
 * represent e.g. below the line items and extensions.<br>
 * Everything that ebInterface 6.1 cannot represent natively (presentation details, discount flags,
 * the UVA tax codes, tax exemption codes, salutations without contact person and all
 * <code>ext:*Extension</code> elements incl. the SV extensions and <code>ext:Custom</code>) is kept
 * unchanged as an ebInterface 4.3 XML element in the <code>Extension/Custom</code> element of the
 * closest matching ebInterface 6.1 element. The <code>Custom/@ID</code> of these elements is
 * {@value #CUSTOM_ID_PREFIX} followed by the local name of the kept element (e.g.
 * <code>ebInterface-4.3-BillerExtension</code>). Elements carried over from older ebInterface
 * versions use the ID <code>ebInterface-</code><em>version</em><code>-</code><em>local name</em>
 * (e.g. <code>ebInterface-3.0.2-Custom</code>) or {@value #CUSTOM_ID_PREFIX_CARRY_OVER_UNKNOWN}
 * <em>local name</em> if the version cannot be determined from the namespace URI.
 *
 * @author Philip Helger
 * @since 8.2.0
 */
@NotThreadSafe
final class EbInterface43To61Upgrader
{
  /** The prefix of the <code>Custom/@ID</code> of all kept ebInterface 4.3 elements */
  static final String CUSTOM_ID_PREFIX = "ebInterface-4.3-";
  /** The prefix of the <code>Custom/@ID</code> of carry over elements of an unknown version */
  static final String CUSTOM_ID_PREFIX_CARRY_OVER_UNKNOWN = "ebInterface-older-";

  static final String TAX_CATEGORY_STANDARD_RATE = "S";
  static final String TAX_CATEGORY_REDUCED_RATE = "AA";
  static final String TAX_CATEGORY_NOT_TAXABLE = "O";
  static final String TAX_CATEGORY_EXEMPT = "E";
  static final String TAX_CATEGORY_EXPORT = "G";
  static final String TAX_CATEGORY_INTRA_COMMUNITY_SUPPLY = "K";
  static final String TAX_CATEGORY_REVERSE_CHARGE = "AE";
  static final String TAX_CATEGORY_ZERO_RATE = "Z";

  private static final String TAX_CODE_NOT_TAXABLE = "ATXXX";
  private static final BigDecimal STANDARD_VAT_RATE = BigDecimal.valueOf (20);
  private static final BigDecimal HUNDRED = BigDecimal.valueOf (100);
  private static final String VAT_ID_PLACEHOLDER_OLD = "00000000";
  private static final String VAT_ID_PLACEHOLDER_NEW = "ATU00000000";
  private static final String CURRENCY_EUR = "EUR";

  // Three generated classes are called "ObjectFactory" - only the 6.1 one is imported
  private static final com.helger.ebinterface.v43.ObjectFactory OF43 = new com.helger.ebinterface.v43.ObjectFactory ();
  private static final com.helger.ebinterface.v43.extensions.ObjectFactory OF43EXT = new com.helger.ebinterface.v43.extensions.ObjectFactory ();
  private static final ObjectFactory OF61 = new ObjectFactory ();

  private final EbInterfaceUpgradeContext m_aCtx;

  EbInterface43To61Upgrader (@NonNull final EbInterfaceUpgradeContext aCtx)
  {
    ValueEnforcer.notNull (aCtx, "Ctx");
    m_aCtx = aCtx;
  }

  /**
   * Create a DOM element containing only text, e.g. for an ebInterface 4.3 element with a simple
   * type that cannot be serialised with JAXB on its own.
   */
  @NonNull
  private static Element _createTextElement (@NonNull final QName aQName, @NonNull final String sText)
  {
    final Document aDoc = XMLFactory.newDocument ();
    final Element aElement = aDoc.createElementNS (aQName.getNamespaceURI (), aQName.getLocalPart ());
    aElement.appendChild (aDoc.createTextNode (sText));
    aDoc.appendChild (aElement);
    return aElement;
  }

  @NonNull
  private static String _getLocalName (@NonNull final Element aElement)
  {
    final String sLocalName = aElement.getLocalName ();
    return sLocalName != null ? sLocalName : aElement.getTagName ();
  }

  /**
   * Get the <code>Custom/@ID</code> for an element carried over from an older ebInterface version.
   * The version is determined from the namespace URI of the element, because older versions cannot
   * be represented in 6.1 other than as foreign XML in <code>Extension/Custom</code>.
   */
  @NonNull
  private static String _getCarryOverCustomID (@NonNull final Element aElement)
  {
    final EEbInterfaceVersion eVersion = EEbInterfaceVersion.getFromNamespaceURIOrNull (aElement.getNamespaceURI ());
    if (eVersion == null)
      return CUSTOM_ID_PREFIX_CARRY_OVER_UNKNOWN + _getLocalName (aElement);
    return "ebInterface-" + eVersion.getVersion ().getAsString (false, true) + "-" + _getLocalName (aElement);
  }

  /**
   * The 6.1 <code>Extension</code> requires at least one <code>Custom</code> element, so an empty
   * extension must not be emitted.
   */
  @Nullable
  private static Ebi61ExtensionType _nullIfEmpty (@NonNull final Ebi61ExtensionType aExt)
  {
    return aExt.hasCustomEntries () ? aExt : null;
  }

  /**
   * Add an element to an extension of 6.1 and add a warning.
   *
   * @param aDstExt
   *        The extension to add to.
   * @param sID
   *        The Custom ID to use.
   * @param aElement
   *        The element to add. If it is <code>null</code> an error is added.
   * @param sSrcPath
   *        The path of the source element.
   * @param sDstPath
   *        The path of the 6.1 element owning the extension.
   * @param sLostInfo
   *        The description of the information that has no equivalent in 6.1. If <code>null</code>
   *        the whole element is meant.
   */
  private void _addCustom (@NonNull final Ebi61ExtensionType aDstExt,
                           @NonNull final String sID,
                           @Nullable final Element aElement,
                           @NonNull final String sSrcPath,
                           @NonNull final String sDstPath,
                           @Nullable final String sLostInfo)
  {
    if (aElement == null)
    {
      m_aCtx.addError (sSrcPath,
                       "The element has no equivalent in ebInterface 6.1 and could not be converted to XML to keep it in '" +
                                 sDstPath +
                                 "/Extension/Custom'");
      return;
    }
    final Ebi61CustomType aCustom = new Ebi61CustomType ();
    aCustom.setID (sID);
    aCustom.setAny (aElement);
    aDstExt.addCustom (aCustom);
    final String sLocalName = _getLocalName (aElement);
    m_aCtx.addWarning (sSrcPath,
                       (sLostInfo != null ? sLostInfo : "The element '" + sLocalName + "'") +
                                 " has no equivalent in ebInterface 6.1. The element '" +
                                 sLocalName +
                                 "' is kept unchanged in '" +
                                 sDstPath +
                                 "/Extension/Custom' with the ID '" +
                                 sID +
                                 "'.");
  }

  /**
   * Keep an ebInterface 4.3 element without 6.1 equivalent in <code>Extension/Custom</code>, using
   * the ID {@value #CUSTOM_ID_PREFIX} followed by the local name of the element.
   */
  private void _addCustom43 (@NonNull final Ebi61ExtensionType aDstExt,
                             @Nullable final Element aElement,
                             @NonNull final String sSrcPath,
                             @NonNull final String sDstPath,
                             @Nullable final String sLostInfo)
  {
    final String sID = aElement == null ? CUSTOM_ID_PREFIX : CUSTOM_ID_PREFIX + _getLocalName (aElement);
    _addCustom (aDstExt, sID, aElement, sSrcPath, sDstPath, sLostInfo);
  }

  private void _addCustom43 (@NonNull final Ebi61ExtensionType aDstExt,
                             @Nullable final Element aElement,
                             @NonNull final String sSrcPath,
                             @NonNull final String sDstPath)
  {
    _addCustom43 (aDstExt, aElement, sSrcPath, sDstPath, null);
  }

  /**
   * Add all elements carried over from older ebInterface versions for the passed 4.3 object.
   */
  private void _addCarryOver (@NonNull final Object aSrcOwner,
                              @NonNull final Ebi61ExtensionType aDstExt,
                              @NonNull final String sPath)
  {
    for (final Element aElement : m_aCtx.removeCarryOverElements (aSrcOwner))
    {
      // Never share DOM nodes
      final Element aClone = (Element) aElement.cloneNode (true);
      _addCustom (aDstExt, _getCarryOverCustomID (aClone), aClone, sPath, sPath, null);
    }
  }

  @Nullable
  private static Ebi61DocumentTypeType _convertDocumentType (@Nullable final Ebi43DocumentTypeType eSrc)
  {
    return eSrc == null ? null : Ebi61DocumentTypeType.fromValue (eSrc.value ());
  }

  @Nullable
  private static Ebi61ClassificationType _convertClassification (@Nullable final Ebi43ClassificationType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61ClassificationType ret = new Ebi61ClassificationType ();
    ret.setValue (aSrc.getValue ());
    ret.setClassificationSchema (aSrc.getClassificationSchema ());
    return ret;
  }

  @Nullable
  private static Ebi61UnitType _convertUnit (@Nullable final Ebi43UnitType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61UnitType ret = new Ebi61UnitType ();
    ret.setValue (aSrc.getValue ());
    ret.setUnit (aSrc.getUnit ());
    return ret;
  }

  @Nullable
  private static Ebi61UnitPriceType _convertUnitPrice (@Nullable final Ebi43UnitPriceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61UnitPriceType ret = new Ebi61UnitPriceType ();
    ret.setValue (aSrc.getValue ());
    ret.setBaseQuantity (aSrc.getBaseQuantity ());
    return ret;
  }

  @Nullable
  private static Ebi61PeriodType _convertPeriod (@Nullable final Ebi43PeriodType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61PeriodType ret = new Ebi61PeriodType ();
    ret.setFromDate (aSrc.getFromDate ());
    ret.setToDate (aSrc.getToDate ());
    return ret;
  }

  @NonNull
  private static Ebi61AdditionalInformationType _createAdditionalInformation (@Nullable final String sKey,
                                                                             @Nullable final String sValue)
  {
    final Ebi61AdditionalInformationType ret = new Ebi61AdditionalInformationType ();
    ret.setKey (sKey);
    ret.setValue (sValue);
    return ret;
  }

  @NonNull
  private static Ebi61CancelledOriginalDocumentType _convertCancelledOriginalDocument (@NonNull final Ebi43CancelledOriginalDocumentType aSrc)
  {
    final Ebi61CancelledOriginalDocumentType ret = new Ebi61CancelledOriginalDocumentType ();
    ret.setInvoiceNumber (aSrc.getInvoiceNumber ());
    ret.setInvoiceDate (aSrc.getInvoiceDate ());
    ret.setDocumentType (_convertDocumentType (aSrc.getDocumentType ()));
    ret.setComment (aSrc.getComment ());
    return ret;
  }

  @NonNull
  private static Ebi61RelatedDocumentType _convertRelatedDocument (@NonNull final Ebi43RelatedDocumentType aSrc)
  {
    final Ebi61RelatedDocumentType ret = new Ebi61RelatedDocumentType ();
    ret.setInvoiceNumber (aSrc.getInvoiceNumber ());
    ret.setInvoiceDate (aSrc.getInvoiceDate ());
    ret.setDocumentType (_convertDocumentType (aSrc.getDocumentType ()));
    ret.setComment (aSrc.getComment ());
    return ret;
  }

  @Nullable
  private static Ebi61OrderReferenceType _convertOrderReference (@Nullable final Ebi43OrderReferenceType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61OrderReferenceType ret = new Ebi61OrderReferenceType ();
    ret.setOrderID (aSrc.getOrderID ());
    ret.setReferenceDate (aSrc.getReferenceDate ());
    ret.setDescription (aSrc.getDescription ());
    return ret;
  }

  @Nullable
  private static Ebi61OrderReferenceDetailType _convertOrderReferenceDetail (@Nullable final Ebi43OrderReferenceDetailType aSrc)
  {
    if (aSrc == null)
      return null;
    final Ebi61OrderReferenceDetailType ret = new Ebi61OrderReferenceDetailType ();
    ret.setOrderID (aSrc.getOrderID ());
    ret.setReferenceDate (aSrc.getReferenceDate ());
    ret.setDescription (aSrc.getDescription ());
    ret.setOrderPositionNumber (aSrc.getOrderPositionNumber ());
    return ret;
  }

  /**
   * Convert an address. Salutation and Contact are not part of the 6.1 address and are handled by
   * {@link #_convertContact(Ebi43AddressType, String)}. Since 5.0 the
   * AddressIdentifierType is a plain string instead of an enumeration and Phone and Email may occur
   * multiple times; since 6.0 AddressExtension is called AdditionalInformation.
   */
  @NonNull
  private static Ebi61AddressType _convertAddress (@NonNull final Ebi43AddressType aSrc)
  {
    final Ebi61AddressType ret = new Ebi61AddressType ();
    for (final Ebi43AddressIdentifierType aSrcID : aSrc.getAddressIdentifier ())
    {
      final Ebi61AddressIdentifierType aDstID = new Ebi61AddressIdentifierType ();
      aDstID.setValue (aSrcID.getValue ());
      // The 4.3 enumeration AddressIdentifierTypeType became a plain xs:string in 5.0
      if (aSrcID.getAddressIdentifierType () != null)
        aDstID.setAddressIdentifierType (aSrcID.getAddressIdentifierType ().value ());
      ret.addAddressIdentifier (aDstID);
    }
    ret.setName (aSrc.getName ());
    ret.setStreet (aSrc.getStreet ());
    ret.setPOBox (aSrc.getPOBox ());
    ret.setTown (aSrc.getTown ());
    ret.setZIP (aSrc.getZIP ());
    final Ebi43CountryType aSrcCountry = aSrc.getCountry ();
    if (aSrcCountry != null)
    {
      final Ebi61CountryType aDstCountry = new Ebi61CountryType ();
      aDstCountry.setValue (aSrcCountry.getValue ());
      aDstCountry.setCountryCode (aSrcCountry.getCountryCode ());
      ret.setCountry (aDstCountry);
    }
    // Phone and Email changed from 0..1 to 0..* in 5.0
    if (aSrc.getPhone () != null)
      ret.addPhone (aSrc.getPhone ());
    if (aSrc.getEmail () != null)
      ret.addEmail (aSrc.getEmail ());
    // AddressExtension was renamed to AdditionalInformation in 6.0
    for (final String sAddressExtension : aSrc.getAddressExtension ())
      ret.addAdditionalInformation (_createAdditionalInformation (null, sAddressExtension));
    return ret;
  }

  /**
   * Create the 6.1 contact from Address/Salutation and Address/Contact of 4.3. ebInterface 5.0
   * removed both from the address and introduced the sibling element Contact (with Salutation and
   * the mandatory Name) instead.
   *
   * @return <code>null</code> if no contact person is present.
   */
  @Nullable
  private Ebi61ContactType _convertContact (@NonNull final Ebi43AddressType aSrc, @NonNull final String sAddressPath)
  {
    if (aSrc.getContact () != null)
    {
      // Address/Salutation becomes Contact/Salutation, Address/Contact becomes Contact/Name
      final Ebi61ContactType ret = new Ebi61ContactType ();
      ret.setSalutation (aSrc.getSalutation ());
      ret.setName (aSrc.getContact ());
      return ret;
    }
    if (aSrc.getSalutation () != null)
    {
      // A Salutation without a contact person cannot be represented in a 6.1 Contact (Name is
      // mandatory), so it is dropped
      m_aCtx.addWarning (sAddressPath + "/Salutation",
                         "The salutation '" +
                                                       aSrc.getSalutation () +
                                                       "' has no contact person and was removed, because ebInterface 6.1 requires the name of the contact person");
    }
    return null;
  }

  /**
   * Convert the common party data. The VAT identification number placeholder for "no VAT ID" changed
   * from <code>00000000</code> to <code>ATU00000000</code> in 6.1, and the 4.3 Address/Salutation and
   * Address/Contact become the separate Contact element.
   */
  private void _convertAbstractParty (@NonNull final Ebi43AbstractPartyType aSrc,
                                      @NonNull final Ebi61AbstractPartyType aDst,
                                      @NonNull final String sPath)
  {
    final String sVATID = aSrc.getVATIdentificationNumber ();
    // The 6.1 specification requires "ATU00000000" instead of "00000000" if no VAT ID exists
    if (VAT_ID_PLACEHOLDER_OLD.equals (sVATID))
    {
      aDst.setVATIdentificationNumber (VAT_ID_PLACEHOLDER_NEW);
      m_aCtx.addWarning (sPath + "/VATIdentificationNumber",
                         "The VAT identification number placeholder '" +
                                                             VAT_ID_PLACEHOLDER_OLD +
                                                             "' was replaced with '" +
                                                             VAT_ID_PLACEHOLDER_NEW +
                                                             "' as required by ebInterface 6.1");
    }
    else
      aDst.setVATIdentificationNumber (sVATID);
    for (final Ebi43FurtherIdentificationType aSrcFI : aSrc.getFurtherIdentification ())
    {
      final Ebi61FurtherIdentificationType aDstFI = new Ebi61FurtherIdentificationType ();
      aDstFI.setValue (aSrcFI.getValue ());
      aDstFI.setIdentificationType (aSrcFI.getIdentificationType ());
      aDst.addFurtherIdentification (aDstFI);
    }
    aDst.setOrderReference (_convertOrderReference (aSrc.getOrderReference ()));
    final Ebi43AddressType aSrcAddress = aSrc.getAddress ();
    if (aSrcAddress != null)
    {
      aDst.setAddress (_convertAddress (aSrcAddress));
      // Salutation and Contact of the 4.3 Address move to the 6.1 Contact element
      aDst.setContact (_convertContact (aSrcAddress, sPath + "/Address"));
    }
  }

  /**
   * Convert the biller. The 4.3 <code>ext:BillerExtension</code> has no equivalent since 5.0 removed
   * the extension schema, so it is kept in <code>Extension/Custom</code>.
   */
  @NonNull
  private Ebi61BillerType _convertBiller (@NonNull final Ebi43BillerType aSrc, @NonNull final String sPath)
  {
    final Ebi61BillerType ret = new Ebi61BillerType ();
    final Ebi61ExtensionType aExt = new Ebi61ExtensionType ();
    _convertAbstractParty (aSrc, ret, sPath);
    ret.setInvoiceRecipientsBillerID (aSrc.getInvoiceRecipientsBillerID ());
    // ext:BillerExtension (incl. SV extension) is kept unchanged in Extension/Custom
    if (aSrc.getBillerExtension () != null)
      _addCustom43 (aExt,
                    EbInterfaceUpgradeContext.getAsElement (Ebi43BillerExtensionType.class,
                                                            OF43EXT::createBillerExtension,
                                                            aSrc.getBillerExtension ()),
                    sPath + "/BillerExtension",
                    sPath);
    ret.setExtension (_nullIfEmpty (aExt));
    return ret;
  }

  /**
   * Convert the invoice recipient. The 4.3 <code>ext:InvoiceRecipientExtension</code> has no
   * equivalent since 5.0 removed the extension schema, so it is kept in
   * <code>Extension/Custom</code>.
   */
  @NonNull
  private Ebi61InvoiceRecipientType _convertInvoiceRecipient (@NonNull final Ebi43InvoiceRecipientType aSrc,
                                                              @NonNull final String sPath)
  {
    final Ebi61InvoiceRecipientType ret = new Ebi61InvoiceRecipientType ();
    final Ebi61ExtensionType aExt = new Ebi61ExtensionType ();
    _convertAbstractParty (aSrc, ret, sPath);
    ret.setBillersInvoiceRecipientID (aSrc.getBillersInvoiceRecipientID ());
    ret.setAccountingArea (aSrc.getAccountingArea ());
    ret.setSubOrganizationID (aSrc.getSubOrganizationID ());
    // ext:InvoiceRecipientExtension (incl. SV extension) is kept unchanged in Extension/Custom
    if (aSrc.getInvoiceRecipientExtension () != null)
      _addCustom43 (aExt,
                    EbInterfaceUpgradeContext.getAsElement (Ebi43InvoiceRecipientExtensionType.class,
                                                            OF43EXT::createInvoiceRecipientExtension,
                                                            aSrc.getInvoiceRecipientExtension ()),
                    sPath + "/InvoiceRecipientExtension",
                    sPath);
    ret.setExtension (_nullIfEmpty (aExt));
    return ret;
  }

  /**
   * Convert the ordering party. The 4.3 <code>ext:OrderingPartyExtension</code> has no equivalent
   * since 5.0 removed the extension schema, so it is kept in <code>Extension/Custom</code>.
   */
  @NonNull
  private Ebi61OrderingPartyType _convertOrderingParty (@NonNull final Ebi43OrderingPartyType aSrc,
                                                        @NonNull final String sPath)
  {
    final Ebi61OrderingPartyType ret = new Ebi61OrderingPartyType ();
    final Ebi61ExtensionType aExt = new Ebi61ExtensionType ();
    _convertAbstractParty (aSrc, ret, sPath);
    ret.setBillersOrderingPartyID (aSrc.getBillersOrderingPartyID ());
    // ext:OrderingPartyExtension (incl. SV extension) is kept unchanged in Extension/Custom
    if (aSrc.getOrderingPartyExtension () != null)
      _addCustom43 (aExt,
                    EbInterfaceUpgradeContext.getAsElement (Ebi43OrderingPartyExtensionType.class,
                                                            OF43EXT::createOrderingPartyExtension,
                                                            aSrc.getOrderingPartyExtension ()),
                    sPath + "/OrderingPartyExtension",
                    sPath);
    ret.setExtension (_nullIfEmpty (aExt));
    return ret;
  }

  /**
   * Convert a delivery (root or line level). Salutation and Contact of the 4.3 address become the
   * Contact element of the delivery (new in 5.0), and the 4.3 <code>ext:DeliveryExtension</code> is
   * kept in <code>Extension/Custom</code>, because 5.0 removed the extension schema.
   */
  @NonNull
  private Ebi61DeliveryType _convertDelivery (@NonNull final Ebi43DeliveryType aSrc, @NonNull final String sPath)
  {
    final Ebi61DeliveryType ret = new Ebi61DeliveryType ();
    final Ebi61ExtensionType aExt = new Ebi61ExtensionType ();
    ret.setDeliveryID (aSrc.getDeliveryID ());
    ret.setDate (aSrc.getDate ());
    ret.setPeriod (_convertPeriod (aSrc.getPeriod ()));
    final Ebi43AddressType aSrcAddress = aSrc.getAddress ();
    if (aSrcAddress != null)
    {
      ret.setAddress (_convertAddress (aSrcAddress));
      // Salutation and Contact of the 4.3 Address move to the 6.1 Contact element
      ret.setContact (_convertContact (aSrcAddress, sPath + "/Address"));
    }
    ret.setDescription (aSrc.getDescription ());
    // ext:DeliveryExtension is kept unchanged in Extension/Custom
    if (aSrc.getDeliveryExtension () != null)
      _addCustom43 (aExt,
                    EbInterfaceUpgradeContext.getAsElement (Ebi43DeliveryExtensionType.class,
                                                            OF43EXT::createDeliveryExtension,
                                                            aSrc.getDeliveryExtension ()),
                    sPath + "/DeliveryExtension",
                    sPath);
    ret.setExtension (_nullIfEmpty (aExt));
    return ret;
  }

  /**
   * Derive the 6.1 TaxCategoryCode from the 4.3 VAT rate or tax exemption. The attribute is new and
   * mandatory since 5.0 (UNCL 5305 codes), but no specification defines a normative mapping from the
   * 4.3 UVA tax codes and tax exemption codes, so this is a best effort derivation.
   *
   * @param aVATRate
   *        The 4.3 VAT rate. May be <code>null</code>.
   * @param aTaxExemption
   *        The 4.3 tax exemption. May be <code>null</code>. Has precedence over the VAT rate.
   * @return The tax category code and never <code>null</code>.
   */
  @VisibleForTesting
  @NonNull
  static String getTaxCategoryCode (@Nullable final Ebi43VATRateType aVATRate,
                                    @Nullable final Ebi43TaxExemptionType aTaxExemption)
  {
    if (aTaxExemption != null)
    {
      // Codes of the ebInterface 4.3 appendix "Empfohlene Codes für Steuerbefreiungen"
      final String sCode = StringHelper.trim (aTaxExemption.getTaxExemptionCode ());
      // Reverse charge -> AE
      if ("RCH".equals (sCode))
        return TAX_CATEGORY_REVERSE_CHARGE;
      // Intra-community supply (Austrian IGL and German IGLDE) -> K
      if ("IGL".equals (sCode) || "IGLDE".equals (sCode))
        return TAX_CATEGORY_INTRA_COMMUNITY_SUPPLY;
      // Export to a third country -> G
      if ("SA7".equals (sCode))
        return TAX_CATEGORY_EXPORT;
      // All other (or no) exemption codes -> E (exempt)
      return TAX_CATEGORY_EXEMPT;
    }

    if (aVATRate != null)
    {
      // UVA tax code ATXXX means "not taxable" -> O
      if (TAX_CODE_NOT_TAXABLE.equals (aVATRate.getTaxCode ()))
        return TAX_CATEGORY_NOT_TAXABLE;

      // Austrian standard rate 20% -> S, any other positive rate -> AA (reduced rate)
      final BigDecimal aRate = aVATRate.getValue ();
      if (aRate != null && aRate.signum () > 0)
        return aRate.compareTo (STANDARD_VAT_RATE) == 0 ? TAX_CATEGORY_STANDARD_RATE : TAX_CATEGORY_REDUCED_RATE;
    }
    // A 0% rate without further information -> Z (zero rate, listed as relevant since 6.1)
    return TAX_CATEGORY_ZERO_RATE;
  }

  /**
   * Create a 6.1 tax item from the 4.3 VAT rate or tax exemption. ebInterface 5.0 replaced the
   * choice of VATRate and TaxExemption with TaxItem (TaxableAmount, TaxPercent with the mandatory
   * TaxCategoryCode, Comment). The UVA tax code and the tax exemption code have no equivalent and are
   * kept in <code>Extension/Custom</code>.
   *
   * @param sSrcPath
   *        Path of the 4.3 element containing VATRate or TaxExemption.
   * @param sDstPath
   *        Path of the created 6.1 TaxItem.
   * @param aTaxableAmount
   *        The taxable amount to use.
   * @param aVATRate
   *        4.3 VAT rate. May be <code>null</code>.
   * @param aTaxExemption
   *        4.3 tax exemption. May be <code>null</code>.
   * @return The created tax item. Never <code>null</code>.
   */
  @NonNull
  private Ebi61TaxItemType _createTaxItem (@NonNull final String sSrcPath,
                                           @NonNull final String sDstPath,
                                           @Nullable final BigDecimal aTaxableAmount,
                                           @Nullable final Ebi43VATRateType aVATRate,
                                           @Nullable final Ebi43TaxExemptionType aTaxExemption)
  {
    final Ebi61TaxItemType ret = new Ebi61TaxItemType ();
    final Ebi61ExtensionType aExt = new Ebi61ExtensionType ();
    ret.setTaxableAmount (aTaxableAmount);

    final Ebi61TaxPercentType aTaxPercent = new Ebi61TaxPercentType ();
    if (aTaxExemption != null)
    {
      // Tax exemptions have a rate of 0% and the exemption reason as comment
      aTaxPercent.setValue (BigDecimal.ZERO);
      ret.setComment (aTaxExemption.getValue ());
      // The TaxExemptionCode attribute has no equivalent in 6.1
      if (aTaxExemption.getTaxExemptionCode () != null)
        _addCustom43 (aExt,
                      EbInterfaceUpgradeContext.getAsElement (Ebi43TaxExemptionType.class,
                                                              OF43::createTaxExemption,
                                                              aTaxExemption),
                      sSrcPath + "/TaxExemption",
                      sDstPath,
                      "The tax exemption code '" + aTaxExemption.getTaxExemptionCode () + "'");
    }
    else
      if (aVATRate != null)
      {
        // VATRate becomes TaxPercent
        aTaxPercent.setValue (aVATRate.getValue ());
        // The UVA TaxCode attribute has no equivalent in 6.1
        if (aVATRate.getTaxCode () != null)
          _addCustom43 (aExt,
                        EbInterfaceUpgradeContext.getAsElement (Ebi43VATRateType.class, OF43::createVATRate, aVATRate),
                        sSrcPath + "/VATRate",
                        sDstPath,
                        "The UVA tax code '" + aVATRate.getTaxCode () + "'");
      }
      else
        m_aCtx.addError (sSrcPath, "Neither a VAT rate nor a tax exemption is present");
    // TaxCategoryCode is mandatory since 5.0 and derived from the 4.3 data
    aTaxPercent.setTaxCategoryCode (getTaxCategoryCode (aVATRate, aTaxExemption));
    ret.setTaxPercent (aTaxPercent);
    ret.setExtension (_nullIfEmpty (aExt));
    return ret;
  }

  private static void _convertReductionAndSurchargeBase (@NonNull final Ebi43ReductionAndSurchargeBaseType aSrc,
                                                         @NonNull final Ebi61ReductionAndSurchargeBaseType aDst)
  {
    aDst.setBaseAmount (aSrc.getBaseAmount ());
    aDst.setPercentage (aSrc.getPercentage ());
    aDst.setAmount (aSrc.getAmount ());
    aDst.setComment (aSrc.getComment ());
    aDst.setClassification (_convertClassification (aSrc.getClassification ()));
  }

  /**
   * Convert a root level reduction or surcharge. ebInterface 5.0 replaced its VATRate with a TaxItem
   * that requires a TaxableAmount, which does not exist in 4.3 and is therefore calculated.
   */
  @NonNull
  private Ebi61ReductionAndSurchargeType _convertReductionAndSurcharge (@NonNull final Ebi43ReductionAndSurchargeType aSrc,
                                                                        @NonNull final String sPath)
  {
    final Ebi61ReductionAndSurchargeType ret = new Ebi61ReductionAndSurchargeType ();
    _convertReductionAndSurchargeBase (aSrc, ret);

    // The TaxableAmount of the tax item is the amount of the reduction or surcharge
    BigDecimal aTaxableAmount = null;
    if (aSrc.getAmount () != null)
      aTaxableAmount = aSrc.getAmount ();
    else
      if (aSrc.getPercentage () != null && aSrc.getBaseAmount () != null)
        // Calculated from BaseAmount and Percentage, rounded to the 2 fraction digits of Decimal2Type
        aTaxableAmount = aSrc.getBaseAmount ()
                             .multiply (aSrc.getPercentage ())
                             .divide (HUNDRED, 2, RoundingMode.HALF_UP);
      else
        m_aCtx.addError (sPath,
                         "Neither 'Amount' nor 'Percentage' is present, so the mandatory 'TaxItem/TaxableAmount' cannot be determined");
    // VATRate is replaced with TaxItem
    ret.setTaxItem (_createTaxItem (sPath, sPath + "/TaxItem", aTaxableAmount, aSrc.getVATRate (), null));
    return ret;
  }

  /**
   * Convert an OtherVATableTax (root level) or an OtherVATableTaxListLineItem (line level). Since 5.0
   * both use the tax item structure: BaseAmount became TaxableAmount, Percentage became the mandatory
   * TaxPercent with the mandatory TaxCategoryCode, Amount became TaxAmount and Comment now precedes
   * TaxID. The VAT rate of the root level OtherVATableTax has no equivalent.
   */
  @NonNull
  private Ebi61OtherVATableTaxType _convertOtherVATableTax (@NonNull final Ebi43OtherVATableTaxBaseType aSrc,
                                                            @NonNull final String sPath)
  {
    final Ebi61OtherVATableTaxType ret = new Ebi61OtherVATableTaxType ();
    final Ebi61ExtensionType aExt = new Ebi61ExtensionType ();
    // BaseAmount was renamed to TaxableAmount in 5.0
    ret.setTaxableAmount (aSrc.getBaseAmount ());

    final Ebi61TaxPercentType aTaxPercent = new Ebi61TaxPercentType ();
    // Percentage was renamed to TaxPercent in 5.0
    if (aSrc.getPercentage () != null)
      aTaxPercent.setValue (aSrc.getPercentage ());
    else
    {
      // TaxPercent is mandatory in 6.1 but Percentage is optional in 4.3. The rate is derived from
      // Amount and BaseAmount, because no other source exists.
      final BigDecimal aBaseAmount = aSrc.getBaseAmount ();
      if (aSrc.getAmount () != null && aBaseAmount != null && aBaseAmount.signum () != 0)
      {
        final BigDecimal aPercent = aSrc.getAmount ().multiply (HUNDRED).divide (aBaseAmount, 2, RoundingMode.HALF_UP);
        aTaxPercent.setValue (aPercent);
        m_aCtx.addWarning (sPath + "/Percentage",
                           "The mandatory tax rate is missing and was calculated from 'Amount' and 'BaseAmount' as " +
                                                  aPercent.toPlainString ());
      }
      else
        m_aCtx.addError (sPath + "/Percentage",
                         "The mandatory tax rate is missing and cannot be calculated from 'Amount' and 'BaseAmount'");
    }
    // The ebInterface 6.1 specification (chapter 4.10, example) uses the category "O" for an
    // OtherVATableTax
    aTaxPercent.setTaxCategoryCode (TAX_CATEGORY_NOT_TAXABLE);
    ret.setTaxPercent (aTaxPercent);
    // Amount was renamed to TaxAmount in 5.0
    ret.setTaxAmount (aSrc.getAmount ());
    // In 4.3 TaxID precedes Comment, in 6.1 Comment precedes TaxID (handled by JAXB)
    ret.setComment (aSrc.getComment ());
    ret.setTaxID (aSrc.getTaxID ());

    if (aSrc instanceof final Ebi43OtherVATableTaxType aSrcRoot && aSrcRoot.getVATRate () != null)
    {
      // The VAT rate applicable to the other tax has no place in 6.1
      _addCustom43 (aExt,
                    EbInterfaceUpgradeContext.getAsElement (Ebi43VATRateType.class,
                                                            OF43::createVATRate,
                                                            aSrcRoot.getVATRate ()),
                    sPath + "/VATRate",
                    sPath,
                    "The VAT rate applicable to the other VATable tax");
    }
    ret.setExtension (_nullIfEmpty (aExt));
    return ret;
  }

  /**
   * Convert the root level reductions, surcharges and other VATable taxes, keeping their order. The
   * 4.3 <code>ext:ReductionAndSurchargeDetailsExtension</code> is kept in the
   * <code>Extension/Custom</code> of the invoice, because ReductionAndSurchargeDetails has no
   * Extension in 6.1.
   */
  @NonNull
  private Ebi61ReductionAndSurchargeDetailsType _convertReductionAndSurchargeDetails (@NonNull final Ebi43ReductionAndSurchargeDetailsType aSrc,
                                                                                      @NonNull final String sPath,
                                                                                      @NonNull final Ebi61ExtensionType aInvoiceExt)
  {
    final Ebi61ReductionAndSurchargeDetailsType ret = new Ebi61ReductionAndSurchargeDetailsType ();
    int nReduction = 0;
    int nSurcharge = 0;
    int nOtherVATableTax = 0;
    for (final JAXBElement <?> aJE : aSrc.getReductionOrSurchargeOrOtherVATableTax ())
    {
      final String sLocalName = aJE.getName ().getLocalPart ();
      final Object aValue = aJE.getValue ();
      if ("Reduction".equals (sLocalName) && aValue instanceof final Ebi43ReductionAndSurchargeType aReduction)
      {
        final String sItemPath = EbInterfaceUpgradeContext.getPath (sPath, sLocalName, nReduction++);
        ret.getReductionOrSurchargeOrOtherVATableTax ()
           .add (OF61.createReduction (_convertReductionAndSurcharge (aReduction, sItemPath)));
      }
      else
        if ("Surcharge".equals (sLocalName) && aValue instanceof final Ebi43ReductionAndSurchargeType aSurcharge)
        {
          final String sItemPath = EbInterfaceUpgradeContext.getPath (sPath, sLocalName, nSurcharge++);
          ret.getReductionOrSurchargeOrOtherVATableTax ()
             .add (OF61.createSurcharge (_convertReductionAndSurcharge (aSurcharge, sItemPath)));
        }
        else
          if ("OtherVATableTax".equals (sLocalName) && aValue instanceof final Ebi43OtherVATableTaxType aOVT)
          {
            final String sItemPath = EbInterfaceUpgradeContext.getPath (sPath, sLocalName, nOtherVATableTax++);
            ret.getReductionOrSurchargeOrOtherVATableTax ()
               .add (OF61.createOtherVATableTax (_convertOtherVATableTax (aOVT, sItemPath)));
          }
          else
            m_aCtx.addError (sPath + "/" + sLocalName, "Unsupported element");
    }
    if (aSrc.getReductionAndSurchargeDetailsExtension () != null)
    {
      // ReductionAndSurchargeDetails has no Extension in 6.1
      _addCustom43 (aInvoiceExt,
                    EbInterfaceUpgradeContext.getAsElement (Ebi43ReductionAndSurchargeDetailsExtensionType.class,
                                                            OF43EXT::createReductionAndSurchargeDetailsExtension,
                                                            aSrc.getReductionAndSurchargeDetailsExtension ()),
                    sPath + "/ReductionAndSurchargeDetailsExtension",
                    "Invoice");
    }
    return ret;
  }

  @NonNull
  private Ebi61ReductionAndSurchargeListLineItemDetailsType _convertReductionAndSurchargeListLineItemDetails (@NonNull final Ebi43ReductionAndSurchargeListLineItemDetailsType aSrc,
                                                                                                              @NonNull final String sPath)
  {
    final Ebi61ReductionAndSurchargeListLineItemDetailsType ret = new Ebi61ReductionAndSurchargeListLineItemDetailsType ();
    int nOtherVATableTax = 0;
    for (final JAXBElement <?> aJE : aSrc.getReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem ())
    {
      final String sLocalName = aJE.getName ().getLocalPart ();
      final Object aValue = aJE.getValue ();
      if ("ReductionListLineItem".equals (sLocalName) &&
          aValue instanceof final Ebi43ReductionAndSurchargeBaseType aReduction)
      {
        final Ebi61ReductionAndSurchargeBaseType aDst = new Ebi61ReductionAndSurchargeBaseType ();
        _convertReductionAndSurchargeBase (aReduction, aDst);
        ret.getReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem ()
           .add (OF61.createReductionListLineItem (aDst));
      }
      else
        if ("SurchargeListLineItem".equals (sLocalName) &&
            aValue instanceof final Ebi43ReductionAndSurchargeBaseType aSurcharge)
        {
          final Ebi61ReductionAndSurchargeBaseType aDst = new Ebi61ReductionAndSurchargeBaseType ();
          _convertReductionAndSurchargeBase (aSurcharge, aDst);
          ret.getReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem ()
             .add (OF61.createSurchargeListLineItem (aDst));
        }
        else
          if ("OtherVATableTaxListLineItem".equals (sLocalName) &&
              aValue instanceof final Ebi43OtherVATableTaxBaseType aOVT)
          {
            // OtherVATableTaxListLineItem changed from OtherVATableTaxBaseType to OtherVATableTaxType
            // in 5.0
            final String sItemPath = EbInterfaceUpgradeContext.getPath (sPath, sLocalName, nOtherVATableTax++);
            ret.getReductionListLineItemOrSurchargeListLineItemOrOtherVATableTaxListLineItem ()
               .add (OF61.createOtherVATableTaxListLineItem (_convertOtherVATableTax (aOVT, sItemPath)));
          }
          else
            m_aCtx.addError (sPath + "/" + sLocalName, "Unsupported element");
    }
    return ret;
  }

  /**
   * Convert the 4.3 ListLineItem/AdditionalInformation. Classification moves one level up, all
   * other elements become AdditionalInformation elements with the keys recommended by ebInterface
   * 6.1 chapter 4.9.1.
   */
  private static void _convertAdditionalInformation (@NonNull final Ebi43AdditionalInformationType aSrc,
                                                     @NonNull final Ebi61ListLineItemType aDst)
  {
    // Classification moved from AdditionalInformation to ListLineItem in 5.0
    for (final Ebi43ClassificationType aClassification : aSrc.getClassification ())
      aDst.addClassification (_convertClassification (aClassification));
    // All other child elements become key/value AdditionalInformation elements
    for (final String sSerialNumber : aSrc.getSerialNumber ())
      aDst.addAdditionalInformation (_createAdditionalInformation ("SerialNumber", sSerialNumber));
    for (final String sChargeNumber : aSrc.getChargeNumber ())
      aDst.addAdditionalInformation (_createAdditionalInformation ("ChargeNumber", sChargeNumber));
    final Ebi43UnitType aAlternativeQuantity = aSrc.getAlternativeQuantity ();
    if (aAlternativeQuantity != null)
    {
      // Value and unit are split into two entries
      if (aAlternativeQuantity.getValue () != null)
        aDst.addAdditionalInformation (_createAdditionalInformation ("AlternativeQuantity",
                                                                     aAlternativeQuantity.getValue ().toPlainString ()));
      if (aAlternativeQuantity.getUnit () != null)
        aDst.addAdditionalInformation (_createAdditionalInformation ("AlternativeQuantityUnit",
                                                                     aAlternativeQuantity.getUnit ()));
    }
    if (aSrc.getSize () != null)
      aDst.addAdditionalInformation (_createAdditionalInformation ("Size", aSrc.getSize ()));
    final Ebi43UnitType aWeight = aSrc.getWeight ();
    if (aWeight != null)
    {
      // Value and unit are split into two entries
      if (aWeight.getValue () != null)
        aDst.addAdditionalInformation (_createAdditionalInformation ("Weight", aWeight.getValue ().toPlainString ()));
      if (aWeight.getUnit () != null)
        aDst.addAdditionalInformation (_createAdditionalInformation ("WeightUnit", aWeight.getUnit ()));
    }
    if (aSrc.getBoxes () != null)
      aDst.addAdditionalInformation (_createAdditionalInformation ("Boxes", aSrc.getBoxes ().toString ()));
    if (aSrc.getColor () != null)
      aDst.addAdditionalInformation (_createAdditionalInformation ("Color", aSrc.getColor ()));
  }

  /**
   * Convert a list line item. Since 5.0 VATRate or TaxExemption is replaced with a TaxItem directly
   * before LineItemAmount, DiscountFlag was removed and AdditionalInformation was restructured. The
   * DiscountFlag and the 4.3 <code>ext:ListLineItemExtension</code> are kept in
   * <code>Extension/Custom</code>.
   */
  @NonNull
  private Ebi61ListLineItemType _convertListLineItem (@NonNull final Ebi43ListLineItemType aSrc,
                                                      @NonNull final String sPath)
  {
    final Ebi61ListLineItemType ret = new Ebi61ListLineItemType ();
    final Ebi61ExtensionType aExt = new Ebi61ExtensionType ();
    ret.setPositionNumber (aSrc.getPositionNumber ());
    for (final String sDescription : aSrc.getDescription ())
      ret.addDescription (sDescription);
    for (final Ebi43ArticleNumberType aSrcAN : aSrc.getArticleNumber ())
    {
      final Ebi61ArticleNumberType aDstAN = new Ebi61ArticleNumberType ();
      aDstAN.setValue (aSrcAN.getValue ());
      if (aSrcAN.getArticleNumberType () != null)
        aDstAN.setArticleNumberType (Ebi61ArticleNumberTypeType.fromValue (aSrcAN.getArticleNumberType ().value ()));
      ret.addArticleNumber (aDstAN);
    }
    ret.setQuantity (_convertUnit (aSrc.getQuantity ()));
    ret.setUnitPrice (_convertUnitPrice (aSrc.getUnitPrice ()));
    // DiscountFlag was removed in 5.0 - it is kept in Extension/Custom
    if (aSrc.isDiscountFlag () != null)
      _addCustom43 (aExt,
                    _createTextElement (OF43.createDiscountFlag (aSrc.isDiscountFlag ()).getName (),
                                        aSrc.isDiscountFlag ().toString ()),
                    sPath + "/DiscountFlag",
                    sPath);
    if (aSrc.getReductionAndSurchargeListLineItemDetails () != null)
    {
      final String sRSPath = sPath + "/ReductionAndSurchargeListLineItemDetails";
      ret.setReductionAndSurchargeListLineItemDetails (_convertReductionAndSurchargeListLineItemDetails (aSrc.getReductionAndSurchargeListLineItemDetails (),
                                                                                                        sRSPath));
    }
    if (aSrc.getDelivery () != null)
      ret.setDelivery (_convertDelivery (aSrc.getDelivery (), sPath + "/Delivery"));
    ret.setBillersOrderReference (_convertOrderReferenceDetail (aSrc.getBillersOrderReference ()));
    ret.setInvoiceRecipientsOrderReference (_convertOrderReferenceDetail (aSrc.getInvoiceRecipientsOrderReference ()));
    // AdditionalInformation is split into Classification and key/value AdditionalInformation
    if (aSrc.getAdditionalInformation () != null)
      _convertAdditionalInformation (aSrc.getAdditionalInformation (), ret);

    // Line level: the taxable amount is the net amount of the line. According to ebInterface 4.3
    // chapter 3.9.1 and 6.1 chapter 4.9.1, LineItemAmount already contains the amounts of all
    // OtherVATableTaxListLineItems
    ret.setTaxItem (_createTaxItem (sPath,
                                    sPath + "/TaxItem",
                                    aSrc.getLineItemAmount (),
                                    aSrc.getVATRate (),
                                    aSrc.getTaxExemption ()));
    ret.setLineItemAmount (aSrc.getLineItemAmount ());

    // ext:ListLineItemExtension (incl. SV extension) is kept unchanged in Extension/Custom
    final Ebi43ListLineItemExtensionType aSrcExt = aSrc.getListLineItemExtension ();
    if (aSrcExt != null)
      _addCustom43 (aExt,
                    EbInterfaceUpgradeContext.getAsElement (Ebi43ListLineItemExtensionType.class,
                                                            OF43EXT::createListLineItemExtension,
                                                            aSrcExt),
                    sPath + "/ListLineItemExtension",
                    sPath);
    // Elements carried over from versions before 4.3
    _addCarryOver (aSrc, aExt, sPath);
    ret.setExtension (_nullIfEmpty (aExt));
    return ret;
  }

  @NonNull
  private static Ebi61BelowTheLineItemType _convertBelowTheLineItem (@NonNull final Ebi43BelowTheLineItemType aSrc)
  {
    final Ebi61BelowTheLineItemType ret = new Ebi61BelowTheLineItemType ();
    ret.setDescription (aSrc.getDescription ());
    ret.setLineItemAmount (aSrc.getLineItemAmount ());
    final Ebi43ReasonType aSrcReason = aSrc.getReason ();
    if (aSrcReason != null)
    {
      final Ebi61ReasonType aDstReason = new Ebi61ReasonType ();
      aDstReason.setValue (aSrcReason.getValue ());
      aDstReason.setDate (aSrcReason.getDate ());
      ret.setReason (aDstReason);
    }
    return ret;
  }

  @NonNull
  private Ebi61DetailsType _convertDetails (@NonNull final Ebi43DetailsType aSrc, @NonNull final String sPath)
  {
    final Ebi61DetailsType ret = new Ebi61DetailsType ();
    ret.setHeaderDescription (aSrc.getHeaderDescription ());
    int nItemList = 0;
    for (final Ebi43ItemListType aSrcItemList : aSrc.getItemList ())
    {
      final String sItemListPath = EbInterfaceUpgradeContext.getPath (sPath, "ItemList", nItemList++);
      final Ebi61ItemListType aDstItemList = new Ebi61ItemListType ();
      aDstItemList.setHeaderDescription (aSrcItemList.getHeaderDescription ());
      int nListLineItem = 0;
      for (final Ebi43ListLineItemType aSrcLine : aSrcItemList.getListLineItem ())
        aDstItemList.addListLineItem (_convertListLineItem (aSrcLine,
                                                            EbInterfaceUpgradeContext.getPath (sItemListPath,
                                                                                               "ListLineItem",
                                                                                               nListLineItem++)));
      aDstItemList.setFooterDescription (aSrcItemList.getFooterDescription ());
      ret.addItemList (aDstItemList);
    }
    ret.setFooterDescription (aSrc.getFooterDescription ());
    // BelowTheLineItem was removed in 5.0 and reintroduced with the same structure in 6.1
    for (final Ebi43BelowTheLineItemType aSrcBTL : aSrc.getBelowTheLineItem ())
      ret.addBelowTheLineItem (_convertBelowTheLineItem (aSrcBTL));
    return ret;
  }

  /**
   * Convert the root level tax. ebInterface 5.0 removed the VAT wrapper and replaced each VATItem with
   * a TaxItem (TaxedAmount became TaxableAmount, Amount became TaxAmount); 6.0 renamed OtherTax/Amount
   * to TaxAmount. The 4.3 <code>ext:TaxExtension</code> is kept in <code>Extension/Custom</code>.
   */
  @NonNull
  private Ebi61TaxType _convertTax (@NonNull final Ebi43TaxType aSrc,
                                    @NonNull final String sPath,
                                    @Nullable final String sInvoiceCurrency)
  {
    final Ebi61TaxType ret = new Ebi61TaxType ();
    final Ebi61ExtensionType aExt = new Ebi61ExtensionType ();
    final boolean bIsEUR = CURRENCY_EUR.equals (sInvoiceCurrency);
    // The intermediate element VAT was removed in 5.0: each VAT/VATItem becomes a Tax/TaxItem
    if (aSrc.getVAT () != null)
    {
      int nIndex = 0;
      for (final Ebi43VATItemType aSrcItem : aSrc.getVAT ().getVATItem ())
      {
        final String sSrcPath = EbInterfaceUpgradeContext.getPath (sPath + "/VAT", "VATItem", nIndex);
        final String sDstPath = EbInterfaceUpgradeContext.getPath (sPath, "TaxItem", nIndex);
        nIndex++;
        // TaxedAmount was renamed to TaxableAmount in 5.0
        final Ebi61TaxItemType aDstItem = _createTaxItem (sSrcPath,
                                                          sDstPath,
                                                          aSrcItem.getTaxedAmount (),
                                                          aSrcItem.getVATRate (),
                                                          aSrcItem.getTaxExemption ());
        // Amount was renamed to TaxAmount in 5.0
        aDstItem.setTaxAmount (aSrcItem.getAmount ());
        if (aSrcItem.getAccountingCurrencyAmount () != null)
        {
          final Ebi61AccountingCurrencyAmountType aDstACA = new Ebi61AccountingCurrencyAmountType ();
          aDstACA.setValue (aSrcItem.getAccountingCurrencyAmount ().getValue ());
          aDstACA.setCurrency (aSrcItem.getAccountingCurrencyAmount ().getCurrency ());
          aDstItem.setAccountingCurrencyAmount (aDstACA);
        }
        else
          // For non-EUR invoices the VAT amount in EUR is required by business rule (not by the
          // XSD) and cannot be calculated without an exchange rate
          if (!bIsEUR)
            m_aCtx.addWarning (sSrcPath,
                               "The invoice is not in EUR, but no 'AccountingCurrencyAmount' is present. ebInterface 6.1 expects the VAT amount in EUR in this element.");
        ret.addTaxItem (aDstItem);
      }
    }
    for (final Ebi43OtherTaxType aSrcOther : aSrc.getOtherTax ())
    {
      final Ebi61OtherTaxType aDstOther = new Ebi61OtherTaxType ();
      // Amount was renamed to TaxAmount in 6.0 and now precedes Comment (handled by JAXB)
      aDstOther.setTaxAmount (aSrcOther.getAmount ());
      aDstOther.setComment (aSrcOther.getComment ());
      ret.addOtherTax (aDstOther);
    }
    // ext:TaxExtension is kept unchanged in Extension/Custom
    final Ebi43TaxExtensionType aSrcExt = aSrc.getTaxExtension ();
    if (aSrcExt != null)
      _addCustom43 (aExt,
                    EbInterfaceUpgradeContext.getAsElement (Ebi43TaxExtensionType.class,
                                                            OF43EXT::createTaxExtension,
                                                            aSrcExt),
                    sPath + "/TaxExtension",
                    sPath);
    ret.setExtension (_nullIfEmpty (aExt));
    return ret;
  }

  @NonNull
  private static Ebi61AccountType _convertAccount (@NonNull final Ebi43AccountType aSrc)
  {
    final Ebi61AccountType ret = new Ebi61AccountType ();
    ret.setBankName (aSrc.getBankName ());
    if (aSrc.getBankCode () != null)
    {
      final Ebi61BankCodeType aDstBankCode = new Ebi61BankCodeType ();
      aDstBankCode.setValue (aSrc.getBankCode ().getValue ());
      aDstBankCode.setBankCodeType (aSrc.getBankCode ().getBankCodeType ());
      ret.setBankCode (aDstBankCode);
    }
    ret.setBIC (aSrc.getBIC ());
    ret.setBankAccountNr (aSrc.getBankAccountNr ());
    ret.setIBAN (aSrc.getIBAN ());
    ret.setBankAccountOwner (aSrc.getBankAccountOwner ());
    return ret;
  }

  @NonNull
  private static Ebi61UniversalBankTransactionType _convertUniversalBankTransaction (@NonNull final Ebi43UniversalBankTransactionType aSrc)
  {
    final Ebi61UniversalBankTransactionType ret = new Ebi61UniversalBankTransactionType ();
    for (final Ebi43AccountType aSrcAccount : aSrc.getBeneficiaryAccount ())
      ret.addBeneficiaryAccount (_convertAccount (aSrcAccount));
    final Ebi43PaymentReferenceType aSrcPR = aSrc.getPaymentReference ();
    if (aSrcPR != null)
    {
      final Ebi61PaymentReferenceType aDstPR = new Ebi61PaymentReferenceType ();
      aDstPR.setValue (aSrcPR.getValue ());
      aDstPR.setCheckSum (aSrcPR.getCheckSum ());
      ret.setPaymentReference (aDstPR);
    }
    ret.setConsolidatorPayable (aSrc.isConsolidatorPayable ());
    return ret;
  }

  @NonNull
  private static Ebi61SEPADirectDebitType _convertSEPADirectDebit (@NonNull final Ebi43SEPADirectDebitType aSrc)
  {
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

  /**
   * Convert the payment method. ebInterface 5.0 removed DirectDebit in favour of SEPADirectDebit,
   * and the 4.3 <code>ext:PaymentMethodExtension</code> is kept in <code>Extension/Custom</code>.
   */
  @NonNull
  private Ebi61PaymentMethodType _convertPaymentMethod (@NonNull final Ebi43PaymentMethodType aSrc,
                                                        @NonNull final String sPath)
  {
    final Ebi61PaymentMethodType ret = new Ebi61PaymentMethodType ();
    final Ebi61ExtensionType aExt = new Ebi61ExtensionType ();
    ret.setComment (aSrc.getComment ());
    if (aSrc.getNoPayment () != null)
      ret.setNoPayment (new Ebi61NoPaymentType ());
    if (aSrc.getDirectDebit () != null)
    {
      // ebInterface 5.0 change log: "DirectDebit ... entfernt. Es ist ausschließlich das Element
      // SEPADirectDebit zu verwenden."
      ret.setSEPADirectDebit (new Ebi61SEPADirectDebitType ());
      m_aCtx.addWarning (sPath + "/DirectDebit",
                         "The element 'DirectDebit' does not exist in ebInterface 6.1 and was replaced with an empty 'SEPADirectDebit' element");
    }
    if (aSrc.getSEPADirectDebit () != null)
      ret.setSEPADirectDebit (_convertSEPADirectDebit (aSrc.getSEPADirectDebit ()));
    if (aSrc.getUniversalBankTransaction () != null)
      ret.setUniversalBankTransaction (_convertUniversalBankTransaction (aSrc.getUniversalBankTransaction ()));
    // ext:PaymentMethodExtension is kept unchanged in Extension/Custom
    if (aSrc.getPaymentMethodExtension () != null)
      _addCustom43 (aExt,
                    EbInterfaceUpgradeContext.getAsElement (Ebi43PaymentMethodExtensionType.class,
                                                            OF43EXT::createPaymentMethodExtension,
                                                            aSrc.getPaymentMethodExtension ()),
                    sPath + "/PaymentMethodExtension",
                    sPath);
    ret.setExtension (_nullIfEmpty (aExt));
    return ret;
  }

  /**
   * Convert the payment conditions. The 4.3 <code>ext:PaymentConditionsExtension</code> has no
   * equivalent since 5.0 removed the extension schema, so it is kept in
   * <code>Extension/Custom</code>.
   */
  @NonNull
  private Ebi61PaymentConditionsType _convertPaymentConditions (@NonNull final Ebi43PaymentConditionsType aSrc,
                                                                @NonNull final String sPath)
  {
    final Ebi61PaymentConditionsType ret = new Ebi61PaymentConditionsType ();
    final Ebi61ExtensionType aExt = new Ebi61ExtensionType ();
    ret.setDueDate (aSrc.getDueDate ());
    for (final Ebi43DiscountType aSrcDiscount : aSrc.getDiscount ())
    {
      final Ebi61DiscountType aDstDiscount = new Ebi61DiscountType ();
      aDstDiscount.setPaymentDate (aSrcDiscount.getPaymentDate ());
      aDstDiscount.setBaseAmount (aSrcDiscount.getBaseAmount ());
      aDstDiscount.setPercentage (aSrcDiscount.getPercentage ());
      aDstDiscount.setAmount (aSrcDiscount.getAmount ());
      ret.addDiscount (aDstDiscount);
    }
    ret.setMinimumPayment (aSrc.getMinimumPayment ());
    ret.setComment (aSrc.getComment ());
    // ext:PaymentConditionsExtension is kept unchanged in Extension/Custom
    if (aSrc.getPaymentConditionsExtension () != null)
      _addCustom43 (aExt,
                    EbInterfaceUpgradeContext.getAsElement (Ebi43PaymentConditionsExtensionType.class,
                                                            OF43EXT::createPaymentConditionsExtension,
                                                            aSrc.getPaymentConditionsExtension ()),
                    sPath + "/PaymentConditionsExtension",
                    sPath);
    ret.setExtension (_nullIfEmpty (aExt));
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
  Ebi61InvoiceType convert (@NonNull final Ebi43InvoiceType aSrc)
  {
    final String sPath = "Invoice";
    final Ebi61InvoiceType ret = new Ebi61InvoiceType ();
    final Ebi61ExtensionType aExt = new Ebi61ExtensionType ();

    // ebInterface 5.0 removed dsig:Signature; it would be invalid anyway, because all element
    // namespaces change. It is dropped with a warning.
    if (aSrc.getSignature () != null)
      m_aCtx.addWarning (sPath + "/Signature", "The XML signature was removed, because it is invalid after the upgrade");

    ret.setGeneratingSystem (aSrc.getGeneratingSystem ());
    ret.setDocumentType (_convertDocumentType (aSrc.getDocumentType ()));
    ret.setInvoiceCurrency (aSrc.getInvoiceCurrency ());
    ret.setManualProcessing (aSrc.isManualProcessing ());
    ret.setDocumentTitle (aSrc.getDocumentTitle ());
    // Since 6.0 the language is an ISO 639-1 (2 letters) instead of an ISO 639-2 (3 letters) code.
    // Codes without a 2 letter equivalent are dropped with a warning.
    if (aSrc.getLanguage () != null)
    {
      final String sLanguage = EbInterfaceLanguageHelper.getTwoLetterCode (aSrc.getLanguage ());
      if (sLanguage != null)
        ret.setLanguage (sLanguage);
      else
        m_aCtx.addWarning (sPath + "/@Language",
                           "The language code '" +
                                                 aSrc.getLanguage () +
                                                 "' has no ISO 639-1 equivalent and was removed");
    }
    ret.setIsDuplicate (aSrc.isIsDuplicate ());

    ret.setInvoiceNumber (aSrc.getInvoiceNumber ());
    ret.setInvoiceDate (aSrc.getInvoiceDate ());
    if (aSrc.getCancelledOriginalDocument () != null)
      ret.setCancelledOriginalDocument (_convertCancelledOriginalDocument (aSrc.getCancelledOriginalDocument ()));
    for (final Ebi43RelatedDocumentType aSrcRD : aSrc.getRelatedDocument ())
      ret.addRelatedDocument (_convertRelatedDocument (aSrcRD));
    if (aSrc.getDelivery () != null)
      ret.setDelivery (_convertDelivery (aSrc.getDelivery (), sPath + "/Delivery"));
    if (aSrc.getBiller () != null)
      ret.setBiller (_convertBiller (aSrc.getBiller (), sPath + "/Biller"));
    if (aSrc.getInvoiceRecipient () != null)
      ret.setInvoiceRecipient (_convertInvoiceRecipient (aSrc.getInvoiceRecipient (), sPath + "/InvoiceRecipient"));
    if (aSrc.getOrderingParty () != null)
      ret.setOrderingParty (_convertOrderingParty (aSrc.getOrderingParty (), sPath + "/OrderingParty"));
    if (aSrc.getDetails () != null)
      ret.setDetails (_convertDetails (aSrc.getDetails (), sPath + "/Details"));
    if (aSrc.getReductionAndSurchargeDetails () != null)
      ret.setReductionAndSurchargeDetails (_convertReductionAndSurchargeDetails (aSrc.getReductionAndSurchargeDetails (),
                                                                                 sPath + "/ReductionAndSurchargeDetails",
                                                                                 aExt));
    if (aSrc.getTax () != null)
      ret.setTax (_convertTax (aSrc.getTax (), sPath + "/Tax", aSrc.getInvoiceCurrency ()));
    ret.setTotalGrossAmount (aSrc.getTotalGrossAmount ());
    // PrepaidAmount and RoundingAmount do not exist in 4.3. If absent, 0 is assumed (ebInterface
    // 6.1 chapter 4.1), so PayableAmount stays consistent
    ret.setPayableAmount (aSrc.getPayableAmount ());
    if (aSrc.getPaymentMethod () != null)
      ret.setPaymentMethod (_convertPaymentMethod (aSrc.getPaymentMethod (), sPath + "/PaymentMethod"));
    if (aSrc.getPaymentConditions () != null)
      ret.setPaymentConditions (_convertPaymentConditions (aSrc.getPaymentConditions (), sPath + "/PaymentConditions"));
    // PresentationDetails was removed in 5.0 - it is kept unchanged in Extension/Custom
    final Ebi43PresentationDetailsType aSrcPD = aSrc.getPresentationDetails ();
    if (aSrcPD != null)
      _addCustom43 (aExt,
                    EbInterfaceUpgradeContext.getAsElement (Ebi43PresentationDetailsType.class,
                                                            OF43::createPresentationDetails,
                                                            aSrcPD),
                    sPath + "/PresentationDetails",
                    sPath);
    ret.setComment (aSrc.getComment ());
    // ext:InvoiceRootExtension is kept unchanged in Extension/Custom
    final Ebi43InvoiceRootExtensionType aSrcRootExt = aSrc.getInvoiceRootExtension ();
    if (aSrcRootExt != null)
      _addCustom43 (aExt,
                    EbInterfaceUpgradeContext.getAsElement (Ebi43InvoiceRootExtensionType.class,
                                                            OF43EXT::createInvoiceRootExtension,
                                                            aSrcRootExt),
                    sPath + "/InvoiceRootExtension",
                    sPath);
    // Elements carried over from versions before 4.3
    _addCarryOver (aSrc, aExt, sPath);
    ret.setExtension (_nullIfEmpty (aExt));
    return ret;
  }
}
