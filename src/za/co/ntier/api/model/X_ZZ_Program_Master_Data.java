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

/** Generated Model for ZZ_Program_Master_Data
 *  @author iDempiere (generated)
 *  @version Release 12 - $Id$ */
@org.adempiere.base.Model(table="ZZ_Program_Master_Data")
public class X_ZZ_Program_Master_Data extends PO implements I_ZZ_Program_Master_Data, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20270101L;

    /** Standard Constructor */
    public X_ZZ_Program_Master_Data (Properties ctx, int ZZ_Program_Master_Data_ID, String trxName)
    {
      super (ctx, ZZ_Program_Master_Data_ID, trxName);
      /** if (ZZ_Program_Master_Data_ID == 0)
        {
			setIsEnterQualification (false);
// N
			setZZ_HasAgent (false);
// N
			setZZ_HasContractCopy (false);
// N
			setZZ_IsContractSpecificToPeriod (false);
// N
			setZZ_IsIncludeFundYear (false);
// N
			setZZ_IsIncludeIntakePlan (true);
// Y
			setZZ_IsIncludeQual (false);
// N
			setZZ_IsInstitution (false);
// N
			setZZ_IsLearnerRegistration (false);
// N
			setZZ_IsPaidOnCompletion (false);
// N
			setZZ_IsRequireAnnexure (true);
// Y
			setZZ_Is_Employer_Based (false);
// N
			setZZ_Program_Master_Data_ID (0);
			setZZ_SA_ID_Only (false);
// N
        } */
    }

    /** Standard Constructor */
    public X_ZZ_Program_Master_Data (Properties ctx, int ZZ_Program_Master_Data_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_Program_Master_Data_ID, trxName, virtualColumns);
      /** if (ZZ_Program_Master_Data_ID == 0)
        {
			setIsEnterQualification (false);
// N
			setZZ_HasAgent (false);
// N
			setZZ_HasContractCopy (false);
// N
			setZZ_IsContractSpecificToPeriod (false);
// N
			setZZ_IsIncludeFundYear (false);
// N
			setZZ_IsIncludeIntakePlan (true);
// Y
			setZZ_IsIncludeQual (false);
// N
			setZZ_IsInstitution (false);
// N
			setZZ_IsLearnerRegistration (false);
// N
			setZZ_IsPaidOnCompletion (false);
// N
			setZZ_IsRequireAnnexure (true);
// Y
			setZZ_Is_Employer_Based (false);
// N
			setZZ_Program_Master_Data_ID (0);
			setZZ_SA_ID_Only (false);
// N
        } */
    }

    /** Standard Constructor */
    public X_ZZ_Program_Master_Data (Properties ctx, String ZZ_Program_Master_Data_UU, String trxName)
    {
      super (ctx, ZZ_Program_Master_Data_UU, trxName);
      /** if (ZZ_Program_Master_Data_UU == null)
        {
			setIsEnterQualification (false);
// N
			setZZ_HasAgent (false);
// N
			setZZ_HasContractCopy (false);
// N
			setZZ_IsContractSpecificToPeriod (false);
// N
			setZZ_IsIncludeFundYear (false);
// N
			setZZ_IsIncludeIntakePlan (true);
// Y
			setZZ_IsIncludeQual (false);
// N
			setZZ_IsInstitution (false);
// N
			setZZ_IsLearnerRegistration (false);
// N
			setZZ_IsPaidOnCompletion (false);
// N
			setZZ_IsRequireAnnexure (true);
// Y
			setZZ_Is_Employer_Based (false);
// N
			setZZ_Program_Master_Data_ID (0);
			setZZ_SA_ID_Only (false);
// N
        } */
    }

    /** Standard Constructor */
    public X_ZZ_Program_Master_Data (Properties ctx, String ZZ_Program_Master_Data_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, ZZ_Program_Master_Data_UU, trxName, virtualColumns);
      /** if (ZZ_Program_Master_Data_UU == null)
        {
			setIsEnterQualification (false);
// N
			setZZ_HasAgent (false);
// N
			setZZ_HasContractCopy (false);
// N
			setZZ_IsContractSpecificToPeriod (false);
// N
			setZZ_IsIncludeFundYear (false);
// N
			setZZ_IsIncludeIntakePlan (true);
// Y
			setZZ_IsIncludeQual (false);
// N
			setZZ_IsInstitution (false);
// N
			setZZ_IsLearnerRegistration (false);
// N
			setZZ_IsPaidOnCompletion (false);
// N
			setZZ_IsRequireAnnexure (true);
// Y
			setZZ_Is_Employer_Based (false);
// N
			setZZ_Program_Master_Data_ID (0);
			setZZ_SA_ID_Only (false);
// N
        } */
    }

    /** Load Constructor */
    public X_ZZ_Program_Master_Data (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_ZZ_Program_Master_Data[")
        .append(get_ID()).append(",Name=").append(getName()).append("]");
      return sb.toString();
    }

	public org.compiere.model.I_AD_Form getAD_Form() throws RuntimeException
	{
		return (org.compiere.model.I_AD_Form)MTable.get(getCtx(), org.compiere.model.I_AD_Form.Table_ID)
			.getPO(getAD_Form_ID(), get_TrxName());
	}

	/** Set Special Form.
		@param AD_Form_ID Special Form
	*/
	public void setAD_Form_ID (int AD_Form_ID)
	{
		if (AD_Form_ID < 1)
			set_Value (COLUMNNAME_AD_Form_ID, null);
		else
			set_Value (COLUMNNAME_AD_Form_ID, Integer.valueOf(AD_Form_ID));
	}

	/** Get Special Form.
		@return Special Form
	  */
	public int getAD_Form_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_AD_Form_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	public org.compiere.model.I_C_Project getC_Project() throws RuntimeException
	{
		return (org.compiere.model.I_C_Project)MTable.get(getCtx(), org.compiere.model.I_C_Project.Table_ID)
			.getPO(getC_Project_ID(), get_TrxName());
	}

	/** Set Project.
		@param C_Project_ID Financial Project
	*/
	public void setC_Project_ID (int C_Project_ID)
	{
		if (C_Project_ID < 1)
			set_Value (COLUMNNAME_C_Project_ID, null);
		else
			set_Value (COLUMNNAME_C_Project_ID, Integer.valueOf(C_Project_ID));
	}

	/** Get Project.
		@return Financial Project
	  */
	public int getC_Project_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_C_Project_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	public org.compiere.model.I_C_Year getC_Year() throws RuntimeException
	{
		return (org.compiere.model.I_C_Year)MTable.get(getCtx(), org.compiere.model.I_C_Year.Table_ID)
			.getPO(getC_Year_ID(), get_TrxName());
	}

	/** Set Year.
		@param C_Year_ID Calendar Year
	*/
	public void setC_Year_ID (int C_Year_ID)
	{
		if (C_Year_ID < 1)
			set_Value (COLUMNNAME_C_Year_ID, null);
		else
			set_Value (COLUMNNAME_C_Year_ID, Integer.valueOf(C_Year_ID));
	}

	/** Get Year.
		@return Calendar Year
	  */
	public int getC_Year_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_C_Year_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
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

	/** Set Document No.
		@param DocumentNo Document sequence number of the document
	*/
	public void setDocumentNo (String DocumentNo)
	{
		set_ValueNoCheck (COLUMNNAME_DocumentNo, DocumentNo);
	}

	/** Get Document No.
		@return Document sequence number of the document
	  */
	public String getDocumentNo()
	{
		return (String)get_Value(COLUMNNAME_DocumentNo);
	}

	/** Set Enter Qualification.
		@param IsEnterQualification Enter Qualification
	*/
	public void setIsEnterQualification (boolean IsEnterQualification)
	{
		set_Value (COLUMNNAME_IsEnterQualification, Boolean.valueOf(IsEnterQualification));
	}

	/** Get Enter Qualification.
		@return Enter Qualification	  */
	public boolean isEnterQualification()
	{
		Object oo = get_Value(COLUMNNAME_IsEnterQualification);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	public org.compiere.model.I_AD_User getLine_Manager() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getLine_Manager_ID(), get_TrxName());
	}

	/** Set Line Manager.
		@param Line_Manager_ID Line Manager
	*/
	public void setLine_Manager_ID (int Line_Manager_ID)
	{
		if (Line_Manager_ID < 1)
			set_Value (COLUMNNAME_Line_Manager_ID, null);
		else
			set_Value (COLUMNNAME_Line_Manager_ID, Integer.valueOf(Line_Manager_ID));
	}

	/** Get Line Manager.
		@return Line Manager	  */
	public int getLine_Manager_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_Line_Manager_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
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

	/** Set Title.
		@param Title Name this entity is referred to as
	*/
	public void setTitle (String Title)
	{
		set_Value (COLUMNNAME_Title, Title);
	}

	/** Get Title.
		@return Name this entity is referred to as
	  */
	public String getTitle()
	{
		return (String)get_Value(COLUMNNAME_Title);
	}

	/** Set Support Info.
		@param ZZSupportInfo Support Info
	*/
	public void setZZSupportInfo (String ZZSupportInfo)
	{
		set_Value (COLUMNNAME_ZZSupportInfo, ZZSupportInfo);
	}

	/** Get Support Info.
		@return Support Info	  */
	public String getZZSupportInfo()
	{
		return (String)get_Value(COLUMNNAME_ZZSupportInfo);
	}

	/** Set Host Company Financial Obligations.
		@param ZZ_Comp_Fin_Oblig Host Company Financial Obligations
	*/
	public void setZZ_Comp_Fin_Oblig (String ZZ_Comp_Fin_Oblig)
	{
		set_Value (COLUMNNAME_ZZ_Comp_Fin_Oblig, ZZ_Comp_Fin_Oblig);
	}

	/** Get Host Company Financial Obligations.
		@return Host Company Financial Obligations	  */
	public String getZZ_Comp_Fin_Oblig()
	{
		return (String)get_Value(COLUMNNAME_ZZ_Comp_Fin_Oblig);
	}

	/** Levy paying = LP */
	public static final String ZZ_CRITERIA_LevyPaying = "LP";
	/** Organization in MQA sector = OS */
	public static final String ZZ_CRITERIA_OrganizationInMQASector = "OS";
	/** WSP-ATR submitted = WS */
	public static final String ZZ_CRITERIA_WSP_ATRSubmitted = "WS";
	/** Set Criteria.
		@param ZZ_Criteria Criteria
	*/
	public void setZZ_Criteria (String ZZ_Criteria)
	{

		set_Value (COLUMNNAME_ZZ_Criteria, ZZ_Criteria);
	}

	/** Get Criteria.
		@return Criteria	  */
	public String getZZ_Criteria()
	{
		return (String)get_Value(COLUMNNAME_ZZ_Criteria);
	}

	/** Set Date Approved.
		@param ZZ_Date_Approved Date Approved
	*/
	public void setZZ_Date_Approved (Timestamp ZZ_Date_Approved)
	{
		set_Value (COLUMNNAME_ZZ_Date_Approved, ZZ_Date_Approved);
	}

	/** Get Date Approved.
		@return Date Approved	  */
	public Timestamp getZZ_Date_Approved()
	{
		return (Timestamp)get_Value(COLUMNNAME_ZZ_Date_Approved);
	}

	/** Set Date Not Approved.
		@param ZZ_Date_Not_Approved Date Not Approved
	*/
	public void setZZ_Date_Not_Approved (Timestamp ZZ_Date_Not_Approved)
	{
		set_Value (COLUMNNAME_ZZ_Date_Not_Approved, ZZ_Date_Not_Approved);
	}

	/** Get Date Not Approved.
		@return Date Not Approved	  */
	public Timestamp getZZ_Date_Not_Approved()
	{
		return (Timestamp)get_Value(COLUMNNAME_ZZ_Date_Not_Approved);
	}

	/** Set Date Submitted.
		@param ZZ_Date_Submitted Date Submitted
	*/
	public void setZZ_Date_Submitted (Timestamp ZZ_Date_Submitted)
	{
		set_Value (COLUMNNAME_ZZ_Date_Submitted, ZZ_Date_Submitted);
	}

	/** Get Date Submitted.
		@return Date Submitted	  */
	public Timestamp getZZ_Date_Submitted()
	{
		return (Timestamp)get_Value(COLUMNNAME_ZZ_Date_Submitted);
	}

	/** Exec Approve = AE */
	public static final String ZZ_DOCACTION_ExecApprove = "AE";
	/** Approve/Do Not Approve = AP */
	public static final String ZZ_DOCACTION_ApproveDoNotApprove = "AP";
	/** Complete = CO */
	public static final String ZZ_DOCACTION_Complete = "CO";
	/** Evaluate = EV */
	public static final String ZZ_DOCACTION_Evaluate = "EV";
	/** Final Approval/Do not Approve = FA */
	public static final String ZZ_DOCACTION_FinalApprovalDoNotApprove = "FA";
	/** PrepareCEO = PC */
	public static final String ZZ_DOCACTION_PrepareCEO = "PC";
	/** Refer Back = RB */
	public static final String ZZ_DOCACTION_ReferBack = "RB";
	/** Recommend = RE */
	public static final String ZZ_DOCACTION_Recommend = "RE";
	/** Register = RG */
	public static final String ZZ_DOCACTION_Register = "RG";
	/** Re-Submit = RS */
	public static final String ZZ_DOCACTION_Re_Submit = "RS";
	/** Submit = S1 */
	public static final String ZZ_DOCACTION_Submit = "S1";
	/** System Only (No manual action) = S2 */
	public static final String ZZ_DOCACTION_SystemOnlyNoManualAction = "S2";
	/** Submit to Manager Finance Consumables = SC */
	public static final String ZZ_DOCACTION_SubmitToManagerFinanceConsumables = "SC";
	/** Submit to SDL Finance Mgr = SD */
	public static final String ZZ_DOCACTION_SubmitToSDLFinanceMgr = "SD";
	/** Submit to Snr Mgr LP = SL */
	public static final String ZZ_DOCACTION_SubmitToSnrMgrLP = "SL";
	/** Submit to Snr Mgr Ops = SO */
	public static final String ZZ_DOCACTION_SubmitToSnrMgrOps = "SO";
	/** Submit to Snr Mgr Projects = SP */
	public static final String ZZ_DOCACTION_SubmitToSnrMgrProjects = "SP";
	/** Submit to Snr Mgr QA = SQ */
	public static final String ZZ_DOCACTION_SubmitToSnrMgrQA = "SQ";
	/** Submit to Recommender = SR */
	public static final String ZZ_DOCACTION_SubmitToRecommender = "SR";
	/** Submit to Snr Mgr SRU = SS */
	public static final String ZZ_DOCACTION_SubmitToSnrMgrSRU = "SS";
	/** Submit to Line Manager = SU */
	public static final String ZZ_DOCACTION_SubmitToLineManager = "SU";
	/** Update = UP */
	public static final String ZZ_DOCACTION_Update = "UP";
	/** Verify = VE */
	public static final String ZZ_DOCACTION_Verify = "VE";
	/** Set Document Action.
		@param ZZ_DocAction Document Action
	*/
	public void setZZ_DocAction (String ZZ_DocAction)
	{

		set_Value (COLUMNNAME_ZZ_DocAction, ZZ_DocAction);
	}

	/** Get Document Action.
		@return Document Action	  */
	public String getZZ_DocAction()
	{
		return (String)get_Value(COLUMNNAME_ZZ_DocAction);
	}

	/** Approved By Manager Finance Consumables = AC */
	public static final String ZZ_DOCSTATUS_ApprovedByManagerFinanceConsumables = "AC";
	/** Recommended &#8211; Admin = AD */
	public static final String ZZ_DOCSTATUS_RecommendedAdmin = "AD";
	/** Approved = AP */
	public static final String ZZ_DOCSTATUS_Approved = "AP";
	/** Annexure Sent = AS */
	public static final String ZZ_DOCSTATUS_AnnexureSent = "AS";
	/** Prepared for CEO = CF */
	public static final String ZZ_DOCSTATUS_PreparedForCEO = "CF";
	/** Completed = CO */
	public static final String ZZ_DOCSTATUS_Completed = "CO";
	/** Created = CR */
	public static final String ZZ_DOCSTATUS_Created = "CR";
	/** Draft = DR */
	public static final String ZZ_DOCSTATUS_Draft = "DR";
	/** Error Importing = EE */
	public static final String ZZ_DOCSTATUS_ErrorImporting = "EE";
	/** Validation Error = ER */
	public static final String ZZ_DOCSTATUS_ValidationError = "ER";
	/** Evaluated = EV */
	public static final String ZZ_DOCSTATUS_Evaluated = "EV";
	/** Importing = IG */
	public static final String ZZ_DOCSTATUS_Importing = "IG";
	/** Imported = IM */
	public static final String ZZ_DOCSTATUS_Imported = "IM";
	/** In Progress = IP */
	public static final String ZZ_DOCSTATUS_InProgress = "IP";
	/** Not Recommended By Senior Mgr SDR = N1 */
	public static final String ZZ_DOCSTATUS_NotRecommendedBySeniorMgrSDR = "N1";
	/** Not Recommended By Senior Mgr Finance = N2 */
	public static final String ZZ_DOCSTATUS_NotRecommendedBySeniorMgrFinance = "N2";
	/** Not Recommended By COO = N3 */
	public static final String ZZ_DOCSTATUS_NotRecommendedByCOO = "N3";
	/** Not Recommended By CFO = N4 */
	public static final String ZZ_DOCSTATUS_NotRecommendedByCFO = "N4";
	/** Not Recommended By CEO = N5 */
	public static final String ZZ_DOCSTATUS_NotRecommendedByCEO = "N5";
	/** Not Approved by Snr Manager = NA */
	public static final String ZZ_DOCSTATUS_NotApprovedBySnrManager = "NA";
	/** Not Approved By Manager Finance Consumables = NC */
	public static final String ZZ_DOCSTATUS_NotApprovedByManagerFinanceConsumables = "NC";
	/** Not Approved By SDL Finance Mgr = ND */
	public static final String ZZ_DOCSTATUS_NotApprovedBySDLFinanceMgr = "ND";
	/** Not Approved By IT Manager = NI */
	public static final String ZZ_DOCSTATUS_NotApprovedByITManager = "NI";
	/** Not Approved by LM = NL */
	public static final String ZZ_DOCSTATUS_NotApprovedByLM = "NL";
	/** Not Approved = NP */
	public static final String ZZ_DOCSTATUS_NotApproved = "NP";
	/** Not Recommended = NR */
	public static final String ZZ_DOCSTATUS_NotRecommended = "NR";
	/** Not Approved by Snr Admin Finance = NS */
	public static final String ZZ_DOCSTATUS_NotApprovedBySnrAdminFinance = "NS";
	/** Not Verified = NV */
	public static final String ZZ_DOCSTATUS_NotVerified = "NV";
	/** Pending = PE */
	public static final String ZZ_DOCSTATUS_Pending = "PE";
	/** Query = QR */
	public static final String ZZ_DOCSTATUS_Query = "QR";
	/** Recommended By Senior Mgr Finance = R1 */
	public static final String ZZ_DOCSTATUS_RecommendedBySeniorMgrFinance = "R1";
	/** Recommended By COO = R2 */
	public static final String ZZ_DOCSTATUS_RecommendedByCOO = "R2";
	/** Recommended By CFO = R3 */
	public static final String ZZ_DOCSTATUS_RecommendedByCFO = "R3";
	/** Recommended By CEO = R4 */
	public static final String ZZ_DOCSTATUS_RecommendedByCEO = "R4";
	/** Recommended By Officer - QA Accreditation = R5 */
	public static final String ZZ_DOCSTATUS_RecommendedByOfficer_QAAccreditation = "R5";
	/** Recommended By Mgr - QA Accreditation = R6 */
	public static final String ZZ_DOCSTATUS_RecommendedByMgr_QAAccreditation = "R6";
	/** Recommended By Snr Mgr QA = R7 */
	public static final String ZZ_DOCSTATUS_RecommendedBySnrMgrQA = "R7";
	/** Recommended By CRO = R8 */
	public static final String ZZ_DOCSTATUS_RecommendedByCRO = "R8";
	/** Recommended for Approval = RA */
	public static final String ZZ_DOCSTATUS_RecommendedForApproval = "RA";
	/** Recommended = RC */
	public static final String ZZ_DOCSTATUS_Recommended = "RC";
	/** Recommended By Senior Mgr SDR = RD */
	public static final String ZZ_DOCSTATUS_RecommendedBySeniorMgrSDR = "RD";
	/** Recommended for Evaluation = RE */
	public static final String ZZ_DOCSTATUS_RecommendedForEvaluation = "RE";
	/** Registered = RG */
	public static final String ZZ_DOCSTATUS_Registered = "RG";
	/** Recommended - Mgr = RR */
	public static final String ZZ_DOCSTATUS_Recommended_Mgr = "RR";
	/** Recommended for Registration - Mgr - LP Strat = RS */
	public static final String ZZ_DOCSTATUS_RecommendedForRegistration_Mgr_LPStrat = "RS";
	/** Submitted to Snr Admin Finance = SA */
	public static final String ZZ_DOCSTATUS_SubmittedToSnrAdminFinance = "SA";
	/** Submitted to Manager Finance Consumables = SC */
	public static final String ZZ_DOCSTATUS_SubmittedToManagerFinanceConsumables = "SC";
	/** Submitted To SDL Finance Mgr = SD */
	public static final String ZZ_DOCSTATUS_SubmittedToSDLFinanceMgr = "SD";
	/** Submitted To IT Manager = SI */
	public static final String ZZ_DOCSTATUS_SubmittedToITManager = "SI";
	/** Submitted To IT Admin = ST */
	public static final String ZZ_DOCSTATUS_SubmittedToITAdmin = "ST";
	/** Submitted = SU */
	public static final String ZZ_DOCSTATUS_Submitted = "SU";
	/** Transfer Out = TO */
	public static final String ZZ_DOCSTATUS_TransferOut = "TO";
	/** Terminated = TR */
	public static final String ZZ_DOCSTATUS_Terminated = "TR";
	/** Updated by SDR Admin = UA */
	public static final String ZZ_DOCSTATUS_UpdatedBySDRAdmin = "UA";
	/** Uploaded = UP */
	public static final String ZZ_DOCSTATUS_Uploaded = "UP";
	/** Delinked = UnSdfOrg */
	public static final String ZZ_DOCSTATUS_Delinked = "UnSdfOrg";
	/** Validating = VA */
	public static final String ZZ_DOCSTATUS_Validating = "VA";
	/** Verified = VE */
	public static final String ZZ_DOCSTATUS_Verified = "VE";
	/** Set Document Status.
		@param ZZ_DocStatus Document Status
	*/
	public void setZZ_DocStatus (String ZZ_DocStatus)
	{

		set_Value (COLUMNNAME_ZZ_DocStatus, ZZ_DocStatus);
	}

	/** Get Document Status.
		@return Document Status	  */
	public String getZZ_DocStatus()
	{
		return (String)get_Value(COLUMNNAME_ZZ_DocStatus);
	}

	/** Set Fixed Duration (Mths).
		@param ZZ_FixedDuration Set the duration in months.
	*/
	public void setZZ_FixedDuration (int ZZ_FixedDuration)
	{
		set_Value (COLUMNNAME_ZZ_FixedDuration, Integer.valueOf(ZZ_FixedDuration));
	}

	/** Get Fixed Duration (Mths).
		@return Set the duration in months.
	  */
	public int getZZ_FixedDuration()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_FixedDuration);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Has Agent.
		@param ZZ_HasAgent Has Agent
	*/
	public void setZZ_HasAgent (boolean ZZ_HasAgent)
	{
		set_Value (COLUMNNAME_ZZ_HasAgent, Boolean.valueOf(ZZ_HasAgent));
	}

	/** Get Has Agent.
		@return Has Agent	  */
	public boolean isZZ_HasAgent()
	{
		Object oo = get_Value(COLUMNNAME_ZZ_HasAgent);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Has Contract Copy.
		@param ZZ_HasContractCopy Does the learner have a copy of the contract of employment?
	*/
	public void setZZ_HasContractCopy (boolean ZZ_HasContractCopy)
	{
		set_Value (COLUMNNAME_ZZ_HasContractCopy, Boolean.valueOf(ZZ_HasContractCopy));
	}

	/** Get Has Contract Copy.
		@return Does the learner have a copy of the contract of employment?
	  */
	public boolean isZZ_HasContractCopy()
	{
		Object oo = get_Value(COLUMNNAME_ZZ_HasContractCopy);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Contract Specific To Period.
		@param ZZ_IsContractSpecificToPeriod Is the learner&#039;s contract of employment specific to the period of the agreement?
	*/
	public void setZZ_IsContractSpecificToPeriod (boolean ZZ_IsContractSpecificToPeriod)
	{
		set_Value (COLUMNNAME_ZZ_IsContractSpecificToPeriod, Boolean.valueOf(ZZ_IsContractSpecificToPeriod));
	}

	/** Get Contract Specific To Period.
		@return Is the learner&#039;s contract of employment specific to the period of the agreement?
	  */
	public boolean isZZ_IsContractSpecificToPeriod()
	{
		Object oo = get_Value(COLUMNNAME_ZZ_IsContractSpecificToPeriod);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Include Funding Year.
		@param ZZ_IsIncludeFundYear Include Funding Year
	*/
	public void setZZ_IsIncludeFundYear (boolean ZZ_IsIncludeFundYear)
	{
		set_Value (COLUMNNAME_ZZ_IsIncludeFundYear, Boolean.valueOf(ZZ_IsIncludeFundYear));
	}

	/** Get Include Funding Year.
		@return Include Funding Year	  */
	public boolean isZZ_IsIncludeFundYear()
	{
		Object oo = get_Value(COLUMNNAME_ZZ_IsIncludeFundYear);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Include Intake Plan.
		@param ZZ_IsIncludeIntakePlan Include the Intake Plan section on the Accept Allocation Offer form
	*/
	public void setZZ_IsIncludeIntakePlan (boolean ZZ_IsIncludeIntakePlan)
	{
		set_Value (COLUMNNAME_ZZ_IsIncludeIntakePlan, Boolean.valueOf(ZZ_IsIncludeIntakePlan));
	}

	/** Get Include Intake Plan.
		@return Include the Intake Plan section on the Accept Allocation Offer form
	  */
	public boolean isZZ_IsIncludeIntakePlan()
	{
		Object oo = get_Value(COLUMNNAME_ZZ_IsIncludeIntakePlan);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Include Qualification.
		@param ZZ_IsIncludeQual Include Qualification
	*/
	public void setZZ_IsIncludeQual (boolean ZZ_IsIncludeQual)
	{
		set_Value (COLUMNNAME_ZZ_IsIncludeQual, Boolean.valueOf(ZZ_IsIncludeQual));
	}

	/** Get Include Qualification.
		@return Include Qualification	  */
	public boolean isZZ_IsIncludeQual()
	{
		Object oo = get_Value(COLUMNNAME_ZZ_IsIncludeQual);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Institution.
		@param ZZ_IsInstitution Institution
	*/
	public void setZZ_IsInstitution (boolean ZZ_IsInstitution)
	{
		set_Value (COLUMNNAME_ZZ_IsInstitution, Boolean.valueOf(ZZ_IsInstitution));
	}

	/** Get Institution.
		@return Institution	  */
	public boolean isZZ_IsInstitution()
	{
		Object oo = get_Value(COLUMNNAME_ZZ_IsInstitution);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Learner Registration.
		@param ZZ_IsLearnerRegistration Learner Registration
	*/
	public void setZZ_IsLearnerRegistration (boolean ZZ_IsLearnerRegistration)
	{
		set_Value (COLUMNNAME_ZZ_IsLearnerRegistration, Boolean.valueOf(ZZ_IsLearnerRegistration));
	}

	/** Get Learner Registration.
		@return Learner Registration	  */
	public boolean isZZ_IsLearnerRegistration()
	{
		Object oo = get_Value(COLUMNNAME_ZZ_IsLearnerRegistration);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Paid on Completion.
		@param ZZ_IsPaidOnCompletion Paid on Completion
	*/
	public void setZZ_IsPaidOnCompletion (boolean ZZ_IsPaidOnCompletion)
	{
		set_Value (COLUMNNAME_ZZ_IsPaidOnCompletion, Boolean.valueOf(ZZ_IsPaidOnCompletion));
	}

	/** Get Paid on Completion.
		@return Paid on Completion	  */
	public boolean isZZ_IsPaidOnCompletion()
	{
		Object oo = get_Value(COLUMNNAME_ZZ_IsPaidOnCompletion);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Require Annexure.
		@param ZZ_IsRequireAnnexure Require Annexure
	*/
	public void setZZ_IsRequireAnnexure (boolean ZZ_IsRequireAnnexure)
	{
		set_Value (COLUMNNAME_ZZ_IsRequireAnnexure, Boolean.valueOf(ZZ_IsRequireAnnexure));
	}

	/** Get Require Annexure.
		@return Require Annexure	  */
	public boolean isZZ_IsRequireAnnexure()
	{
		Object oo = get_Value(COLUMNNAME_ZZ_IsRequireAnnexure);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Employer Based.
		@param ZZ_Is_Employer_Based Employer Based
	*/
	public void setZZ_Is_Employer_Based (boolean ZZ_Is_Employer_Based)
	{
		set_Value (COLUMNNAME_ZZ_Is_Employer_Based, Boolean.valueOf(ZZ_Is_Employer_Based));
	}

	/** Get Employer Based.
		@return Employer Based	  */
	public boolean isZZ_Is_Employer_Based()
	{
		Object oo = get_Value(COLUMNNAME_ZZ_Is_Employer_Based);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Program Master Data.
		@param ZZ_Program_Master_Data_ID Program Master Data
	*/
	public void setZZ_Program_Master_Data_ID (int ZZ_Program_Master_Data_ID)
	{
		if (ZZ_Program_Master_Data_ID < 1)
			set_ValueNoCheck (COLUMNNAME_ZZ_Program_Master_Data_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_ZZ_Program_Master_Data_ID, Integer.valueOf(ZZ_Program_Master_Data_ID));
	}

	/** Get Program Master Data.
		@return Program Master Data	  */
	public int getZZ_Program_Master_Data_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_Program_Master_Data_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set ZZ_Program_Master_Data_UU.
		@param ZZ_Program_Master_Data_UU ZZ_Program_Master_Data_UU
	*/
	public void setZZ_Program_Master_Data_UU (String ZZ_Program_Master_Data_UU)
	{
		set_Value (COLUMNNAME_ZZ_Program_Master_Data_UU, ZZ_Program_Master_Data_UU);
	}

	/** Get ZZ_Program_Master_Data_UU.
		@return ZZ_Program_Master_Data_UU	  */
	public String getZZ_Program_Master_Data_UU()
	{
		return (String)get_Value(COLUMNNAME_ZZ_Program_Master_Data_UU);
	}

	/** Set SA ID Only.
		@param ZZ_SA_ID_Only SA ID Only
	*/
	public void setZZ_SA_ID_Only (boolean ZZ_SA_ID_Only)
	{
		set_Value (COLUMNNAME_ZZ_SA_ID_Only, Boolean.valueOf(ZZ_SA_ID_Only));
	}

	/** Get SA ID Only.
		@return SA ID Only	  */
	public boolean isZZ_SA_ID_Only()
	{
		Object oo = get_Value(COLUMNNAME_ZZ_SA_ID_Only);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	public org.compiere.model.I_AD_User getZZ_Snr_Mgr_LP() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getZZ_Snr_Mgr_LP_ID(), get_TrxName());
	}

	/** Set Snr Mgr LP.
		@param ZZ_Snr_Mgr_LP_ID Snr Mgr LP
	*/
	public void setZZ_Snr_Mgr_LP_ID (int ZZ_Snr_Mgr_LP_ID)
	{
		if (ZZ_Snr_Mgr_LP_ID < 1)
			set_Value (COLUMNNAME_ZZ_Snr_Mgr_LP_ID, null);
		else
			set_Value (COLUMNNAME_ZZ_Snr_Mgr_LP_ID, Integer.valueOf(ZZ_Snr_Mgr_LP_ID));
	}

	/** Get Snr Mgr LP.
		@return Snr Mgr LP	  */
	public int getZZ_Snr_Mgr_LP_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_Snr_Mgr_LP_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	public org.compiere.model.I_AD_User getZZ_Submitter() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getZZ_Submitter_ID(), get_TrxName());
	}

	/** Set Submitted By.
		@param ZZ_Submitter_ID Submitted By
	*/
	public void setZZ_Submitter_ID (int ZZ_Submitter_ID)
	{
		if (ZZ_Submitter_ID < 1)
			set_Value (COLUMNNAME_ZZ_Submitter_ID, null);
		else
			set_Value (COLUMNNAME_ZZ_Submitter_ID, Integer.valueOf(ZZ_Submitter_ID));
	}

	/** Get Submitted By.
		@return Submitted By	  */
	public int getZZ_Submitter_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ZZ_Submitter_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}
}