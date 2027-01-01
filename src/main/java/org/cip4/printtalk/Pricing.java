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

import java.util.Vector;

import org.cip4.jdflib.core.AttributeName;
import org.cip4.jdflib.core.ElementName;
import org.cip4.jdflib.core.KElement;
import org.cip4.jdflib.core.VElement;
import org.cip4.jdflib.resource.process.JDFContact;
import org.cip4.jdflib.datatypes.JDFAttributeMap;
import org.cip4.jdflib.util.StringUtil;
import org.cip4.printtalk.Price.EnumPriceType;
import org.cip4.printtalk.Price.EnumTaxType;

/**
 * Wrapper for the PrintTalk {@code Pricing} element.
 *
 * <p>
 * Child order is normalized to match schema order: {@code Payment*}, {@code Price+}, then
 * {@code xjdf:Contact?}.
 * </p>
 */
public class Pricing extends AbstractPrintTalk
{
	private static String defaultCurrency = null;

	/**
	 * @return the defaultCurrency
	 */
	public static String getDefaultCurrency()
	{
		return defaultCurrency;
	}

	/**
	 * @param defaultCurrency the defaultCurrency to set
	 */
	public static void setDefaultCurrency(final String defaultCurrency)
	{
		Pricing.defaultCurrency = defaultCurrency;
	}

	/** */
	public final static String ELEMENT_PRICING = "Pricing";

	/**
	 * Creates a pricing wrapper.
	 *
	 * @param theElement element to wrap
	 */
	public Pricing(final KElement theElement)
	{
		super(theElement);
	}

	/**
	 * create payment element
	 *
	 * @return value
	 */
	public Payment getCreatePayment()
	{
		return getCreatePayment(0);
	}

	/**
	 * get or create payment element
	 *
	 * @param n payment index
	 * @return payment wrapper
	 */
	public Payment getCreatePayment(final int n)
	{
		final Payment payment = new Payment(getCreateElement(Payment.ELEMENT_PAYMENT, n));
		ensureChildElementOrder();
		return payment;
	}

	/**
	 * append payment element
	 *
	 * @return payment wrapper
	 */
	public Payment appendPayment()
	{
		final Payment payment = new Payment(appendElement(Payment.ELEMENT_PAYMENT));
		ensureChildElementOrder();
		return payment;
	}

	/**
	 * get payment element
	 *
	 * @return value
	 */
	public Payment getPayment()
	{
		return getPayment(0);
	}

	/**
	 * get payment element
	 *
	 * @param n payment index
	 * @return payment wrapper, null if absent
	 */
	public Payment getPayment(final int n)
	{
		final KElement e = getElement(Payment.ELEMENT_PAYMENT, n);
		return e == null ? null : new Payment(e);
	}

	/**
	 * get all child payment elements
	 *
	 * @return vector of payments, null if none exist
	 */
	public Vector<Payment> getPayments()
	{
		final VElement v = theElement == null ? null : theElement.getChildElementVector(Payment.ELEMENT_PAYMENT, null);
		if (v == null || v.isEmpty())
		{
			return null;
		}
		final Vector<Payment> payments = new Vector<>();
		for (final KElement e : v)
		{
			payments.add(new Payment(e));
		}
		return payments;
	}

	/**
	 * get or create Contact element
	 *
	 * @return Contact wrapper
	 */
	public JDFContact getCreateContact()
	{
		final JDFContact contact = (JDFContact) getCreateXJDFElement(ElementName.CONTACT, 0);
		ensureChildElementOrder();
		return contact;
	}

	/**
	 * get Contact element
	 *
	 * @return Contact wrapper, null if absent
	 */
	public JDFContact getContact()
	{
		return (JDFContact) getElement(ElementName.CONTACT);
	}

	/**
	 * add a price element
	 *
	 * @param description parameter value
	 * @param totalprice parameter value
	 * @return value
	 */
	public Price addPrice(final String description, final double totalprice)
	{
		return addPrice(null, null, description, totalprice);
	}

	/**
	 * add a price element
	 *
	 * @param priceType parameter value
	 * @param taxType parameter value
	 * @param description parameter value
	 * @param totalprice parameter value
	 * @return value
	 */
	public Price addPrice(final EnumPriceType priceType, final EnumTaxType taxType, final String description, final double totalprice)
	{
		final Price price = new Price(theElement.appendElement(Price.ELEMENT_PRICE));
		ensureChildElementOrder();
		price.setDescriptiveName(description);
		if (totalprice >= 0)
			price.setPrice(totalprice);
		price.setPriceType(priceType);
		price.setTaxType(taxType);
		return price;
	}

