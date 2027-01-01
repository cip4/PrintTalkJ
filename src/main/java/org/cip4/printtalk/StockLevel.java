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
import java.util.Vector;

import org.cip4.jdflib.core.AttributeName;
import org.cip4.jdflib.core.ElementName;
import org.cip4.jdflib.core.KElement;
import org.cip4.jdflib.extensions.XJDFConstants;
import org.cip4.jdflib.extensions.XJDFHelper;
import org.cip4.jdflib.ifaces.IMatches;
import org.cip4.jdflib.resource.JDFLocation;
import org.cip4.jdflib.resource.process.JDFContact;
import org.cip4.jdflib.util.JDFDuration;
import org.cip4.jdflib.util.StringUtil;
import org.cip4.printtalk.StockLevelRequest.EnumAvailability;

/**
 * Wrapper for the PrintTalk {@code StockLevel} element.
 */
public class StockLevel extends AbstractPrintTalk implements IMatches
{
	/** Local name of this element. */
	public final static String ELEMENT_STOCKLEVEL = "StockLevel";
	/** Attribute name {@code ProductionDuration}. */
	public final static String ATTR_PRODUCTIONDURATION = "ProductionDuration";
	/** Attribute name {@code LotID}. */
	public final static String ATTR_LOT = "LotID";

	/**
	 *
	 * @param theElement parameter value
	 */
	public StockLevel(final KElement theElement)
	{
		super(theElement);
	}

	/**
	 * @see IMatches#matches(Object)
	 */
	@Override
	public boolean matches(final Object stockLevelRequest)
	{
		if (stockLevelRequest == null)
			return true;
		if (stockLevelRequest instanceof String)
		{
			return StringUtil.matchesSimple(getExternalID(), (String) stockLevelRequest);
		}
		else if (stockLevelRequest instanceof EnumAvailability)
		{
			final EnumAvailability avail = (EnumAvailability) stockLevelRequest;
			return avail.equals(getAvailability());
		}

		if (!(stockLevelRequest instanceof StockLevelRequest))
			return false;

		final StockLevelRequest stockLevelReq = (StockLevelRequest) stockLevelRequest;
		final String productFilter = stockLevelReq.getExternalID();
		if (!matches(productFilter))
			return false;
		final List<EnumAvailability> avail = stockLevelReq.getAvailability();
		if (avail != null)
		{
			boolean match = false;
			for (final EnumAvailability a : avail)
			{
				if (a.equals(getAvailability()))
				{
					match = true;
					break;
				}
			}
			if (!match)
				return false;
		}
		// TODO more filters
		return true;
	}

	/**
	 * Legacy alias for {@link #setExternalID(String)}.
	 *
	 * @param productID external identifier value
	 * @deprecated use {@link #setExternalID(String)}
	 */
	@Deprecated
	public void setProductID(final String productID)
	{
		setExternalID(productID);
	}

	/**
	 * Sets {@code @ExternalID}.
	 *
	 * @param productID external identifier value
	 */
	public void setExternalID(final String productID)
	{
		setAttribute(XJDFConstants.ExternalID, productID);
	}

	/**
	 * Returns {@code @ExternalID}.
	 *
	 * @return external identifier value, or {@code null}
	 */
	public String getExternalID()
	{
		return getAttribute(XJDFConstants.ExternalID);
	}

	/**
	 * Legacy alias that first reads {@code @ProductID} then falls back to {@code @ExternalID}.
	 *
	 * @return product identifier value, or {@code null}
	 * @deprecated use {@link #getExternalID()}
	 */
	@Deprecated
	public String getProductID()
	{
		String pid = getAttribute(AttributeName.PRODUCTID);
		if (pid == null)
			pid = getExternalID();
		return pid;
	}

	/**
	 *
	 * @return value
	 */
	public String getLot()
	{
		return getAttribute(ATTR_LOT);
	}

	/**
	 *
	 * @return value
	 */
	public String getLotID()
	{
		return getAttribute(ATTR_LOT);
	}

	/**
	 *
	 * @param lot parameter value
	 */
	public void setLot(final String lot)
	{
		setAttribute(ATTR_LOT, lot);
	}

