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
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

import org.jspecify.annotations.NonNull;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.helger.collection.commons.ICommonsList;
import com.helger.datetime.xml.XMLOffsetDate;
import com.helger.diagnostics.error.IError;
import com.helger.diagnostics.error.level.EErrorLevel;
import com.helger.diagnostics.error.list.ErrorList;
import com.helger.ebinterface.EEbInterfaceTestFiles;
import com.helger.ebinterface.EbInterface40Marshaller;
import com.helger.ebinterface.EbInterface41Marshaller;
import com.helger.ebinterface.v40.Ebi40AccountType;
import com.helger.ebinterface.v40.Ebi40InvoiceType;
import com.helger.ebinterface.v40.Ebi40LanguageType;
import com.helger.ebinterface.v40.Ebi40ListLineItemType;
import com.helger.ebinterface.v40.Ebi40OtherTaxType;
import com.helger.ebinterface.v40.Ebi40PaymentMethodType;
import com.helger.ebinterface.v40.Ebi40PaymentReferenceType;
import com.helger.ebinterface.v40.Ebi40ReductionAndSurchargeDetailsType;
import com.helger.ebinterface.v40.Ebi40ReductionAndSurchargeType;
import com.helger.ebinterface.v40.Ebi40TaxRateType;
import com.helger.ebinterface.v40.Ebi40UniversalBankTransactionType;
import com.helger.ebinterface.v40.Ebi40VATType;
import com.helger.ebinterface.v40.ObjectFactory;
import com.helger.ebinterface.v40.extensions.Ebi40CustomType;
import com.helger.ebinterface.v40.extensions.Ebi40ListLineItemExtensionType;
import com.helger.ebinterface.v40.extensions.Ebi40TaxExtensionType;
import com.helger.ebinterface.v41.Ebi41FurtherIdentificationType;
import com.helger.ebinterface.v41.Ebi41InvoiceType;
import com.helger.ebinterface.v41.Ebi41ListLineItemType;
import com.helger.ebinterface.v41.Ebi41VATItemType;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.xml.XMLFactory;

/**
 * Test class for class {@link EbInterface40To41Upgrader}.
 *
 * @author Philip Helger
 */
public final class EbInterface40To41UpgraderTest
{
  private static final Logger LOGGER = LoggerFactory.getLogger (EbInterface40To41UpgraderTest.class);
  private static final String STEP = "4.0 -> 4.1";

  @NonNull
  private static Ebi40InvoiceType _read (@NonNull final String sPath)
  {
    final Ebi40InvoiceType ret = new EbInterface40Marshaller ().read (new ClassPathResource (sPath));
    assertNotNull (sPath, ret);
    return ret;
  }

  @NonNull
  private static EbInterfaceUpgradeContext _createContext (final LocalDate aCancelledOriginalDocumentDate)
  {
    final EbInterfaceUpgradeContext aCtx = new EbInterfaceUpgradeContext (aCancelledOriginalDocumentDate);
    aCtx.setCurrentStep (STEP);
    return aCtx;
  }

  @NonNull
  private static Ebi41InvoiceType _convert (@NonNull final Ebi40InvoiceType aSrc,
                                            @NonNull final EbInterfaceUpgradeContext aCtx)
  {
    final Ebi40InvoiceType aSrcCopy = aSrc.clone ();
    final Ebi41InvoiceType ret = new EbInterface40To41Upgrader (aCtx).convert (aSrc);
    assertNotNull (ret);
    // Source must not be modified (compared as XML, because the list getters create empty lists)
    final EbInterface40Marshaller aMarshaller = new EbInterface40Marshaller ();
    assertEquals (aMarshaller.getAsString (aSrcCopy), aMarshaller.getAsString (aSrc));
    for (final IError aError : aCtx.errorList ())
      LOGGER.info ("  " + aError.getAsString (Locale.US));
    return ret;
  }

  private static void _assertValid (@NonNull final Ebi41InvoiceType aInvoice)
  {
    final ErrorList aErrorList = new ErrorList ();
    final Document aDoc = new EbInterface41Marshaller ().setCollectErrors (aErrorList).getAsDocument (aInvoice);
    assertTrue (aErrorList.toString (), aErrorList.containsNoError ());
    assertNotNull (aDoc);
  }

