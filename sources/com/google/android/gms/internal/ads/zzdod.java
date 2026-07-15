package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdod {
    private final JSONObject zza;
    private final zzdul zzb;
    private final com.google.android.gms.ads.internal.zzb zzc;
    private final zzcdb zzd;

    public zzdod(JSONObject jSONObject, zzdul zzdulVar, com.google.android.gms.ads.internal.zzb zzbVar, zzcdb zzcdbVar) {
        this.zza = jSONObject;
        this.zzb = zzdulVar;
        this.zzc = zzbVar;
        this.zzd = zzcdbVar;
    }

    public final com.google.android.gms.ads.internal.zzb zza() {
        return this.zzc;
    }

    public final zzcdb zzb() {
        return this.zzd;
    }

    public final JSONObject zzc() {
        return this.zza;
    }

    public final zzdul zzd() {
        return this.zzb;
    }
}
