package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzeik implements zzimi {
    private final zzimr zza;

    private zzeik(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzeik zzc(zzimr zzimrVar) {
        return new zzeik(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeij zzb() {
        return new zzeij(((zzcng) this.zza).zza());
    }
}
