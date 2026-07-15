package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhkp {
    final zzhkq zza;
    final long[] zzb;

    public zzhkp(zzhkp zzhkpVar) {
        this.zza = new zzhkq(zzhkpVar.zza);
        this.zzb = Arrays.copyOf(zzhkpVar.zzb, 10);
    }

    public zzhkp() {
        this(new zzhkq(), new long[10]);
    }

    public zzhkp(zzhkq zzhkqVar, long[] jArr) {
        this.zza = zzhkqVar;
        this.zzb = jArr;
    }
}
