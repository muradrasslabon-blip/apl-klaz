package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgpt implements zzhbf {
    final /* synthetic */ zzgps zza;

    public zzgpt(zzgpu zzgpuVar, zzgps zzgpsVar) {
        this.zza = zzgpsVar;
        Objects.requireNonNull(zzgpuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhbf
    public final void zza(Throwable th) {
        zzgps zzgpsVar = this.zza;
        zzgpsVar.zzb(th);
        zzgpsVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzhbf
    public final void zzb(Object obj) {
        this.zza.zzc();
    }
}
