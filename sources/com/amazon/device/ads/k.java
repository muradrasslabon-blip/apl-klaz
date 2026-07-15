package com.amazon.device.ads;

import android.view.View;
import android.webkit.WebView;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((DTBAdRequest) obj2).lambda$triggerCallBack$2((DtbMetrics) obj);
                break;
            case 1:
                ((DTBAdMRAIDBannerController) obj2).lambda$expand$7((Map) obj);
                break;
            case 2:
                ((DTBAdMRAIDBannerController) obj2).lambda$onAdClicked$14((View) obj);
                break;
            case 3:
                ((DTBAdMRAIDController) obj2).lambda$evaluateJavascript$0((String) obj);
                break;
            case 4:
                ((DTBMetricsProcessor) obj2).lambda$submitExpiredReport$0((List) obj);
                break;
            default:
                ((DtbOmSdkSessionManager) obj2).lambda$registerAdView$3((WebView) obj);
                break;
        }
    }
}
