package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhko extends zzhkn {
    private final long[] zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhko(zzhkr zzhkrVar) {
        super(new long[10], new long[10], new long[10]);
        long[] jArr = new long[10];
        this.zzd = jArr;
        long[] jArr2 = this.zza;
        zzhkq zzhkqVar = zzhkrVar.zza;
        zzhkz.zza(jArr2, zzhkqVar.zzb, zzhkqVar.zza);
        long[] jArr3 = this.zzb;
        zzhkq zzhkqVar2 = zzhkrVar.zza;
        zzhkz.zzb(jArr3, zzhkqVar2.zzb, zzhkqVar2.zza);
        System.arraycopy(zzhkrVar.zza.zzc, 0, jArr, 0, 10);
        zzhkz.zze(this.zzc, zzhkrVar.zzb, zzhku.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzhkn
    public final void zza(long[] jArr, long[] jArr2) {
        zzhkz.zze(jArr, jArr2, this.zzd);
    }

    public zzhko() {
        super(new long[10], new long[10], new long[10]);
        this.zzd = new long[10];
    }
}
