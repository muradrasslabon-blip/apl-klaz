package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdhz implements zzimi {
    private final zzimr zza;

    private zzdhz(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzdhz zza(zzimr zzimrVar) {
        return new zzdhz(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdhy(((zzimu) this.zza).zzb());
    }
}
