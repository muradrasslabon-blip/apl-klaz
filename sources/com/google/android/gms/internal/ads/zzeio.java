package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzeio implements zzimi {
    private final zzimr zza;
    private final zzimr zzb;

    private zzeio(zzimr zzimrVar, zzimr zzimrVar2) {
        this.zza = zzimrVar;
        this.zzb = zzimrVar2;
    }

    public static zzeio zzc(zzimr zzimrVar, zzimr zzimrVar2) {
        return new zzeio(zzimrVar, zzimrVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzein zzb() {
        return new zzein(((zzeik) this.zza).zzb(), (zzhbs) this.zzb.zzb());
    }
}
