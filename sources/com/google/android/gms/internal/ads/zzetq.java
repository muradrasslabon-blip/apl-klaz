package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzetq implements zzimi {
    private final zzimr zza;

    private zzetq(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzetq zzc(zzimr zzimrVar) {
        return new zzetq(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeto zzb() {
        return new zzeto(((zzcng) this.zza).zza());
    }
}
