package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhgf extends zzhel {
    private final zzhge zza;

    private zzhgf(zzhge zzhgeVar) {
        this.zza = zzhgeVar;
    }

    public static zzhgf zzb(zzhge zzhgeVar) {
        return new zzhgf(zzhgeVar);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzhgf) && ((zzhgf) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzhgf.class, this.zza);
    }

    public final String toString() {
        String string = this.zza.toString();
        return c.k(new StringBuilder(string.length() + 39), "ChaCha20Poly1305 Parameters (variant: ", string, ")");
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zza != zzhge.zzc;
    }

    public final zzhge zzc() {
        return this.zza;
    }
}
