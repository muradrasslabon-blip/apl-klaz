package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zziao {
    private final zziam zza;

    private zziao(zziam zziamVar) {
        this.zza = zziamVar;
    }

    public static zziao zza(byte[] bArr, zzhdx zzhdxVar) {
        return new zziao(zziam.zza(bArr));
    }

    public static zziao zzb(int i) {
        return new zziao(zziam.zza(zzhnh.zza(i)));
    }

    public final byte[] zzc(zzhdx zzhdxVar) {
        return this.zza.zzc();
    }

    public final int zzd() {
        return this.zza.zzd();
    }
}
