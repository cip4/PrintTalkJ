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
import org.cip4.jdflib.core.VString;
import org.cip4.jdflib.extensions.XJDFHelper;
import org.cip4.jdflib.util.JDFDate;
import org.cip4.jdflib.util.StringUtil;

/**
 * Wrapper for the PrintTalk {@code PurchaseOrder} business object.
 */
public class PurchaseOrder extends BusinessObject
{
	/** */
	public final static String ATTR_QUOTEID = "QuoteID";
	/** */
	public final static String ATTR_REORDERID = "ReorderID";
	/**
	 * @deprecated
	 */
	@Deprecated
	public final static String ATTR_REPLACEID = "ReplaceID";
	/** Optional schema attribute for requesting returned JDF payloads. */
	public final static String ATTR_RETURNJDF = "ReturnJDF";
	/**
	 * Optional schema attribute for requesting returned audit types.
	 *
	 * <p>
	 * The supplied XSD defines this attribute, but it is not described in the current 2.2 text
	 * specification.
	 * </p>
	 */
	public final static String ATTR_RETURNAUDITS = "ReturnAudits";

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
	 *
	 * @param theElement parameter value
	 */
	public PurchaseOrder(final KElement theElement)
	{
		super(theElement);
	}

	/**
	 *
	 * get the currency value
	 *
	 * @return value
	 */
	public String getCurrency()
	{
		final Pricing pricing = getPricing();
		return pricing == null ? null : pricing.getCurrency();
	}

	/**
	 *
	 * set the currency value
	 *
	 * @param currency parameter value
	 */
	public void setCurrency(final String currency)
	{
		getCreatePricing().setCurrency(currency);
	}

	/**
	 *
	 * get the expires value
	 *
	 * @return value
	 */
	public JDFDate getExpires()
	{
		return JDFDate.createDate(getAttribute(ATTR_EXPIRES));
	}

	/**
	 *
	 * set the expires value
	 *
	 * @param expires parameter value
	 */
	public void setExpires(final JDFDate expires)
	{
		setAttribute(ATTR_EXPIRES, expires == null ? null : expires.getDateTimeISO());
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
	 * get quote id value
	 *
	 * @return value
	 */
	public String getQuoteID()
	{
		return getAttribute(ATTR_QUOTEID);
	}

	/**
	 * set quote id value
	 *
	 * @param s parameter value
	 */
	public void setQuoteID(final String s)
	{
		setAttribute(ATTR_QUOTEID, s);
	}

	/**
	 * get reorder id value
	 *
	 * @return value
	 */
	public String getReorderID()
	{
		return getAttribute(ATTR_REORDERID);
	}

	/**
	 * set reorder id value
	 *
	 * @param s parameter value
	 */
	public void setReorderID(final String s)
	{
		setAttribute(ATTR_REORDERID, s);
	}

	/**
	 * get replace id value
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
	 * set replace id value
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
	 * get return jdf value
	 *
	 * @return value
	 */
	public boolean getReturnJDF()
	{
		return StringUtil.parseBoolean(getAttribute(ATTR_RETURNJDF), false);
	}

	/**
	 * set return jdf value
	 *
	 * @param b parameter value
	 */
	public void setReturnJDF(final boolean b)
	{
		setAttribute(ATTR_RETURNJDF, b ? "true" : "false");
	}

	/**
	 * get return audits value
	 *
	 * @return list of return audit names
	 */
	public VString getReturnAudits()
	{
		return VString.getVString(getAttribute(ATTR_RETURNAUDITS), null);
	}

	/**
	 * set return audits value
	 *
	 * @param returnAudits list of return audit names
	 */
	public void setReturnAudits(final VString returnAudits)
	{
		setAttribute(ATTR_RETURNAUDITS, returnAudits == null ? null : returnAudits.getString());
	}

	/**
	 * get the pricing element
	 *
	 * @return value
	 */
	public Pricing getCreatePricing()
	{
		return new Pricing(getCreateElement(Pricing.ELEMENT_PRICING));
	}

	/**
	 * get the pricing element
	 *
	 * @return value
	 */
	public Pricing getPricing()
	{
		final KElement element = getElement(Pricing.ELEMENT_PRICING);
		return element == null ? null : new Pricing(element);
	}

	/**
	 *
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
	 *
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
