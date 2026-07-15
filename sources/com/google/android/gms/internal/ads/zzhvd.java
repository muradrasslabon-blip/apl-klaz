package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhvd extends zzhxb {
    private final zzhvb zza;
    private final zzhvc zzb;

    private zzhvd(zzhvb zzhvbVar, zzhvc zzhvcVar) {
        this.zza = zzhvbVar;
        this.zzb = zzhvcVar;
    }

    public static zzhvd zzb(zzhvb zzhvbVar, zzhvc zzhvcVar) {
        return new zzhvd(zzhvbVar, zzhvcVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhvd)) {
            return false;
        }
        zzhvd zzhvdVar = (zzhvd) obj;
        return zzhvdVar.zza == this.zza && zzhvdVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(zzhvd.class, this.zza, this.zzb);
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String string2 = this.zzb.toString();
        StringBuilder sb = new StringBuilder(length + 47 + string2.length() + 1);
        c.A(sb, "ML-DSA Parameters (ML-DSA instance: ", string, ", variant: ", string2);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zzb != zzhvc.zzb;
    }
}
