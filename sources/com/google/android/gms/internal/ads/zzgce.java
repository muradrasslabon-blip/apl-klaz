package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgce implements zzimi {
    private final zzimr zza;

    private zzgce(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzgce zza(zzimr zzimrVar) {
        return new zzgce(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzhbs zzhbsVarZzb = zzhbz.zzb((ExecutorService) this.zza.zzb());
        zzimq.zzb(zzhbsVarZzb);
        return zzhbsVarZzb;
    }
}
