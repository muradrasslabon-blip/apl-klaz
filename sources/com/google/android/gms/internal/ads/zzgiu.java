package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgiu implements zzimi {
    private final zzimr zza;

    private zzgiu(zzgit zzgitVar, zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzgiu zza(zzgit zzgitVar, zzimr zzimrVar) {
        return new zzgiu(zzgitVar, zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgfe zzgfeVarZza = ((zzgfv) this.zza.zzb()).zza().zza();
        zzimq.zzb(zzgfeVarZza);
        return zzgfeVarZza;
    }
}
