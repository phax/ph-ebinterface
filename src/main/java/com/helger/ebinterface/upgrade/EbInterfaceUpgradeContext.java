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

import java.time.LocalDate;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.function.Function;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.helger.annotation.Nonempty;
import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.annotation.style.ReturnsMutableCopy;
import com.helger.annotation.style.ReturnsMutableObject;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.collection.commons.CommonsArrayList;
import com.helger.collection.commons.ICommonsList;
import com.helger.diagnostics.error.SingleError;
import com.helger.diagnostics.error.list.ErrorList;
import com.helger.jaxb.GenericJAXBMarshaller;

import jakarta.xml.bind.JAXBElement;

/**
 * The context of a single ebInterface upgrade run. It collects all warnings and errors of all
 * upgrade steps, holds the settings of the caller and keeps content that an intermediate
 * ebInterface version cannot represent ("carry over" content). Carry over content is attached to
 * an object of the intermediate version (e.g. an invoice or a list line item) and handed from step
 * to step until the last step adds it to an <code>Extension/Custom</code> element of the latest
 * ebInterface version.
 *
 * @author Philip Helger
 * @since 8.2.0
 */
@NotThreadSafe
final class EbInterfaceUpgradeContext
{
  private final LocalDate m_aCancelledOriginalDocumentDate;
  private final ErrorList m_aErrorList = new ErrorList ();
  private final Map <Object, ICommonsList <Element>> m_aCarryOver = new IdentityHashMap <> ();
  private String m_sCurrentStep;

  EbInterfaceUpgradeContext (@Nullable final LocalDate aCancelledOriginalDocumentDate)
  {
    m_aCancelledOriginalDocumentDate = aCancelledOriginalDocumentDate;
  }

  /**
   * @return The date of the cancelled original document as provided by the caller. Required to
   *         upgrade ebInterface 4.0 and older documents that reference a cancelled original
   *         document, because these versions contain no such date. May be <code>null</code>.
   */
  @Nullable
  LocalDate getCancelledOriginalDocumentDate ()
  {
    return m_aCancelledOriginalDocumentDate;
  }

  /**
   * Set the name of the upgrade step currently running. It is used as the error ID of all messages
   * added afterwards.
   *
   * @param sCurrentStep
   *        The step name, e.g. <code>4.3 -&gt; 6.1</code>. May neither be <code>null</code> nor
   *        empty.
   */
  void setCurrentStep (@NonNull @Nonempty final String sCurrentStep)
  {
    ValueEnforcer.notEmpty (sCurrentStep, "CurrentStep");
    m_sCurrentStep = sCurrentStep;
  }

  /**
   * Add an information. Information is used for values that were derived from other values of the
   * source document without losing anything, so that the caller can check them.
   *
   * @param sField
   *        The path of the affected source element. May neither be <code>null</code> nor empty.
   * @param sText
   *        The information text. May neither be <code>null</code> nor empty.
   */
  void addInfo (@NonNull @Nonempty final String sField, @NonNull @Nonempty final String sText)
  {
    m_aErrorList.add (SingleError.builderInfo ()
                                 .errorID (m_sCurrentStep)
                                 .errorFieldName (sField)
                                 .errorText (sText)
                                 .build ());
  }

  /**
   * Add a warning. Warnings are used for all information that is lost or changed during the
   * upgrade, if the result is still a valid document.
   *
   * @param sField
   *        The path of the affected source element, e.g.
   *        <code>Invoice/Details/ItemList[1]/ListLineItem[2]/ReductionRate</code>. May neither be
   *        <code>null</code> nor empty.
   * @param sText
   *        The warning text. May neither be <code>null</code> nor empty.
   */
  void addWarning (@NonNull @Nonempty final String sField, @NonNull @Nonempty final String sText)
  {
    m_aErrorList.add (SingleError.builderWarn ()
                                 .errorID (m_sCurrentStep)
                                 .errorFieldName (sField)
                                 .errorText (sText)
                                 .build ());
  }

  /**
   * Add an error. An error means that no valid upgraded document can be created. The upgrade step
   * should nevertheless continue as good as possible, so that all problems are reported at once.
   *
   * @param sField
   *        The path of the affected source element. May neither be <code>null</code> nor empty.
   * @param sText
   *        The error text. May neither be <code>null</code> nor empty.
   */
  void addError (@NonNull @Nonempty final String sField, @NonNull @Nonempty final String sText)
  {
    m_aErrorList.add (SingleError.builderError ()
                                 .errorID (m_sCurrentStep)
                                 .errorFieldName (sField)
                                 .errorText (sText)
                                 .build ());
  }

