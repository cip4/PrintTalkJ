/**
 * The CIP4 Software License, Version 1.0
 *
 * Copyright (c) 2001-2026 The International Cooperation for the Integration of Processes in Prepress, Press and Postpress (CIP4). All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice, this list of conditions and the following disclaimer.
 *
 * 2. Redistributions in binary form must reproduce the above copyright notice, this list of conditions and the following disclaimer in the documentation and/or other materials provided with the
 * distribution.
 *
 * 3. The end-user documentation included with the redistribution, if any, must include the following acknowledgment: "This product includes software developed by the The International Cooperation for
 * the Integration of Processes in Prepress, Press and Postpress (www.cip4.org)" Alternately, this acknowledgment may appear in the software itself, if and wherever such third-party acknowledgments
 * normally appear.
 *
 * 4. The names "CIP4" and "The International Cooperation for the Integration of Processes in Prepress, Press and Postpress" must not be used to endorse or promote products derived from this software
 * without prior written permission. For written permission, please contact info@cip4.org.
 *
 * 5. Products derived from this software may not be called "CIP4", nor may "CIP4" appear in their name, without prior written permission of the CIP4 organization
 *
 * Usage of this software in commercial products is subject to restrictions. For details please consult info@cip4.org.
 *
 * THIS SOFTWARE IS PROVIDED ``AS IS'' AND ANY EXPRESSED OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE INTERNATIONAL COOPERATION FOR THE INTEGRATION OF PROCESSES IN PREPRESS, PRESS AND POSTPRESS OR ITS CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL,
 * SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 * ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY
 * OF SUCH DAMAGE. ====================================================================
 *
 * This software consists of voluntary contributions made by many individuals on behalf of the The International Cooperation for the Integration of Processes in Prepress, Press and Postpress and was
 * originally based on software copyright (c) 1999-2001, Heidelberger Druckmaschinen AG copyright (c) 1999-2001, Agfa-Gevaert N.V.
 *
 * For more information on The International Cooperation for the Integration of Processes in Prepress, Press and Postpress , please see <http://www.cip4.org/>.
 *
 *
 */
package org.cip4.printtalk;

import java.util.List;
import java.util.zip.DataFormatException;

import org.cip4.jdflib.core.AttributeName;
import org.cip4.jdflib.core.ElementName;
import org.cip4.jdflib.core.JDFComment;
import org.cip4.jdflib.core.KElement;
import org.cip4.jdflib.datatypes.JDFAttributeMap;
import org.cip4.jdflib.resource.process.JDFContact;
import org.cip4.jdflib.util.JDFDate;
import org.cip4.jdflib.util.StringUtil;

/**
 * Wrapper for the PrintTalk {@code Payment} element.
 *
 * <p>
 * The element can contain {@code xjdf:Comment}, {@code xjdf:Contact}, and repeatable
 * {@code xjdf:GeneralID} children.
 * </p>
 */
public class Payment extends AbstractPrintTalk
{
	/** Local name of this element. */
	public final static String ELEMENT_PAYMENT = "Payment";

	/** Legacy alias kept for compatibility. */
	@Deprecated
	public final static String ELEMENT_PAYTERM = "PayTerm";

	/** Attribute name {@code PaymentType}. */
	public final static String ATTR_PAYMENT_TYPE = "PaymentType";
	/** Attribute name {@code IsPaid}. */
	public final static String ATTR_ISPAID = "IsPaid";
	/** Attribute name {@code PaymentTypeDetails}. */
	public final static String ATTR_PAYMENT_TYPE_DETAILS = "PaymentTypeDetails";

	/** Attribute name {@code Authorization}. */
	public final static String ATTR_AUTHORIZATION = "Authorization";
	/** Attribute name {@code AuthorizationExpires}. */
	public final static String ATTR_AUTHORIZATIONEXPIRES = "AuthorizationExpires";
	/** Legacy payment number attribute kept for compatibility reads. */
	@Deprecated
	public final static String ATTR_NUMBER = "Number";
	/** Attribute name {@code Type}. */
	public final static String ATTR_TYPE = "Type";
	/** Date format used by this wrapper when writing expiry helpers. */
	public final static String FORMAT_YEARMONTH = "yyyy-MM";