	/**
	 *
	 * @param lot parameter value
	 */
	public void setLotID(final String lot)
	{
		setAttribute(ATTR_LOT, lot);
	}

	/**
	 *
	 * @return value
	 */
	public int getAmount()
	{
		return StringUtil.parseInt(getAttribute(AttributeName.AMOUNT), -1);
	}

	/**
	 *
	 * @param amount parameter value
	 */
	public void setAmount(final int amount)
	{
		setAttribute(AttributeName.AMOUNT, "" + amount);
	}

	/**
	 *
	 * @return value
	 */
	public JDFDuration getProductionDuration()
	{
		return JDFDuration.createDuration(getAttribute(ATTR_PRODUCTIONDURATION));
	}

	/**
	 *
	 * @param dur parameter value
	 */
	public void setProductionDuration(final JDFDuration dur)
	{
		setAttribute(ATTR_PRODUCTIONDURATION, dur == null ? null : dur.getDurationISO());
	}

	/**
	 *
	 *
	 * @return value
	 */
	public Price getPrice()
	{
		final KElement element = getElement(Price.ELEMENT_PRICE);
		return element == null ? null : new Price(element);
	}

	/**
	 *
	 *
	 * @return value
	 */
	public JDFLocation getLocation()
	{
		return (JDFLocation) getElement(ElementName.LOCATION);
	}

	/**
	 *
	 *
	 * @return value
	 */
	public JDFLocation appendLocation()
	{
		return (JDFLocation) appendElement(ElementName.LOCATION);
	}

	/**
	 *
	 *
	 * @return value
	 */
	public Price getCreatePrice()
	{
		final KElement element = getCreateElement(Price.ELEMENT_PRICE);
		return element == null ? null : new Price(element);
	}

	/**
	 * get or create the optional pricing child element
	 *
	 * @return the pricing wrapper
	 */
	public Pricing getCreatePricing()
	{
		return new Pricing(getCreateElement(Pricing.ELEMENT_PRICING));
	}

	/**
	 * get the optional pricing child element
	 *
	 * @return the pricing wrapper or null
	 */
	public Pricing getPricing()
	{
		final KElement element = getElement(Pricing.ELEMENT_PRICING);
		return element == null ? null : new Pricing(element);
	}

	/**
	 * get or create the optional contact child element
	 *
	 * @return the contact element
	 */
	public JDFContact getCreateContact()
	{
		return (JDFContact) getCreateXJDFElement(ElementName.CONTACT, 0);
	}

	/**
	 * get the optional contact child element
	 *
	 * @return the contact element or null
	 */
	public JDFContact getContact()
	{
		return (JDFContact) getElement(ElementName.CONTACT);
	}

	/**
	 * get availability value
	 *
	 * @return value
	 */
	public EnumAvailability getAvailability()
	{
		return EnumAvailability.valueOf(getAttribute(StockLevelRequest.ATTR_AVAILABILITY, EnumAvailability.Undeliverable.name()));
	}

	/**
	 * set availability value
	 *
	 * @param availability parameter value
	 */
	public void setAvailability(final EnumAvailability availability)
	{
		setAttribute(StockLevelRequest.ATTR_AVAILABILITY, availability == null ? null : availability.name());
	}

	/**
	 * @see AbstractPrintTalk#setXJDF(XJDFHelper)
	 */
	@Override
	public void setXJDF(final XJDFHelper xjdf)
	{
		super.setXJDF(xjdf);
	}

	/**
	 * @see AbstractPrintTalk#getXJDF(int)
	 */
	@Override
	public XJDFHelper getXJDF(final int i)
	{
		return super.getXJDF(i);
	}

	/**
	 * @see AbstractPrintTalk#appendXJDF(XJDFHelper)
	 */
	@Override
	public void appendXJDF(final XJDFHelper xjdf)
	{
		super.appendXJDF(xjdf);
	}

	/**
	 * @see AbstractPrintTalk#getXJDFs()
	 */
	@Override
	public Vector<XJDFHelper> getXJDFs()
	{
		return super.getXJDFs();
	}

}
