package com.psg.liq;

import java.util.Iterator;
import java.util.List;

import com.misys.liq.Messages;
import com.misys.liq.bm.desktopcore.main.cdt.LiqMNAmountChangeItem;
import com.misys.liq.bm.desktopcore.main.cdt.LiqMNCodeChangeItem;
import com.misys.liq.bm.desktopcore.main.cdt.LiqMNDateChangeItem;
import com.misys.liq.bm.desktopcore.main.cdt.LiqMNIndicatorChangeItem;
import com.misys.liq.bm.desktopcore.main.cdt.LiqMNRateChangeItem;
import com.misys.liq.bm.desktopcore.main.cdt.LiqMNTextChangeItem;
import com.misys.liq.bm.desktopcore.main.cdt.ObjectEvent;
import com.misys.liq.bm.desktopcore.main.cdt.collater.LiqMNCollateralAccountChangeTransaction;
import com.misys.liq.bm.desktopcore.main.cdt.collater.LiqMNCollateralGroupChangeTransaction;
import com.misys.liq.bm.desktopcore.main.cdt.collater.LiqMNCollateralItemChangeTransaction;
import com.misys.liq.bm.desktopcore.main.cdt.facility.Facility;
import com.misys.liq.bm.main.facility.LiqMNFacilityChangeTransaction;
import com.misys.liq.bm.main.goodies.LiqMNModelEnhancementRegistryEvent;
import com.misys.liq.bm.main.liqmaineventmanagementsubapp.LiqMNBusinessEventTrigger;
import com.misys.liq.inf.LiqEventAction;
import com.misys.liq.inf.LiqEventActionContext;
import com.misys.liq.infrastructure.exceptions.LiqError;
import com.psg.liq.util.CommentComparator;
import com.sxsy.smtj.exceptions.ExceptionUtility;
import com.sxsy.smtj.utilities.StringUtility;

public class RestrictCollateralAccountFields implements LiqEventAction {

	static String strPropertyFilePath = "ls2cust.ini";

	@Override
	public void execute(LiqMNModelEnhancementRegistryEvent evt, LiqMNBusinessEventTrigger trigger,
			LiqEventActionContext context) {

		ObjectEvent event = (ObjectEvent) (evt.eventOwner());
		if (event.evoOwner() instanceof LiqMNCollateralAccountChangeTransaction) {
			LiqMNCollateralAccountChangeTransaction colAccChangeTransaction = (LiqMNCollateralAccountChangeTransaction) (event
					.evoOwner());
			List changeItemsList = colAccChangeTransaction.getChangeItems();

			Iterator iter = changeItemsList.iterator();
			while (iter.hasNext()) {
				Object obj = iter.next();

				if (obj instanceof LiqMNTextChangeItem) {

					if (((LiqMNTextChangeItem) obj).dataType.equals("STR") && !((LiqMNTextChangeItem) obj).newTextValue
							.equals(((LiqMNTextChangeItem) obj).previousTextValue))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Account Collateral Account name/Account Responsible User is restricted, Please use FCLS to do this event"),
								new Object[0])));
				}