  private static boolean _hasMessage (@NonNull final EbInterfaceUpgradeContext aCtx,
                                      @NonNull final EErrorLevel eLevel,
                                      @NonNull final String sField)
  {
    return aCtx.errorList ()
               .containsAny (x -> x.hasErrorLevel (eLevel) && sField.equals (x.getErrorFieldName ()));
  }

  @Test
  public void testAllTestFiles ()
  {
    int nCount = 0;
    for (final IReadableResource aRes : EEbInterfaceTestFiles.V40.getTestResources ())
    {
      LOGGER.info ("Upgrading " + aRes.getPath ());
      final Ebi40InvoiceType aSrc = new EbInterface40Marshaller ().read (aRes);
      assertNotNull (aRes.getPath (), aSrc);

      final EbInterfaceUpgradeContext aCtx = _createContext (null);
      final Ebi41InvoiceType aDst = _convert (aSrc, aCtx);
      assertFalse (aRes.getPath () + " - " + aCtx.errorList (), aCtx.hasErrors ());
      _assertValid (aDst);
      ++nCount;
    }
    assertTrue (nCount > 0);
  }

  @Test
  public void testExtensionsAndSignature ()
  {
    final Ebi40InvoiceType aSrc = _read ("external/ebinterface/v40/testinstance-no-svnr.xml");
    final EbInterfaceUpgradeContext aCtx = _createContext (null);
    final Ebi41InvoiceType aDst = _convert (aSrc, aCtx);
    assertFalse (aCtx.hasErrors ());
    _assertValid (aDst);

    assertNotNull (aSrc.getSignature ());
    assertNull (aDst.getSignature ());
    assertTrue (_hasMessage (aCtx, EErrorLevel.WARN, "Invoice/Signature"));

    // ConsolidatorsBillerID
    final List <Ebi41FurtherIdentificationType> aFIs = aDst.getBiller ().getFurtherIdentification ();
    assertEquals (2, aFIs.size ());
    assertEquals ("DVR", aFIs.get (0).getIdentificationType ());
    assertEquals ("Consolidator", aFIs.get (1).getIdentificationType ());
    assertEquals ("CFF45KL", aFIs.get (1).getValue ());
    assertEquals ("ID4456", aDst.getBiller ().getInvoiceRecipientsBillerID ());

    // NoPayment with comment and extension
    assertNotNull (aDst.getPaymentMethod ().getNoPayment ());
    assertEquals ("Bitte nicht einzahlen", aDst.getPaymentMethod ().getComment ());
    assertNotNull (aDst.getPaymentMethod ().getPaymentMethodExtension ().getCustom ());

    // Custom content is a deep copy
    final Object aSrcAny = aSrc.getTax ().getTaxExtension ().getCustom ().getAny ();
    final Object aDstAny = aDst.getTax ().getTaxExtension ().getCustom ().getAny ();
    assertTrue (aDstAny instanceof Element);
    assertNotSame (aSrcAny, aDstAny);
    assertEquals (((Element) aSrcAny).getNamespaceURI (), ((Element) aDstAny).getNamespaceURI ());
    assertEquals (((Element) aSrcAny).getTextContent (), ((Element) aDstAny).getTextContent ());

    // Tax items and payable amount
    assertEquals (2, aDst.getTax ().getVAT ().getVATItemCount ());
    assertEquals (new BigDecimal ("20.00"), aDst.getTax ().getVAT ().getVATItemAtIndex (0).getVATRateValue ());
    assertEquals (aSrc.getTotalGrossAmount (), aDst.getPayableAmount ());
    assertEquals (1, aDst.getTax ().getOtherTaxCount ());
    assertEquals (2, aDst.getReductionAndSurchargeDetails ().getReductionOrSurchargeOrOtherVATableTaxCount ());
    assertEquals ("Reduction",
                  aDst.getReductionAndSurchargeDetails ()
                      .getReductionOrSurchargeOrOtherVATableTaxAtIndex (0)
                      .getName ()
                      .getLocalPart ());
  }

