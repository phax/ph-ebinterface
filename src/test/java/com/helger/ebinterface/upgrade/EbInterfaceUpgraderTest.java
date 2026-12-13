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
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;
import java.util.Locale;

import org.jspecify.annotations.NonNull;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;

import com.helger.diagnostics.error.IError;
import com.helger.diagnostics.error.list.ErrorList;
import com.helger.ebinterface.EEbInterfaceTestFiles;
import com.helger.ebinterface.EEbInterfaceVersion;
import com.helger.ebinterface.EbInterface61Marshaller;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.xml.serialize.read.DOMReader;

/**
 * Test class for class {@link EbInterfaceUpgrader}.
 *
 * @author Philip Helger
 */
public final class EbInterfaceUpgraderTest
{
  private static final Logger LOGGER = LoggerFactory.getLogger (EbInterfaceUpgraderTest.class);
  private static final String FIELD_CANCELLED = "Invoice/@CancelledOriginalDocument";
  private static final LocalDate CANCELLED_DATE = LocalDate.of (2026, 1, 15);

  private static void _log (@NonNull final String sPath, @NonNull final EbInterfaceUpgradeResult aResult)
  {
    for (final IError aError : aResult.getErrorList ())
      LOGGER.info ("  " + sPath + ": " + aError.getAsString (Locale.US));
  }

  @NonNull
  private static EbInterfaceUpgradeResult _upgrade (@NonNull final IReadableResource aRes,
                                                    @NonNull final EbInterfaceUpgrader aUpgrader)
  {
    final Document aDoc = DOMReader.readXMLDOM (aRes);
    assertNotNull (aRes.getPath (), aDoc);
    final EbInterfaceUpgradeResult aResult = aUpgrader.upgradeToLatest (aDoc);
    assertNotNull (aResult);
    _log (aRes.getPath (), aResult);
    return aResult;
  }

  @NonNull
  private static EbInterfaceUpgradeResult _upgrade (@NonNull final IReadableResource aRes)
  {
    return _upgrade (aRes, new EbInterfaceUpgrader ());
  }

  @Test
  public void testAllTestFiles ()
  {
    int nCount = 0;
    int nExpected = 0;
    for (final EEbInterfaceTestFiles eFiles : EEbInterfaceTestFiles.values ())
    {
      nExpected += eFiles.getTestResources ().size ();
      for (final IReadableResource aRes : eFiles.getTestResources ())
      {
        EbInterfaceUpgradeResult aResult = _upgrade (aRes);
        if (aResult.getErrorList ().hasEntryForField (FIELD_CANCELLED))
        {
          // Cancellation documents up to 4.0 contain no date of the cancelled document: the
          // placeholder date is used with a warning, unless a date is provided
          assertTrue (aResult.isSuccess ());
          assertEquals (EbInterfaceUpgrader.DEFAULT_CANCELLED_ORIGINAL_DOCUMENT_DATE,
                        aResult.getInvoice ().getCancelledOriginalDocument ().getInvoiceDateLocal ());
          aResult = _upgrade (aRes, new EbInterfaceUpgrader ().setCancelledOriginalDocumentDate (CANCELLED_DATE));
          assertEquals (CANCELLED_DATE, aResult.getInvoice ().getCancelledOriginalDocument ().getInvoiceDateLocal ());
        }
        assertTrue (aRes.getPath () + " - " + aResult.getErrorList (), aResult.isSuccess ());
        assertSame (EEbInterfaceVersion.valueOf (eFiles.name ()), aResult.getSourceVersion ());

        // Must be valid according to the 6.1 XSD
        final ErrorList aErrorList = new ErrorList ();
        assertNotNull (new EbInterface61Marshaller ().setCollectErrors (aErrorList)
                                                     .getAsDocument (aResult.getInvoice ()));
        assertTrue (aErrorList.toString (), aErrorList.containsNoError ());
        ++nCount;
      }
    }
    assertEquals (nExpected, nCount);
  }

  @Test
  public void testEnvelopingSignature ()
  {
    for (final String sPath : new String [] { "external/ebinterface/v30/valid6-signed.xml",
                                              "external/ebinterface/v40/ebinterface4-signed.xml" })
    {
      final EbInterfaceUpgradeResult aResult = _upgrade (new ClassPathResource (sPath));
      assertTrue (sPath + " - " + aResult.getErrorList (), aResult.isSuccess ());
      assertTrue (aResult.getErrorList ().containsAtLeastOneWarningOrError ());
    }
  }

  @Test
  public void testLatestVersionIsUnchanged ()
  {
    for (final IReadableResource aRes : EEbInterfaceTestFiles.V61.getTestResources ())
    {
      final EbInterfaceUpgradeResult aResult = _upgrade (aRes);
      assertTrue (aResult.isSuccess ());
      assertTrue (aResult.getErrorList ().isEmpty ());
      assertEquals (new EbInterface61Marshaller ().read (aRes), aResult.getInvoice ());
    }
  }

  @Test
  public void testNoInvoice ()
  {
    final Document aDoc = DOMReader.readXMLDOM ("<root xmlns='urn:example'/>");
    final EbInterfaceUpgradeResult aResult = new EbInterfaceUpgrader ().upgradeToLatest (aDoc);
    assertFalse (aResult.isSuccess ());
    assertNull (aResult.getInvoice ());
    assertNull (aResult.getSourceVersion ());
    assertTrue (aResult.getErrorList ().containsAtLeastOneError ());
  }
}
