package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.c;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhff {
    private Integer zza = null;
    private Integer zzb = null;
    private Integer zzc = null;
    private zzhfg zzd = zzhfg.zzc;

    private zzhff() {
    }

    public final zzhff zza(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 24 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.zza = Integer.valueOf(i);
        return this;
    }

    public final zzhff zzb(int i) throws GeneralSecurityException {
        if (i != 12 && i != 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i)));
        }
        this.zzb = Integer.valueOf(i);
        return this;
    }

    public final zzhff zzc(int i) {
        this.zzc = 16;
        return this;
    }

    public final zzhff zzd(zzhfg zzhfgVar) {
        this.zzd = zzhfgVar;
        return this;
    }

    public final zzhfh zze() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            c.m("Key size is not set");
            return null;
        }
        if (this.zzb == null) {
            c.m("IV size is not set");
            return null;
        }
        if (this.zzd == null) {
            c.m("Variant is not set");
            return null;
        }
        if (this.zzc == null) {
            c.m("Tag size is not set");
            return null;
        }
        int iIntValue = num.intValue();
        int iIntValue2 = this.zzb.intValue();
        this.zzc.getClass();
        return new zzhfh(iIntValue, iIntValue2, 16, this.zzd, null);
    }

    public /* synthetic */ zzhff(byte[] bArr) {
    }
}
