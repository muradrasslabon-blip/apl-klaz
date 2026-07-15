package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzauy implements zzaux {
    @Override // com.google.android.gms.internal.ads.zzaux
    public final byte zza(zzavj zzavjVar, int i) {
        return zzavjVar.zzb(i);
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final zzavj zzb(zzavj zzavjVar, int i, int i2) {
        byte[] bArr;
        int length;
        if (i < 0 || i > i2 || i2 > (length = (bArr = zzavjVar.zza).length) || i > i2 || i2 > length) {
            throw new IndexOutOfBoundsException();
        }
        return new zzavj(zzavj.zzh(bArr, i, i2 - i));
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final zzaux zzc() {
        return new zzauy();
    }
}