	/**
	 * get a price element by LineID
	 *
	 * @param lineID parameter value
	 *
	 * @return the price, null if it doesn't exist
	 */
	public Price getPrice(final String lineID)
	{
		final KElement price = theElement == null ? null : theElement.getChildWithAttribute(Price.ELEMENT_PRICE, Price.ATTR_LINEID, null, lineID, 0, true);
		return price == null ? null : new Price(price);
	}

	/**
	 * get a price element by DescriptiveName
	 *
	 * @param desc parameter value
	 *
	 * @return the price, null if it doesn't exist
	 */
	public Price getPriceByDescription(final String desc)
	{
		final KElement price = theElement == null ? null : theElement.getChildWithAttribute(Price.ELEMENT_PRICE, AttributeName.DESCRIPTIVENAME, null, desc, 0, true);
		return price == null ? null : new Price(price);
	}

	/**
	 * Returns one matching price by type, tax type and optional drop ID.
	 *
	 * @param typ expected {@code PriceType}, or {@code null}
	 * @param taxtype expected {@code TaxType}, or {@code null}
	 * @param dropID expected {@code DropID}, or {@code null}
	 * @param i index in the filtered list; negative values count from the end
	 * @return matching price, or {@code null}
	 */
	public Price getPriceByType(final EnumPriceType typ, final EnumTaxType taxtype, final String dropID, int i)
	{
		final Vector<Price> v = getPricesByType(typ, taxtype, dropID);
		if (v == null)
			return null;
		if (i < 0)
			i = v.size() + i;
		return (i >= 0 && i < v.size()) ? v.get(i) : null;
	}

	/**
	 * Returns all matching prices by type, tax type and optional drop ID.
	 *
	 * @param typ expected {@code PriceType}, or {@code null}
	 * @param taxtype expected {@code TaxType}, or {@code null}
	 * @param dropID expected {@code DropID}, or {@code null}
	 * @return matching prices, or {@code null} if none match
	 */
	public Vector<Price> getPricesByType(final EnumPriceType typ, final EnumTaxType taxtype, final String dropID)
	{
		final JDFAttributeMap map = new JDFAttributeMap();
		if (typ != null)
			map.put(Price.ATTR_PRICETYPE, typ.name());
		if (taxtype != null)
			map.put(Price.ATTR_TAXTYPE, taxtype.name());
		if (!StringUtil.isEmpty(dropID))
			map.put(AttributeName.DROPID, dropID);

		final VElement v = theElement == null ? null : theElement.getChildElementVector(Price.ELEMENT_PRICE, null, map, true, 0, false);
		if (v == null || v.isEmpty())
		{
			return null;
		}
		else
		{
			final Vector<Price> ret = new Vector<>();
			for (final KElement e : v)
			{
				ret.add(new Price(e));
			}
			return ret;
		}
	}

	/**
	 *
	 * get a vector of all child Price elements
	 *
	 * @return value
	 */
	public Vector<Price> getPriceVector()
	{
		if (theElement == null)
			return null;

		final Vector<Price> v = new Vector<>();
		final VElement prices = theElement.getChildElementVector(Price.ELEMENT_PRICE, null);
		for (final KElement price : prices)
		{
			v.add(new Price(price));
		}
		return v.isEmpty() ? null : v;
	}

	/**
	 *
	 * get a vector of all child Price elements that match the given drop ID
	 *
	 * @param dropID drop identifier to match
	 * @return matching price wrappers, or {@code null} if none exist
	 */
	public Vector<Price> getPricesForDrop(final String dropID)
	{
		return getPricesByType(null, null, dropID);
	}

	/**
	 *
	 * @param currency parameter value
	 */
	public void setCurrency(final String currency)
	{
		setAttribute(AttributeName.CURRENCY, currency == null ? null : currency.toUpperCase());
	}

	/**
	 * get currency value
	 *
	 * @return value
	 */
	public String getCurrency()
	{
		return getAttribute(AttributeName.CURRENCY);
	}

	/**
	 * @see AbstractPrintTalk#cleanUp()
	 */
	@Override
	public void cleanUp()
	{
		if (getCurrency() == null && getDefaultCurrency() != null)
		{
			setCurrency(getDefaultCurrency());
		}
		super.cleanUp();
	}

	private void ensureChildElementOrder()
	{
		if (theElement == null)
		{
			return;
		}
		final VElement payments = theElement.getChildElementVector(Payment.ELEMENT_PAYMENT, null);
		if (payments != null)
		{
			for (final KElement payment : payments)
			{
				theElement.appendChild(payment);
			}
		}
		final VElement prices = theElement.getChildElementVector(Price.ELEMENT_PRICE, null);
		if (prices != null)
		{
			for (final KElement price : prices)
			{
				theElement.appendChild(price);
			}
		}
		final KElement contact = theElement.getElement(ElementName.CONTACT, null, 0);
		if (contact != null)
		{
			theElement.appendChild(contact);
		}
	}

}
