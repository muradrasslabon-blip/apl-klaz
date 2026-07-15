package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfei implements zzimi {
    private final zzfed zza;

    private zzfei(zzfed zzfedVar) {
        this.zza = zzfedVar;
    }

    public static zzfei zzc(zzfed zzfedVar) {
        return new zzfei(zzfedVar);
    }

    public static String zzd(zzfed zzfedVar) {
        String strZze = zzfedVar.zze();
        zzimq.zzb(strZze);
        return strZze;
    }

    public final String zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
