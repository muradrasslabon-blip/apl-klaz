package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdhv implements zzimi {
    private final zzimr zza;

    private zzdhv(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzdhv zza(zzimr zzimrVar) {
        return new zzdhv(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdhu(((zzimu) this.zza).zzb());
    }
}