	/** Supported schema values of {@code PaymentType}. */
	public enum EnumPaymentType
	{
		/** Bank transfer payment. */
		BankTransfer,
		/** Payment by contract terms. */
		Contract,
		/** Credit card payment. */
		CreditCard,
		/** Debit card payment. */
		DebitCard,
		/** Digital currency payment. */
		DigitalCurrency,
		/** Invoice-based payment. */
		Invoice,
		/** External payment provider payment. */
		PaymentProvider,
		/** Other payment type. */
		Other
	}

	/**
	 * Creates a payment wrapper.
	 *
	 * @param theElement element to wrap
	 */
	public Payment(final KElement theElement)
	{
		super(theElement);
	}

	/**
	 * get pay term value
	 *
	 * @return value
	 */
	public String getPayTerm()
	{
		return getTElem(ElementName.COMMENT);
	}

	/**
	 * set pay term value
	 *
	 * @param s parameter value
	 */
	public void setPayTerm(final String s)
	{
		final JDFComment c = (JDFComment) getCreateXJDFElement(ElementName.COMMENT, 0);
		c.setText(s);
		c.setAttribute(AttributeName.TYPE, "ptk:PaymentTerms");
	}

	/**
	 *
	 * @return value
	 */
	public JDFContact getCreateContact()
	{
		return (JDFContact) getCreateXJDFElement(ElementName.CONTACT, 0);
	}

	/**
	 *
	 * @return value
	 */
	public JDFContact getContact()
	{
		return (JDFContact) getElement(ElementName.CONTACT);
	}

	/**
	 * get authorization value
	 *
	 * @return value
	 */
	public String getAuthorization()
	{
		return getAttribute(ATTR_AUTHORIZATION);
	}

	/**
	 * set authorization value
	 *
	 * @param s parameter value
	 */
	public void setAuthorization(final String s)
	{
		setAttribute(ATTR_AUTHORIZATION, s);
	}

	/**
	 * get authorization expires value
	 *
	 * @return value
	 */
	public JDFDate getAuthorizationExpires()
	{
		final String s = getAttribute(ATTR_AUTHORIZATIONEXPIRES);

		try
		{
			return (s == null) ? null : new JDFDate(s);
		}
		catch (final DataFormatException e)
		{
			return null;
		}
	}

	/**
	 * set authorization expires value
	 *
	 * @param expires parameter value
	 */
	public void setAuthorizationExpires(final JDFDate expires)
	{
		setAttribute(ATTR_AUTHORIZATIONEXPIRES, expires == null ? null : expires.getFormattedDateTime(FORMAT_YEARMONTH));
	}

	/**
	 * get expires value
	 *
	 * @return value
	 */
	public JDFDate getExpires()
	{
		final String s = getAttribute(BusinessObject.ATTR_EXPIRES);

		try
		{
			return (s == null) ? null : new JDFDate(s);
		}
		catch (final DataFormatException e)
		{
			return null;
		}
	}

	/**
	 * set expires value
	 *
	 * @param expires parameter value
	 */
	public void setExpires(final JDFDate expires)
	{
		setAttribute(BusinessObject.ATTR_EXPIRES, expires == null ? null : expires.getFormattedDateTime(FORMAT_YEARMONTH));
	}

	/**
	 * get number value
	 *
	 * @return value
	 */
	public String getNumber()
	{
		final String number = getGeneralID("CardNumber");
		return number == null ? getAttribute(ATTR_NUMBER) : number;
	}

	/**
	 * set number value
	 *
	 * @param number payment number
	 */
	public void setNumber(final String number)
	{
		setGeneralID("CardNumber", number);
	}

