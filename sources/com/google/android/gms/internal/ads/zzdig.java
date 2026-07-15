package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdig implements zzimi {
    private final zzdif zza;
    private final zzimr zzb;

    private zzdig(zzdif zzdifVar, zzimr zzimrVar) {
        this.zza = zzdifVar;
        this.zzb = zzimrVar;
    }

    public static zzdig zza(zzdif zzdifVar, zzimr zzimrVar) {
        return new zzdig(zzdifVar, zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzdch zzdchVarZzp = this.zza.zzp(((zzimu) this.zzb).zzb());
        zzimq.zzb(zzdchVarZzp);
        return zzdchVarZzp;
    }
}
