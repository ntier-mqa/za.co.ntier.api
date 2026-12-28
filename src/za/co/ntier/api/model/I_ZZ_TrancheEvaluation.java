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

/** Generated Interface for ZZ_TrancheEvaluation
 *  @author iDempiere (generated) 
 *  @version Release 12
 */
@SuppressWarnings("all")
public interface I_ZZ_TrancheEvaluation 
{

    /** TableName=ZZ_TrancheEvaluation */
    public static final String Table_Name = "ZZ_TrancheEvaluation";

    /** AD_Table_ID=1000412 */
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

    /** Column name Description */
    public static final String COLUMNNAME_Description = "Description";

	/** Set Description.
	  * Optional short description of the record
	  */
	public void setDescription (String Description);

	/** Get Description.
	  * Optional short description of the record
	  */
	public String getDescription();

    /** Column name Docs_Uploaded */
    public static final String COLUMNNAME_Docs_Uploaded = "Docs_Uploaded";

	/** Set Docs Uploaded	  */
	public void setDocs_Uploaded (boolean Docs_Uploaded);

	/** Get Docs Uploaded	  */
	public boolean isDocs_Uploaded();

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

    /** Column name Help */
    public static final String COLUMNNAME_Help = "Help";

	/** Set Comment/Help.
	  * Comment or Hint
	  */
	public void setHelp (String Help);

	/** Get Comment/Help.
	  * Comment or Hint
	  */
	public String getHelp();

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

    /** Column name IsVerified */
    public static final String COLUMNNAME_IsVerified = "IsVerified";

	/** Set Verified.
	  * The BOM configuration has been verified
	  */
	public void setIsVerified (boolean IsVerified);

	/** Get Verified.
	  * The BOM configuration has been verified
	  */
	public boolean isVerified();

    /** Column name Name */
    public static final String COLUMNNAME_Name = "Name";

	/** Set Name.
	  * Alphanumeric identifier of the entity
	  */
	public void setName (String Name);

	/** Get Name.
	  * Alphanumeric identifier of the entity
	  */
	public String getName();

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

    /** Column name Value */
    public static final String COLUMNNAME_Value = "Value";

	/** Set Search Key.
	  * Search key for the record in the format required - must be unique
	  */
	public void setValue (String Value);

	/** Get Search Key.
	  * Search key for the record in the format required - must be unique
	  */
	public String getValue();

    /** Column name ZZLearnerDGProgramme_ID */
    public static final String COLUMNNAME_ZZLearnerDGProgramme_ID = "ZZLearnerDGProgramme_ID";

	/** Set DG Programme	  */
	public void setZZLearnerDGProgramme_ID (int ZZLearnerDGProgramme_ID);

	/** Get DG Programme	  */
	public int getZZLearnerDGProgramme_ID();

    /** Column name ZZ_DateVerified */
    public static final String COLUMNNAME_ZZ_DateVerified = "ZZ_DateVerified";

	/** Set Date Verified	  */
	public void setZZ_DateVerified (Timestamp ZZ_DateVerified);

	/** Get Date Verified	  */
	public Timestamp getZZ_DateVerified();

    /** Column name ZZ_Tranche */
    public static final String COLUMNNAME_ZZ_Tranche = "ZZ_Tranche";

	/** Set Tranche	  */
	public void setZZ_Tranche (int ZZ_Tranche);

	/** Get Tranche	  */
	public int getZZ_Tranche();

    /** Column name ZZ_TrancheEvalType */
    public static final String COLUMNNAME_ZZ_TrancheEvalType = "ZZ_TrancheEvalType";

	/** Set Tranche Type	  */
	public void setZZ_TrancheEvalType (String ZZ_TrancheEvalType);

	/** Get Tranche Type	  */
	public String getZZ_TrancheEvalType();

    /** Column name ZZ_TrancheEvaluation_ID */
    public static final String COLUMNNAME_ZZ_TrancheEvaluation_ID = "ZZ_TrancheEvaluation_ID";

	/** Set Tranche Evaluation	  */
	public void setZZ_TrancheEvaluation_ID (int ZZ_TrancheEvaluation_ID);

	/** Get Tranche Evaluation	  */
	public int getZZ_TrancheEvaluation_ID();

    /** Column name ZZ_TrancheEvaluation_UU */
    public static final String COLUMNNAME_ZZ_TrancheEvaluation_UU = "ZZ_TrancheEvaluation_UU";

	/** Set ZZ_TrancheEvaluation_UU	  */
	public void setZZ_TrancheEvaluation_UU (String ZZ_TrancheEvaluation_UU);

	/** Get ZZ_TrancheEvaluation_UU	  */
	public String getZZ_TrancheEvaluation_UU();

    /** Column name ZZ_TrancheLine_ID */
    public static final String COLUMNNAME_ZZ_TrancheLine_ID = "ZZ_TrancheLine_ID";

	/** Set Tranche Line	  */
	public void setZZ_TrancheLine_ID (int ZZ_TrancheLine_ID);

	/** Get Tranche Line	  */
	public int getZZ_TrancheLine_ID();

	public I_ZZ_TrancheLine getZZ_TrancheLine() throws RuntimeException;

    /** Column name ZZ_VerifiedBy_ID */
    public static final String COLUMNNAME_ZZ_VerifiedBy_ID = "ZZ_VerifiedBy_ID";

	/** Set Verified By	  */
	public void setZZ_VerifiedBy_ID (int ZZ_VerifiedBy_ID);

	/** Get Verified By	  */
	public int getZZ_VerifiedBy_ID();

	public org.compiere.model.I_AD_User getZZ_VerifiedBy() throws RuntimeException;
}
