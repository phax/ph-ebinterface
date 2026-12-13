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

import java.util.Locale;

import org.jspecify.annotations.Nullable;

import com.helger.annotation.concurrent.Immutable;
import com.helger.base.string.StringHelper;
import com.helger.collection.commons.CommonsHashMap;
import com.helger.collection.commons.ICommonsMap;

/**
 * Converts the ISO 639-2 three letter language codes used up to ebInterface 5.0 to the ISO 639-1
 * two letter language codes used since ebInterface 6.0.
 *
 * @author Philip Helger
 * @since 8.2.0
 */
@Immutable
final class EbInterfaceLanguageHelper
{
  /**
   * The ISO 639-2 bibliographic codes that differ from the terminologic codes, mapped to the ISO
   * 639-1 code. Source: https://www.loc.gov/standards/iso639-2/php/code_list.php
   */
  private static final String [] [] BIBLIOGRAPHIC_CODES = { { "alb", "sq" },
                                                            { "arm", "hy" },
                                                            { "baq", "eu" },
                                                            { "bur", "my" },
                                                            { "chi", "zh" },
                                                            { "cze", "cs" },
                                                            { "dut", "nl" },
                                                            { "fre", "fr" },
                                                            { "geo", "ka" },
                                                            { "ger", "de" },
                                                            { "gre", "el" },
                                                            { "ice", "is" },
                                                            { "mac", "mk" },
                                                            { "mao", "mi" },
                                                            { "may", "ms" },
                                                            { "per", "fa" },
                                                            { "rum", "ro" },
                                                            { "slo", "sk" },
                                                            { "tib", "bo" },
                                                            { "wel", "cy" } };

  private static final ICommonsMap <String, String> MAP = new CommonsHashMap <> ();

  static
  {
    // All terminologic codes known to the JDK
    for (final String sTwoLetter : Locale.getISOLanguages ())
    {
      final String sThreeLetter = new Locale.Builder ().setLanguage (sTwoLetter).build ().getISO3Language ();
      if (StringHelper.isNotEmpty (sThreeLetter))
        MAP.put (sThreeLetter, sTwoLetter);
    }
    for (final String [] aPair : BIBLIOGRAPHIC_CODES)
      MAP.put (aPair[0], aPair[1]);
  }

  private EbInterfaceLanguageHelper ()
  {}

  /**
   * Get the ISO 639-1 code of an ISO 639-2 code.
   *
   * @param sThreeLetterCode
   *        The ISO 639-2 code (bibliographic or terminologic). Case does not matter. May be
   *        <code>null</code>.
   * @return <code>null</code> if no ISO 639-1 code exists for the passed code.
   */
  @Nullable
  static String getTwoLetterCode (@Nullable final String sThreeLetterCode)
  {
    if (StringHelper.isEmpty (sThreeLetterCode))
      return null;
    return MAP.get (sThreeLetterCode.trim ().toLowerCase (Locale.ROOT));
  }
}
