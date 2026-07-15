package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdnm implements zzimi {
    private final zzdnl zza;

    private zzdnm(zzdnl zzdnlVar) {
        this.zza = zzdnlVar;
    }

    public static zzdnm zzc(zzdnl zzdnlVar) {
        return new zzdnm(zzdnlVar);
    }

    public final com.google.android.gms.ads.internal.client.zzbh zza() {
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* synthetic */ Object zzb() {
        return this.zza.zzb();
    }
}
