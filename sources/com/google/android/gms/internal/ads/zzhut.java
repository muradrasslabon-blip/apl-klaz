package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhut extends zzhxb {
    private final zzhus zza;

    private zzhut(zzhus zzhusVar) {
        this.zza = zzhusVar;
    }

    public static zzhut zzb(zzhus zzhusVar) {
        return new zzhut(zzhusVar);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzhut) && ((zzhut) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzhut.class, this.zza);
    }

    public final String toString() {
        String string = this.zza.toString();
        return c.k(new StringBuilder(string.length() + 30), "Ed25519 Parameters (variant: ", string, ")");
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zza != zzhus.zzd;
    }

    public final zzhus zzc() {
        return this.zza;
    }
}
