package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcyb implements zzimi {
    private final zzcxx zza;

    private zzcyb(zzcxx zzcxxVar) {
        this.zza = zzcxxVar;
    }

    public static zzcyb zzc(zzcxx zzcxxVar) {
        return new zzcyb(zzcxxVar);
    }

    public static zzfke zzd(zzcxx zzcxxVar) {
        zzfke zzfkeVarZza = zzcxxVar.zza();
        zzimq.zzb(zzfkeVarZza);
        return zzfkeVarZza;
    }

    public final zzfke zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
