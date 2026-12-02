package com.psg.liq;

import java.util.Iterator;
import java.util.List;

import com.misys.liq.Messages;
import com.misys.liq.bm.desktopcore.main.cdt.LiqMNCodeChangeItem;
import com.misys.liq.bm.desktopcore.main.cdt.LiqMNIndicatorChangeItem;
import com.misys.liq.bm.desktopcore.main.cdt.ObjectEvent;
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

public class RestrictFacilityFields implements LiqEventAction {

	static String strPropertyFilePath = "ls2cust.ini";

	@Override
	public void execute(LiqMNModelEnhancementRegistryEvent evt, LiqMNBusinessEventTrigger trigger,
			LiqEventActionContext context) {

		ObjectEvent event = (ObjectEvent) (evt.eventOwner());
		if (event.evoOwner() instanceof LiqMNFacilityChangeTransaction) {
			LiqMNFacilityChangeTransaction facChangeTransaction = (LiqMNFacilityChangeTransaction) (event.evoOwner());
			List changeItemsList = facChangeTransaction.getChangeItems();

			Iterator iter = changeItemsList.iterator();
			while (iter.hasNext()) {
				Object obj = iter.next();
				
					if ((obj instanceof LiqMNCodeChangeItem) && (((LiqMNCodeChangeItem) obj).getFieldCode().equals("FTYST") || ((LiqMNCodeChangeItem) obj).getFieldCode().equals("FTYPE")) ) {

						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Facility Type/Subtype update is restricted, Please use FCLS to do this event"),
								new Object[0])));

					}
					
					if ((obj instanceof LiqMNCodeChangeItem) && (((LiqMNCodeChangeItem) obj).getFieldCode().equals("STBDT")) ) {

						ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Facility Stabilization Agent update is restricted, Please use FCLS to do this event"),
								new Object[0])));

					}
			}

			if (facChangeTransaction.getBorrowers().size() != facChangeTransaction.getOldBorrowers().size()) {

				ExceptionUtility
						.throwException((Throwable) new LiqError(StringUtility.bindWith(
								Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
										+ "Borrowers Change is restricted, Please use FCLS to do this event"),
								new Object[0])));

			}

			boolean commentsChanged = !CommentComparator.sameComments(facChangeTransaction.getComments(),
					facChangeTransaction.getFacility().getComments());

			if (commentsChanged) {

				ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
						Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
								+ "Facility Comment Update in Loan IQ is restricted, Please use FCLS to do this event"),
						new Object[0])));
			}

			if (facChangeTransaction.hasInternalRiskRatingsChanged()) {

				ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
						Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
								+ "Internal Risk Rating Change is restricted, Please use FCLS to do this event"),
						new Object[0])));

			}

		} else if (event.evoOwner() instanceof Facility) {
			Facility facObj = (Facility) (event.evoOwner());

			if (event.getEventType().equals("OLSBA"))
				ExceptionUtility.throwException((Throwable) new LiqError(StringUtility.bindWith(
						Messages.liqNlsExternalizedMessage("GIB Internal Validation: "
								+ "Outstanding shares based on availability indicator change is restricted, Please use FCLS to do this event"),
						new Object[0])));

		}

		else {

		}
	}
}
