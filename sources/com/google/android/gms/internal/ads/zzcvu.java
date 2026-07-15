package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcvu implements zzimi {
    private final zzimr zza;
    private final zzimr zzb;

    private zzcvu(zzcvg zzcvgVar, zzimr zzimrVar, zzimr zzimrVar2) {
        this.zza = zzimrVar;
        this.zzb = zzimrVar2;
    }

    public static zzcvu zzc(zzcvg zzcvgVar, zzimr zzimrVar, zzimr zzimrVar2) {
        return new zzcvu(zzcvgVar, zzimrVar, zzimrVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcdk zzb() {
        return new zzcdk(((zzcng) this.zza).zza(), ((zzdbw) this.zzb).zza().zzg);
    }
}
