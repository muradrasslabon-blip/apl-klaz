package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
class zzhkn {
    final long[] zza;
    final long[] zzb;
    final long[] zzc;

    public zzhkn(zzhkn zzhknVar) {
        this.zza = Arrays.copyOf(zzhknVar.zza, 10);
        this.zzb = Arrays.copyOf(zzhknVar.zzb, 10);
        this.zzc = Arrays.copyOf(zzhknVar.zzc, 10);
    }

    public void zza(long[] jArr, long[] jArr2) {
        System.arraycopy(jArr2, 0, jArr, 0, 10);
    }

    public final void zzb(zzhkn zzhknVar, int i) {
        zzhkm.zza(this.zza, zzhknVar.zza, i);
        zzhkm.zza(this.zzb, zzhknVar.zzb, i);
        zzhkm.zza(this.zzc, zzhknVar.zzc, i);
    }

    public zzhkn() {
        this(new long[10], new long[10], new long[10]);
    }

    public zzhkn(long[] jArr, long[] jArr2, long[] jArr3) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = jArr3;
    }
}