  @Test
  public void testCancelledOriginalDocument ()
  {
    final Ebi40InvoiceType aSrc = _read ("external/ebinterface/v40/testinstance-valid-schema.xml");
    aSrc.setCancelledOriginalDocument ("2011-0000");

    // Without date: the placeholder date is used and a warning is reported
    EbInterfaceUpgradeContext aCtx = _createContext (null);
    Ebi41InvoiceType aDst = _convert (aSrc, aCtx);
    assertFalse (aCtx.hasErrors ());
    assertTrue (_hasMessage (aCtx, EErrorLevel.WARN, "Invoice/@CancelledOriginalDocument"));
    _assertValid (aDst);
    assertEquals (XMLOffsetDate.of (EbInterfaceUpgrader.DEFAULT_CANCELLED_ORIGINAL_DOCUMENT_DATE),
                  aDst.getCancelledOriginalDocument ().getInvoiceDate ());

    // With date
    aCtx = _createContext (LocalDate.of (2011, 9, 1));
    aDst = _convert (aSrc, aCtx);
    assertFalse (aCtx.hasErrors ());
    _assertValid (aDst);
    assertEquals ("2011-0000", aDst.getCancelledOriginalDocument ().getInvoiceNumber ());
    assertEquals (XMLOffsetDate.of (LocalDate.of (2011, 9, 1)), aDst.getCancelledOriginalDocument ().getInvoiceDate ());
  }

  @Test
  public void testTaxExemption ()
  {
    final Ebi40InvoiceType aSrc = _read ("external/ebinterface/v40/testinstance-valid-schema.xml");
    final Ebi40ListLineItemType aLine = aSrc.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (0);
    final Ebi40TaxRateType aZeroRate = new Ebi40TaxRateType ();
    aZeroRate.setValue (BigDecimal.ZERO);
    aZeroRate.setTaxCode ("ATXXX");
    aLine.setTaxRate (aZeroRate);
    // Line item amount is 200.00
    final Ebi40VATType aVAT = new Ebi40VATType ();
    aVAT.setTaxExemption ("Steuerfrei gem. §6 UStG");
    aSrc.getTax ().setVAT (aVAT);

    // Document level: surcharge with amount, reduction with percentage only
    final ObjectFactory aOF = new ObjectFactory ();
    final Ebi40ReductionAndSurchargeDetailsType aRSD = new Ebi40ReductionAndSurchargeDetailsType ();
    final Ebi40ReductionAndSurchargeType aSurcharge = new Ebi40ReductionAndSurchargeType ();
    aSurcharge.setBaseAmount (new BigDecimal ("200"));
    aSurcharge.setAmount (new BigDecimal ("10.55"));
    aSurcharge.setTaxRate (aZeroRate.clone ());
    aRSD.addReductionOrSurcharge (aOF.createSurcharge (aSurcharge));
    final Ebi40ReductionAndSurchargeType aReduction = new Ebi40ReductionAndSurchargeType ();
    aReduction.setBaseAmount (new BigDecimal ("200.01"));
    aReduction.setPercentage (new BigDecimal ("5"));
    aReduction.setTaxRate (aZeroRate.clone ());
    aRSD.addReductionOrSurcharge (aOF.createReduction (aReduction));
    aSrc.setReductionAndSurchargeDetails (aRSD);

    final EbInterfaceUpgradeContext aCtx = _createContext (null);
    final Ebi41InvoiceType aDst = _convert (aSrc, aCtx);
    assertFalse (aCtx.hasErrors ());
    _assertValid (aDst);

    assertEquals (1, aDst.getTax ().getVAT ().getVATItemCount ());
    final Ebi41VATItemType aVATItem = aDst.getTax ().getVAT ().getVATItemAtIndex (0);
    // 200.00 + 10.55 - 10.0005 = 200.5495 -> 200.55
    assertEquals (new BigDecimal ("200.55"), aVATItem.getTaxedAmount ());
    assertEquals ("Steuerfrei gem. §6 UStG", aVATItem.getTaxExemptionValue ());
    assertNull (aVATItem.getVATRate ());
    assertEquals (0, BigDecimal.ZERO.compareTo (aVATItem.getAmount ()));
    assertTrue (_hasMessage (aCtx, EErrorLevel.WARN, "Invoice/Tax/VAT/TaxExemption"));

    final Ebi41ListLineItemType aDstLine = aDst.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (0);
    assertNull (aDstLine.getVATRate ());
    assertEquals ("Steuerfrei gem. §6 UStG", aDstLine.getTaxExemptionValue ());
    assertTrue (_hasMessage (aCtx,
                             EErrorLevel.WARN,
                             "Invoice/Details/ItemList[1]/ListLineItem[1]/TaxRate"));
  }