				if (obj instanceof LiqMNIndicatorChangeItem) {

					if (((LiqMNIndicatorChangeItem) obj).dataType.equals("GENCH")
							&& !((LiqMNIndicatorChangeItem) obj).previousIndicatorValue
									.equals(((LiqMNIndicatorChangeItem) obj).newIndicatorValue))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Account Discount Rate  is restricted, Please use FCLS to do this event"),
								new Object[0])));
				}

				if (obj instanceof LiqMNRateChangeItem) {

					if (((LiqMNRateChangeItem) obj).dataType.equals("RATE") && !((LiqMNRateChangeItem) obj).newRateValue
							.equals(((LiqMNRateChangeItem) obj).previousRateValue))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Account Discount Rate is restricted, Please use FCLS to do this event"),
								new Object[0])));
				}

				if (obj instanceof LiqMNCodeChangeItem) {

					if (((LiqMNCodeChangeItem) obj).dataType.equals("CODE")
							&& !((LiqMNCodeChangeItem) obj).previousTextValue
									.equals(((LiqMNCodeChangeItem) obj).newTextValue))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Account Currency Code is restricted, Please use FCLS to do this event"),
								new Object[0])));
				}

				if (obj instanceof LiqMNDateChangeItem) {

					if (((LiqMNDateChangeItem) obj).dataType.equals("DATE") && !((LiqMNDateChangeItem) obj)
							.getPreviousDateValue().equals(((LiqMNDateChangeItem) obj).getNewDateValue()))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(

								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Account Expiry Date is restricted, Please use FCLS to do this event"),
								new Object[0])));
				}
			}
		}

		else if (event.evoOwner() instanceof LiqMNCollateralGroupChangeTransaction) {

			LiqMNCollateralGroupChangeTransaction colAccChangeTransaction = (LiqMNCollateralGroupChangeTransaction) (event
					.evoOwner());
			List changeItemsList = colAccChangeTransaction.getChangeItems();

			Iterator iter = changeItemsList.iterator();
			while (iter.hasNext()) {
				Object obj = iter.next();

				if (obj instanceof LiqMNTextChangeItem) {

					if (((LiqMNTextChangeItem) obj).dataType.equals("STR") && !((LiqMNTextChangeItem) obj).newTextValue
							.equals(((LiqMNTextChangeItem) obj).previousTextValue))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Group Short name is"
										+ " restricted, Please use FCLS to do this event"),
								new Object[0])));
				}

				if (obj instanceof LiqMNIndicatorChangeItem) {

					if (((LiqMNIndicatorChangeItem) obj).dataType.equals("GENCH")
							&& !((LiqMNIndicatorChangeItem) obj).previousIndicatorValue
									.equals(((LiqMNIndicatorChangeItem) obj).newIndicatorValue))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Group Discount Rate  is restricted, Please use FCLS to do this event"),
								new Object[0])));
				}

				if (obj instanceof LiqMNRateChangeItem) {

					if (((LiqMNRateChangeItem) obj).dataType.equals("RATE") && !((LiqMNRateChangeItem) obj).newRateValue
							.equals(((LiqMNRateChangeItem) obj).previousRateValue))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Group Percent Secured is restricted, Please use FCLS to do this event"),
								new Object[0])));
				}

				if (obj instanceof LiqMNCodeChangeItem) {

					if (((LiqMNCodeChangeItem) obj).dataType.equals("CODE")
							&& !((LiqMNCodeChangeItem) obj).previousTextValue
									.equals(((LiqMNCodeChangeItem) obj).newTextValue))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Group Department/Currency Code/Primary Collateral Type is restricted, Please use FCLS to do this event"),
								new Object[0])));
				}

				if (obj instanceof LiqMNDateChangeItem) {

					if (((LiqMNDateChangeItem) obj).dataType.equals("DATE") && !((LiqMNDateChangeItem) obj)
							.getPreviousDateValue().equals(((LiqMNDateChangeItem) obj).getNewDateValue()))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(

								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Group Expiry Date is restricted, Please use FCLS to do this event"),
								new Object[0])));
				}
				
				if (obj instanceof LiqMNAmountChangeItem) {

					if (((LiqMNAmountChangeItem) obj).dataType.equals("AMT") && !((LiqMNAmountChangeItem) obj).newAmountValue
							.equals(((LiqMNAmountChangeItem) obj).previousAmountValue))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Group Threshold is"
										+ " restricted, Please use FCLS to do this event"),
								new Object[0])));
				}
			}

		}
		
		
		else if (event.evoOwner() instanceof LiqMNCollateralItemChangeTransaction) {

			LiqMNCollateralItemChangeTransaction colItemChangeTransaction = (LiqMNCollateralItemChangeTransaction) (event
					.evoOwner());
			List changeItemsList = colItemChangeTransaction.getChangeItems();

			Iterator iter = changeItemsList.iterator();
			while (iter.hasNext()) {
				Object obj = iter.next();

				if (obj instanceof LiqMNTextChangeItem) {

					if (((LiqMNTextChangeItem) obj).dataType.equals("STR") && !((LiqMNTextChangeItem) obj).newTextValue
							.equals(((LiqMNTextChangeItem) obj).previousTextValue))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Item Name is"
										+ " restricted, Please use FCLS to do this event"),
								new Object[0])));
				}

				if (obj instanceof LiqMNIndicatorChangeItem) {

					if (((LiqMNIndicatorChangeItem) obj).dataType.equals("GENCH")
							&& !((LiqMNIndicatorChangeItem) obj).previousIndicatorValue
									.equals(((LiqMNIndicatorChangeItem) obj).newIndicatorValue))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Item Discount Rate  is restricted, Please use FCLS to do this event"),
								new Object[0])));
				}

				if (obj instanceof LiqMNRateChangeItem) {

					if (((LiqMNRateChangeItem) obj).dataType.equals("RATE") && !((LiqMNRateChangeItem) obj).newRateValue
							.equals(((LiqMNRateChangeItem) obj).previousRateValue))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Item Adavnced Rate  is restricted, Please use FCLS to do this event"),
								new Object[0])));
				}

				if (obj instanceof LiqMNCodeChangeItem) {

					if (((LiqMNCodeChangeItem) obj).dataType.equals("CODE")
							&& !((LiqMNCodeChangeItem) obj).previousTextValue
									.equals(((LiqMNCodeChangeItem) obj).newTextValue))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Item Subtype is restricted, Please use FCLS to do this event"),
								new Object[0])));
				}

				if (obj instanceof LiqMNDateChangeItem) {

					if (((LiqMNDateChangeItem) obj).dataType.equals("DATE") && !((LiqMNDateChangeItem) obj)
							.getPreviousDateValue().equals(((LiqMNDateChangeItem) obj).getNewDateValue()))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(

								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Item Maturity Date is restricted, Please use FCLS to do this event"),
								new Object[0])));
				}
				
				if (obj instanceof LiqMNAmountChangeItem) {

					if (((LiqMNAmountChangeItem) obj).dataType.equals("AMT") && !((LiqMNAmountChangeItem) obj).newAmountValue
							.equals(((LiqMNAmountChangeItem) obj).previousAmountValue))
						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Collateral Item Threshold is"
										+ " restricted, Please use FCLS to do this event"),
								new Object[0])));
				}
			}

		}
	}
}
