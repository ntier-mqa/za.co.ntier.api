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
package za.co.ntier.api.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.*;
import org.compiere.util.KeyNamePair;

/** Generated Interface for ZZ_LearnerClaimLine
 *  @author iDempiere (generated) 
 *  @version Release 12
 */
@SuppressWarnings("all")
public interface I_ZZ_LearnerClaimLine 
{

    /** TableName=ZZ_LearnerClaimLine */
    public static final String Table_Name = "ZZ_LearnerClaimLine";

    /** AD_Table_ID=1000410 */
    public static final int Table_ID = MTable.getTable_ID(Table_Name);

    KeyNamePair Model = new KeyNamePair(Table_ID, Table_Name);

    /** AccessLevel = 3 - Client - Org 
     */
    BigDecimal accessLevel = BigDecimal.valueOf(3);

    /** Load Meta Data */

    /** Column name AD_Client_ID */
    public static final String COLUMNNAME_AD_Client_ID = "AD_Client_ID";

	/** Get Tenant.
	  * Tenant for this installation.
	  */
	public int getAD_Client_ID();

    /** Column name AD_Org_ID */
    public static final String COLUMNNAME_AD_Org_ID = "AD_Org_ID";

	/** Set Unit.
	  * Organizational entity within tenant
	  */
	public void setAD_Org_ID (int AD_Org_ID);

	/** Get Unit.
	  * Organizational entity within tenant
	  */
	public int getAD_Org_ID();

    /** Column name Amount */
    public static final String COLUMNNAME_Amount = "Amount";

	/** Set Amount.
	  * Amount in a defined currency
	  */
	public void setAmount (BigDecimal Amount);

	/** Get Amount.
	  * Amount in a defined currency
	  */
	public BigDecimal getAmount();

    /** Column name Created */
    public static final String COLUMNNAME_Created = "Created";

	/** Get Created.
	  * Date this record was created
	  */
	public Timestamp getCreated();

    /** Column name CreatedBy */
    public static final String COLUMNNAME_CreatedBy = "CreatedBy";

	/** Get Created By.
	  * User who created this records
	  */
	public int getCreatedBy();

    /** Column name DueDate */
    public static final String COLUMNNAME_DueDate = "DueDate";

	/** Set Due Date.
	  * Date when the payment is due
	  */
	public void setDueDate (Timestamp DueDate);

	/** Get Due Date.
	  * Date when the payment is due
	  */
	public Timestamp getDueDate();

    /** Column name IsActive */
    public static final String COLUMNNAME_IsActive = "IsActive";

	/** Set Active.
	  * The record is active in the system
	  */
	public void setIsActive (boolean IsActive);

	/** Get Active.
	  * The record is active in the system
	  */
	public boolean isActive();

    /** Column name LineNo */
    public static final String COLUMNNAME_LineNo = "LineNo";

	/** Set Line.
	  * Line No
	  */
	public void setLineNo (int LineNo);

	/** Get Line.
	  * Line No
	  */
	public int getLineNo();

    /** Column name ReferenceNo */
    public static final String COLUMNNAME_ReferenceNo = "ReferenceNo";

	/** Set Reference No.
	  * Your customer or vendor number at the Business Partner&#039;
s site
	  */
	public void setReferenceNo (String ReferenceNo);

	/** Get Reference No.
	  * Your customer or vendor number at the Business Partner&#039;
s site
	  */
	public String getReferenceNo();

    /** Column name Updated */
    public static final String COLUMNNAME_Updated = "Updated";

	/** Get Updated.
	  * Date this record was updated
	  */
	public Timestamp getUpdated();

    /** Column name UpdatedBy */
    public static final String COLUMNNAME_UpdatedBy = "UpdatedBy";

	/** Get Updated By.
	  * User who updated this records
	  */
	public int getUpdatedBy();

    /** Column name ZZLearnerDGProgramme_ID */
    public static final String COLUMNNAME_ZZLearnerDGProgramme_ID = "ZZLearnerDGProgramme_ID";

	/** Set DG Programme	  */
	public void setZZLearnerDGProgramme_ID (int ZZLearnerDGProgramme_ID);

	/** Get DG Programme	  */
	public int getZZLearnerDGProgramme_ID();

    /** Column name ZZLearner_ID */
    public static final String COLUMNNAME_ZZLearner_ID = "ZZLearner_ID";

	/** Set Learner	  */
	public void setZZLearner_ID (int ZZLearner_ID);

	/** Get Learner	  */
	public int getZZLearner_ID();

    /** Column name ZZ_LearnerAnnexureLine_ID */
    public static final String COLUMNNAME_ZZ_LearnerAnnexureLine_ID = "ZZ_LearnerAnnexureLine_ID";

	/** Set Learner Annexure Line	  */
	public void setZZ_LearnerAnnexureLine_ID (int ZZ_LearnerAnnexureLine_ID);

	/** Get Learner Annexure Line	  */
	public int getZZ_LearnerAnnexureLine_ID();

	public I_ZZ_LearnerAnnexureLine getZZ_LearnerAnnexureLine() throws RuntimeException;

    /** Column name ZZ_LearnerClaimLine_ID */
    public static final String COLUMNNAME_ZZ_LearnerClaimLine_ID = "ZZ_LearnerClaimLine_ID";

	/** Set Learner Claim Line	  */
	public void setZZ_LearnerClaimLine_ID (int ZZ_LearnerClaimLine_ID);

	/** Get Learner Claim Line	  */
	public int getZZ_LearnerClaimLine_ID();

    /** Column name ZZ_LearnerClaimLine_UU */
    public static final String COLUMNNAME_ZZ_LearnerClaimLine_UU = "ZZ_LearnerClaimLine_UU";

	/** Set ZZ_LearnerClaimLine_UU	  */
	public void setZZ_LearnerClaimLine_UU (String ZZ_LearnerClaimLine_UU);

	/** Get ZZ_LearnerClaimLine_UU	  */
	public String getZZ_LearnerClaimLine_UU();

    /** Column name ZZ_LearnerClaim_ID */
    public static final String COLUMNNAME_ZZ_LearnerClaim_ID = "ZZ_LearnerClaim_ID";

	/** Set Learner Claim	  */
	public void setZZ_LearnerClaim_ID (int ZZ_LearnerClaim_ID);

	/** Get Learner Claim	  */
	public int getZZ_LearnerClaim_ID();

	public I_ZZ_LearnerClaim getZZ_LearnerClaim() throws RuntimeException;

    /** Column name ZZ_Tranche */
    public static final String COLUMNNAME_ZZ_Tranche = "ZZ_Tranche";

	/** Set Tranche	  */
	public void setZZ_Tranche (int ZZ_Tranche);

	/** Get Tranche	  */
	public int getZZ_Tranche();

    /** Column name ZZ_TrancheLine_ID */
    public static final String COLUMNNAME_ZZ_TrancheLine_ID = "ZZ_TrancheLine_ID";

	/** Set Tranche Line	  */
	public void setZZ_TrancheLine_ID (int ZZ_TrancheLine_ID);

	/** Get Tranche Line	  */
	public int getZZ_TrancheLine_ID();

	public I_ZZ_TrancheLine getZZ_TrancheLine() throws RuntimeException;
}
