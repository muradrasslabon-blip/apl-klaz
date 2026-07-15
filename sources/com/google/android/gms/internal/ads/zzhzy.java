package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhzy implements zzhps {
    final zzhps zza;
    final zzhps zzb;

    public /* synthetic */ zzhzy(zzhps zzhpsVar, zzhps zzhpsVar2, byte[] bArr) {
        this.zza = zzhpsVar;
        this.zzb = zzhpsVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzhps
    public final byte[] zza(byte[] bArr, int i) {
        return bArr.length <= 64 ? this.zza.zza(bArr, i) : this.zzb.zza(bArr, i);
    }
}
