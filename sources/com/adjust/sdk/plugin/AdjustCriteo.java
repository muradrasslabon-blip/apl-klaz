package com.adjust.sdk.plugin;

import android.net.Uri;
import com.adjust.sdk.AdjustEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AdjustCriteo {
    private String checkInDateInternal;
    private String checkOutDateInternal;
    private String hashEmailInternal;
    private String partnerIdInternal;

    private final void injectHashEmail(AdjustEvent adjustEvent) {
        String str = this.hashEmailInternal;
        if (str == null || str.length() == 0) {
            return;
        }
        adjustEvent.addPartnerParameter(AdjustCriteoConstants.CRITEO_EMAIL_HASH, this.hashEmailInternal);
    }

    private final void injectOptionalParams(AdjustEvent adjustEvent) {
        if (shouldInjectHashEmail(adjustEvent.getEventToken())) {
            injectHashEmail(adjustEvent);
        }
        injectSearchDates(adjustEvent);
        injectPartnerId(adjustEvent);
    }

    private final void injectPartnerId(AdjustEvent adjustEvent) {
        String str = this.partnerIdInternal;
        if (str == null || str.length() == 0) {
            return;
        }
        adjustEvent.addPartnerParameter(AdjustCriteoConstants.CRITEO_PARTNER_ID, this.partnerIdInternal);
    }

    private final void injectSearchDates(AdjustEvent adjustEvent) {
        String str;
        String str2 = this.checkInDateInternal;
        if (str2 == null || str2.length() == 0 || (str = this.checkOutDateInternal) == null || str.length() == 0) {
            return;
        }
        adjustEvent.addPartnerParameter(AdjustCriteoConstants.CHECK_IN_DATE, this.checkInDateInternal);
        adjustEvent.addPartnerParameter(AdjustCriteoConstants.CHECK_OUT_DATE, this.checkOutDateInternal);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final boolean shouldInjectHashEmail(String str) {
        if (str == null) {
            return true;
        }
        switch (str.hashCode()) {
            case -1126496673:
                return !str.equals("knv14u");
            case -1121878073:
                return !str.equals("ksv25x");
            case -893824414:
                return !str.equals("st64jm");
            case -852471195:
                return !str.equals("uakuxg");
            case -782061799:
                return !str.equals("y1sf4b");
            case -757010557:
                return !str.equals("xm9ant");
            case 1651579247:
                return !str.equals("81f85y");
            default:
                return true;
        }
    }

    public final void injectCartIntoEvent(AdjustEvent adjustEvent, List<String> list) {
        adjustEvent.getClass();
        adjustEvent.addPartnerParameter(AdjustCriteoConstants.LISTING_ID, list != null ? AdjustCriteoKt.toListingIdString(list) : null);
        injectOptionalParams(adjustEvent);
    }

    public final void injectCustomEvent2IntoEvent(AdjustEvent adjustEvent) {
        adjustEvent.getClass();
        injectOptionalParams(adjustEvent);
    }

    public final void injectDeeplinkIntoEvent(AdjustEvent adjustEvent, Uri uri) {
        adjustEvent.getClass();
        if (uri != null) {
            adjustEvent.addPartnerParameter(AdjustCriteoConstants.CRITEO_DEEPLINK, uri.toString());
            injectOptionalParams(adjustEvent);
        }
    }

    public final void injectHashedEmailIntoCriteoEvents(String str) {
        this.hashEmailInternal = str;
    }

    public final void injectTransactionConfirmedIntoEvent(AdjustEvent adjustEvent, List<String> list, String str) {
        adjustEvent.getClass();
        adjustEvent.addPartnerParameter(AdjustCriteoConstants.TRANSACTION_ID, str);
        adjustEvent.addPartnerParameter(AdjustCriteoConstants.LISTING_ID, list != null ? AdjustCriteoKt.toListingIdString(list) : null);
        injectOptionalParams(adjustEvent);
    }

    public final void injectViewListingIntoEvent(AdjustEvent adjustEvent, List<String> list) {
        adjustEvent.getClass();
        adjustEvent.addPartnerParameter(AdjustCriteoConstants.LISTING_ID, list != null ? AdjustCriteoKt.toListingIdString(list) : null);
        injectOptionalParams(adjustEvent);
    }

    public final void injectViewProductIntoEvent(AdjustEvent adjustEvent, String str) {
        adjustEvent.getClass();
        adjustEvent.addPartnerParameter(AdjustCriteoConstants.LISTING_ID, str);
        injectOptionalParams(adjustEvent);
    }
}
