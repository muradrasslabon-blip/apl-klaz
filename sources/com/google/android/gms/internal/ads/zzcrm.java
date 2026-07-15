package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcrm implements zzimi {
    private final zzimr zza;

    private zzcrm(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzcrm zza(zzimr zzimrVar) {
        return new zzcrm(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcrl(((zzcna) this.zza).zzb());
    }
}
