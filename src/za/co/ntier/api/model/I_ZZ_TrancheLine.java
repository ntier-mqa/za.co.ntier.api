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

/** Generated Interface for ZZ_TrancheLine
 *  @author iDempiere (generated) 
 *  @version Release 12
 */
@SuppressWarnings("all")
public interface I_ZZ_TrancheLine 
{

    /** TableName=ZZ_TrancheLine */
    public static final String Table_Name = "ZZ_TrancheLine";

    /** AD_Table_ID=1000403 */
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

    /** Column name ZZ_ContraGL_ID */
    public static final String COLUMNNAME_ZZ_ContraGL_ID = "ZZ_ContraGL_ID";

	/** Set Contra GL	  */
	public void setZZ_ContraGL_ID (int ZZ_ContraGL_ID);

	/** Get Contra GL	  */
	public int getZZ_ContraGL_ID();

	public org.compiere.model.I_C_ElementValue getZZ_ContraGL() throws RuntimeException;

    /** Column name ZZ_MainGL_ID */
    public static final String COLUMNNAME_ZZ_MainGL_ID = "ZZ_MainGL_ID";

	/** Set Main GL	  */
	public void setZZ_MainGL_ID (int ZZ_MainGL_ID);

	/** Get Main GL	  */
	public int getZZ_MainGL_ID();

	public org.compiere.model.I_C_ElementValue getZZ_MainGL() throws RuntimeException;

    /** Column name ZZ_MonthOffset */
    public static final String COLUMNNAME_ZZ_MonthOffset = "ZZ_MonthOffset";

	/** Set Month offset.
	  * Number of months
	  */
	public void setZZ_MonthOffset (int ZZ_MonthOffset);

	/** Get Month offset.
	  * Number of months
	  */
	public int getZZ_MonthOffset();

    /** Column name ZZ_Tranche */
    public static final String COLUMNNAME_ZZ_Tranche = "ZZ_Tranche";

	/** Set Tranche	  */
	public void setZZ_Tranche (int ZZ_Tranche);

	/** Get Tranche	  */
	public int getZZ_Tranche();

    /** Column name ZZ_TrancheAmount */
    public static final String COLUMNNAME_ZZ_TrancheAmount = "ZZ_TrancheAmount";

	/** Set Tranche Amount	  */
	public void setZZ_TrancheAmount (BigDecimal ZZ_TrancheAmount);

	/** Get Tranche Amount	  */
	public BigDecimal getZZ_TrancheAmount();

    /** Column name ZZ_TrancheLine_ID */
    public static final String COLUMNNAME_ZZ_TrancheLine_ID = "ZZ_TrancheLine_ID";

	/** Set Tranche Line	  */
	public void setZZ_TrancheLine_ID (int ZZ_TrancheLine_ID);

	/** Get Tranche Line	  */
	public int getZZ_TrancheLine_ID();

    /** Column name ZZ_TrancheLine_UU */
    public static final String COLUMNNAME_ZZ_TrancheLine_UU = "ZZ_TrancheLine_UU";

	/** Set ZZ_TrancheLine_UU	  */
	public void setZZ_TrancheLine_UU (String ZZ_TrancheLine_UU);

	/** Get ZZ_TrancheLine_UU	  */
	public String getZZ_TrancheLine_UU();

    /** Column name ZZ_Tranches_ID */
    public static final String COLUMNNAME_ZZ_Tranches_ID = "ZZ_Tranches_ID";

	/** Set Tranches	  */
	public void setZZ_Tranches_ID (int ZZ_Tranches_ID);

	/** Get Tranches	  */
	public int getZZ_Tranches_ID();

	public I_ZZ_Tranches getZZ_Tranches() throws RuntimeException;
}
