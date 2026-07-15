package org.prebid.mobile.rendering.networking.tracking;

import com.adjust.sdk.Constants;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.api.exceptions.AdException;
import org.prebid.mobile.rendering.networking.BaseNetworkTask;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
class ImpressionUrlTask extends BaseNetworkTask {
    public static BaseNetworkTask.GetUrlResult g(URLConnection uRLConnection) throws Throwable {
        BaseNetworkTask.GetUrlResult getUrlResult = new BaseNetworkTask.GetUrlResult();
        String strE = "";
        boolean z = true;
        int i = 0;
        while (z) {
            if (!(uRLConnection instanceof HttpURLConnection)) {
                LogUtil.c("ImpressionUrlTask", "Redirect fail for impression event");
                return null;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
            httpURLConnection.setInstanceFollowRedirects(false);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode >= 300 && responseCode <= 307 && responseCode != 306 && responseCode != 304) {
                URL url = httpURLConnection.getURL();
                String headerField = httpURLConnection.getHeaderField("Location");
                URL url2 = headerField != null ? new URL(url, headerField) : null;
                httpURLConnection.disconnect();
                if (url2 == null || (!(url2.getProtocol().equals("http") || url2.getProtocol().equals(Constants.SCHEME)) || i >= 5)) {
                    throw new SecurityException("illegal URL redirect");
                }
                uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url2.openConnection());
                i++;
                z = true;
            } else {
                if (responseCode != 200) {
                    String str = "Redirect error - Bad server response - [HTTP Response code of " + responseCode + "]";
                    LogUtil.c("ImpressionUrlTask", str);
                    throw new AdException("Server error", str);
                }
                strE = BaseNetworkTask.e(uRLConnection.getInputStream());
                z = false;
            }
        }
        getUrlResult.b = strE;
        return getUrlResult;
    }

    @Override // org.prebid.mobile.rendering.networking.BaseNetworkTask
    public final BaseNetworkTask.GetUrlResult a(int i, URLConnection uRLConnection) {
        try {
            return g(uRLConnection);
        } catch (Exception unused) {
            LogUtil.c("ImpressionUrlTask", "Redirection failed");
            return new BaseNetworkTask.GetUrlResult();
        }
    }
}
