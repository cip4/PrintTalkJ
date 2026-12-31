/**
 * The CIP4 Software License, Version 1.0
 *
 * Copyright (c) 2001-2024 The International Cooperation for the Integration of Processes in Prepress, Press and Postpress (CIP4). All rights reserved.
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Vector;

import org.cip4.jdflib.extensions.XJDFHelper;
import org.cip4.jdflib.resource.JDFLocation;
import org.cip4.printtalk.PrintTalk.EnumBusinessObject;
import org.cip4.printtalk.StockLevelRequest.EnumAvailability;
import org.junit.jupiter.api.Test;

/**
 *
 * @author rainer prosi
 * @date Jun 21, 2014
 */
public class StockLevelTest extends PrintTalkTestCase
{

	/**
	 *
	 *
	 */
	@Test
	public void testLocation()
	{
		final StockLevelResponse resp = ((StockLevelResponse) new PrintTalk().appendRequest(EnumBusinessObject.StockLevelResponse, null));
		final StockLevel sl = resp.appendStockLevel();
		final JDFLocation loc = sl.appendLocation();
		assertEquals(loc, sl.getLocation());
	}

	/**
	 *
	 *
	 */
	@Test
	public void testComplete()
	{
		final StockLevelResponse resp = ((StockLevelResponse) new PrintTalk().appendRequest(EnumBusinessObject.StockLevelResponse, null));
		final StockLevel sl = resp.appendStockLevel();
		sl.setAmount(10);
		sl.setAvailability(EnumAvailability.Deliverable);
		sl.setDescriptiveName("Description ");
		sl.setExternalID("ID_1");
		sl.setLotID("ID_1");
		sl.setAvailability(EnumAvailability.Available);
		final XJDFHelper xjdf = new XJDFHelper("j1", null);
		xjdf.setTypes("Product");
		sl.appendXJDF(xjdf);

		resp.getCreateMasterContract("CID");
		resp.cleanUp();
		reparse(resp, false);
	}

	/**
	 *
	 *
	 */
	@Test
	public void testPricingPresentAbsent()
	{
		final StockLevelResponse resp = (StockLevelResponse) new PrintTalk().appendRequest(EnumBusinessObject.StockLevelResponse, null);
		final StockLevel sl = resp.appendStockLevel();
		assertNull(sl.getPricing());
		assertNotNull(sl.getCreatePricing());
		assertNotNull(sl.getPricing());
	}

	/**
	 *
	 *
	 */
	@Test
	public void testContactPresentAbsent()
	{
		final StockLevelResponse resp = (StockLevelResponse) new PrintTalk().appendRequest(EnumBusinessObject.StockLevelResponse, null);
		final StockLevel sl = resp.appendStockLevel();
		assertNull(sl.getContact());
		assertNotNull(sl.getCreateContact());
		assertNotNull(sl.getContact());
	}

	/**
	 *
	 *
	 */
	@Test
	public void testXJDFPresentAbsent()
	{
		final StockLevelResponse resp = (StockLevelResponse) new PrintTalk().appendRequest(EnumBusinessObject.StockLevelResponse, null);
		final StockLevel sl = resp.appendStockLevel();
		assertNull(sl.getXJDF(0));
		final XJDFHelper xjdf = new XJDFHelper("j1", null);
		xjdf.setTypes("Product");
		sl.setXJDF(xjdf);
		assertNotNull(sl.getXJDF(0));
		assertNull(sl.getXJDF(1));
	}

	/**
	 *
	 */
	@Test
	public void testGetXJDFs()
	{
		final StockLevelResponse resp = (StockLevelResponse) new PrintTalk().appendRequest(EnumBusinessObject.StockLevelResponse, null);
		final StockLevel sl = resp.appendStockLevel();
		assertNull(sl.getXJDFs());

		final XJDFHelper xjdf1 = new XJDFHelper("j1", null);
		xjdf1.setTypes("Product");
		sl.appendXJDF(xjdf1);

		final XJDFHelper xjdf2 = new XJDFHelper("j2", null);
		xjdf2.setTypes("Product");
		sl.appendXJDF(xjdf2);

		final Vector<XJDFHelper> xjdfs = sl.getXJDFs();
		assertEquals(2, xjdfs.size());
		assertNotNull(xjdfs.elementAt(0));
		assertNotNull(xjdfs.elementAt(1));
	}

}
