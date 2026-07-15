package org.prebid.mobile;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import org.prebid.mobile.CacheManager;
import org.prebid.mobile.PrebidNativeAd;
import org.prebid.mobile.VisibilityMonitor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                String str = (String) obj;
                HashMap map = CacheManager.c;
                if (map.containsKey(str)) {
                    PrebidNativeAd.CacheExpireListenerImpl cacheExpireListenerImpl = (PrebidNativeAd.CacheExpireListenerImpl) ((CacheManager.CacheExpiryListener) map.remove(str));
                    cacheExpireListenerImpl.getClass();
                    LogUtil.c("PrebidNativeAd", "Cache expired");
                    PrebidNativeAd prebidNativeAd = cacheExpireListenerImpl.a;
                    WeakReference weakReference = prebidNativeAd.registeredView;
                    if (weakReference != null && ((View) weakReference.get()) == null) {
                        prebidNativeAd.expired = true;
                        if (prebidNativeAd.visibilityDetector != null) {
                            VisibilityDetector visibilityDetector = prebidNativeAd.visibilityDetector;
                            ScheduledExecutorService scheduledExecutorService = visibilityDetector.e;
                            if (scheduledExecutorService != null && !scheduledExecutorService.isTerminated()) {
                                visibilityDetector.e.shutdownNow();
                            }
                            View view = (View) visibilityDetector.b.get();
                            if (view != null) {
                                view.removeCallbacks(visibilityDetector.d);
                            }
                            visibilityDetector.c = null;
                            prebidNativeAd.visibilityDetector = null;
                        }
                        prebidNativeAd.impressionTrackers = null;
                        prebidNativeAd.clickTrackers = null;
                    }
                }
                CacheManager.a.remove(str);
                break;
            case 1:
                VisibilityDetector visibilityDetector2 = (VisibilityDetector) obj;
                View view2 = (View) visibilityDetector2.b.get();
                if (view2 != null) {
                    view2.post(visibilityDetector2.d);
                } else {
                    new Handler(Looper.getMainLooper()).post(visibilityDetector2.d);
                    visibilityDetector2.e.shutdownNow();
                }
                break;
            default:
                ((VisibilityMonitor) obj).b = new VisibilityMonitor.VisibilityTimer(2147483647L, 500L);
                break;
        }
    }
}
