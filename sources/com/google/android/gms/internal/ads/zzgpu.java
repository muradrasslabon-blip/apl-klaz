package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgpu {
    private final zzgeq zza;
    private final zzgbx zzb;

    public zzgpu(zzgbx zzgbxVar, zzgeq zzgeqVar) {
        this.zza = zzgeqVar;
        this.zzb = zzgbxVar;
    }

    public final zzgps zza(int i) {
        return new zzgps(i, this.zzb, this.zza);
    }

    public final void zzb(int i) {
        this.zza.zzb(i - 1, -1L, null, null);
    }

    public final void zzc(int i, String str) {
        this.zza.zzb(i - 1, -1L, null, str);
    }

    public final void zzd(int i, Throwable th) {
        this.zza.zzb(i - 1, -1L, th, null);
    }

    public final ListenableFuture zze(int i, ListenableFuture listenableFuture) {
        zzgps zzgpsVarZza = zza(i);
        zzgpsVarZza.zza();
        zzhbi.zzr(listenableFuture, new zzgpt(this, zzgpsVarZza), zzhbz.zza());
        return listenableFuture;
    }

    public final void zzf(int i, Runnable runnable) {
        try {
            zza(i).zza();
            runnable.run();
        } finally {
        }
    }
}
