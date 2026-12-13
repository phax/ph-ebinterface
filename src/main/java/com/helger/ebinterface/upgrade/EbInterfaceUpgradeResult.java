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

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.helger.annotation.concurrent.Immutable;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.base.state.ISuccessIndicator;
import com.helger.base.tostring.ToStringGenerator;
import com.helger.diagnostics.error.list.ErrorList;
import com.helger.diagnostics.error.list.IErrorList;
import com.helger.ebinterface.EEbInterfaceVersion;
import com.helger.ebinterface.v61.Ebi61InvoiceType;

/**
 * The result of an ebInterface upgrade. If the upgrade was successful, the upgraded invoice is
 * present. The error list contains all warnings (e.g. about information that could not be
 * represented in the latest version) and in case of failure all errors.
 *
 * @author Philip Helger
 * @since 8.2.0
 */
@Immutable
public final class EbInterfaceUpgradeResult implements ISuccessIndicator
{
  private final EEbInterfaceVersion m_eSourceVersion;
  private final Ebi61InvoiceType m_aInvoice;
  private final ErrorList m_aErrorList;

  EbInterfaceUpgradeResult (@Nullable final EEbInterfaceVersion eSourceVersion,
                            @Nullable final Ebi61InvoiceType aInvoice,
                            @NonNull final ErrorList aErrorList)
  {
    ValueEnforcer.notNull (aErrorList, "ErrorList");
    m_eSourceVersion = eSourceVersion;
    m_aInvoice = aInvoice;
    m_aErrorList = aErrorList.getClone ();
  }

  /**
   * @return The ebInterface version of the source document. May be <code>null</code> if the
   *         source document is not an ebInterface invoice.
   */
  @Nullable
  public EEbInterfaceVersion getSourceVersion ()
  {
    return m_eSourceVersion;
  }

  /**
   * @return The upgraded invoice in the latest ebInterface version. Only present if the upgrade
   *         was successful.
   */
  @Nullable
  public Ebi61InvoiceType getInvoice ()
  {
    return m_aInvoice;
  }

  /**
   * @return All warnings and errors of the upgrade. Never <code>null</code> but maybe empty.
   */
  @NonNull
  public IErrorList getErrorList ()
  {
    return m_aErrorList;
  }

  public boolean isSuccess ()
  {
    return m_aInvoice != null;
  }

  @Override
  public String toString ()
  {
    return new ToStringGenerator (null).append ("SourceVersion", m_eSourceVersion)
                                       .append ("Invoice", m_aInvoice)
                                       .append ("ErrorList", m_aErrorList)
                                       .getToString ();
  }
}
