/**
 * The CIP4 Software License, Version 1.0
 *
 * Copyright (c) 2001-2027 The International Cooperation for the Integration of Processes in Prepress, Press and Postpress (CIP4). All rights reserved.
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

import java.util.Currency;
import java.util.Locale;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.cip4.jdflib.core.AttributeName;
import org.cip4.jdflib.core.JDFConstants;
import org.cip4.jdflib.core.KElement;
import org.cip4.jdflib.core.VString;
import org.cip4.jdflib.util.NumberFormatter;
import org.cip4.jdflib.util.StringUtil;

/**
 * Wrapper for the PrintTalk {@code Price} element.
 *
 * <p>
 * This wrapper supports both enum-based and free-text setters for schema-driven price typing.
 * </p>
 */
public class Price extends AbstractPrintTalk
{
	private static final Log log = LogFactory.getLog(Price.class);

	/** Local name of this element. */
	public static final String ELEMENT_PRICE = "Price";
	/** */
	public static final String ATTR_PRICE = "Price";
	/**
	 * @deprecated PrintTalk 2.1 deprecated {@code UnitPrice}; calculate it from {@code Amount},
	 *             {@code Price}, and {@code Additional}.
	 */
	@Deprecated
	public static final String ATTR_UNITPRICE = "UnitPrice";
	/** */
	public static final String ATTR_AMOUNT = "Amount";
	/** */
	public static final String ATTR_LINEID = "LineID";
	/** */
	public static final String ATTR_LINEIDREFS = "LineIDRefs";
	/** */
	public static final String ATTR_PRICETYPE = "PriceType";
	/** */
	public static final String ATTR_TAXTYPE = "TaxType";

	static int currencyPrecision = getPrecision();

	/**
	 * Returns the default currency precision from the current locale.
	 *
	 * @return default fraction digits, or {@code 2} on fallback
	 */
	public static int getPrecision()
	{
		try
		{
			return Currency.getInstance(Locale.getDefault()).getDefaultFractionDigits();
		}
		catch (final Exception x)
		{
			log.error("Cannot create  precisison", x);
			return 2;
		}
	}

	/**
	 * Typed values for {@code PriceType}.
	 */
	public enum EnumPriceType
	{
		/** Discount amount. */
		Discount,
		/** Down payment amount. */
		DownPayment,
		/** Handling amount. */
		Handling,
		/** Markup amount. */
		Markup,
		/** Other amount. */
		Other,
		/** Prepaid amount. */
		Prepaid,
		/** Product amount. */
		Product,
		/** Shipping amount. */
		Shipping,
		/** Subtotal amount. */
		Subtotal,
		/** Total amount. */
		Total
	}

	/** Typed values for {@code TaxType}. */
	public enum EnumTaxType
	{
		/** Gross value. */
		Gross,
		/** Net value. */
		Net,
		/** Tax value. */
		Tax
	}

	/**
	 * Returns {@code PriceType} as enum.
	 *
	 * @return parsed enum value, or {@code null} if missing/invalid
	 */
	public EnumPriceType getPriceTypeEnum()
	{
		final String s = getAttribute(ATTR_PRICETYPE);
		try
		{
			return s == null ? null : EnumPriceType.valueOf(s);
		}
		catch (final Exception x)
		{
			return null;
		}
	}

	/**
	 * Returns {@code TaxType} as enum.
	 *
	 * @return parsed enum value, or {@code null} if missing/invalid
	 */
	public EnumTaxType getTaxType()
	{
		final String s = getAttribute(ATTR_TAXTYPE, null);
		try
		{
			return s == null ? null : EnumTaxType.valueOf(s);
		}
		catch (final Exception x)
		{
			return null;
		}
	}

	/**
	 * Sets the {@code TaxType} attribute.
	 *
	 * @param taxType tax type to set; {@code null} removes the attribute
	 */
	public void setTaxType(final EnumTaxType taxType)
	{
		theElement.setAttribute(ATTR_TAXTYPE, taxType == null ? null : taxType.name(), null);
	}

