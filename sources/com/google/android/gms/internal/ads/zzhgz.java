package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhgz extends zzhel {
    private final zzhgy zza;
    private final String zzb;
    private final zzhgx zzc;
    private final zzhel zzd;

    public /* synthetic */ zzhgz(zzhgy zzhgyVar, String str, zzhgx zzhgxVar, zzhel zzhelVar, byte[] bArr) {
        this.zza = zzhgyVar;
        this.zzb = str;
        this.zzc = zzhgxVar;
        this.zzd = zzhelVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhgz)) {
            return false;
        }
        zzhgz zzhgzVar = (zzhgz) obj;
        return zzhgzVar.zzc.equals(this.zzc) && zzhgzVar.zzd.equals(this.zzd) && zzhgzVar.zzb.equals(this.zzb) && zzhgzVar.zza.equals(this.zza);
    }

    public final int hashCode() {
        return Objects.hash(zzhgz.class, this.zzb, this.zzc, this.zzd, this.zza);
    }

    public final String toString() {
        zzhgy zzhgyVar = this.zza;
        zzhel zzhelVar = this.zzd;
        String strValueOf = String.valueOf(this.zzc);
        String strValueOf2 = String.valueOf(zzhelVar);
        String strValueOf3 = String.valueOf(zzhgyVar);
        String str = this.zzb;
        int length = String.valueOf(str).length();
        int length2 = strValueOf.length();
        StringBuilder sb = new StringBuilder(length + 64 + length2 + 27 + strValueOf2.length() + 11 + strValueOf3.length() + 1);
        c.A(sb, "LegacyKmsEnvelopeAead Parameters (kekUri: ", str, ", dekParsingStrategy: ", strValueOf);
        c.A(sb, ", dekParametersForNewKeys: ", strValueOf2, ", variant: ", strValueOf3);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zza != zzhgy.zzb;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final zzhgy zzc() {
        return this.zza;
    }

    public final zzhel zzd() {
        return this.zzd;
    }
}
