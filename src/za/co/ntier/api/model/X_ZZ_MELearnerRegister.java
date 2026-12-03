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
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.*;

/** Generated Model for ZZ_MELearnerRegister
 *  @author iDempiere (generated)
 *  @version Release 12 - $Id$ */
@org.adempiere.base.Model(table="ZZ_MELearnerRegister")
public class X_ZZ_MELearnerRegister extends PO implements I_ZZ_MELearnerRegister, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261202L;

    /** Standard Constructor */
    public X_ZZ_MELearnerRegister (Properties ctx, int ZZ_MELearnerRegister_ID, String trxName)
    {
      super (ctx, ZZ_MELearnerRegister_ID, trxName);
      /** if (ZZ_MELearnerRegister_ID == 0)
        {
			setZZLearner_ID (0);
			setZZ_VerifiedRegistration (false);
// N
        } */
    }

    /** Standard Constructor */
    public X_ZZ_MELearnerRegister (Properties ctx, int ZZ_MELearnerRegister_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_MELearnerRegister_ID, trxName, virtualColumns);
      /** if (ZZ_MELearnerRegister_ID == 0)
        {
			setZZLearner_ID (0);
			setZZ_VerifiedRegistration (false);
// N
        } */
    }

    /** Standard Constructor */
    public X_ZZ_MELearnerRegister (Properties ctx, String ZZ_MELearnerRegister_UU, String trxName)
    {
      super (ctx, ZZ_MELearnerRegister_UU, trxName);
      /** if (ZZ_MELearnerRegister_UU == null)
        {
			setZZLearner_ID (0);
			setZZ_VerifiedRegistration (false);
// N
        } */
    }

    /** Standard Constructor */
    public X_ZZ_MELearnerRegister (Properties ctx, String ZZ_MELearnerRegister_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_MELearnerRegister_UU, trxName, virtualColumns);
      /** if (ZZ_MELearnerRegister_UU == null)
        {
			setZZLearner_ID (0);
			setZZ_VerifiedRegistration (false);
// N
        } */
    }

    /** Load Constructor */
    public X_ZZ_MELearnerRegister (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_ZZ_MELearnerRegister[")
        .append(get_UUID()).append("]");
      return sb.toString();
    }

	public I_ZZLearnerDGProgramme getZZLearnerDGProgramme() throws RuntimeException
	{
		return (I_ZZLearnerDGProgramme)MTable.get(getCtx(), I_ZZLearnerDGProgramme.Table_ID)
			.getPO(getZZLearnerDGProgramme_ID(), get_TrxName());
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

	public I_ZZLearner getZZLearner() throws RuntimeException
	{
		return (I_ZZLearner)MTable.get(getCtx(), I_ZZLearner.Table_ID)
			.getPO(getZZLearner_ID(), get_TrxName());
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

	/** Set Verified Date.
		@param ZZVerifiedDate Verified Date
	*/
	public void setZZVerifiedDate (Timestamp ZZVerifiedDate)
	{
		set_Value (COLUMNNAME_ZZVerifiedDate, ZZVerifiedDate);
	}

	/** Get Verified Date.
		@return Verified Date	  */
	public Timestamp getZZVerifiedDate()
	{
		return (Timestamp)get_Value(COLUMNNAME_ZZVerifiedDate);
	}

	/** Set ZZ_MELearnerRegister_UU.
		@param ZZ_MELearnerRegister_UU ZZ_MELearnerRegister_UU
	*/
	public void setZZ_MELearnerRegister_UU (String ZZ_MELearnerRegister_UU)
	{
		set_Value (COLUMNNAME_ZZ_MELearnerRegister_UU, ZZ_MELearnerRegister_UU);
	}

	/** Get ZZ_MELearnerRegister_UU.
		@return ZZ_MELearnerRegister_UU	  */
	public String getZZ_MELearnerRegister_UU()
	{
		return (String)get_Value(COLUMNNAME_ZZ_MELearnerRegister_UU);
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
			set_Value (COLUMNNAME_ZZ_VerifiedBy_ID, null);
		else
			set_Value (COLUMNNAME_ZZ_VerifiedBy_ID, Integer.valueOf(ZZ_VerifiedBy_ID));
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

	/** Set M&amp;E Verified - Registration.
		@param ZZ_VerifiedRegistration M&amp;E Verified - Registration
	*/
	public void setZZ_VerifiedRegistration (boolean ZZ_VerifiedRegistration)
	{
		set_Value (COLUMNNAME_ZZ_VerifiedRegistration, Boolean.valueOf(ZZ_VerifiedRegistration));
	}

	/** Get M&amp;E Verified - Registration.
		@return M&amp;E Verified - Registration	  */
	public boolean isZZ_VerifiedRegistration()
	{
		Object oo = get_Value(COLUMNNAME_ZZ_VerifiedRegistration);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}
}