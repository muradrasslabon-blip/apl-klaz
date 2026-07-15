package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcnm implements zzimi {
    private final zzimr zza;

    private zzcnm(zzcmz zzcmzVar, zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzcnm zzc(zzcmz zzcmzVar, zzimr zzimrVar) {
        return new zzcnm(zzcmzVar, zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final String zzb() {
        return zzfli.zza(((zzcng) this.zza).zza()).zze();
    }
}