	/**
	 * Returns {@code PriceType} as raw string.
	 *
	 * @return raw value, or {@code null}
	 */
	public String getPriceTypeString()
	{
		return getAttribute(ATTR_PRICETYPE, null);
	}

	/**
	 * Sets {@code PriceType} using enum values.
	 *
	 * @param priceType typed price type
	 */
	public void setPriceType(final EnumPriceType priceType)
	{
		theElement.setAttribute(ATTR_PRICETYPE, priceType == null ? null : priceType.name(), null);
	}

	/**
	 * Sets {@code PriceType} using a raw schema token.
	 *
	 * @param priceType raw price type value
	 */
	public void setPriceType(final String priceType)
	{
		theElement.setAttribute(ATTR_PRICETYPE, priceType, null);
	}

	/**
	 *
	 * get the precision for currency
	 *
	 * @return value
	 */
	public static int getCurrencyPrecision()
	{
		return currencyPrecision;
	}

	private static AtomicInteger linecount = new AtomicInteger();

	/**
	 *
	 * set the precision for currency
	 *
	 * @param currencyPrecision typically 0 e.g. for yen or 2 e.g. for $, default=2
	 */
	public static void setCurrencyPrecision(final int currencyPrecision)
	{
		Price.currencyPrecision = currencyPrecision;
	}

	/**
	 *
	 * @param theElement parameter value
	 */
	public Price(final KElement theElement)
	{
		super(theElement);
	}

	/**
	 *
	 * get the parent Pricing
	 *
	 * @return value
	 */
	public Pricing getParentPricing()
	{
		return theElement.getParentNode_KElement() == null ? null : new Pricing(theElement.getParentNode_KElement());
	}

	/**
	 * set the price
	 *
	 * @param price parameter value
	 */
	public void setPrice(final double price)
	{
		final String amount = new NumberFormatter().formatDouble(price, currencyPrecision);
		setAttribute(ATTR_PRICE, amount);
	}

	/**
	 * get the price
	 *
	 * @return price
	 */
	public double getPrice()
	{
		return getRealAttribute(ATTR_PRICE, 0.0);
	}

	/**
	 * Sets {@code UnitPrice}.
	 *
	 * @param price unit price value
	 * @deprecated PrintTalk 2.1 deprecated {@code UnitPrice}; calculate it from {@code Amount},
	 *             {@code Price}, and {@code Additional}.
	 */
	@Deprecated
	public void setUnitPrice(final double price)
	{
		final String amount = new NumberFormatter().formatDouble(price, currencyPrecision);
		setAttribute(ATTR_UNITPRICE, amount);
	}

	/**
	 * Gets {@code UnitPrice}.
	 *
	 * @return unit price value
	 * @deprecated PrintTalk 2.1 deprecated {@code UnitPrice}; calculate it from {@code Amount},
	 *             {@code Price}, and {@code Additional}.
	 */
	@Deprecated
	public double getUnitPrice()
	{
		return theElement.getRealAttribute(ATTR_UNITPRICE, null, 0.0);
	}

	/**
	 * set amount
	 *
	 * @param amount amount value
	 */
	public void setAmount(final double amount)
	{
		setAttribute(ATTR_AMOUNT, amount);
	}

	/**
	 * get amount
	 *
	 * @return price
	 */
	public double getAmount()
	{
		return theElement.getRealAttribute(ATTR_AMOUNT, null, 0.0);
	}

	/**
	 *
	 * @param lineID parameter value
	 */
	public void setLineID(final String lineID)
	{
		theElement.setAttribute(ATTR_LINEID, lineID);
	}

	/**
	 *
	 * @param dropID parameter value
	 */
	public void setDropID(final String dropID)
	{
		theElement.setAttribute(AttributeName.DROPID, dropID);
	}

