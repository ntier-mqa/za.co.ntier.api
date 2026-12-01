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

/** Generated Model for ZZ_TrancheLine
 *  @author iDempiere (generated)
 *  @version Release 12 - $Id$ */
@org.adempiere.base.Model(table="ZZ_TrancheLine")
public class X_ZZ_TrancheLine extends PO implements I_ZZ_TrancheLine, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261201L;

    /** Standard Constructor */
    public X_ZZ_TrancheLine (Properties ctx, int ZZ_TrancheLine_ID, String trxName)
    {
      super (ctx, ZZ_TrancheLine_ID, trxName);
      /** if (ZZ_TrancheLine_ID == 0)
        {
			setZZ_TrancheLine_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_TrancheLine (Properties ctx, int ZZ_TrancheLine_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_TrancheLine_ID, trxName, virtualColumns);
      /** if (ZZ_TrancheLine_ID == 0)
        {
			setZZ_TrancheLine_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_TrancheLine (Properties ctx, String ZZ_TrancheLine_UU, String trxName)
    {
      super (ctx, ZZ_TrancheLine_UU, trxName);
      /** if (ZZ_TrancheLine_UU == null)
        {
			setZZ_TrancheLine_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_TrancheLine (Properties ctx, String ZZ_TrancheLine_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_TrancheLine_UU, trxName, virtualColumns);
      /** if (ZZ_TrancheLine_UU == null)
        {
			setZZ_TrancheLine_ID (0);
        } */
    }

    /** Load Constructor */
    public X_ZZ_TrancheLine (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_ZZ_TrancheLine[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	public org.compiere.model.I_C_ElementValue getZZ_ContraGL() throws RuntimeException
	{
		return (org.compiere.model.I_C_ElementValue)MTable.get(getCtx(), org.compiere.model.I_C_ElementValue.Table_ID)
			.getPO(getZZ_ContraGL_ID(), get_TrxName());
	}

	/** Set Contra GL.
		@param ZZ_ContraGL_ID Contra GL
	*/
	public void setZZ_ContraGL_ID (int ZZ_ContraGL_ID)
	{
		if (ZZ_ContraGL_ID < 1)
			set_Value (COLUMNNAME_ZZ_ContraGL_ID, null);
		else
			set_Value (COLUMNNAME_ZZ_ContraGL_ID, Integer.valueOf(ZZ_ContraGL_ID));
	}

	/** Get Contra GL.
		@return Contra GL	  */
	public int getZZ_ContraGL_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_ContraGL_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	public org.compiere.model.I_C_ElementValue getZZ_MainGL() throws RuntimeException
	{
		return (org.compiere.model.I_C_ElementValue)MTable.get(getCtx(), org.compiere.model.I_C_ElementValue.Table_ID)
			.getPO(getZZ_MainGL_ID(), get_TrxName());
	}

	/** Set Main GL.
		@param ZZ_MainGL_ID Main GL
	*/
	public void setZZ_MainGL_ID (int ZZ_MainGL_ID)
	{
		if (ZZ_MainGL_ID < 1)
			set_Value (COLUMNNAME_ZZ_MainGL_ID, null);
		else
			set_Value (COLUMNNAME_ZZ_MainGL_ID, Integer.valueOf(ZZ_MainGL_ID));
	}

	/** Get Main GL.
		@return Main GL	  */
	public int getZZ_MainGL_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_MainGL_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Month offset.
		@param ZZ_MonthOffset Number of months
	*/
	public void setZZ_MonthOffset (int ZZ_MonthOffset)
	{
		set_Value (COLUMNNAME_ZZ_MonthOffset, Integer.valueOf(ZZ_MonthOffset));
	}

	/** Get Month offset.
		@return Number of months
	  */
	public int getZZ_MonthOffset()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_MonthOffset);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Tranche.
		@param ZZ_Tranche Tranche
	*/
	public void setZZ_Tranche (int ZZ_Tranche)
	{
		set_Value (COLUMNNAME_ZZ_Tranche, Integer.valueOf(ZZ_Tranche));
	}

	/** Get Tranche.
		@return Tranche	  */
	public int getZZ_Tranche()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_Tranche);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Tranche Amount.
		@param ZZ_TrancheAmount Tranche Amount
	*/
	public void setZZ_TrancheAmount (BigDecimal ZZ_TrancheAmount)
	{
		set_Value (COLUMNNAME_ZZ_TrancheAmount, ZZ_TrancheAmount);
	}

	/** Get Tranche Amount.
		@return Tranche Amount	  */
	public BigDecimal getZZ_TrancheAmount()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_ZZ_TrancheAmount);
		if (bd == null)
			 return Env.ZERO;
		return bd;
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

	/** Set ZZ_TrancheLine_UU.
		@param ZZ_TrancheLine_UU ZZ_TrancheLine_UU
	*/
	public void setZZ_TrancheLine_UU (String ZZ_TrancheLine_UU)
	{
		set_Value (COLUMNNAME_ZZ_TrancheLine_UU, ZZ_TrancheLine_UU);
	}

	/** Get ZZ_TrancheLine_UU.
		@return ZZ_TrancheLine_UU	  */
	public String getZZ_TrancheLine_UU()
	{
		return (String)get_Value(COLUMNNAME_ZZ_TrancheLine_UU);
	}

	public I_ZZ_Tranches getZZ_Tranches() throws RuntimeException
	{
		return (I_ZZ_Tranches)MTable.get(getCtx(), I_ZZ_Tranches.Table_ID)
			.getPO(getZZ_Tranches_ID(), get_TrxName());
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
}