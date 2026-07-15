package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdyc implements zzfoz {
    private final Map zza;
    private final zzbhd zzb;

    public zzdyc(zzbhd zzbhdVar, Map map) {
        this.zza = map;
        this.zzb = zzbhdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfoz
    public final void zzdM(zzfos zzfosVar, String str) {
        Map map = this.zza;
        if (map.containsKey(zzfosVar)) {
            this.zzb.zzc(((zzdyb) map.get(zzfosVar)).zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfoz
    public final void zzdN(zzfos zzfosVar, String str, Throwable th) {
        Map map = this.zza;
        if (map.containsKey(zzfosVar)) {
            this.zzb.zzc(((zzdyb) map.get(zzfosVar)).zzc);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfoz
    public final void zzdO(zzfos zzfosVar, String str) {
        Map map = this.zza;
        if (map.containsKey(zzfosVar)) {
            this.zzb.zzc(((zzdyb) map.get(zzfosVar)).zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfoz
    public final void zzdL(zzfos zzfosVar, String str) {
    }
}
