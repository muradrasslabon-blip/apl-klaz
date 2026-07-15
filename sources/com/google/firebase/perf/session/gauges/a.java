package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.v1.o;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;
    public final /* synthetic */ Timer c;

    public /* synthetic */ a(b bVar, Timer timer, int i) {
        this.a = i;
        this.b = bVar;
        this.c = timer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Timer timer = this.c;
        b bVar = this.b;
        switch (i) {
            case 0:
                o oVarB = bVar.b(timer);
                if (oVarB != null) {
                    bVar.a.add(oVarB);
                }
                break;
            default:
                o oVarB2 = bVar.b(timer);
                if (oVarB2 != null) {
                    bVar.a.add(oVarB2);
                }
                break;
        }
    }
}
