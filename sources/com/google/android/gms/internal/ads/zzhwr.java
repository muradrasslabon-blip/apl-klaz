package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import com.adyen.checkout.components.core.internal.data.model.i;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhwr extends zzhxb {
    public static final BigInteger zza = BigInteger.valueOf(65537);
    private final int zzb;
    private final BigInteger zzc;
    private final zzhwq zzd;
    private final zzhwp zze;
    private final zzhwp zzf;
    private final int zzg;

    public /* synthetic */ zzhwr(int i, BigInteger bigInteger, zzhwq zzhwqVar, zzhwp zzhwpVar, zzhwp zzhwpVar2, int i2, byte[] bArr) {
        this.zzb = i;
        this.zzc = bigInteger;
        this.zzd = zzhwqVar;
        this.zze = zzhwpVar;
        this.zzf = zzhwpVar2;
        this.zzg = i2;
    }

    public static zzhwo zzb() {
        return new zzhwo(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhwr)) {
            return false;
        }
        zzhwr zzhwrVar = (zzhwr) obj;
        return zzhwrVar.zzb == this.zzb && Objects.equals(zzhwrVar.zzc, this.zzc) && zzhwrVar.zzd == this.zzd && zzhwrVar.zze == this.zze && zzhwrVar.zzf == this.zzf && zzhwrVar.zzg == this.zzg;
    }

    public final int hashCode() {
        return Objects.hash(zzhwr.class, Integer.valueOf(this.zzb), this.zzc, this.zzd, this.zze, this.zzf, Integer.valueOf(this.zzg));
    }

    public final String toString() {
        BigInteger bigInteger = this.zzc;
        zzhwp zzhwpVar = this.zzf;
        zzhwp zzhwpVar2 = this.zze;
        String strValueOf = String.valueOf(this.zzd);
        String strValueOf2 = String.valueOf(zzhwpVar2);
        String strValueOf3 = String.valueOf(zzhwpVar);
        String strValueOf4 = String.valueOf(bigInteger);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int length3 = strValueOf3.length();
        int i = this.zzg;
        int length4 = String.valueOf(i).length();
        int length5 = strValueOf4.length();
        int i2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 55 + length2 + 17 + length3 + 19 + length4 + 18 + length5 + 6 + String.valueOf(i2).length() + 13);
        c.A(sb, "RSA SSA PSS Parameters (variant: ", strValueOf, ", signature hashType: ", strValueOf2);
        i.A(sb, ", mgf1 hashType: ", strValueOf3, ", saltLengthBytes: ", i);
        i.A(sb, ", publicExponent: ", strValueOf4, ", and ", i2);
        sb.append("-bit modulus)");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zzd != zzhwq.zzd;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final BigInteger zzd() {
        return this.zzc;
    }

    public final zzhwq zze() {
        return this.zzd;
    }

    public final zzhwp zzf() {
        return this.zze;
    }

    public final zzhwp zzg() {
        return this.zzf;
    }

    public final int zzh() {
        return this.zzg;
    }
}
