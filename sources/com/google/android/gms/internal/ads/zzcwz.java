package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcwz {
    private final zzdfg zza;
    private final zzdhl zzb;

    public zzcwz(zzdfg zzdfgVar, zzdhl zzdhlVar) {
        this.zza = zzdfgVar;
        this.zzb = zzdhlVar;
    }

    public final zzdfg zza() {
        return this.zza;
    }

    public final zzdke zzb() {
        zzdhl zzdhlVar = this.zzb;
        return zzdhlVar != null ? new zzdke(zzdhlVar, zzcff.zzh) : new zzdke(new zzcwy(this), zzcff.zzh);
    }

    public final zzdhl zzc() {
        return this.zzb;
    }
}
