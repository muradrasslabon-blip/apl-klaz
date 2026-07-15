package org.prebid.mobile.rendering.sdk;

import android.os.AsyncTask;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.PrebidMobile;
import org.prebid.mobile.rendering.networking.BaseNetworkTask;
import org.prebid.mobile.rendering.networking.ResponseHandler;
import org.prebid.mobile.rendering.utils.helpers.AppInfoManager;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class StatusRequester implements Callable<String> {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class ResultHolder {
        public String a;
        public final AtomicBoolean b = new AtomicBoolean(false);
    }

    @Override // java.util.concurrent.Callable
    public final String call() {
        String strB = PrebidMobile.g.b();
        if (!strB.contains("/openrtb2/auction")) {
            LogUtil.e(4, "PrebidMobile", "Prebid SDK can't build the /status endpoint. Please, provide the custom /status endpoint using PrebidMobile.setCustomStatusEndpoint().");
            return null;
        }
        String strReplace = strB.replace("/openrtb2/auction", "/status");
        final ResultHolder resultHolder = new ResultHolder();
        try {
            BaseNetworkTask baseNetworkTask = new BaseNetworkTask(new ResponseHandler() { // from class: org.prebid.mobile.rendering.sdk.StatusRequester.1
                @Override // org.prebid.mobile.rendering.networking.ResponseHandler
                public final void b(Exception exc) {
                    String str = "Prebid Server is not responding: " + exc.getMessage();
                    ResultHolder resultHolder2 = resultHolder;
                    resultHolder2.b.set(true);
                    resultHolder2.a = str;
                }

                @Override // org.prebid.mobile.rendering.networking.ResponseHandler
                public final void c(BaseNetworkTask.GetUrlResult getUrlResult) {
                    ResultHolder resultHolder2 = resultHolder;
                    AtomicBoolean atomicBoolean = resultHolder2.b;
                    int i = getUrlResult.c;
                    if (i >= 200 && i < 300) {
                        atomicBoolean.set(true);
                        resultHolder2.a = null;
                        return;
                    }
                    String str = "Server status is not ok! Status code: " + getUrlResult.c;
                    atomicBoolean.set(true);
                    resultHolder2.a = str;
                }

                @Override // org.prebid.mobile.rendering.networking.ResponseHandler
                public final void e(String str) {
                    String strConcat = "Prebid Server is not responding: ".concat(str);
                    ResultHolder resultHolder2 = resultHolder;
                    resultHolder2.b.set(true);
                    resultHolder2.a = strConcat;
                }
            });
            BaseNetworkTask.GetUrlParams getUrlParams = new BaseNetworkTask.GetUrlParams();
            getUrlParams.a = strReplace;
            getUrlParams.e = "GET";
            getUrlParams.d = AppInfoManager.a;
            getUrlParams.c = "StatusTask";
            baseNetworkTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, getUrlParams);
            while (!resultHolder.b.get()) {
                Thread.sleep(25L);
            }
        } catch (InterruptedException e) {
            LogUtil.e(3, "StatusRequester", "InterruptedException: " + Log.getStackTraceString(e));
        }
        return resultHolder.a;
    }
}
