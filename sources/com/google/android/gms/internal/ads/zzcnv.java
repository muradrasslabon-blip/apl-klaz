package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcnv implements zzimi {
    private final zzcmz zza;

    private zzcnv(zzcmz zzcmzVar) {
        this.zza = zzcmzVar;
    }

    public static zzcnv zza(zzcmz zzcmzVar) {
        return new zzcnv(zzcmzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* synthetic */ Object zzb() {
        String strZze = this.zza.zze();
        zzimq.zzb(strZze);
        return strZze;
    }
}