  @Test
  public void testTaxExemptionWithNonZeroLineRate ()
  {
    final Ebi40InvoiceType aSrc = _read ("external/ebinterface/v40/testinstance-valid-schema.xml");
    final Ebi40VATType aVAT = new Ebi40VATType ();
    aVAT.setTaxExemption ("Steuerfrei");
    aSrc.getTax ().setVAT (aVAT);

    final EbInterfaceUpgradeContext aCtx = _createContext (null);
    final Ebi41InvoiceType aDst = _convert (aSrc, aCtx);
    assertFalse (aCtx.hasErrors ());
    _assertValid (aDst);
    final Ebi41ListLineItemType aDstLine = aDst.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (0);
    assertEquals (new BigDecimal ("20.00"), aDstLine.getVATRateValue ());
    assertNull (aDstLine.getTaxExemption ());
    assertTrue (_hasMessage (aCtx,
                             EErrorLevel.WARN,
                             "Invoice/Details/ItemList[1]/ListLineItem[1]/TaxRate"));
  }

  @Test
  public void testPaymentMethodWithoutType ()
  {
    final Ebi40InvoiceType aSrc = _read ("external/ebinterface/v40/testinstance-valid-schema.xml");
    final Ebi40PaymentMethodType aPM = new Ebi40PaymentMethodType ();
    aPM.setComment ("Bar");
    aSrc.setPaymentMethod (aPM);

    final EbInterfaceUpgradeContext aCtx = _createContext (null);
    final Ebi41InvoiceType aDst = _convert (aSrc, aCtx);
    assertFalse (aCtx.hasErrors ());
    _assertValid (aDst);
    assertNull (aDst.getPaymentMethod ());
    assertTrue (_hasMessage (aCtx, EErrorLevel.WARN, "Invoice/PaymentMethod"));
  }

  @Test
  public void testInvalidBICAndCheckSum ()
  {
    final Ebi40InvoiceType aSrc = _read ("external/ebinterface/v40/testinstance-valid-schema.xml");
    final Ebi40UniversalBankTransactionType aUBT = (Ebi40UniversalBankTransactionType) aSrc.getPaymentMethod ();
    final Ebi40AccountType aAccount = aUBT.getBeneficiaryAccountAtIndex (0);
    aAccount.setBIC ("VBOE ATW");
    final Ebi40AccountType aAccount2 = aAccount.clone ();
    aAccount2.setBIC ("VBOEATWWXXX");
    aUBT.addBeneficiaryAccount (aAccount2);
    final Ebi40PaymentReferenceType aPR = new Ebi40PaymentReferenceType ();
    aPR.setValue ("123456");
    aPR.setCheckSum (" ");
    aUBT.setPaymentReference (aPR);

    final EbInterfaceUpgradeContext aCtx = _createContext (null);
    final Ebi41InvoiceType aDst = _convert (aSrc, aCtx);
    assertFalse (aCtx.hasErrors ());
    _assertValid (aDst);
    assertNull (aDst.getPaymentMethod ().getUniversalBankTransaction ().getBeneficiaryAccountAtIndex (0).getBIC ());
    assertEquals ("VBOEATWWXXX",
                  aDst.getPaymentMethod ().getUniversalBankTransaction ().getBeneficiaryAccountAtIndex (1).getBIC ());
    assertTrue (_hasMessage (aCtx, EErrorLevel.WARN, "Invoice/PaymentMethod/BeneficiaryAccount[1]/BIC"));
    assertEquals ("123456", aDst.getPaymentMethod ().getUniversalBankTransaction ().getPaymentReferenceValue ());
    assertNull (aDst.getPaymentMethod ().getUniversalBankTransaction ().getPaymentReference ().getCheckSum ());
    assertTrue (_hasMessage (aCtx, EErrorLevel.WARN, "Invoice/PaymentMethod/PaymentReference/@CheckSum"));
    assertEquals (Boolean.FALSE, aDst.getPaymentMethod ().getUniversalBankTransaction ().isConsolidatorPayable ());
  }

  @Test
  public void testEmptyLanguage ()
  {
    final Ebi40InvoiceType aSrc = _read ("external/ebinterface/v40/testinstance-valid-schema.xml");
    aSrc.setLanguage (Ebi40LanguageType.NONE);

    final EbInterfaceUpgradeContext aCtx = _createContext (null);
    final Ebi41InvoiceType aDst = _convert (aSrc, aCtx);
    assertFalse (aCtx.hasErrors ());
    _assertValid (aDst);
    assertNull (aDst.getLanguage ());
    assertTrue (_hasMessage (aCtx, EErrorLevel.WARN, "Invoice/@Language"));
  }

