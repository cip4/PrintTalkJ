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

import org.cip4.jdflib.core.AttributeName;
import org.cip4.jdflib.core.JDFElement;
import org.cip4.jdflib.core.KElement;
import org.cip4.jdflib.extensions.XJDFConstants;
import org.cip4.jdflib.util.JDFDate;
import org.cip4.printtalk.PrintTalk.EnumBusinessObject;

/**
 * Base wrapper for concrete PrintTalk business object elements.
 *
 * <p>
 * Request-scoped attributes such as {@code BusinessID}, {@code BusinessRefID}, and
 * {@code ResponseProtocol} are exposed here because they belong to the parent {@code Request} element.
 * </p>
 */
public abstract class BusinessObject extends AbstractPrintTalk
{
	/** Request attribute name {@code BusinessRefID}. */
	public static final String ATTR_BUSINESSREFID = "BusinessRefID";
	/** Request attribute name {@code BusinessID}. */
	public static final String ATTR_BUSINESSID = "BusinessID";
	/** Generic attribute name {@code Currency}. */
	public static final String ATTR_CURRENCY = PrintTalkConstants.Currency;
	/** Generic attribute name {@code Expires}. */
	public static final String ATTR_EXPIRES = "Expires";
	/** Request attribute name {@code ResponseProtocol}. */
	public static final String ATTR_RESPONSEPROTOCOL = "ResponseProtocol";

	/** Common result values used by response business objects. */
	public enum EnumResult
	{
		/** Accepted. */
		Accepted,
		/** Accepted, but waiting for further processing. */
		AcceptedWaiting,
		/** Rejected. */
		Rejected
	}

	/** Update methods used by content delivery payloads. */
	public enum EnumUpdateMethod
	{
		/** Add missing content. */
		Add,
		/** Replace existing content. */
		Replace
	}

	/**
	 * PrintTalk response protocol values.
	 */
	public enum EnumResponseProtocol
	{
		/** Asynchronous responses only. */
		Asynchronous,
		/** Synchronous unidirectional responses only. */
		Unidirectional,
		/** Either asynchronous or unidirectional response is acceptable. */
		Both
	}

	/**
	 * note that it is not necessarily always legal to add a JDF to an arbitrary bo
	 *
	 * @param rootName requested root element name
	 * @param iSkip child index to create
	 * @return created root element
	 * @deprecated use the xjdf methods of the appropriate business objects
	 */
	@Deprecated
	public KElement getCreateJDFRoot(final String rootName, final int iSkip)
	{
		final String schemaURL = (XJDFConstants.XJDF.equals(rootName)) ? JDFElement.getSchemaURL(2, 0) : JDFElement.getSchemaURL();

		final KElement element = theElement.getCreateElement(rootName, schemaURL, iSkip);
		element.init();
		return element;
	}

	/**
	 * Creates a wrapper for a concrete business object element.
	 *
	 * @param theElement element to wrap
	 */
	public BusinessObject(final KElement theElement)
	{
		super(theElement);
	}

	MasterContract getCreateMasterContract(final String contractID)
	{
		final MasterContract masterContract = new MasterContract(getCreateElement(PrintTalkConstants.MasterContract, 0));
		masterContract.setContractID(contractID);
		return masterContract;
	}

	/**
	 * get the existing MasterContract element
	 *
	 *
	 * @return value
	 */
	MasterContract getMasterContract()
	{
		final KElement mc = getElement(PrintTalkConstants.MasterContract, 0);
		return mc == null ? null : new MasterContract(mc);
	}

	/**
	 * get the existing MasterContract/@ContractID
	 *
	 *
	 * @return value
	 */
	String getMasterContractID()
	{
		final MasterContract masterContract = getMasterContract();
		return masterContract == null ? null : masterContract.getContractID();
	}

	/**
	 *
	 * @see AbstractPrintTalk#init()
	 */
	@Override
	public void init()
	{
		super.init();
		setBusinessID(theElement.getLocalName() + KElement.uniqueID(0));
	}

	/**
	 * Returns {@code Request/@BusinessID}.
	 *
	 * @return business ID, or {@code null} if missing
	 */
	public String getBusinessID()
	{
		final String bid = getAttribute(ATTR_BUSINESSID);
		if (bid != null)
			return bid;
		final KElement request = getRequest();
		return request == null ? null : request.getAttribute(ATTR_BUSINESSID);
	}

	/**
	 * Sets {@code Request/@BusinessID}.
	 *
	 * @param id business ID to set
	 */
	public void setBusinessID(final String id)
	{
		final KElement request = getRequest();
		if (request != null)
		{
			request.setAttribute(ATTR_BUSINESSID, id);
		}
	}

	/**
	 * Returns the parent {@code Request} element of this business object.
	 *
	 * @return request element, or {@code null} if unavailable
	 */
	public KElement getRequest()
	{
		return getRoot() == null ? null : getRoot().getParentNode_KElement();
	}

	/**
	 * Returns {@code Request/@BusinessRefID}.
	 *
	 * @return referenced business ID, or {@code null} if missing
	 */
	public String getBusinessRefID()
	{
		final String bid = getAttribute(ATTR_BUSINESSREFID);
		if (bid != null)
			return bid;
		final KElement request = getRequest();
		return request == null ? null : request.getAttribute(ATTR_BUSINESSREFID);
	}

	/**
	 * Returns {@code Request/@CustomerProjectID}.
	 *
	 * <p>
	 * Note: this wrapper supports the attribute for compatibility with the PrintTalk 2.2 text
	 * specification, even though it is not declared in the supplied XSD.
	 * </p>
	 *
	 * @return customer project ID, or {@code null}
	 */
	public String getCustomerProjectID()
	{
		final KElement request = getRequest();
		return request == null ? null : request.getAttribute(AttributeName.CUSTOMERPROJECTID);
	}

