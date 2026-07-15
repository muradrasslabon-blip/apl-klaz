package org.prebid.mobile.rendering.sdk;

import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebSettings;
import androidx.camera.camera2.adapter.b0;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.utils.helpers.AppInfoManager;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class UserAgentFetcherTask implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        String strD;
        String strA;
        try {
            strD = WebSettings.getDefaultUserAgent(PrebidContextHolder.a());
        } catch (Exception unused) {
            LogUtil.c("UserAgentFetcherTask", "Failed to get user agent");
            strD = "";
        }
        if (TextUtils.isEmpty(strD) || strD.contains("UNAVAILABLE")) {
            StringBuilder sb = new StringBuilder("Mozilla/5.0 (Linux; U; Android ");
            sb.append(Build.VERSION.RELEASE);
            sb.append("; ");
            String str = Build.MANUFACTURER;
            String str2 = Build.MODEL;
            if (str2.startsWith(str)) {
                strA = AppInfoManager.a(str2);
            } else {
                strA = AppInfoManager.a(str) + " " + str2;
            }
            strD = b0.d(strA, ")", sb);
        }
        AppInfoManager.a = strD;
    }
}
