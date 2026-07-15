package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhnf implements zzhnj {
    private final zziam zza;
    private final zzhsi zzb;

    private zzhnf(zzhsi zzhsiVar, zziam zziamVar) {
        this.zzb = zzhsiVar;
        this.zza = zziamVar;
    }

    public static zzhnf zza(zzhsi zzhsiVar) {
        return new zzhnf(zzhsiVar, zzhnq.zza(zzhsiVar.zza()));
    }

    public static zzhnf zzb(zzhsi zzhsiVar) {
        return new zzhnf(zzhsiVar, zzhnq.zzb(zzhsiVar.zza()));
    }

    public final zzhsi zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhnj
    public final zziam zzf() {
        return this.zza;
    }
}
