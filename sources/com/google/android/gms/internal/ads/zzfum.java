package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfum implements Runnable {
    final /* synthetic */ float zza;
    final /* synthetic */ zzfun zzb;

    public zzfum(zzfun zzfunVar, float f) {
        this.zza = f;
        Objects.requireNonNull(zzfunVar);
        this.zzb = zzfunVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzg().zzf(this.zza);
    }
}
