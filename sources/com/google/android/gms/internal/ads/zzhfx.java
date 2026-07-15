package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.c;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhfx {
    private Integer zza = null;
    private zzhfy zzb = zzhfy.zzc;

    private zzhfx() {
    }

    public final zzhfx zza(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.zza = Integer.valueOf(i);
        return this;
    }

    public final zzhfx zzb(zzhfy zzhfyVar) {
        this.zzb = zzhfyVar;
        return this;
    }

    public final zzhfz zzc() throws GeneralSecurityException {
        Integer num = this.zza;
        byte[] bArr = null;
        if (num == null) {
            c.m("Key size is not set");
            return null;
        }
        if (this.zzb != null) {
            return new zzhfz(num.intValue(), this.zzb, bArr);
        }
        c.m("Variant is not set");
        return null;
    }

    public /* synthetic */ zzhfx(byte[] bArr) {
    }
}
