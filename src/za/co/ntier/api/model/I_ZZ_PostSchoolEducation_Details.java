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

/** Generated Interface for ZZ_PostSchoolEducation_Details
 *  @author iDempiere (generated) 
 *  @version Release 12
 */
@SuppressWarnings("all")
public interface I_ZZ_PostSchoolEducation_Details 
{

    /** TableName=ZZ_PostSchoolEducation_Details */
    public static final String Table_Name = "ZZ_PostSchoolEducation_Details";

    /** AD_Table_ID=1000649 */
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

    /** Column name OFO_Occupation_ID */
    public static final String COLUMNNAME_OFO_Occupation_ID = "OFO_Occupation_ID";

	/** Set OFO Occupation	  */
	public void setOFO_Occupation_ID (int OFO_Occupation_ID);

	/** Get OFO Occupation	  */
	public int getOFO_Occupation_ID();

    /** Column name Qualification */
    public static final String COLUMNNAME_Qualification = "Qualification";

	/** Set Qualification	  */
	public void setQualification (String Qualification);

	/** Get Qualification	  */
	public String getQualification();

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

    /** Column name ZZLearner_ID */
    public static final String COLUMNNAME_ZZLearner_ID = "ZZLearner_ID";

	/** Set Learner	  */
	public void setZZLearner_ID (int ZZLearner_ID);

	/** Get Learner	  */
	public int getZZLearner_ID();

	public I_ZZLearner getZZLearner() throws RuntimeException;

    /** Column name ZZ_DateAchieved */
    public static final String COLUMNNAME_ZZ_DateAchieved = "ZZ_DateAchieved";

	/** Set Date Achieved	  */
	public void setZZ_DateAchieved (Timestamp ZZ_DateAchieved);

	/** Get Date Achieved	  */
	public Timestamp getZZ_DateAchieved();

    /** Column name ZZ_Institution_Qualifications_ID */
    public static final String COLUMNNAME_ZZ_Institution_Qualifications_ID = "ZZ_Institution_Qualifications_ID";

	/** Set Qualification with Institution	  */
	public void setZZ_Institution_Qualifications_ID (int ZZ_Institution_Qualifications_ID);

	/** Get Qualification with Institution	  */
	public int getZZ_Institution_Qualifications_ID();

	public I_ZZ_Institution_Qualifications getZZ_Institution_Qualifications() throws RuntimeException;

    /** Column name ZZ_PostSchoolEducation_Details_ID */
    public static final String COLUMNNAME_ZZ_PostSchoolEducation_Details_ID = "ZZ_PostSchoolEducation_Details_ID";

	/** Set Post School Educational Details	  */
	public void setZZ_PostSchoolEducation_Details_ID (int ZZ_PostSchoolEducation_Details_ID);

	/** Get Post School Educational Details	  */
	public int getZZ_PostSchoolEducation_Details_ID();

    /** Column name ZZ_PostSchoolEducation_Details_UU */
    public static final String COLUMNNAME_ZZ_PostSchoolEducation_Details_UU = "ZZ_PostSchoolEducation_Details_UU";

	/** Set ZZ_PostSchoolEducation_Details_UU	  */
	public void setZZ_PostSchoolEducation_Details_UU (String ZZ_PostSchoolEducation_Details_UU);

	/** Get ZZ_PostSchoolEducation_Details_UU	  */
	public String getZZ_PostSchoolEducation_Details_UU();
}
