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
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.*;
import org.compiere.util.Env;

/** Generated Model for ZZ_TrancheEvaluation
 *  @author iDempiere (generated)
 *  @version Release 12 - $Id$ */
@org.adempiere.base.Model(table="ZZ_TrancheEvaluation")
public class X_ZZ_TrancheEvaluation extends PO implements I_ZZ_TrancheEvaluation, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261228L;

    /** Standard Constructor */
    public X_ZZ_TrancheEvaluation (Properties ctx, int ZZ_TrancheEvaluation_ID, String trxName)
    {
      super (ctx, ZZ_TrancheEvaluation_ID, trxName);
      /** if (ZZ_TrancheEvaluation_ID == 0)
        {
			setAmount (Env.ZERO);
			setDocs_Uploaded (false);
// N
			setIsVerified (false);
// N
			setZZ_Tranche (0);
			setZZ_TrancheEvalType (null);
// DO
			setZZ_TrancheEvaluation_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_TrancheEvaluation (Properties ctx, int ZZ_TrancheEvaluation_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_TrancheEvaluation_ID, trxName, virtualColumns);
      /** if (ZZ_TrancheEvaluation_ID == 0)
        {
			setAmount (Env.ZERO);
			setDocs_Uploaded (false);
// N
			setIsVerified (false);
// N
			setZZ_Tranche (0);
			setZZ_TrancheEvalType (null);
// DO
			setZZ_TrancheEvaluation_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_TrancheEvaluation (Properties ctx, String ZZ_TrancheEvaluation_UU, String trxName)
    {
      super (ctx, ZZ_TrancheEvaluation_UU, trxName);
      /** if (ZZ_TrancheEvaluation_UU == null)
        {
			setAmount (Env.ZERO);
			setDocs_Uploaded (false);
// N
			setIsVerified (false);
// N
			setZZ_Tranche (0);
			setZZ_TrancheEvalType (null);
// DO
			setZZ_TrancheEvaluation_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_TrancheEvaluation (Properties ctx, String ZZ_TrancheEvaluation_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_TrancheEvaluation_UU, trxName, virtualColumns);
      /** if (ZZ_TrancheEvaluation_UU == null)
        {
			setAmount (Env.ZERO);
			setDocs_Uploaded (false);
// N
			setIsVerified (false);
// N
			setZZ_Tranche (0);
			setZZ_TrancheEvalType (null);
// DO
			setZZ_TrancheEvaluation_ID (0);
        } */
    }

    /** Load Constructor */
    public X_ZZ_TrancheEvaluation (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_ZZ_TrancheEvaluation[")
        .append(get_ID()).append(",Name=").append(getName()).append("]");
      return sb.toString();
    }

	/** Set Amount.
		@param Amount Amount in a defined currency
	*/
	public void setAmount (BigDecimal Amount)
	{
		set_Value (COLUMNNAME_Amount, Amount);
	}

	/** Get Amount.
		@return Amount in a defined currency
	  */
	public BigDecimal getAmount()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_Amount);
		if (bd == null)
			 return Env.ZERO;
		return bd;
	}

	/** Set Description.
		@param Description Optional short description of the record
	*/
	public void setDescription (String Description)
	{
		set_Value (COLUMNNAME_Description, Description);
	}

	/** Get Description.
		@return Optional short description of the record
	  */
	public String getDescription()
	{
		return (String)get_Value(COLUMNNAME_Description);
	}

	/** Set Docs Uploaded.
		@param Docs_Uploaded Docs Uploaded
	*/
	public void setDocs_Uploaded (boolean Docs_Uploaded)
	{
		set_Value (COLUMNNAME_Docs_Uploaded, Boolean.valueOf(Docs_Uploaded));
	}

	/** Get Docs Uploaded.
		@return Docs Uploaded	  */
	public boolean isDocs_Uploaded()
	{
		Object oo = get_Value(COLUMNNAME_Docs_Uploaded);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Due Date.
		@param DueDate Date when the payment is due
	*/
	public void setDueDate (Timestamp DueDate)
	{
		set_Value (COLUMNNAME_DueDate, DueDate);
	}

	/** Get Due Date.
		@return Date when the payment is due
	  */
	public Timestamp getDueDate()
	{
		return (Timestamp)get_Value(COLUMNNAME_DueDate);
	}

	/** Set Comment/Help.
		@param Help Comment or Hint
	*/
	public void setHelp (String Help)
	{
		set_Value (COLUMNNAME_Help, Help);
	}

	/** Get Comment/Help.
		@return Comment or Hint
	  */
	public String getHelp()
	{
		return (String)get_Value(COLUMNNAME_Help);
	}

	/** Set Verified.
		@param IsVerified The BOM configuration has been verified
	*/
	public void setIsVerified (boolean IsVerified)
	{
		set_Value (COLUMNNAME_IsVerified, Boolean.valueOf(IsVerified));
	}

	/** Get Verified.
		@return The BOM configuration has been verified
	  */
	public boolean isVerified()
	{
		Object oo = get_Value(COLUMNNAME_IsVerified);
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

	/** Set Search Key.
		@param Value Search key for the record in the format required - must be unique
	*/
	public void setValue (String Value)
	{
		set_Value (COLUMNNAME_Value, Value);
	}

	/** Get Search Key.
		@return Search key for the record in the format required - must be unique
	  */
	public String getValue()
	{
		return (String)get_Value(COLUMNNAME_Value);
	}

	/** Set DG Programme.
		@param ZZLearnerDGProgramme_ID DG Programme
	*/
	public void setZZLearnerDGProgramme_ID (int ZZLearnerDGProgramme_ID)
	{
		if (ZZLearnerDGProgramme_ID < 1)
			set_ValueNoCheck (COLUMNNAME_ZZLearnerDGProgramme_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_ZZLearnerDGProgramme_ID, Integer.valueOf(ZZLearnerDGProgramme_ID));
	}

	/** Get DG Programme.
		@return DG Programme	  */
	public int getZZLearnerDGProgramme_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZLearnerDGProgramme_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Date Verified.
		@param ZZ_DateVerified Date Verified
	*/
	public void setZZ_DateVerified (Timestamp ZZ_DateVerified)
	{
		set_ValueNoCheck (COLUMNNAME_ZZ_DateVerified, ZZ_DateVerified);
	}

	/** Get Date Verified.
		@return Date Verified	  */
	public Timestamp getZZ_DateVerified()
	{
		return (Timestamp)get_Value(COLUMNNAME_ZZ_DateVerified);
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

	/** Completion = CO */
	public static final String ZZ_TRANCHEEVALTYPE_Completion = "CO";
	/** Date Offset = DO */
	public static final String ZZ_TRANCHEEVALTYPE_DateOffset = "DO";
	/** Registration = RG */
	public static final String ZZ_TRANCHEEVALTYPE_Registration = "RG";
	/** Set Tranche Type.
		@param ZZ_TrancheEvalType Tranche Type
	*/
	public void setZZ_TrancheEvalType (String ZZ_TrancheEvalType)
	{

		set_Value (COLUMNNAME_ZZ_TrancheEvalType, ZZ_TrancheEvalType);
	}

	/** Get Tranche Type.
		@return Tranche Type	  */
	public String getZZ_TrancheEvalType()
	{
		return (String)get_Value(COLUMNNAME_ZZ_TrancheEvalType);
	}

	/** Set Tranche Evaluation.
		@param ZZ_TrancheEvaluation_ID Tranche Evaluation
	*/
	public void setZZ_TrancheEvaluation_ID (int ZZ_TrancheEvaluation_ID)
	{
		if (ZZ_TrancheEvaluation_ID < 1)
			set_ValueNoCheck (COLUMNNAME_ZZ_TrancheEvaluation_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_ZZ_TrancheEvaluation_ID, Integer.valueOf(ZZ_TrancheEvaluation_ID));
	}

	/** Get Tranche Evaluation.
		@return Tranche Evaluation	  */
	public int getZZ_TrancheEvaluation_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_TrancheEvaluation_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set ZZ_TrancheEvaluation_UU.
		@param ZZ_TrancheEvaluation_UU ZZ_TrancheEvaluation_UU
	*/
	public void setZZ_TrancheEvaluation_UU (String ZZ_TrancheEvaluation_UU)
	{
		set_Value (COLUMNNAME_ZZ_TrancheEvaluation_UU, ZZ_TrancheEvaluation_UU);
	}

	/** Get ZZ_TrancheEvaluation_UU.
		@return ZZ_TrancheEvaluation_UU	  */
	public String getZZ_TrancheEvaluation_UU()
	{
		return (String)get_Value(COLUMNNAME_ZZ_TrancheEvaluation_UU);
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

	public org.compiere.model.I_AD_User getZZ_VerifiedBy() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getZZ_VerifiedBy_ID(), get_TrxName());
	}

	/** Set Verified By.
		@param ZZ_VerifiedBy_ID Verified By
	*/
	public void setZZ_VerifiedBy_ID (int ZZ_VerifiedBy_ID)
	{
		if (ZZ_VerifiedBy_ID < 1)
			set_ValueNoCheck (COLUMNNAME_ZZ_VerifiedBy_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_ZZ_VerifiedBy_ID, Integer.valueOf(ZZ_VerifiedBy_ID));
	}

	/** Get Verified By.
		@return Verified By	  */
	public int getZZ_VerifiedBy_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_VerifiedBy_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}
}