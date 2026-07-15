package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhkq {
    final long[] zza;
    final long[] zzb;
    final long[] zzc;

    public zzhkq(zzhkq zzhkqVar) {
        this.zza = Arrays.copyOf(zzhkqVar.zza, 10);
        this.zzb = Arrays.copyOf(zzhkqVar.zzb, 10);
        this.zzc = Arrays.copyOf(zzhkqVar.zzc, 10);
    }

    public static zzhkq zza(zzhkq zzhkqVar, zzhkp zzhkpVar) {
        zzhkq zzhkqVar2 = zzhkpVar.zza;
        long[] jArr = zzhkqVar.zza;
        long[] jArr2 = zzhkqVar2.zza;
        long[] jArr3 = zzhkpVar.zzb;
        zzhkz.zze(jArr, jArr2, jArr3);
        long[] jArr4 = zzhkqVar.zzb;
        long[] jArr5 = zzhkqVar2.zzb;
        long[] jArr6 = zzhkqVar2.zzc;
        zzhkz.zze(jArr4, jArr5, jArr6);
        zzhkz.zze(zzhkqVar.zzc, jArr6, jArr3);
        return zzhkqVar;
    }

    public final byte[] zzb() {
        long[] jArr = new long[10];
        long[] jArr2 = new long[10];
        long[] jArr3 = new long[10];
        long[] jArr4 = new long[10];
        long[] jArr5 = new long[10];
        long[] jArr6 = new long[10];
        long[] jArr7 = new long[10];
        long[] jArr8 = new long[10];
        long[] jArr9 = new long[10];
        long[] jArr10 = new long[10];
        long[] jArr11 = new long[10];
        long[] jArr12 = new long[10];
        long[] jArr13 = new long[10];
        long[] jArr14 = this.zzc;
        zzhkz.zzf(jArr4, jArr14);
        zzhkz.zzf(jArr13, jArr4);
        zzhkz.zzf(jArr12, jArr13);
        zzhkz.zze(jArr5, jArr12, jArr14);
        zzhkz.zze(jArr6, jArr5, jArr4);
        zzhkz.zzf(jArr12, jArr6);
        zzhkz.zze(jArr7, jArr12, jArr5);
        zzhkz.zzf(jArr12, jArr7);
        zzhkz.zzf(jArr13, jArr12);
        zzhkz.zzf(jArr12, jArr13);
        zzhkz.zzf(jArr13, jArr12);
        zzhkz.zzf(jArr12, jArr13);
        zzhkz.zze(jArr8, jArr12, jArr7);
        zzhkz.zzf(jArr12, jArr8);
        zzhkz.zzf(jArr13, jArr12);
        for (int i = 2; i < 10; i += 2) {
            zzhkz.zzf(jArr12, jArr13);
            zzhkz.zzf(jArr13, jArr12);
        }
        zzhkz.zze(jArr9, jArr13, jArr8);
        zzhkz.zzf(jArr12, jArr9);
        zzhkz.zzf(jArr13, jArr12);
        for (int i2 = 2; i2 < 20; i2 += 2) {
            zzhkz.zzf(jArr12, jArr13);
            zzhkz.zzf(jArr13, jArr12);
        }
        zzhkz.zze(jArr12, jArr13, jArr9);
        zzhkz.zzf(jArr13, jArr12);
        zzhkz.zzf(jArr12, jArr13);
        for (int i3 = 2; i3 < 10; i3 += 2) {
            zzhkz.zzf(jArr13, jArr12);
            zzhkz.zzf(jArr12, jArr13);
        }
        zzhkz.zze(jArr10, jArr12, jArr8);
        zzhkz.zzf(jArr12, jArr10);
        zzhkz.zzf(jArr13, jArr12);
        for (int i4 = 2; i4 < 50; i4 += 2) {
            zzhkz.zzf(jArr12, jArr13);
            zzhkz.zzf(jArr13, jArr12);
        }
        zzhkz.zze(jArr11, jArr13, jArr10);
        zzhkz.zzf(jArr13, jArr11);
        zzhkz.zzf(jArr12, jArr13);
        for (int i5 = 2; i5 < 100; i5 += 2) {
            zzhkz.zzf(jArr13, jArr12);
            zzhkz.zzf(jArr12, jArr13);
        }
        zzhkz.zze(jArr13, jArr12, jArr11);
        zzhkz.zzf(jArr12, jArr13);
        zzhkz.zzf(jArr13, jArr12);
        for (int i6 = 2; i6 < 50; i6 += 2) {
            zzhkz.zzf(jArr12, jArr13);
            zzhkz.zzf(jArr13, jArr12);
        }
        zzhkz.zze(jArr12, jArr13, jArr10);
        zzhkz.zzf(jArr13, jArr12);
        zzhkz.zzf(jArr12, jArr13);
        zzhkz.zzf(jArr13, jArr12);
        zzhkz.zzf(jArr12, jArr13);
        zzhkz.zzf(jArr13, jArr12);
        zzhkz.zze(jArr, jArr13, jArr6);
        zzhkz.zze(jArr2, this.zza, jArr);
        zzhkz.zze(jArr3, this.zzb, jArr);
        byte[] bArrZzh = zzhkz.zzh(jArr3);
        bArrZzh[31] = (byte) (bArrZzh[31] ^ (zzhks.zzf(jArr2) << 7));
        return bArrZzh;
    }

    public zzhkq() {
        this(new long[10], new long[10], new long[10]);
    }

    public zzhkq(zzhkp zzhkpVar) {
        this();
        zza(this, zzhkpVar);
    }

    public zzhkq(long[] jArr, long[] jArr2, long[] jArr3) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = jArr3;
    }
}
