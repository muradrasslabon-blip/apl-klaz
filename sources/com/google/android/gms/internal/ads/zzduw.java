package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzduw implements zzimi {
    private final zzimr zza;

    private zzduw(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzduw zzc(zzimr zzimrVar) {
        return new zzduw(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzduv zzb() {
        return new zzduv(((zzdpz) this.zza).zza());
    }
}
