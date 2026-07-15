package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.v1.l;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ GaugeManager b;
    public final /* synthetic */ String c;
    public final /* synthetic */ l d;

    public /* synthetic */ c(GaugeManager gaugeManager, String str, l lVar, int i) {
        this.a = i;
        this.b = gaugeManager;
        this.c = str;
        this.d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        l lVar = this.d;
        String str = this.c;
        GaugeManager gaugeManager = this.b;
        switch (i) {
            case 0:
                gaugeManager.lambda$stopCollectingGauges$3(str, lVar);
                break;
            default:
                gaugeManager.lambda$startCollectingGauges$2(str, lVar);
                break;
        }
    }
}
