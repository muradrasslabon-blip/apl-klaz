package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhib extends zzhel {
    private final zzhia zza;

    private zzhib(zzhia zzhiaVar) {
        this.zza = zzhiaVar;
    }

    public static zzhib zzb(zzhia zzhiaVar) {
        return new zzhib(zzhiaVar);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzhib) && ((zzhib) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzhib.class, this.zza);
    }

    public final String toString() {
        String string = this.zza.toString();
        return c.k(new StringBuilder(string.length() + 40), "XChaCha20Poly1305 Parameters (variant: ", string, ")");
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zza != zzhia.zzc;
    }

    public final zzhia zzc() {
        return this.zza;
    }
}
