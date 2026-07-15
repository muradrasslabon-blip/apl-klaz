package org.prebid.mobile;

import android.webkit.WebView;
import java.lang.ref.WeakReference;
import org.prebid.mobile.VisibilityMonitor;
import org.prebid.mobile.rendering.models.CreativeVisibilityTracker;
import org.prebid.mobile.rendering.models.internal.VisibilityTrackerOption;
import org.prebid.mobile.rendering.models.internal.VisibilityTrackerResult;
import org.prebid.mobile.rendering.models.ntv.NativeEventTracker$EventType;
import org.prebid.mobile.rendering.networking.tracking.ServerConnection;
import org.prebid.mobile.rendering.sdk.PrebidContextHolder;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d {
    public final /* synthetic */ String a;
    public final /* synthetic */ WeakReference b;
    public final /* synthetic */ VisibilityMonitor.VisibilityTimer c;
    public final /* synthetic */ int d;

    public /* synthetic */ d(String str, WeakReference weakReference, VisibilityMonitor.VisibilityTimer visibilityTimer, int i) {
        this.a = str;
        this.b = weakReference;
        this.c = visibilityTimer;
        this.d = i;
    }

    public final void a(String str) {
        int i = VisibilityMonitor.VisibilityTimer.g;
        if (str == null || str.isEmpty()) {
            return;
        }
        if (!str.equals(this.a)) {
            LogUtil.e(5, "VisibilityTimer", "Different cache ids");
            return;
        }
        WebView webView = (WebView) this.b.get();
        if (webView == null) {
            return;
        }
        final VisibilityMonitor.VisibilityTimer visibilityTimer = this.c;
        CreativeVisibilityTracker creativeVisibilityTracker = visibilityTimer.f;
        if (creativeVisibilityTracker != null) {
            creativeVisibilityTracker.c();
        }
        CreativeVisibilityTracker creativeVisibilityTracker2 = new CreativeVisibilityTracker(webView, new VisibilityTrackerOption(NativeEventTracker$EventType.IMPRESSION));
        visibilityTimer.f = creativeVisibilityTracker2;
        creativeVisibilityTracker2.g = new CreativeVisibilityTracker.VisibilityTrackerListener() { // from class: org.prebid.mobile.e
            @Override // org.prebid.mobile.rendering.models.CreativeVisibilityTracker.VisibilityTrackerListener
            public final void b(VisibilityTrackerResult visibilityTrackerResult) {
                int i2 = VisibilityMonitor.VisibilityTimer.g;
                if (visibilityTrackerResult.c) {
                    StringBuilder sb = new StringBuilder("View is visible. Firing event: ");
                    VisibilityMonitor.VisibilityTimer visibilityTimer2 = visibilityTimer;
                    sb.append(visibilityTimer2.c);
                    LogUtil.e(3, "VisibilityTimer", sb.toString());
                    ServerConnection.a(visibilityTimer2.c, null);
                    visibilityTimer2.f.c();
                }
            }
        };
        creativeVisibilityTracker2.b(PrebidContextHolder.a());
        LogUtil.e(3, "VisibilityTimer", "Registering the new WebView: " + this.d);
    }
}
