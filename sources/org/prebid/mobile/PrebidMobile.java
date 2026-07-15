package org.prebid.mobile;

import android.content.Context;
import com.adjust.sdk.Constants;
import com.facebook.ads.AdError;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.prebid.mobile.configuration.PBSConfig;
import org.prebid.mobile.rendering.sdk.SdkInitializer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class PrebidMobile {
    public static PBSConfig j;
    public static final LogLevel a = LogLevel.NONE;
    public static boolean b = false;
    public static boolean c = false;
    public static int d = AdError.SERVER_ERROR_CODE;
    public static boolean e = false;
    public static String f = "";
    public static Host g = Host.CUSTOM;
    public static final LinkedHashMap h = new LinkedHashMap();
    public static final HashMap i = new HashMap();
    public static final int k = 6000;
    public static final int l = Constants.CONNECTION_TIMEOUT_VERIFY;
    public static final WeakReference m = new WeakReference(null);

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public enum LogLevel {
        NONE(-1),
        DEBUG(3),
        INFO(4),
        WARN(5),
        ERROR(6);

        private final int value;

        LogLevel(int i) {
            this.value = i;
        }

        public final int a() {
            return this.value;
        }
    }

    public static void a(Context context, String str, com.google.firebase.storage.b bVar) {
        if (str == null) {
            LogUtil.c("PrebidMobile", "initializeSdk: serverURL is null.");
        } else {
            g = Host.a(str);
            SdkInitializer.a(context, bVar);
        }
    }
}
