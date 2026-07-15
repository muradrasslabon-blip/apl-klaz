package com.google.android.gms.internal.ads;

import com.adyen.checkout.components.core.internal.data.model.i;
import com.google.android.exoplayer2.extractor.mp3.c;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhnx {
    private Integer zza = null;
    private Integer zzb = null;
    private zzhny zzc = zzhny.zzd;

    private zzhnx() {
    }

    public final zzhnx zza(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i * 8)));
        }
        this.zza = Integer.valueOf(i);
        return this;
    }

    public final zzhnx zzb(int i) throws GeneralSecurityException {
        if (i < 10 || i > 16) {
            throw new GeneralSecurityException(i.c(i, "Invalid tag size for AesCmacParameters: ", new StringBuilder(String.valueOf(i).length() + 40)));
        }
        this.zzb = Integer.valueOf(i);
        return this;
    }

    public final zzhnx zzc(zzhny zzhnyVar) {
        this.zzc = zzhnyVar;
        return this;
    }

    public final zzhnz zzd() throws GeneralSecurityException {
        Integer num = this.zza;
        byte[] bArr = null;
        if (num == null) {
            c.m("key size not set");
            return null;
        }
        if (this.zzb == null) {
            c.m("tag size not set");
            return null;
        }
        if (this.zzc != null) {
            return new zzhnz(num.intValue(), this.zzb.intValue(), this.zzc, bArr);
        }
        c.m("variant not set");
        return null;
    }

    public /* synthetic */ zzhnx(byte[] bArr) {
    }
}
