package com.google.android.gms.internal.ads;

import com.braze.models.r;
import com.google.android.exoplayer2.extractor.mp3.c;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhyu implements zzhcu {
    private final SecretKey zza;
    private final byte[] zzb;

    private zzhyu(byte[] bArr, zziam zziamVar) throws GeneralSecurityException {
        if (!zzhkh.zza(2)) {
            c.m("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        this.zza = zzhin.zzb(bArr);
        this.zzb = zziamVar.zzc();
    }

    public static zzhcu zzb(zzhfj zzhfjVar) {
        zzhfjVar.zzf();
        zzhfjVar.zzf();
        return new zzhyu(zzhfjVar.zze().zzc(zzhda.zza()), zzhfjVar.zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzhcu
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            r.c("ciphertext is null");
            return null;
        }
        byte[] bArr3 = this.zzb;
        int length = bArr.length;
        int length2 = bArr3.length;
        if (length < length2 + 28) {
            c.m("ciphertext too short");
            return null;
        }
        if (!zzhnq.zze(bArr3, bArr)) {
            c.m("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        AlgorithmParameterSpec algorithmParameterSpecZzc = zzhin.zzc(bArr, length2, 12);
        SecretKey secretKey = this.zza;
        Cipher cipherZza = zzhin.zza();
        cipherZza.init(2, secretKey, algorithmParameterSpecZzc);
        if (bArr2 != null && bArr2.length != 0) {
            cipherZza.updateAAD(bArr2);
        }
        return cipherZza.doFinal(bArr, length2 + 12, (length - length2) - 12);
    }
}
