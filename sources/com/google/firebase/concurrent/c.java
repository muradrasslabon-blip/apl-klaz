package com.google.firebase.concurrent;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements f {
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ c(e eVar, Runnable runnable, long j, long j2, TimeUnit timeUnit, int i) {
        this.a = i;
        this.b = eVar;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // com.google.firebase.concurrent.f
    public final ScheduledFuture a(androidx.webkit.internal.i iVar) {
        int i = this.a;
        Runnable runnable = this.c;
        e eVar = this.b;
        switch (i) {
            case 0:
                return eVar.b.scheduleAtFixedRate(new d(eVar, runnable, iVar, 0), this.d, this.e, this.f);
            default:
                return eVar.b.scheduleWithFixedDelay(new d(eVar, runnable, iVar, 2), this.d, this.e, this.f);
        }
    }
}
