package com.google.android.gms.internal.ads;

import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zziae implements zzhdw {
    static final zzhky zza;
    private static final byte[] zzb = new byte[0];
    private static final byte[] zzc = {0};

    static {
        zzhkx zzhkxVarZza = zzhky.zza();
        zzhkxVarZza.zza(zzhzv.SHA256, zzhwd.zza);
        zzhkxVarZza.zza(zzhzv.SHA384, zzhwd.zzb);
        zzhkxVarZza.zza(zzhzv.SHA512, zzhwd.zzc);
        zza = zzhkxVarZza.zzb();
    }

    public static zzhdw zzb(zzhwj zzhwjVar) {
        try {
            return zzhyg.zzd(zzhwjVar);
        } catch (NoSuchProviderException unused) {
            return new zziad((RSAPublicKey) ((KeyFactory) zzhzm.zzf.zzb("RSA")).generatePublic(new RSAPublicKeySpec(zzhwjVar.zzd(), zzhwjVar.zzf().zzd())), (zzhzv) zza.zzb(zzhwjVar.zzf().zzf()), zzhwjVar.zze().zzc(), zzhwjVar.zzf().zze().equals(zzhwe.zzc) ? zzc : zzb, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhdw
    public final void zza(byte[] bArr, byte[] bArr2) {
        throw null;
    }
}
