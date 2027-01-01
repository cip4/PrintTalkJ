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
import org.cip4.jdflib.util.StringUtil;

/**
 * Wrapper for the PrintTalk {@code StockLevelResponse} business object.
 *
 * <p>
 * This wrapper supports zero, one, or many {@code StockLevel} children. The supplied XSD currently
 * declares exactly one child, while the specification text describes repeatable entries.
 * </p>
 */
public class StockLevelResponse extends BusinessObject
{
	/**
	 *
	 * @param theElement parameter value
	 */
	public StockLevelResponse(final KElement theElement)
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
	 * get or create stocklevel element
	 * 
	 * @param nSkip parameter value
	 * @return value
	 */
	public StockLevel getStockLevel(final int nSkip)
	{
		return new StockLevel(getElement(StockLevel.ELEMENT_STOCKLEVEL, nSkip));
	}

	/**
	 * create stocklevel element
	 * 
	 * @return value
	 */
	public StockLevel appendStockLevel()
	{
		return new StockLevel(appendElement(StockLevel.ELEMENT_STOCKLEVEL));
	}

	/**
	 * get vector of stocklevel elements
	 * 
	 * @return value
	 */
	public Vector<StockLevel> getStockLevels()
	{
		return getStockLevelsImpl(null);
	}

	/**
	 * get vector of stocklevel elements
	 * 
	 * @param productID regexp that StockLevel/@ProductID should match
	 * @return the matching list, null if none match
	 */
	private Vector<StockLevel> getStockLevelsImpl(final Object match)
	{
		final VElement v = getElements(StockLevel.ELEMENT_STOCKLEVEL);
		if (v == null)
			return null;
		final Vector<StockLevel> vs = new Vector<>();
		for (final KElement e : v)
		{
			final StockLevel stockLevel = new StockLevel(e);
			if (stockLevel.matches(match))
			{
				vs.add(stockLevel);
			}
		}
		return vs.size() == 0 ? null : vs;
	}

	/**
	 * Returns stock levels matching an external ID filter.
	 * 
	 * @param productID pattern checked against {@code StockLevel/@ExternalID}
	 * @return the matching list, or {@code null} if none match
	 */
	public Vector<StockLevel> getStockLevels(String productID)
	{
		productID = StringUtil.getNonEmpty(productID);
		return getStockLevelsImpl(productID);
	}

	/**
	 * Returns stock levels matching a request filter wrapper.
	 * 
	 * @param req request wrapper whose filters are applied by {@link StockLevel#matches(Object)}
	 * @return the matching list, or {@code null} if none match
	 */
	public Vector<StockLevel> getStockLevels(final StockLevelRequest req)
	{
		return getStockLevelsImpl(req);
	}

	/**
	 * get currency value
	 *
	 * @return value
	 */
	public String getCurrency()
	{
		final Pricing p = getPricing();
		return p == null ? null : p.getCurrency();
	}

	/**
	 * set currency value
	 *
	 * @param currency parameter value
	 */
	public void setCurrency(final String currency)
	{
		getCreatePricing().setCurrency(currency);
	}

	/**
	 * create pricing element
	 *
	 * @return value
	 */
	public Pricing getCreatePricing()
	{
		return new Pricing(getCreateElement(Pricing.ELEMENT_PRICING));
	}

	/**
	 * get pricing element
	 *
	 * @return value
	 */
	public Pricing getPricing()
	{
		return new Pricing(getElement(Pricing.ELEMENT_PRICING));
	}

}
