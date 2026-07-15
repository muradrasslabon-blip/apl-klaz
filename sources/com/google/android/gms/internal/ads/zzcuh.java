package com.google.android.gms.internal.ads;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcuh {
    private final zzdyz zza;
    private final zzfke zzb;

    public zzcuh(zzdyz zzdyzVar, zzfke zzfkeVar) {
        this.zza = zzdyzVar;
        this.zzb = zzfkeVar;
    }

    public final void zza(long j, int i) {
        zzdyy zzdyyVarZza = this.zza.zza();
        zzdyyVarZza.zza(this.zzb.zzb.zzb);
        zzdyyVarZza.zzc("action", "ad_closed");
        zzdyyVarZza.zzc("show_time", String.valueOf(j));
        zzdyyVarZza.zzc("ad_format", "app_open_ad");
        int i2 = i - 1;
        zzdyyVarZza.zzc("acr", i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? ApsMetricsDataMap.APSMETRICS_FIELD_URL : "ac" : "cb" : "cc" : "bb" : ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME);
        zzdyyVarZza.zzd();
    }
}
