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

/** Generated Interface for ZZLearnerQCTOArtisansAssessments
 *  @author iDempiere (generated) 
 *  @version Release 12
 */
@SuppressWarnings("all")
public interface I_ZZLearnerQCTOArtisansAssessments 
{

    /** TableName=ZZLearnerQCTOArtisansAssessments */
    public static final String Table_Name = "ZZLearnerQCTOArtisansAssessments";

    /** AD_Table_ID=1000347 */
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

    /** Column name Assessment_Status_ID */
    public static final String COLUMNNAME_Assessment_Status_ID = "Assessment_Status_ID";

	/** Set Assessment Status	  */
	public void setAssessment_Status_ID (int Assessment_Status_ID);

	/** Get Assessment Status	  */
	public int getAssessment_Status_ID();

	public I_Assessment_Status getAssessment_Status() throws RuntimeException;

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

    /** Column name Namb_Confirmation */
    public static final String COLUMNNAME_Namb_Confirmation = "Namb_Confirmation";

	/** Set Namb Confirmation	  */
	public void setNamb_Confirmation (boolean Namb_Confirmation);

	/** Get Namb Confirmation	  */
	public boolean isNamb_Confirmation();

    /** Column name Namb_Confirmation_Date */
    public static final String COLUMNNAME_Namb_Confirmation_Date = "Namb_Confirmation_Date";

	/** Set Namb Confirmation Date	  */
	public void setNamb_Confirmation_Date (Timestamp Namb_Confirmation_Date);

	/** Get Namb Confirmation Date	  */
	public Timestamp getNamb_Confirmation_Date();

    /** Column name Trade_Test_Number */
    public static final String COLUMNNAME_Trade_Test_Number = "Trade_Test_Number";

	/** Set Trade Test Number	  */
	public void setTrade_Test_Number (String Trade_Test_Number);

	/** Get Trade Test Number	  */
	public String getTrade_Test_Number();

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

    /** Column name ZZAssessmentStatus */
    public static final String COLUMNNAME_ZZAssessmentStatus = "ZZAssessmentStatus";

	/** Set Assessment Status	  */
	public void setZZAssessmentStatus (String ZZAssessmentStatus);

	/** Get Assessment Status	  */
	public String getZZAssessmentStatus();

    /** Column name ZZDateAssessmentCaptured */
    public static final String COLUMNNAME_ZZDateAssessmentCaptured = "ZZDateAssessmentCaptured";

	/** Set Date Assessment Captured	  */
	public void setZZDateAssessmentCaptured (Timestamp ZZDateAssessmentCaptured);

	/** Get Date Assessment Captured	  */
	public Timestamp getZZDateAssessmentCaptured();

    /** Column name ZZLearnerDGProgramme_ID */
    public static final String COLUMNNAME_ZZLearnerDGProgramme_ID = "ZZLearnerDGProgramme_ID";

	/** Set DG Programme	  */
	public void setZZLearnerDGProgramme_ID (int ZZLearnerDGProgramme_ID);

	/** Get DG Programme	  */
	public int getZZLearnerDGProgramme_ID();

	public I_ZZLearnerDGProgramme getZZLearnerDGProgramme() throws RuntimeException;

    /** Column name ZZLearnerQCTOArtisansAssessments_ID */
    public static final String COLUMNNAME_ZZLearnerQCTOArtisansAssessments_ID = "ZZLearnerQCTOArtisansAssessments_ID";

	/** Set ZZLearnerQCTOArtisansAssessments	  */
	public void setZZLearnerQCTOArtisansAssessments_ID (int ZZLearnerQCTOArtisansAssessments_ID);

	/** Get ZZLearnerQCTOArtisansAssessments	  */
	public int getZZLearnerQCTOArtisansAssessments_ID();

    /** Column name ZZLearnerQCTOArtisansAssessments_UU */
    public static final String COLUMNNAME_ZZLearnerQCTOArtisansAssessments_UU = "ZZLearnerQCTOArtisansAssessments_UU";

	/** Set ZZLearnerQCTOArtisansAssessments_UU	  */
	public void setZZLearnerQCTOArtisansAssessments_UU (String ZZLearnerQCTOArtisansAssessments_UU);

	/** Get ZZLearnerQCTOArtisansAssessments_UU	  */
	public String getZZLearnerQCTOArtisansAssessments_UU();

    /** Column name ZZLearnerQCTOArtisans_ID */
    public static final String COLUMNNAME_ZZLearnerQCTOArtisans_ID = "ZZLearnerQCTOArtisans_ID";

	/** Set Learner QCTO Artisans	  */
	public void setZZLearnerQCTOArtisans_ID (int ZZLearnerQCTOArtisans_ID);

	/** Get Learner QCTO Artisans	  */
	public int getZZLearnerQCTOArtisans_ID();

	public I_ZZLearnerQCTOArtisans getZZLearnerQCTOArtisans() throws RuntimeException;

    /** Column name ZZQctoModule_ID */
    public static final String COLUMNNAME_ZZQctoModule_ID = "ZZQctoModule_ID";

	/** Set QCTO Module	  */
	public void setZZQctoModule_ID (int ZZQctoModule_ID);

	/** Get QCTO Module	  */
	public int getZZQctoModule_ID();

	public I_ZZQctoModule getZZQctoModule() throws RuntimeException;

    /** Column name ZZTradeTestDate */
    public static final String COLUMNNAME_ZZTradeTestDate = "ZZTradeTestDate";

	/** Set Trade Test Date	  */
	public void setZZTradeTestDate (Timestamp ZZTradeTestDate);

	/** Get Trade Test Date	  */
	public Timestamp getZZTradeTestDate();

    /** Column name id */
    public static final String COLUMNNAME_id = "id";

	/** Set id	  */
	public void setid (int id);

	/** Get id	  */
	public int getid();
}