	/**
	 * Sets {@code Request/@CustomerProjectID}.
	 *
	 * <p>
	 * Note: this wrapper writes the attribute even though it is not declared in the supplied XSD.
	 * </p>
	 *
	 * @param coid customer project ID
	 */
	public void setCustomerProjectID(final String coid)
	{

		final KElement request = getRequest();
		if (request != null)
		{
			request.setAttribute(AttributeName.CUSTOMERPROJECTID, coid);
		}
	}

	/**
	 *
	 * @return id
	 */
	@Override
	public String getDescriptiveName()
	{
		final String desc = super.getDescriptiveName();
		if (desc != null)
			return desc;
		final KElement request = getRequest();
		return request == null ? null : request.getNonEmpty(AttributeName.DESCRIPTIVENAME);
	}

	/**
	 * Sets {@code Request/@BusinessRefID}.
	 *
	 * @param id referenced business ID
	 */
	public void setBusinessRefID(final String id)
	{

		final KElement request = getRequest();
		if (request != null)
		{
			request.setAttribute(ATTR_BUSINESSREFID, id);
		}
	}

	/**
	 * Sets {@code Request/@DescriptiveName}.
	 *
	 * @param desc descriptive text
	 */
	@Override
	public void setDescriptiveName(final String desc)
	{

		final KElement request = getRequest();
		if (request != null)
		{
			request.setNonEmpty(AttributeName.DESCRIPTIVENAME, desc);
		}
	}

	/**
	 * Gets the request-scoped response protocol.
	 *
	 * @return the configured response protocol, or null if missing/invalid
	 */
	public EnumResponseProtocol getResponseProtocol()
	{
		final KElement request = getRequest();
		if (request == null)
			return null;
		try
		{
			return EnumResponseProtocol.valueOf(request.getAttribute(ATTR_RESPONSEPROTOCOL));
		}
		catch (final Exception x)
		{
			return null;
		}
	}

	/**
	 * Sets the request-scoped response protocol.
	 *
	 * @param responseProtocol the response protocol to set; null removes the attribute
	 */
	public void setResponseProtocol(final EnumResponseProtocol responseProtocol)
	{
		final KElement request = getRequest();
		if (request != null)
		{
			request.setNonEmpty(ATTR_RESPONSEPROTOCOL, responseProtocol == null ? null : responseProtocol.name());
		}
	}

	/**
	 * Sets {@code BusinessRefID} to the {@code BusinessID} of another PrintTalk payload.
	 *
	 * @param ref payload containing the referenced business object
	 */
	public void setRef(final PrintTalk ref)
	{
		final BusinessObject boRef = ref == null ? null : ref.getBusinessObject();
		if (ref != null)
			setBusinessRefID(boRef.getBusinessID());

	}

	/**
	 * Creates the concrete wrapper matching a business object element name.
	 *
	 * @param e business object element
	 * @return typed wrapper instance
	 * @throws IllegalArgumentException if the element name is not supported
	 */
	static BusinessObject getBusinessObject(final KElement e)
	{
		if (e == null)
			return null;

		final String boName = e.getLocalName();
		final BusinessObject businessObject;
		if (EnumBusinessObject.ContentDelivery.name().equals(boName))
		{
			businessObject = new ContentDelivery(e);
		}
		else if (EnumBusinessObject.ContentDeliveryResponse.name().equals(boName))
		{
			businessObject = new ContentDeliveryResponse(e);
		}
		else if (EnumBusinessObject.RFQ.name().equals(boName))
		{
			businessObject = new RFQ(e);
		}
		else if (EnumBusinessObject.Quotation.name().equals(boName))
		{
			businessObject = new Quotation(e);
		}
		else if (EnumBusinessObject.PurchaseOrder.name().equals(boName))
		{
			businessObject = new PurchaseOrder(e);
		}
		else if (EnumBusinessObject.Confirmation.name().equals(boName))
		{
			businessObject = new Confirmation(e);
		}
		else if (EnumBusinessObject.Cancellation.name().equals(boName))
		{
			businessObject = new Cancellation(e);
		}
		else if (EnumBusinessObject.Refusal.name().equals(boName))
		{
			businessObject = new Refusal(e);
		}
		else if (EnumBusinessObject.OrderStatusRequest.name().equals(boName))
		{
			businessObject = new OrderStatusRequest(e);
		}
		else if (EnumBusinessObject.OrderStatusResponse.name().equals(boName))
		{
			businessObject = new OrderStatusResponse(e);
		}
		else if (EnumBusinessObject.ProofApprovalRequest.name().equals(boName))
		{
			businessObject = new ProofApprovalRequest(e);
		}
		else if (EnumBusinessObject.ProofApprovalResponse.name().equals(boName))
		{
			businessObject = new ProofApprovalResponse(e);
		}
		else if (EnumBusinessObject.Invoice.name().equals(boName))
		{
			businessObject = new Invoice(e);
		}
		else if (EnumBusinessObject.StockLevelRequest.name().equals(boName))
		{
			businessObject = new StockLevelRequest(e);
		}
		else if (EnumBusinessObject.StockLevelResponse.name().equals(boName))
		{
			businessObject = new StockLevelResponse(e);
		}
		else
		{
			throw new IllegalArgumentException("BusinessObject type not yet implemented: " + boName);
		}
		return businessObject;
	}

	/**
	 * Utility to create an expiration date offset by whole days.
	 *
	 * @param days number of days from now
	 * @return calculated date at default hour
	 */
	JDFDate getExpirationDays(final int days)
	{
		final JDFDate d = new JDFDate();
		d.setTime(JDFDate.getDefaultHour(), 0, 0);
		d.addOffset(0, 0, 0, days);
		return d;
	}

}
