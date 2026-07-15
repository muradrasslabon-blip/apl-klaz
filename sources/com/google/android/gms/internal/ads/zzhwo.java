package com.google.android.gms.internal.ads;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.exoplayer2.extractor.mp3.c;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhwo {
    private static final BigInteger zzg;
    private static final BigInteger zzh;
    private Integer zza = null;
    private BigInteger zzb = zzhwr.zza;
    private zzhwp zzc = null;
    private zzhwp zzd = null;
    private Integer zze = null;
    private zzhwq zzf = zzhwq.zzd;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        zzg = bigIntegerValueOf;
        zzh = bigIntegerValueOf.pow(UserVerificationMethods.USER_VERIFY_HANDPRINT);
    }

    private zzhwo() {
    }

    public final zzhwo zza(int i) {
        this.zza = Integer.valueOf(i);
        return this;
    }

    public final zzhwo zzb(BigInteger bigInteger) {
        this.zzb = bigInteger;
        return this;
    }

    public final zzhwo zzc(zzhwq zzhwqVar) {
        this.zzf = zzhwqVar;
        return this;
    }

    public final zzhwo zzd(zzhwp zzhwpVar) {
        this.zzc = zzhwpVar;
        return this;
    }

    public final zzhwo zze(zzhwp zzhwpVar) {
        this.zzd = zzhwpVar;
        return this;
    }

    public final zzhwo zzf(int i) throws GeneralSecurityException {
        if (i < 0) {
            throw new GeneralSecurityException(String.format("Invalid salt length in bytes %d; salt length must be positive", Integer.valueOf(i)));
        }
        this.zze = Integer.valueOf(i);
        return this;
    }

    public final zzhwr zzg() throws GeneralSecurityException {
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
            c.m("signature hash type is not set");
            return null;
        }
        if (this.zzd == null) {
            c.m("mgf1 hash type is not set");
            return null;
        }
        if (this.zzf == null) {
            c.m("variant is not set");
            return null;
        }
        if (this.zze == null) {
            c.m("salt length is not set");
            return null;
        }
        if (num.intValue() < 2048) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least %d bits", this.zza, Integer.valueOf(APSEvent.EXCEPTION_LOG_SIZE)));
        }
        if (this.zzc != this.zzd) {
            c.m("MGF1 hash is different from signature hash");
            return null;
        }
        BigInteger bigInteger = this.zzb;
        int iCompareTo = bigInteger.compareTo(zzhwr.zza);
        if (iCompareTo != 0) {
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(zzg).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(zzh) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }
        return new zzhwr(this.zza.intValue(), this.zzb, this.zzf, this.zzc, this.zzd, this.zze.intValue(), null);
    }

    public /* synthetic */ zzhwo(byte[] bArr) {
    }
}
