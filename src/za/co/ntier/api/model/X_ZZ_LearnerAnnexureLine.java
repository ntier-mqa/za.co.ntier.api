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

/** Generated Model for ZZ_LearnerAnnexureLine
 *  @author iDempiere (generated)
 *  @version Release 12 - $Id$ */
@org.adempiere.base.Model(table="ZZ_LearnerAnnexureLine")
public class X_ZZ_LearnerAnnexureLine extends PO implements I_ZZ_LearnerAnnexureLine, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261208L;

    /** Standard Constructor */
    public X_ZZ_LearnerAnnexureLine (Properties ctx, int ZZ_LearnerAnnexureLine_ID, String trxName)
    {
      super (ctx, ZZ_LearnerAnnexureLine_ID, trxName);
      /** if (ZZ_LearnerAnnexureLine_ID == 0)
        {
			setZZ_LearnerAnnexureLine_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_LearnerAnnexureLine (Properties ctx, int ZZ_LearnerAnnexureLine_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_LearnerAnnexureLine_ID, trxName, virtualColumns);
      /** if (ZZ_LearnerAnnexureLine_ID == 0)
        {
			setZZ_LearnerAnnexureLine_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_LearnerAnnexureLine (Properties ctx, String ZZ_LearnerAnnexureLine_UU, String trxName)
    {
      super (ctx, ZZ_LearnerAnnexureLine_UU, trxName);
      /** if (ZZ_LearnerAnnexureLine_UU == null)
        {
			setZZ_LearnerAnnexureLine_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_ZZ_LearnerAnnexureLine (Properties ctx, String ZZ_LearnerAnnexureLine_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_LearnerAnnexureLine_UU, trxName, virtualColumns);
      /** if (ZZ_LearnerAnnexureLine_UU == null)
        {
			setZZ_LearnerAnnexureLine_ID (0);
        } */
    }

    /** Load Constructor */
    public X_ZZ_LearnerAnnexureLine (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_ZZ_LearnerAnnexureLine[")
        .append(get_ID()).append("]");
      return sb.toString();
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

	/** Set ZZ_LearnerAnnexureLine_UU.
		@param ZZ_LearnerAnnexureLine_UU ZZ_LearnerAnnexureLine_UU
	*/
	public void setZZ_LearnerAnnexureLine_UU (String ZZ_LearnerAnnexureLine_UU)
	{
		set_Value (COLUMNNAME_ZZ_LearnerAnnexureLine_UU, ZZ_LearnerAnnexureLine_UU);
	}

	/** Get ZZ_LearnerAnnexureLine_UU.
		@return ZZ_LearnerAnnexureLine_UU	  */
	public String getZZ_LearnerAnnexureLine_UU()
	{
		return (String)get_Value(COLUMNNAME_ZZ_LearnerAnnexureLine_UU);
	}

	public I_ZZ_LearnerAnnexure getZZ_LearnerAnnexure() throws RuntimeException
	{
		return (I_ZZ_LearnerAnnexure)MTable.get(getCtx(), I_ZZ_LearnerAnnexure.Table_ID)
			.getPO(getZZ_LearnerAnnexure_ID(), get_TrxName());
	}

	/** Set Learner Annexure.
		@param ZZ_LearnerAnnexure_ID Learner Annexure
	*/
	public void setZZ_LearnerAnnexure_ID (int ZZ_LearnerAnnexure_ID)
	{
		if (ZZ_LearnerAnnexure_ID < 1)
			set_ValueNoCheck (COLUMNNAME_ZZ_LearnerAnnexure_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_ZZ_LearnerAnnexure_ID, Integer.valueOf(ZZ_LearnerAnnexure_ID));
	}

	/** Get Learner Annexure.
		@return Learner Annexure	  */
	public int getZZ_LearnerAnnexure_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_LearnerAnnexure_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}
}