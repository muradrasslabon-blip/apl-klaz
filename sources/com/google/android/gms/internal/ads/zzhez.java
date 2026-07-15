package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhez extends zzhel {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final zzhey zze;
    private final zzhex zzf;

    public /* synthetic */ zzhez(int i, int i2, int i3, int i4, zzhey zzheyVar, zzhex zzhexVar, byte[] bArr) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = i4;
        this.zze = zzheyVar;
        this.zzf = zzhexVar;
    }

    public static zzhew zzb() {
        return new zzhew(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhez)) {
            return false;
        }
        zzhez zzhezVar = (zzhez) obj;
        return zzhezVar.zza == this.zza && zzhezVar.zzb == this.zzb && zzhezVar.zzc == this.zzc && zzhezVar.zzd == this.zzd && zzhezVar.zze == this.zze && zzhezVar.zzf == this.zzf;
    }

    public final int hashCode() {
        return Objects.hash(zzhez.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), this.zze, this.zzf);
    }

    public final String toString() {
        zzhex zzhexVar = this.zzf;
        String strValueOf = String.valueOf(this.zze);
        String strValueOf2 = String.valueOf(zzhexVar);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int i = this.zzc;
        int length3 = String.valueOf(i).length();
        int i2 = this.zzd;
        int length4 = String.valueOf(i2).length();
        int i3 = this.zza;
        int length5 = String.valueOf(i3).length();
        int i4 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 48 + length2 + 2 + length3 + 14 + length4 + 16 + length5 + 19 + String.valueOf(i4).length() + 15);
        c.A(sb, "AesCtrHmacAead Parameters (variant: ", strValueOf, ", hashType: ", strValueOf2);
        c.x(sb, ", ", i, "-byte IV, and ", i2);
        c.x(sb, "-byte tags, and ", i3, "-byte AES key, and ", i4);
        sb.append("-byte HMAC key)");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zze != zzhey.zzc;
    }

    public final int zzc() {
        return this.zza;
    }

    public final int zzd() {
        return this.zzb;
    }

    public final int zze() {
        return this.zzd;
    }

    public final int zzf() {
        return this.zzc;
    }

    public final zzhey zzg() {
        return this.zze;
    }

    public final zzhex zzh() {
        return this.zzf;
    }
}