	/**
	 * if true this price is referenced e.g. from a total and need not be included
	 *
	 *
	 *
	 * @return the price, null if it doesn't exist
	 */
	public boolean isReferenced()
	{
		final String lineID = getLineID();
		if (lineID == null)
		{
			return false;
		}
		final Pricing parent = getParentPricing();
		if (parent == null)
		{
			return false;
		}
		final Vector<Price> v = parent.getPriceVector();
		if (v == null)
		{
			log.error("whazzup - my parent ain't got me...");
			return false;
		}
		for (final Price p : v)
		{
			if (equals(p))
			{
				continue;
			}
			if (p.getLineIDRefs().contains(lineID))
			{
				return true; // one is enough
			}
		}
		return false;
	}

	/**
	 *
	 * @param lineIDRefs parameter value
	 */
	public void setLineIDRefs(final VString lineIDRefs)
	{
		theElement.setAttribute(ATTR_LINEIDREFS, lineIDRefs, null);
	}

	/**
	 *
	 * @param lineIDRef parameter value
	 */
	public void addLineIDRef(final String lineIDRef)
	{
		theElement.appendAttribute(ATTR_LINEIDREFS, lineIDRef, null, " ", true);
	}

	/**
	 *
	 * @param itemRefs parameter value
	 */
	public void setItemRefs(final VString itemRefs)
	{
		theElement.setAttribute(PrintTalkConstants.ItemRefs, itemRefs, null);
	}

	/**
	 *
	 * @param itemRefs parameter value
	 */
	public void addItemRef(final String itemRefs)
	{
		theElement.appendAttribute(PrintTalkConstants.ItemRefs, itemRefs, null, JDFConstants.BLANK, true);
	}

	/**
	 * get the list of ItemRefs
	 *
	 * @return tokenized ItemRefs value
	 */
	public VString getItemRefs()
	{
		final String s = theElement.getAttribute(PrintTalkConstants.ItemRefs, null, null);
		return StringUtil.tokenize(s, null, false);
	}

	/**
	 * add the LineID of subPrice to LineIDRefs of this, ignoring duplicates
	 *
	 * @param subPrice parameter value
	 */
	public void refPrice(final Price subPrice)
	{
		if (subPrice == null)
			return;
		final VString v = getLineIDRefs();
		v.appendUnique(subPrice.ensureLineID());
		theElement.setAttribute(ATTR_LINEIDREFS, v, null);
	}

	/**
	 * get the list of LineIDRefs
	 *
	 * @return value
	 */
	public VString getLineIDRefs()
	{
		final String s = theElement.getAttribute(ATTR_LINEIDREFS, null, null);
		return StringUtil.tokenize(s, null, false);
	}

	/**
	 *
	 * @return lineID
	 */
	public String getLineID()
	{
		return theElement.getNonEmpty(ATTR_LINEID);
	}

	/**
	 *
	 * @return lineID
	 */
	public String getDropID()
	{
		return theElement.getNonEmpty(AttributeName.DROPID);
	}

	/**
	 *
	 * @param baseAmount parameter value
	 * @param basePrice parameter value
	 * @param amount parameter value
	 * @param price parameter value
	 * @return value
	 */
	public Additional addAdditional(final double baseAmount, final double basePrice, final double amount, final double price)
	{
		final Additional a = new Additional(theElement.appendElement(Additional.ELEMENT_Additional));
		a.setBaseAmount(baseAmount);
		a.setBasePrice(basePrice);
		a.setAmount(amount);
		a.setPrice(price);
		return a;
	}

	/**
	 *
	 * @param amount parameter value
	 * @param price parameter value
	 * @return value
	 */
	public Additional addAdditional(final double amount, final double price)
	{
		return addAdditional(0, 0, amount, price);
	}

	/**
	 * get a price element by LineID
	 *
	 * @param i index
	 *
	 * @return the price, null if it doesn't exist
	 */
	public Additional getAdditional(final int i)
	{
		final KElement a = theElement.getElement(Additional.ELEMENT_Additional, null, i);
		return a == null ? null : new Additional(a);
	}

	/**
	 * @return value
	 *
	 */
	public String ensureLineID()
	{
		String lineID = getAttribute(ATTR_LINEID);
		if (lineID == null)
		{
			lineID = "L_" + linecount.incrementAndGet();
			setLineID(lineID);
		}
		return lineID;
	}

}
