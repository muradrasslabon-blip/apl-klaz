package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhuj extends zzhxb {
    private final zzhuh zza;
    private final zzhuf zzb;
    private final zzhug zzc;
    private final zzhui zzd;

    public /* synthetic */ zzhuj(zzhuh zzhuhVar, zzhuf zzhufVar, zzhug zzhugVar, zzhui zzhuiVar, byte[] bArr) {
        this.zza = zzhuhVar;
        this.zzb = zzhufVar;
        this.zzc = zzhugVar;
        this.zzd = zzhuiVar;
    }

    public static zzhue zzb() {
        return new zzhue(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhuj)) {
            return false;
        }
        zzhuj zzhujVar = (zzhuj) obj;
        return zzhujVar.zza == this.zza && zzhujVar.zzb == this.zzb && zzhujVar.zzc == this.zzc && zzhujVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzhuj.class, this.zza, this.zzb, this.zzc, this.zzd);
    }

    public final String toString() {
        String string = this.zzd.toString();
        int length = string.length();
        String string2 = this.zzc.toString();
        int length2 = string2.length();
        String string3 = this.zza.toString();
        int length3 = string3.length();
        String string4 = this.zzb.toString();
        StringBuilder sb = new StringBuilder(length + 39 + length2 + 12 + length3 + 9 + string4.length() + 1);
        c.A(sb, "ECDSA Parameters (variant: ", string, ", hashType: ", string2);
        c.A(sb, ", encoding: ", string3, ", curve: ", string4);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zzd != zzhui.zzd;
    }

    public final zzhuh zzc() {
        return this.zza;
    }

    public final zzhuf zzd() {
        return this.zzb;
    }

    public final zzhug zze() {
        return this.zzc;
    }

    public final zzhui zzf() {
        return this.zzd;
    }
}
