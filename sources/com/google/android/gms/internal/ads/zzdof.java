package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdof implements zzimi {
    private final zzdod zza;

    private zzdof(zzdod zzdodVar) {
        this.zza = zzdodVar;
    }

    public static zzdof zzc(zzdod zzdodVar) {
        return new zzdof(zzdodVar);
    }

    public static JSONObject zzd(zzdod zzdodVar) {
        JSONObject jSONObjectZzc = zzdodVar.zzc();
        zzimq.zzb(jSONObjectZzc);
        return jSONObjectZzc;
    }

    public final JSONObject zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
