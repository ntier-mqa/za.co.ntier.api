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

/** Generated Model for ZZ_LearnerClaimLine
 *  @author iDempiere (generated)
 *  @version Release 12 - $Id$ */
@org.adempiere.base.Model(table="ZZ_LearnerClaimLine")
public class X_ZZ_LearnerClaimLine extends PO implements I_ZZ_LearnerClaimLine, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261222L;

    /** Standard Constructor */
    public X_ZZ_LearnerClaimLine (Properties ctx, int ZZ_LearnerClaimLine_ID, String trxName)
    {
      super (ctx, ZZ_LearnerClaimLine_ID, trxName);
      /** if (ZZ_LearnerClaimLine_ID == 0)
        {
			setZZ_LearnerClaimLine_ID (0);
			setZZ_LearnerClaim_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_LearnerClaimLine (Properties ctx, int ZZ_LearnerClaimLine_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_LearnerClaimLine_ID, trxName, virtualColumns);
      /** if (ZZ_LearnerClaimLine_ID == 0)
        {
			setZZ_LearnerClaimLine_ID (0);
			setZZ_LearnerClaim_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_LearnerClaimLine (Properties ctx, String ZZ_LearnerClaimLine_UU, String trxName)
    {
      super (ctx, ZZ_LearnerClaimLine_UU, trxName);
      /** if (ZZ_LearnerClaimLine_UU == null)
        {
			setZZ_LearnerClaimLine_ID (0);
			setZZ_LearnerClaim_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_LearnerClaimLine (Properties ctx, String ZZ_LearnerClaimLine_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_LearnerClaimLine_UU, trxName, virtualColumns);
      /** if (ZZ_LearnerClaimLine_UU == null)
        {
			setZZ_LearnerClaimLine_ID (0);
			setZZ_LearnerClaim_ID (0);
        } */
    }

    /** Load Constructor */
    public X_ZZ_LearnerClaimLine (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_ZZ_LearnerClaimLine[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	/** Set Amount.
		@param Amount Amount in a defined currency
	*/
	public void setAmount (BigDecimal Amount)
	{
		set_ValueNoCheck (COLUMNNAME_Amount, Amount);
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

	/** Set Line.
		@param LineNo Line No
	*/
	public void setLineNo (int LineNo)
	{
		set_Value (COLUMNNAME_LineNo, Integer.valueOf(LineNo));
	}

	/** Get Line.
		@return Line No
	  */
	public int getLineNo()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_LineNo);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Reference No.
		@param ReferenceNo Your customer or vendor number at the Business Partner&#039;s site
	*/
	public void setReferenceNo (String ReferenceNo)
	{
		set_ValueNoCheck (COLUMNNAME_ReferenceNo, ReferenceNo);
	}

	/** Get Reference No.
		@return Your customer or vendor number at the Business Partner&#039;s site
	  */
	public String getReferenceNo()
	{
		return (String)get_Value(COLUMNNAME_ReferenceNo);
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

	/** Set Learner.
		@param ZZLearner_ID Learner
	*/
	public void setZZLearner_ID (int ZZLearner_ID)
	{
		if (ZZLearner_ID < 1)
			set_ValueNoCheck (COLUMNNAME_ZZLearner_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_ZZLearner_ID, Integer.valueOf(ZZLearner_ID));
	}

	/** Get Learner.
		@return Learner	  */
	public int getZZLearner_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZLearner_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	public I_ZZ_LearnerAnnexureLine getZZ_LearnerAnnexureLine() throws RuntimeException
	{
		return (I_ZZ_LearnerAnnexureLine)MTable.get(getCtx(), I_ZZ_LearnerAnnexureLine.Table_ID)
			.getPO(getZZ_LearnerAnnexureLine_ID(), get_TrxName());
	}

	/** Set Learner Annexure Line.
		@param ZZ_LearnerAnnexureLine_ID Learner Annexure Line
	*/
	public void setZZ_LearnerAnnexureLine_ID (int ZZ_LearnerAnnexureLine_ID)
	{
		if (ZZ_LearnerAnnexureLine_ID < 1)
			set_ValueNoCheck (COLUMNNAME_ZZ_LearnerAnnexureLine_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_ZZ_LearnerAnnexureLine_ID, Integer.valueOf(ZZ_LearnerAnnexureLine_ID));
	}

	/** Get Learner Annexure Line.
		@return Learner Annexure Line	  */
	public int getZZ_LearnerAnnexureLine_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_LearnerAnnexureLine_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Learner Claim Line.
		@param ZZ_LearnerClaimLine_ID Learner Claim Line
	*/
	public void setZZ_LearnerClaimLine_ID (int ZZ_LearnerClaimLine_ID)
	{
		if (ZZ_LearnerClaimLine_ID < 1)
			set_ValueNoCheck (COLUMNNAME_ZZ_LearnerClaimLine_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_ZZ_LearnerClaimLine_ID, Integer.valueOf(ZZ_LearnerClaimLine_ID));
	}

	/** Get Learner Claim Line.
		@return Learner Claim Line	  */
	public int getZZ_LearnerClaimLine_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_LearnerClaimLine_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set ZZ_LearnerClaimLine_UU.
		@param ZZ_LearnerClaimLine_UU ZZ_LearnerClaimLine_UU
	*/
	public void setZZ_LearnerClaimLine_UU (String ZZ_LearnerClaimLine_UU)
	{
		set_Value (COLUMNNAME_ZZ_LearnerClaimLine_UU, ZZ_LearnerClaimLine_UU);
	}

	/** Get ZZ_LearnerClaimLine_UU.
		@return ZZ_LearnerClaimLine_UU	  */
	public String getZZ_LearnerClaimLine_UU()
	{
		return (String)get_Value(COLUMNNAME_ZZ_LearnerClaimLine_UU);
	}

	public I_ZZ_LearnerClaim getZZ_LearnerClaim() throws RuntimeException
	{
		return (I_ZZ_LearnerClaim)MTable.get(getCtx(), I_ZZ_LearnerClaim.Table_ID)
			.getPO(getZZ_LearnerClaim_ID(), get_TrxName());
	}

	/** Set Learner Claim.
		@param ZZ_LearnerClaim_ID Learner Claim
	*/
	public void setZZ_LearnerClaim_ID (int ZZ_LearnerClaim_ID)
	{
		if (ZZ_LearnerClaim_ID < 1)
			set_ValueNoCheck (COLUMNNAME_ZZ_LearnerClaim_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_ZZ_LearnerClaim_ID, Integer.valueOf(ZZ_LearnerClaim_ID));
	}

	/** Get Learner Claim.
		@return Learner Claim	  */
	public int getZZ_LearnerClaim_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_LearnerClaim_ID);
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