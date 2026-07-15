package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdwk {
    private final zzdyz zza;

    public zzdwk(zzdyz zzdyzVar) {
        this.zza = zzdyzVar;
    }

    public final boolean zza(zzgad zzgadVar) {
        boolean zZzj = zzgadVar.zzj();
        zzdyz zzdyzVar = this.zza;
        if (zZzj) {
            zzdyy zzdyyVarZza = zzdyzVar.zza();
            zzdyyVarZza.zzc("action", "aq_ad_closed");
            zzdyyVarZza.zzc("gqi", zzgadVar.zza());
            zzdyyVarZza.zzc("aq_ad_duration", String.valueOf(zzgadVar.zzb()));
            zzdyyVarZza.zzc("aq_ad_bounce_cnt", String.valueOf(zzgadVar.zzc()));
            zzdyyVarZza.zzc("aq_time_away", String.valueOf(zzgadVar.zzg()));
            return zzdyyVarZza.zze().equals(com.google.android.gms.ads.internal.util.client.zzt.SUCCESS);
        }
        zzdyy zzdyyVarZza2 = zzdyzVar.zza();
        zzdyyVarZza2.zzc("action", "aq_ad_kill");
        zzdyyVarZza2.zzc("gqi", zzgadVar.zza());
        zzdyyVarZza2.zzc("aq_ad_duration", String.valueOf(zzgadVar.zzb()));
        zzdyyVarZza2.zzc("aq_ad_bounce_cnt", String.valueOf(zzgadVar.zzc()));
        zzdyyVarZza2.zzc("aq_time_away", String.valueOf(zzgadVar.zzg()));
        zzdyyVarZza2.zzc("aq_is_os_kill", String.valueOf(zzgadVar.zze()));
        return zzdyyVarZza2.zze().equals(com.google.android.gms.ads.internal.util.client.zzt.SUCCESS);
    }
}
