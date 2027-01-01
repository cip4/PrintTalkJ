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

import org.cip4.jdflib.core.KElement;

/**
 * Wrapper for the PrintTalk {@code Credential} element.
 */
public class Credential extends AbstractPrintTalk
{
	/** Domain attribute name. */
	public static final String DOMAIN = "domain";
	/** Identity child node name. */
	public static final String IDENTITY = "Identity";
	/** Legacy shared-secret child node name. */
	@Deprecated
	public static final String SHARED_SECRET = "SharedSecret";
	/** */
	public final static String ELEMENT_CREDENTIAL = "Credential";
	/**
	 * Legacy credential domain value.
	 *
	 * @deprecated this domain is not part of the current standard domain list; use standard domains such
	 *             as {@link #DOMAIN_SENDER_ID} for new integrations
	 */
	@Deprecated
	public final static String DOMAIN_AGENTID = "jdf:AgentID";
	/** Standard customer identifier domain. */
	public final static String DOMAIN_CUSTOMERID = "CustomerID";
	/** Standard company identifier domain. */
	public final static String DOMAIN_COMPANYID = "CompanyID";
	/** Standard shop identifier domain. */
	public static final String DOMAIN_SHOP_ID = "ShopID";
	/** Standard sender identifier domain. */
	public static final String DOMAIN_SENDER_ID = "SenderID";
	/** Standard user identifier domain. */
	public static final String DOMAIN_USER_ID = "UserID";
	/** Standard response URL domain. */
	public static final String DOMAIN_RESPONSE_URL = "ResponseURL";
	/** Standard URL domain. */
	public static final String DOMAIN_URL = "URL";
	/** Standard email domain. */
	public static final String DOMAIN_EMAIL = "Email";
	/** Standard DUNS domain. */
	public static final String DOMAIN_DUNS = "DUNS";

	/**
	 * Creates a credential wrapper.
	 *
	 * @param header credential element to wrap
	 */
	public Credential(final KElement header)
	{
		super(header);
	}

	/**
	 * Returns the nested {@code Identity} value.
	 *
	 * @return identity text, or {@code null}
	 */
	public String getIdentity()
	{
		return getXPathAttribute(IDENTITY, null);
	}

	/**
	 * Sets the legacy {@code SharedSecret} node value.
	 *
	 * @param value secret value
	 */
	@Deprecated
	public void setSharedSecret(final String value)
	{
		setXPathValue(SHARED_SECRET, value);
	}

	/**
	 * Returns the legacy {@code SharedSecret} node value.
	 *
	 * @return secret value, or {@code null}
	 */
	@Deprecated
	public String getSharedSecret()
	{
		return getXPathAttribute(SHARED_SECRET, null);
	}

	/**
	 * Sets the nested {@code Identity} value.
	 *
	 * @param value identity text
	 */
	public void setIdentity(final String value)
	{
		setXPathValue(IDENTITY, value);
	}

	/**
	 * set the domain to domain
	 *
	 * @param domain parameter value
	 */
	public void setDomain(final String domain)
	{
		setAttribute(DOMAIN, domain);
	}

	/**
	 * get the domain
	 *
	 * @return domain
	 */
	public String getDomain()
	{
		return getAttribute(DOMAIN);
	}
}
