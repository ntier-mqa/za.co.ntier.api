/******************************************************************************
 * Product: iDempiere ERP & CRM Smart Business Solution                       *
 * Copyright (C) 1999-2012 ComPiere, Inc. All Rights Reserved.                *
 * This program is free software, you can redistribute it and/or modify it    *
 * under the terms version 2 of the GNU General Public License as published   *
 * by the Free Software Foundation. This program is distributed in the hope   *
 * that it will be useful, but WITHOUT ANY WARRANTY, without even the implied *
 * warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.           *
 * See the GNU General Public License for more details.                       *
 * You should have received a copy of the GNU General Public License along    *
 * with this program, if not, write to the Free Software Foundation, Inc.,    *
 * 59 Temple Place, Suite 330, Boston, MA 02111-1307 USA.                     *
 * For the text or an alternative of this public license, you may reach us    *
 * ComPiere, Inc., 2620 Augustine Dr. #245, Santa Clara, CA 95054, USA        *
 * or via info@compiere.org or http://www.compiere.org/license.html           *
 *****************************************************************************/
/** Generated Model - DO NOT CHANGE */
package za.co.ntier.api.model;

import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.*;

/** Generated Model for ZZ_TrancheDocs
 *  @author iDempiere (generated)
 *  @version Release 12 - $Id$ */
@org.adempiere.base.Model(table="ZZ_TrancheDocs")
public class X_ZZ_TrancheDocs extends PO implements I_ZZ_TrancheDocs, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261203L;

    /** Standard Constructor */
    public X_ZZ_TrancheDocs (Properties ctx, int ZZ_TrancheDocs_ID, String trxName)
    {
      super (ctx, ZZ_TrancheDocs_ID, trxName);
      /** if (ZZ_TrancheDocs_ID == 0)
        {
			setIsMandatory (false);
// N
			setName (null);
			setZZ_TrancheDocs_ID (0);
			setZZ_TrancheLine_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_TrancheDocs (Properties ctx, int ZZ_TrancheDocs_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_TrancheDocs_ID, trxName, virtualColumns);
      /** if (ZZ_TrancheDocs_ID == 0)
        {
			setIsMandatory (false);
// N
			setName (null);
			setZZ_TrancheDocs_ID (0);
			setZZ_TrancheLine_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_TrancheDocs (Properties ctx, String ZZ_TrancheDocs_UU, String trxName)
    {
      super (ctx, ZZ_TrancheDocs_UU, trxName);
      /** if (ZZ_TrancheDocs_UU == null)
        {
			setIsMandatory (false);
// N
			setName (null);
			setZZ_TrancheDocs_ID (0);
			setZZ_TrancheLine_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_TrancheDocs (Properties ctx, String ZZ_TrancheDocs_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_TrancheDocs_UU, trxName, virtualColumns);
      /** if (ZZ_TrancheDocs_UU == null)
        {
			setIsMandatory (false);
// N
			setName (null);
			setZZ_TrancheDocs_ID (0);
			setZZ_TrancheLine_ID (0);
        } */
    }

    /** Load Constructor */
    public X_ZZ_TrancheDocs (Properties ctx, ResultSet rs, String trxName)
    {
      super (ctx, rs, trxName);
    }

    /** AccessLevel
      * @return 3 - Client - Org
      */
    protected int get_AccessLevel()
    {
      return accessLevel.intValue();
    }

    /** Load Meta Data */
    protected POInfo initPO (Properties ctx)
    {
      POInfo poi = POInfo.getPOInfo (ctx, Table_ID, get_TrxName());
      return poi;
    }

    public String toString()
    {
      StringBuilder sb = new StringBuilder ("X_ZZ_TrancheDocs[")
        .append(get_ID()).append(",Name=").append(getName()).append("]");
      return sb.toString();
    }

	/** Set Mandatory.
		@param IsMandatory Data entry is required in this column
	*/
	public void setIsMandatory (boolean IsMandatory)
	{
		set_Value (COLUMNNAME_IsMandatory, Boolean.valueOf(IsMandatory));
	}

	/** Get Mandatory.
		@return Data entry is required in this column
	  */
	public boolean isMandatory()
	{
		Object oo = get_Value(COLUMNNAME_IsMandatory);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Name.
		@param Name Alphanumeric identifier of the entity
	*/
	public void setName (String Name)
	{
		set_Value (COLUMNNAME_Name, Name);
	}

	/** Get Name.
		@return Alphanumeric identifier of the entity
	  */
	public String getName()
	{
		return (String)get_Value(COLUMNNAME_Name);
	}

	/** Set Docs Required.
		@param ZZ_TrancheDocs_ID Docs Required
	*/
	public void setZZ_TrancheDocs_ID (int ZZ_TrancheDocs_ID)
	{
		if (ZZ_TrancheDocs_ID < 1)
			set_ValueNoCheck (COLUMNNAME_ZZ_TrancheDocs_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_ZZ_TrancheDocs_ID, Integer.valueOf(ZZ_TrancheDocs_ID));
	}

	/** Get Docs Required.
		@return Docs Required	  */
	public int getZZ_TrancheDocs_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_TrancheDocs_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set ZZ_TrancheDocs_UU.
		@param ZZ_TrancheDocs_UU ZZ_TrancheDocs_UU
	*/
	public void setZZ_TrancheDocs_UU (String ZZ_TrancheDocs_UU)
	{
		set_Value (COLUMNNAME_ZZ_TrancheDocs_UU, ZZ_TrancheDocs_UU);
	}

	/** Get ZZ_TrancheDocs_UU.
		@return ZZ_TrancheDocs_UU	  */
	public String getZZ_TrancheDocs_UU()
	{
		return (String)get_Value(COLUMNNAME_ZZ_TrancheDocs_UU);
	}

	public I_ZZ_TrancheLine getZZ_TrancheLine() throws RuntimeException
	{
		return (I_ZZ_TrancheLine)MTable.get(getCtx(), I_ZZ_TrancheLine.Table_ID)
			.getPO(getZZ_TrancheLine_ID(), get_TrxName());
	}

	/** Set Tranche Line.
		@param ZZ_TrancheLine_ID Tranche Line
	*/
	public void setZZ_TrancheLine_ID (int ZZ_TrancheLine_ID)
	{
		if (ZZ_TrancheLine_ID < 1)
			set_ValueNoCheck (COLUMNNAME_ZZ_TrancheLine_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_ZZ_TrancheLine_ID, Integer.valueOf(ZZ_TrancheLine_ID));
	}

	/** Get Tranche Line.
		@return Tranche Line	  */
	public int getZZ_TrancheLine_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_TrancheLine_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}
}