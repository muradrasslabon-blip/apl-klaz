package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.metadata.icy.b;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhpr extends zzhpu {
    private final int zza;

    private zzhpr(int i) {
        this.zza = i;
    }

    public static zzhpr zzb(int i) throws InvalidAlgorithmParameterException {
        if (i == 16 || i == 32) {
            return new zzhpr(i);
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", Integer.valueOf(i * 8)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzhpr) && ((zzhpr) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzhpr.class, Integer.valueOf(this.zza));
    }

    public final String toString() {
        int i = this.zza;
        return b.o(new StringBuilder(String.valueOf(i).length() + 34), "AesCmac PRF Parameters (", i, "-byte key)");
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return false;
    }

    public final int zzc() {
        return this.zza;
    }
}
