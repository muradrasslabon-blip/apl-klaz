package org.prebid.mobile.rendering.networking.tracking;

import android.os.AsyncTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.networking.BaseNetworkTask;
import org.prebid.mobile.rendering.utils.helpers.AppInfoManager;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class TrackingManager {
    public static TrackingManager a;

    public static void a(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null) {
                BaseNetworkTask.GetUrlParams getUrlParams = new BaseNetworkTask.GetUrlParams();
                getUrlParams.a = str;
                getUrlParams.e = "GET";
                getUrlParams.d = AppInfoManager.a;
                getUrlParams.c = "RedirectTask";
                new ImpressionUrlTask(null).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, getUrlParams);
            }
        }
    }

    public static void b(List list) {
        if (list == null) {
            LogUtil.e(3, "TrackingManager", "fireEventTrackingURLs(): Unable to execute event tracking requests. Provided list is null");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ServerConnection.a((String) it.next(), null);
        }
    }

    public static TrackingManager c() {
        if (a == null) {
            a = new TrackingManager();
        }
        return a;
    }
}
