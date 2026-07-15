package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdno implements zzimi {
    private final zzdnl zza;

    private zzdno(zzdnl zzdnlVar) {
        this.zza = zzdnlVar;
    }

    public static zzdno zzc(zzdnl zzdnlVar) {
        return new zzdno(zzdnlVar);
    }

    public static zzdpr zzd(zzdnl zzdnlVar) {
        zzdpr zzdprVarZza = zzdnlVar.zza();
        zzimq.zzb(zzdprVarZza);
        return zzdprVarZza;
    }

    public final zzdpr zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
