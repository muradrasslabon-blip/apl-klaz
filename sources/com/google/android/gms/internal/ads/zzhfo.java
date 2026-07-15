package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.c;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhfo {
    private Integer zza = null;
    private Integer zzb = null;
    private Integer zzc = null;
    private zzhfp zzd = zzhfp.zzc;

    private zzhfo() {
    }

    public final zzhfo zza(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 24 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.zza = Integer.valueOf(i);
        return this;
    }

    public final zzhfo zzb(int i) {
        this.zzb = 12;
        return this;
    }

    public final zzhfo zzc(int i) {
        this.zzc = 16;
        return this;
    }

    public final zzhfo zzd(zzhfp zzhfpVar) {
        this.zzd = zzhfpVar;
        return this;
    }

    public final zzhfq zze() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            c.m("Key size is not set");
            return null;
        }
        if (this.zzd == null) {
            c.m("Variant is not set");
            return null;
        }
        if (this.zzb == null) {
            c.m("IV size is not set");
            return null;
        }
        if (this.zzc == null) {
            c.m("Tag size is not set");
            return null;
        }
        int iIntValue = num.intValue();
        this.zzb.getClass();
        this.zzc.getClass();
        return new zzhfq(iIntValue, 12, 16, this.zzd, null);
    }

    public /* synthetic */ zzhfo(byte[] bArr) {
    }
}
