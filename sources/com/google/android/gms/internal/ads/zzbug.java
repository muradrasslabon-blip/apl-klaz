package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbug implements zzbpu {
    private final zzcfk zza;

    public zzbug(zzbui zzbuiVar, zzcfk zzcfkVar) {
        Objects.requireNonNull(zzbuiVar);
        this.zza = zzcfkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpu
    public final void zza(JSONObject jSONObject) {
        try {
            this.zza.zzc(jSONObject);
        } catch (IllegalStateException unused) {
        } catch (JSONException e) {
            this.zza.zzd(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpu
    public final void zzb(String str) {
        zzcfk zzcfkVar = this.zza;
        try {
            if (str == null) {
                zzcfkVar.zzd(new zzbtl());
            } else {
                zzcfkVar.zzd(new zzbtl(str));
            }
        } catch (IllegalStateException unused) {
        }
    }
}
