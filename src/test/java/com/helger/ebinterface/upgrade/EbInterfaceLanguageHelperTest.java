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
import static org.junit.Assert.assertNull;

import org.junit.Test;

/**
 * Test class for class {@link EbInterfaceLanguageHelper}.
 *
 * @author Philip Helger
 */
public final class EbInterfaceLanguageHelperTest
{
  @Test
  public void testBibliographicCodes ()
  {
    assertEquals ("de", EbInterfaceLanguageHelper.getTwoLetterCode ("ger"));
    assertEquals ("fr", EbInterfaceLanguageHelper.getTwoLetterCode ("fre"));
    assertEquals ("cs", EbInterfaceLanguageHelper.getTwoLetterCode ("cze"));
    assertEquals ("nl", EbInterfaceLanguageHelper.getTwoLetterCode ("dut"));
    assertEquals ("zh", EbInterfaceLanguageHelper.getTwoLetterCode ("chi"));
    assertEquals ("cy", EbInterfaceLanguageHelper.getTwoLetterCode ("wel"));
  }

  @Test
  public void testTerminologicCodes ()
  {
    assertEquals ("de", EbInterfaceLanguageHelper.getTwoLetterCode ("deu"));
    assertEquals ("en", EbInterfaceLanguageHelper.getTwoLetterCode ("eng"));
    assertEquals ("fr", EbInterfaceLanguageHelper.getTwoLetterCode ("fra"));
    assertEquals ("it", EbInterfaceLanguageHelper.getTwoLetterCode ("ita"));
    assertEquals ("cs", EbInterfaceLanguageHelper.getTwoLetterCode ("ces"));
    assertEquals ("hu", EbInterfaceLanguageHelper.getTwoLetterCode ("hun"));
  }

  @Test
  public void testCaseAndWhitespace ()
  {
    assertEquals ("de", EbInterfaceLanguageHelper.getTwoLetterCode ("GER"));
    assertEquals ("de", EbInterfaceLanguageHelper.getTwoLetterCode ("Deu"));
    assertEquals ("en", EbInterfaceLanguageHelper.getTwoLetterCode (" eng "));
  }

  @Test
  public void testNoEquivalent ()
  {
    assertNull (EbInterfaceLanguageHelper.getTwoLetterCode (null));
    assertNull (EbInterfaceLanguageHelper.getTwoLetterCode (""));
    assertNull (EbInterfaceLanguageHelper.getTwoLetterCode ("   "));
    // Collective and special codes
    assertNull (EbInterfaceLanguageHelper.getTwoLetterCode ("mul"));
    assertNull (EbInterfaceLanguageHelper.getTwoLetterCode ("und"));
    assertNull (EbInterfaceLanguageHelper.getTwoLetterCode ("zxx"));
    assertNull (EbInterfaceLanguageHelper.getTwoLetterCode ("mis"));
    // Languages without an ISO 639-1 code
    assertNull (EbInterfaceLanguageHelper.getTwoLetterCode ("gsw"));
    // Not a language code at all
    assertNull (EbInterfaceLanguageHelper.getTwoLetterCode ("xyz"));
    // Two letter codes are no three letter codes
    assertNull (EbInterfaceLanguageHelper.getTwoLetterCode ("de"));
  }
}
