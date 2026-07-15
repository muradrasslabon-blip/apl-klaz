package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.util.Timer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ g b;
    public final /* synthetic */ Timer c;

    public /* synthetic */ f(g gVar, Timer timer, int i) {
        this.a = i;
        this.b = gVar;
        this.c = timer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Timer timer = this.c;
        g gVar = this.b;
        switch (i) {
            case 0:
                com.google.firebase.perf.v1.f fVarB = gVar.b(timer);
                if (fVarB != null) {
                    gVar.b.add(fVarB);
                }
                break;
            default:
                com.google.firebase.perf.v1.f fVarB2 = gVar.b(timer);
                if (fVarB2 != null) {
                    gVar.b.add(fVarB2);
                }
                break;
        }
    }
}
