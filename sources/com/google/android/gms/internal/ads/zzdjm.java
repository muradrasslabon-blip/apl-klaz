package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdjm implements zzimi {
    private final zzimr zza;

    private zzdjm(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzdjm zzc(zzimr zzimrVar) {
        return new zzdjm(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdjl zzb() {
        return new zzdjl(((zzimu) this.zza).zzb());
    }
}
