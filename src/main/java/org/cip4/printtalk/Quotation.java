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

import org.cip4.jdflib.core.KElement;
import org.cip4.jdflib.core.VElement;
import org.cip4.jdflib.util.ContainerUtil;
import org.cip4.jdflib.util.JDFDate;
import org.cip4.jdflib.util.StringUtil;

/**
 * Wrapper for the PrintTalk {@code Quotation} business object.
 */
public class Quotation extends BusinessObject
{
	/** */
	public final static String ATTR_ESTIMATE = "Estimate";
	/** */
	public final static String ATTR_REORDERID = "ReorderID";
	/**
	 * @deprecated
	 */
	@Deprecated
	public final static String ATTR_REPLACEID = "ReplaceID";

	/**
	 *
	 * @param theElement parameter value
	 */
	public Quotation(final KElement theElement)
	{
		super(theElement);
	}

	/**
	 * get or create MasterContract element
	 *
	 * @param contractID the new contractID
	 * @return value
	 */
	@Override
	public MasterContract getCreateMasterContract(final String contractID)
	{
		return super.getCreateMasterContract(contractID);
	}

	/**
	 * get the existing MasterContract element
	 *
	 *
	 * @return value
	 */
	@Override
	public MasterContract getMasterContract()
	{
		return super.getMasterContract();
	}

	/**
	 * @see BusinessObject#getMasterContractID()
	 */
	@Override
	public String getMasterContractID()
	{
		return super.getMasterContractID();
	}

	/**
	 * get currency value
	 *
	 * @return value
	 * @deprecated now in pricing
	 */
	@Deprecated
	public String getCurrency()
	{
		return getAttribute(ATTR_CURRENCY);
	}

	/**
	 * set currency value
	 *
	 * @param currency parameter value
	 * @deprecated
	 */
	@Deprecated
	public void setCurrency(final String currency)
	{
		setAttribute(ATTR_CURRENCY, currency == null ? null : currency.toUpperCase());
	}

	/**
	 * get estimate value
	 *
	 * @return value
	 */
	public boolean getEstimate()
	{
		return StringUtil.parseBoolean(getAttribute(ATTR_ESTIMATE), false);
	}

	/**
	 * set estimate value
	 *
	 * @param b parameter value
	 */
	public void setEstimate(final boolean b)
	{
		setAttribute(ATTR_ESTIMATE, b ? "true" : "false");
	}

	/**
	 * get expires value
	 *
	 * @return value
	 */
	public JDFDate getExpires()
	{
		return JDFDate.createDate(getAttribute(ATTR_EXPIRES));
	}

	/**
	 * set expires value
	 *
	 * @param expires parameter value
	 */
	public void setExpires(final JDFDate expires)
	{
		setAttribute(ATTR_EXPIRES, expires == null ? null : expires.getDateTimeISO());
	}

	/**
	 * get ReorderID value
	 *
	 * @return value
	 */
	public String getReorderID()
	{
		return getAttribute(ATTR_REORDERID);
	}

	/**
	 * set ReorderID value
	 *
	 * @param s parameter value
	 */
	public void setReorderID(final String s)
	{
		setAttribute(ATTR_REORDERID, s);
	}

	/**
	 * set the expires dates
	 *
	 * @param days number of days from now
	 */
	public void setExpiresDays(final int days)
	{
		setExpires(getExpirationDays(days));
	}

	/**
	 * get ReplaceID value
	 *
	 * @return value
	 * @deprecated
	 */
	@Deprecated
	public String getReplaceID()
	{
		return getAttribute(ATTR_REPLACEID);
	}

	/**
	 * set ReplaceID value
	 *
	 * @param s parameter value
	 * @deprecated
	 */
	@Deprecated
	public void setReplaceID(final String s)
	{
		setAttribute(ATTR_REPLACEID, s);
	}

	/**
	 * create quote element
	 *
	 * @return value
	 */
	public Quote appendQuote()
	{
		return new Quote(appendElement(Quote.ELEMENT_QUOTE));
	}

	/**
	 * get or create quote element
	 *
	 * @param n index of the quote
	 * @return value
	 */
	public Quote getCreateQuote(final int n)
	{
		return new Quote(getCreateElement(Quote.ELEMENT_QUOTE, n));
	}

	/**
	 * get quote element
	 *
	 * @return value
	 */
	public Quote getQuote()
	{
		return new Quote(getElement(Quote.ELEMENT_QUOTE));
	}

	/**
	 * get quote element
	 *
	 * @param n quote index
	 * @return value
	 */
	public Quote getQuote(final int n)
	{
		return new Quote(getElement(Quote.ELEMENT_QUOTE, n));
	}

	/**
	 * get quote element
	 *
	 * @return value
	 */
	public Vector<Quote> getQuotes()
	{
		final VElement v = getElements(Quote.ELEMENT_QUOTE);
		if (ContainerUtil.isEmpty(v))
		{
			return null;
		}
		final Vector<Quote> vq = new Vector<>();
		for (final KElement e : v)
		{
			vq.add(new Quote(e));
		}
		return vq;
	}

	/**
	 * @see AbstractPrintTalk#cleanUp()
	 */
	@Override
	public void cleanUp()
	{
		setEstimate(getEstimate());
		super.cleanUp();
	}

}
