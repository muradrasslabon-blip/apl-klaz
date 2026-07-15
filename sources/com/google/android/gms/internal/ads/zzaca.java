package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzaca implements zzacb {
    final /* synthetic */ Executor zza;
    final /* synthetic */ zzds zzb;

    public zzaca(Executor executor, zzds zzdsVar) {
        this.zza = executor;
        this.zzb = zzdsVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.zza.execute(runnable);
    }

    @Override // com.google.android.gms.internal.ads.zzacb
    public final void zza() {
        this.zzb.zza(this.zza);
    }
}
