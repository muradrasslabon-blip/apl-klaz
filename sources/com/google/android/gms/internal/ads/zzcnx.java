package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcnx implements zzimi {
    private final zzcmz zza;

    private zzcnx(zzcmz zzcmzVar) {
        this.zza = zzcmzVar;
    }

    public static zzcnx zza(zzcmz zzcmzVar) {
        return new zzcnx(zzcmzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        return Long.valueOf(this.zza.zzi());
    }
}
