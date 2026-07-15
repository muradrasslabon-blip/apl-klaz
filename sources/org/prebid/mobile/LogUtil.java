package org.prebid.mobile;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LogUtil {
    public static int a;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class LogCatLogger {
    }

    public static void a(String str) {
        e(3, "PrebidMobile", str);
    }

    public static void b(String str) {
        c("PrebidMobile", str);
    }

    public static void c(String str, String str2) {
        e(6, str, str2);
    }

    public static String d(String str) {
        StringBuilder sb = new StringBuilder();
        if (str.startsWith("Prebid")) {
            sb.append(str);
        } else {
            sb.append("Prebid");
            sb.append(str);
        }
        return sb.length() > 23 ? sb.substring(0, 22) : sb.toString();
    }

    public static void e(int i, String str, String str2) {
        if (str == null || str2 == null || i < a) {
            return;
        }
        Log.println(i, d(str), str2);
    }
}
