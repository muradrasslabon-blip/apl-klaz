package com.amazon.aps.ads.util;

import com.amazon.aps.ads.ApsLog;
import com.amazon.aps.shared.APSAnalytics;
import com.amazon.aps.shared.analytics.APSEventSeverity;
import com.amazon.aps.shared.analytics.APSEventType;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ApsAdExtensionsKt {
    public static final void d(Object obj, String str) {
        obj.getClass();
        str.getClass();
        ApsLog.d(getTAG(obj), str);
    }

    public static final void e(Object obj, String str) {
        obj.getClass();
        str.getClass();
        ApsLog.d(getTAG(obj), str);
    }

    public static final String getTAG(Object obj) {
        obj.getClass();
        return obj.getClass().getSimpleName();
    }

    public static final void i(Object obj, String str) {
        obj.getClass();
        str.getClass();
        ApsLog.d(getTAG(obj), str);
    }

    public static final void logEvent(Object obj, APSEventSeverity aPSEventSeverity, APSEventType aPSEventType, String str, Exception exc) {
        obj.getClass();
        APSAnalytics.logEvent(aPSEventSeverity, aPSEventType, str, exc);
    }

    public static final void remoteLog(Object obj, APSEventSeverity aPSEventSeverity, APSEventType aPSEventType, String str, Exception exc) {
        obj.getClass();
        APSAnalytics.logEvent(aPSEventSeverity, aPSEventType, str, exc);
    }

    public static final void logEvent(Object obj, APSEventSeverity aPSEventSeverity, APSEventType aPSEventType, String str) {
        obj.getClass();
        APSAnalytics.logEvent(aPSEventSeverity, aPSEventType, str);
    }
}
