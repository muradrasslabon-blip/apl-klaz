package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.a0;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
final class zzvg implements Runnable {
    private a0 zza;
    private Executor zzb;

    public zzvg(a0 a0Var, Executor executor) {
        a0Var.getClass();
        this.zza = a0Var;
        executor.getClass();
        this.zzb = executor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza = null;
        this.zzb = null;
    }

    public final /* synthetic */ a0 zza() {
        return this.zza;
    }

    public final /* synthetic */ Executor zzb() {
        return this.zzb;
    }
}
