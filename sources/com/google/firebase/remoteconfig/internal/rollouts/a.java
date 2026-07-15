package com.google.firebase.remoteconfig.internal.rollouts;

import com.google.firebase.crashlytics.internal.c;
import com.google.firebase.remoteconfig.interop.rollouts.d;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;
    public final /* synthetic */ d c;

    public /* synthetic */ a(c cVar, d dVar, int i) {
        this.a = i;
        this.b = cVar;
        this.c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        d dVar = this.c;
        c cVar = this.b;
        switch (i) {
            case 0:
                cVar.a(dVar);
                break;
            default:
                cVar.a(dVar);
                break;
        }
    }
}
