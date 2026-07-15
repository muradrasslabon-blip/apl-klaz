package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.c;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhok {
    private Integer zza = null;
    private Integer zzb = null;
    private zzhol zzc = null;
    private zzhom zzd = zzhom.zzd;

    private zzhok() {
    }

    public final zzhok zza(int i) {
        this.zza = Integer.valueOf(i);
        return this;
    }

    public final zzhok zzb(int i) {
        this.zzb = Integer.valueOf(i);
        return this;
    }

    public final zzhok zzc(zzhom zzhomVar) {
        this.zzd = zzhomVar;
        return this;
    }

    public final zzhok zzd(zzhol zzholVar) {
        this.zzc = zzholVar;
        return this;
    }

    public final zzhon zze() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            c.m("key size is not set");
            return null;
        }
        if (this.zzb == null) {
            c.m("tag size is not set");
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
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", this.zza));
        }
        Integer num2 = this.zzb;
        int iIntValue = num2.intValue();
        zzhol zzholVar = this.zzc;
        if (iIntValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (zzholVar == zzhol.zza) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (zzholVar == zzhol.zzb) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (zzholVar == zzhol.zzc) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (zzholVar == zzhol.zzd) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (zzholVar != zzhol.zze) {
                c.m("unknown hash type; must be SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new zzhon(this.zza.intValue(), this.zzb.intValue(), this.zzd, this.zzc, null);
    }

    public /* synthetic */ zzhok(byte[] bArr) {
    }
}
