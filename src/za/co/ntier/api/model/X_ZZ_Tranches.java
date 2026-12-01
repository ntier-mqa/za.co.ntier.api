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

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.*;
import org.compiere.util.Env;

/** Generated Model for ZZ_Tranches
 *  @author iDempiere (generated)
 *  @version Release 12 - $Id$ */
@org.adempiere.base.Model(table="ZZ_Tranches")
public class X_ZZ_Tranches extends PO implements I_ZZ_Tranches, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261201L;

    /** Standard Constructor */
    public X_ZZ_Tranches (Properties ctx, int ZZ_Tranches_ID, String trxName)
    {
      super (ctx, ZZ_Tranches_ID, trxName);
      /** if (ZZ_Tranches_ID == 0)
        {
			setZZ_Tranches_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_Tranches (Properties ctx, int ZZ_Tranches_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_Tranches_ID, trxName, virtualColumns);
      /** if (ZZ_Tranches_ID == 0)
        {
			setZZ_Tranches_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_Tranches (Properties ctx, String ZZ_Tranches_UU, String trxName)
    {
      super (ctx, ZZ_Tranches_UU, trxName);
      /** if (ZZ_Tranches_UU == null)
        {
			setZZ_Tranches_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_Tranches (Properties ctx, String ZZ_Tranches_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_Tranches_UU, trxName, virtualColumns);
      /** if (ZZ_Tranches_UU == null)
        {
			setZZ_Tranches_ID (0);
        } */
    }

    /** Load Constructor */
    public X_ZZ_Tranches (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_ZZ_Tranches[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	public org.compiere.model.I_C_Year getC_Year() throws RuntimeException
	{
		return (org.compiere.model.I_C_Year)MTable.get(getCtx(), org.compiere.model.I_C_Year.Table_ID)
			.getPO(getC_Year_ID(), get_TrxName());
	}

	/** Set Financial Year.
		@param C_Year_ID Calendar Year
	*/
	public void setC_Year_ID (int C_Year_ID)
	{
		if (C_Year_ID < 1)
			set_ValueNoCheck (COLUMNNAME_C_Year_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_C_Year_ID, Integer.valueOf(C_Year_ID));
	}

	/** Get Financial Year.
		@return Calendar Year
	  */
	public int getC_Year_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_C_Year_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Program Defination.
		@param ZZ_Program_Master_Data_ID Program Defination
	*/
	public void setZZ_Program_Master_Data_ID (int ZZ_Program_Master_Data_ID)
	{
		if (ZZ_Program_Master_Data_ID < 1)
			set_ValueNoCheck (COLUMNNAME_ZZ_Program_Master_Data_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_ZZ_Program_Master_Data_ID, Integer.valueOf(ZZ_Program_Master_Data_ID));
	}

	/** Get Program Defination.
		@return Program Defination	  */
	public int getZZ_Program_Master_Data_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_Program_Master_Data_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Total Tranche.
		@param ZZ_TotalTranche Total Tranche
	*/
	public void setZZ_TotalTranche (BigDecimal ZZ_TotalTranche)
	{
		set_Value (COLUMNNAME_ZZ_TotalTranche, ZZ_TotalTranche);
	}

	/** Get Total Tranche.
		@return Total Tranche	  */
	public BigDecimal getZZ_TotalTranche()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_ZZ_TotalTranche);
		if (bd == null)
			 return Env.ZERO;
		return bd;
	}

	/** Set Tranches.
		@param ZZ_Tranches_ID Tranches
	*/
	public void setZZ_Tranches_ID (int ZZ_Tranches_ID)
	{
		if (ZZ_Tranches_ID < 1)
			set_ValueNoCheck (COLUMNNAME_ZZ_Tranches_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_ZZ_Tranches_ID, Integer.valueOf(ZZ_Tranches_ID));
	}

	/** Get Tranches.
		@return Tranches	  */
	public int getZZ_Tranches_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_Tranches_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set ZZ_Tranches_UU.
		@param ZZ_Tranches_UU ZZ_Tranches_UU
	*/
	public void setZZ_Tranches_UU (String ZZ_Tranches_UU)
	{
		set_Value (COLUMNNAME_ZZ_Tranches_UU, ZZ_Tranches_UU);
	}

	/** Get ZZ_Tranches_UU.
		@return ZZ_Tranches_UU	  */
	public String getZZ_Tranches_UU()
	{
		return (String)get_Value(COLUMNNAME_ZZ_Tranches_UU);
	}
}