  @Test
  public void testSVSocialInsuranceNumber ()
  {
    final Ebi40InvoiceType aSrc = _read ("external/ebinterface/v40/testinstance-valid-schema.xml");
    final com.helger.ebinterface.v40.extensions.sv.Ebi40ListLineItemExtensionType aSV = new com.helger.ebinterface.v40.extensions.sv.Ebi40ListLineItemExtensionType ();
    aSV.setSozVersNrLeistEmpf ("1234010180");
    final Ebi40ListLineItemExtensionType aExt = new Ebi40ListLineItemExtensionType ();
    aExt.setListLineItemExtension (aSV);
    aSrc.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (0).setListLineItemExtension (aExt);

    final EbInterfaceUpgradeContext aCtx = _createContext (null);
    final Ebi41InvoiceType aDst = _convert (aSrc, aCtx);
    assertFalse (aCtx.hasErrors ());
    _assertValid (aDst);
    assertEquals ("1234010180",
                  aDst.getDetails ()
                      .getItemListAtIndex (0)
                      .getListLineItemAtIndex (0)
                      .getListLineItemExtension ()
                      .getListLineItemExtension ()
                      .getBeneficiarySocialInsuranceNumber ());
  }

  @Test
  public void testCustomWithJAXBContent ()
  {
    final Ebi40InvoiceType aSrc = _read ("external/ebinterface/v40/testinstance-valid-schema.xml");
    final Ebi40OtherTaxType aOtherTax = new Ebi40OtherTaxType ();
    aOtherTax.setComment ("Foo");
    aOtherTax.setAmount (BigDecimal.TEN);
    final Ebi40CustomType aCustom = new Ebi40CustomType ();
    aCustom.setAny (new ObjectFactory ().createOtherTax (aOtherTax));
    final Ebi40TaxExtensionType aExt = new Ebi40TaxExtensionType ();
    aExt.setCustom (aCustom);
    aSrc.getTax ().setTaxExtension (aExt);

    final EbInterfaceUpgradeContext aCtx = _createContext (null);
    final Ebi41InvoiceType aDst = _convert (aSrc, aCtx);
    assertFalse (aCtx.hasErrors ());
    _assertValid (aDst);
    final Object aAny = aDst.getTax ().getTaxExtension ().getCustom ().getAny ();
    assertTrue (aAny instanceof Element);
    assertEquals ("OtherTax", ((Element) aAny).getLocalName ());
    assertEquals ("http://www.ebinterface.at/schema/4p0/", ((Element) aAny).getNamespaceURI ());
  }

  @Test
  public void testCarryOver ()
  {
    final Ebi40InvoiceType aSrc = _read ("external/ebinterface/v40/testinstance-valid-schema.xml");
    final Ebi40ListLineItemType aSrcLine = aSrc.getDetails ().getItemListAtIndex (0).getListLineItemAtIndex (0);
    final Document aDoc = XMLFactory.newDocument ();
    final Element aElement1 = aDoc.createElementNS ("urn:example", "a");
    final Element aElement2 = aDoc.createElementNS ("urn:example", "b");

    final EbInterfaceUpgradeContext aCtx = _createContext (null);
    aCtx.addCarryOverElement (aSrc, aElement1);
    aCtx.addCarryOverElement (aSrcLine, aElement2);
    final Ebi41InvoiceType aDst = _convert (aSrc, aCtx);
    assertFalse (aCtx.hasErrors ());

    final ICommonsList <Element> aInvoiceElements = aCtx.removeCarryOverElements (aDst);
    assertEquals (1, aInvoiceElements.size ());
    assertSame (aElement1, aInvoiceElements.get (0));
    final ICommonsList <Element> aLineElements = aCtx.removeCarryOverElements (aDst.getDetails ()
                                                                                   .getItemListAtIndex (0)
                                                                                   .getListLineItemAtIndex (0));
    assertEquals (1, aLineElements.size ());
    assertSame (aElement2, aLineElements.get (0));
    assertFalse (aCtx.hasCarryOverElements ());
  }
}
