package com.google.android.gms.internal.ads;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhwv extends zzhxd {
    private final zzhwr zza;
    private final BigInteger zzb;
    private final zziam zzc;
    private final Integer zzd;

    public /* synthetic */ zzhwv(zzhwr zzhwrVar, BigInteger bigInteger, zziam zziamVar, Integer num, byte[] bArr) {
        this.zza = zzhwrVar;
        this.zzb = bigInteger;
        this.zzc = zziamVar;
        this.zzd = num;
    }

    public static zzhwu zzc() {
        return new zzhwu(null);
    }

    @Override // com.google.android.gms.internal.ads.zzhxd, com.google.android.gms.internal.ads.zzhdc
    public final /* synthetic */ zzhdt zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhdc
    public final Integer zzb() {
        return this.zzd;
    }

    public final BigInteger zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhxd
    public final zziam zze() {
        return this.zzc;
    }

    public final zzhwr zzf() {
        return this.zza;
    }
}
