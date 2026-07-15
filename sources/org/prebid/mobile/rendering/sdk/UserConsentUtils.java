package org.prebid.mobile.rendering.sdk;

import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.sdk.ManagersResolver;
import org.prebid.mobile.rendering.sdk.deviceData.managers.UserConsentManager;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class UserConsentUtils {
    public static void a() {
        Boolean bool = Boolean.TRUE;
        if (ManagersResolver.ManagersResolverHolder.a.d != null) {
            UserConsentManager.i = bool;
        } else {
            LogUtil.c("UserConsentUtils", "You can't call setPrebidSubjectToGdpr() before PrebidMobile.initializeSdk().");
        }
    }
}
