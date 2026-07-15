package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdkc implements zzimi {
    private final zzimr zza;

    private zzdkc(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzdkc zza(zzimr zzimrVar) {
        return new zzdkc(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdkb(((zzimu) this.zza).zzb());
    }
}
