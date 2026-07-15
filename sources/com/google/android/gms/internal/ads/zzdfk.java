package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdfk implements zzimi {
    private final zzimr zza;

    private zzdfk(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzdfk zzc(zzimr zzimrVar) {
        return new zzdfk(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdfj zzb() {
        return new zzdfj(((zzimu) this.zza).zzb());
    }
}
