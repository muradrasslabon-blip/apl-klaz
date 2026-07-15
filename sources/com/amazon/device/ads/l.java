package com.amazon.device.ads;

import android.content.Context;
import com.amazon.device.ads.DtbMetrics;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((DtbMetrics.Submitter) obj).lambda$submitMetrics$0();
                break;
            case 1:
                ((DTBInterstitialActivity) obj).lambda$useCustomButtonUpdated$0();
                break;
            case 2:
                ((DTBMetricsConfiguration) obj).lambda$loadMobileClientConfig$0();
                break;
            case 3:
                ((DTBMetricsProcessor) obj).lambda$dispenseReport$1();
                break;
            default:
                DtbOmSdkSessionManager.lambda$activateOMSDK$1((Context) obj);
                break;
        }
    }
}