  /**
   * @return <code>true</code> if at least one error was added so far.
   */
  boolean hasErrors ()
  {
    return m_aErrorList.containsAtLeastOneError ();
  }

  /**
   * @return The mutable list of all warnings and errors. Never <code>null</code>.
   */
  @NonNull
  @ReturnsMutableObject
  ErrorList errorList ()
  {
    return m_aErrorList;
  }

  /**
   * Remember an element that the target version of the current step cannot represent, so that the
   * last step can add it as <code>Extension/Custom</code>.
   *
   * @param aOwner
   *        The object of the target version, the element belongs to. Only invoices and list line
   *        items are supported as owners. May not be <code>null</code>.
   * @param aElement
   *        The element to carry over. May not be <code>null</code>.
   */
  void addCarryOverElement (@NonNull final Object aOwner, @NonNull final Element aElement)
  {
    ValueEnforcer.notNull (aOwner, "Owner");
    ValueEnforcer.notNull (aElement, "Element");
    m_aCarryOver.computeIfAbsent (aOwner, k -> new CommonsArrayList <> ()).add (aElement);
  }

  /**
   * Move all carry over elements from an object of the source version of a step to the matching
   * object of the target version. Must be called by every step for invoices and list line items.
   *
   * @param aOldOwner
   *        The object of the source version. May not be <code>null</code>.
   * @param aNewOwner
   *        The object of the target version. May not be <code>null</code>.
   */
  void transferCarryOver (@NonNull final Object aOldOwner, @NonNull final Object aNewOwner)
  {
    final ICommonsList <Element> aElements = m_aCarryOver.remove (aOldOwner);
    if (aElements != null)
      m_aCarryOver.computeIfAbsent (aNewOwner, k -> new CommonsArrayList <> ()).addAll (aElements);
  }

  /**
   * Get and remove all carry over elements of the passed owner.
   *
   * @param aOwner
   *        The owner object. May not be <code>null</code>.
   * @return A new list with all elements. Never <code>null</code> but maybe empty.
   */
  @NonNull
  @ReturnsMutableCopy
  ICommonsList <Element> removeCarryOverElements (@NonNull final Object aOwner)
  {
    final ICommonsList <Element> ret = m_aCarryOver.remove (aOwner);
    return ret != null ? ret : new CommonsArrayList <> ();
  }

  /**
   * @return <code>true</code> if carry over elements are present that were not consumed.
   */
  boolean hasCarryOverElements ()
  {
    return !m_aCarryOver.isEmpty ();
  }

  /**
   * Convert an arbitrary JAXB object of an older ebInterface version to a DOM element, so that it
   * can be stored inside <code>Custom</code>.
   *
   * @param <T>
   *        The JAXB type
   * @param aClass
   *        The JAXB class. May not be <code>null</code>.
   * @param aWrapper
   *        The function that creates the JAXB element, usually a method reference to an
   *        <code>ObjectFactory</code> method. May not be <code>null</code>.
   * @param aObject
   *        The object to convert. May not be <code>null</code>.
   * @return <code>null</code> if conversion failed.
   */
  @Nullable
  static <T> Element getAsElement (@NonNull final Class <T> aClass,
                                   @NonNull final Function <? super T, ? extends JAXBElement <T>> aWrapper,
                                   @NonNull final T aObject)
  {
    // No XSD validation, because this is only a fragment
    final Document aDoc = new GenericJAXBMarshaller <> (aClass, aWrapper).getAsDocument (aObject);
    return aDoc == null ? null : aDoc.getDocumentElement ();
  }

  /**
   * Helper to get the path of an element in a list in the form <code>Name[1]</code>. The index
   * is 1-based like in XPath.
   *
   * @param sParentPath
   *        Path of the parent. May not be <code>null</code>.
   * @param sName
   *        Local name of the element. May not be <code>null</code>.
   * @param nIndex
   *        The 0-based index in the list.
   * @return The combined path
   */
  @NonNull
  static String getPath (@NonNull final String sParentPath, @NonNull final String sName, final int nIndex)
  {
    return sParentPath + "/" + sName + "[" + (nIndex + 1) + "]";
  }
}
