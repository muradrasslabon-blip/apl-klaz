package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.c;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhwc {
    private static final BigInteger zze;
    private static final BigInteger zzf;
    private Integer zza = null;
    private BigInteger zzb = zzhwf.zza;
    private zzhwd zzc = null;
    private zzhwe zzd = zzhwe.zzd;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        zze = bigIntegerValueOf;
        zzf = bigIntegerValueOf.pow(UserVerificationMethods.USER_VERIFY_HANDPRINT);
    }

    private zzhwc() {
    }

    public final zzhwc zza(int i) {
        this.zza = Integer.valueOf(i);
        return this;
    }

    public final zzhwc zzb(BigInteger bigInteger) {
        this.zzb = bigInteger;
        return this;
    }

    public final zzhwc zzc(zzhwe zzhweVar) {
        this.zzd = zzhweVar;
        return this;
    }

    public final zzhwc zzd(zzhwd zzhwdVar) {
        this.zzc = zzhwdVar;
        return this;
    }

    public final zzhwf zze() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            c.m("key size is not set");
            return null;
        }
        if (this.zzb == null) {
            c.m("publicExponent is not set");
            return null;
        }
        if (this.zzc == null) {
            c.m("hash type is not set");
            return null;
        }
        if (this.zzd == null) {
            c.m("variant is not set");
            return null;
        }
        if (num.intValue() < 2048) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 2048 bits", this.zza));
        }
        BigInteger bigInteger = this.zzb;
        int iCompareTo = bigInteger.compareTo(zzhwf.zza);
        if (iCompareTo != 0) {
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(zze).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(zzf) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }
        return new zzhwf(this.zza.intValue(), this.zzb, this.zzd, this.zzc, null);
    }

    public /* synthetic */ zzhwc(byte[] bArr) {
    }
}
