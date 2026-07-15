package org.prebid.mobile;

import android.content.Context;
import org.prebid.mobile.SharedNetworkManager;
import org.prebid.mobile.VisibilityDetector;
import org.prebid.mobile.http.HTTPGet;
import org.prebid.mobile.http.HTTPResponse;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
class ImpressionTracker {
    public String a;
    public VisibilityDetector b;
    public boolean c;
    public Context d;
    public ImpressionListener e;

    /* JADX INFO: renamed from: org.prebid.mobile.ImpressionTracker$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    class AnonymousClass2 {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public class ImpressionListener implements VisibilityDetector.VisibilityListener {
        public long a = 0;

        public ImpressionListener() {
        }

        public final void a(boolean z) {
            if (z) {
                this.a += 250;
            } else {
                this.a = 0L;
            }
            if (this.a >= 1000) {
                final ImpressionTracker impressionTracker = ImpressionTracker.this;
                synchronized (impressionTracker) {
                    try {
                        if (!impressionTracker.c) {
                            SharedNetworkManager sharedNetworkManagerA = SharedNetworkManager.a(impressionTracker.d);
                            if (sharedNetworkManagerA.b(impressionTracker.d)) {
                                new HTTPGet() { // from class: org.prebid.mobile.ImpressionTracker.1
                                    @Override // org.prebid.mobile.http.HTTPGet
                                    public final String c() {
                                        return ImpressionTracker.this.a;
                                    }

                                    @Override // org.prebid.mobile.http.HTTPGet
                                    public final void e(HTTPResponse hTTPResponse) {
                                    }
                                }.b();
                                impressionTracker.b.c.remove(impressionTracker.e);
                                impressionTracker.e = null;
                            } else {
                                String str = impressionTracker.a;
                                Context context = impressionTracker.d;
                                synchronized (sharedNetworkManagerA) {
                                    LogUtil.a("SharedNetworkManager adding URL for Network Retry");
                                    sharedNetworkManagerA.a.add(new SharedNetworkManager.UrlObject(str));
                                    sharedNetworkManagerA.c(context);
                                }
                            }
                            impressionTracker.c = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }
}
