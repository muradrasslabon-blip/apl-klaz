package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import com.braze.l1;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhon extends zzhoq {
    private final int zza;
    private final int zzb;
    private final zzhom zzc;
    private final zzhol zzd;

    public /* synthetic */ zzhon(int i, int i2, zzhom zzhomVar, zzhol zzholVar, byte[] bArr) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = zzhomVar;
        this.zzd = zzholVar;
    }

    public static zzhok zzb() {
        return new zzhok(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhon)) {
            return false;
        }
        zzhon zzhonVar = (zzhon) obj;
        return zzhonVar.zza == this.zza && zzhonVar.zze() == zze() && zzhonVar.zzc == this.zzc && zzhonVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzhon.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc, this.zzd);
    }

    public final String toString() {
        zzhol zzholVar = this.zzd;
        String strValueOf = String.valueOf(this.zzc);
        String strValueOf2 = String.valueOf(zzholVar);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int i = this.zzb;
        int length3 = String.valueOf(i).length();
        int i2 = this.zza;
        StringBuilder sb = new StringBuilder(length + 38 + length2 + 2 + length3 + 16 + String.valueOf(i2).length() + 10);
        c.A(sb, "HMAC Parameters (variant: ", strValueOf, ", hashType: ", strValueOf2);
        c.x(sb, ", ", i, "-byte tags, and ", i2);
        sb.append("-byte key)");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zzc != zzhom.zzd;
    }

    public final int zzc() {
        return this.zza;
    }

    public final int zzd() {
        return this.zzb;
    }

    public final int zze() {
        zzhom zzhomVar = this.zzc;
        if (zzhomVar == zzhom.zzd) {
            return this.zzb;
        }
        if (zzhomVar == zzhom.zza || zzhomVar == zzhom.zzb || zzhomVar == zzhom.zzc) {
            return this.zzb + 5;
        }
        l1.a("Unknown variant");
        return 0;
    }

    public final zzhom zzf() {
        return this.zzc;
    }

    public final zzhol zzg() {
        return this.zzd;
    }
}
