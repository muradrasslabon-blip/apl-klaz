package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhgp extends zzhel {
    private final String zza;
    private final zzhgo zzb;

    private zzhgp(String str, zzhgo zzhgoVar) {
        this.zza = str;
        this.zzb = zzhgoVar;
    }

    public static zzhgp zzb(String str, zzhgo zzhgoVar) {
        return new zzhgp(str, zzhgoVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhgp)) {
            return false;
        }
        zzhgp zzhgpVar = (zzhgp) obj;
        return zzhgpVar.zza.equals(this.zza) && zzhgpVar.zzb.equals(this.zzb);
    }

    public final int hashCode() {
        return Objects.hash(zzhgp.class, this.zza, this.zzb);
    }

    public final String toString() {
        String string = this.zzb.toString();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 45 + string.length() + 1);
        c.A(sb, "LegacyKmsAead Parameters (keyUri: ", str, ", variant: ", string);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zzb != zzhgo.zzb;
    }

    public final String zzc() {
        return this.zza;
    }

    public final zzhgo zzd() {
        return this.zzb;
    }
}