	/**
	 * Returns the first {@code xjdf:GeneralID/@IDValue} for a given {@code @IDUsage}.
	 *
	 * @param idUsage ID usage key to find
	 * @return matching ID value, or {@code null}
	 */
	public String getGeneralID(final String idUsage)
	{
		final List<KElement> v = this.theElement.getChildArray_KElement(ElementName.GENERALID, null, new JDFAttributeMap(AttributeName.IDUSAGE, idUsage), true, 0);
		final KElement jdfGeneralID = v.isEmpty() ? null : v.get(0);
		return jdfGeneralID == null ? null : jdfGeneralID.getNonEmpty(AttributeName.IDVALUE);
	}

	/**
	 * Upserts one {@code xjdf:GeneralID} by {@code @IDUsage} and removes duplicates.
	 *
	 * @param idUsage ID usage key
	 * @param idValue ID value to set, or {@code null} to remove
	 */
	public void setGeneralID(final String idUsage, final String idValue)
	{
		final List<KElement> v = this.theElement.getChildArray_KElement(ElementName.GENERALID, null, new JDFAttributeMap(AttributeName.IDUSAGE, idUsage), true, 0);
		if (!v.isEmpty())
		{
			final KElement gid = v.get(0);

			// remove any duplicates
			for (int i = 1; i < v.size(); i++)
			{
				v.get(i).deleteNode();
			}
			if (idValue == null)
			{
				gid.deleteNode();
			}
			else
			{
				gid.setAttribute(AttributeName.IDVALUE, idValue);
			}
		}
		else
		{
			appendGeneralID(idUsage, idValue);
		}
	}

	/**
	 * Appends a new {@code xjdf:GeneralID} child.
	 *
	 * @param idUsage value of {@code @IDUsage}
	 * @param idValue value of {@code @IDValue}
	 */
	public void appendGeneralID(final String idUsage, final String idValue)
	{
		final KElement gid = appendXJDFElement(ElementName.GENERALID);
		gid.setAttribute(AttributeName.IDUSAGE, idUsage);
		gid.setAttribute(AttributeName.IDVALUE, idValue);
	}

	/**
	 * Sets the {@code PaymentType} attribute.
	 *
	 * @param payType payment type to set; {@code null} removes the attribute
	 */
	public void setPaymentType(final EnumPaymentType payType)
	{
		theElement.setAttribute(ATTR_PAYMENT_TYPE, payType == null ? null : payType.name(), null);
	}

	/**
	 * Returns the enum value of {@code PaymentType}.
	 *
	 * @return payment type, or {@code null} if missing or invalid
	 */
	public EnumPaymentType getPaymentType()
	{
		final String s = getAttribute(ATTR_PAYMENT_TYPE);
		try
		{
			return s == null ? null : EnumPaymentType.valueOf(s);
		}
		catch (final Exception x)
		{
			return null;
		}
	}

	/**
	 * get paid status value
	 *
	 * @return true if IsPaid is set to true
	 */
	public boolean getIsPaid()
	{
		return StringUtil.parseBoolean(getAttribute(ATTR_ISPAID), false);
	}

	/**
	 * set paid status value
	 *
	 * @param isPaid payment status
	 */
	public void setIsPaid(final boolean isPaid)
	{
		setAttribute(ATTR_ISPAID, isPaid ? "true" : "false");
	}

	/**
	 * get payment type details value
	 *
	 * @return PaymentTypeDetails attribute
	 */
	public String getPaymentTypeDetails()
	{
		return getAttribute(ATTR_PAYMENT_TYPE_DETAILS);
	}

	/**
	 * set payment type details value
	 *
	 * @param paymentTypeDetails PaymentTypeDetails attribute
	 */
	public void setPaymentTypeDetails(final String paymentTypeDetails)
	{
		setAttribute(ATTR_PAYMENT_TYPE_DETAILS, paymentTypeDetails);
	}

}
