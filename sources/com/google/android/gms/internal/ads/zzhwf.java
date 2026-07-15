package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import com.adyen.checkout.components.core.internal.data.model.i;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhwf extends zzhxb {
    public static final BigInteger zza = BigInteger.valueOf(65537);
    private final int zzb;
    private final BigInteger zzc;
    private final zzhwe zzd;
    private final zzhwd zze;

    public /* synthetic */ zzhwf(int i, BigInteger bigInteger, zzhwe zzhweVar, zzhwd zzhwdVar, byte[] bArr) {
        this.zzb = i;
        this.zzc = bigInteger;
        this.zzd = zzhweVar;
        this.zze = zzhwdVar;
    }

    public static zzhwc zzb() {
        return new zzhwc(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhwf)) {
            return false;
        }
        zzhwf zzhwfVar = (zzhwf) obj;
        return zzhwfVar.zzb == this.zzb && Objects.equals(zzhwfVar.zzc, this.zzc) && zzhwfVar.zzd == this.zzd && zzhwfVar.zze == this.zze;
    }

    public final int hashCode() {
        return Objects.hash(zzhwf.class, Integer.valueOf(this.zzb), this.zzc, this.zzd, this.zze);
    }

    public final String toString() {
        BigInteger bigInteger = this.zzc;
        zzhwd zzhwdVar = this.zze;
        String strValueOf = String.valueOf(this.zzd);
        String strValueOf2 = String.valueOf(zzhwdVar);
        String strValueOf3 = String.valueOf(bigInteger);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int length3 = strValueOf3.length();
        int i = this.zzb;
        StringBuilder sb = new StringBuilder(length + 47 + length2 + 18 + length3 + 6 + String.valueOf(i).length() + 13);
        c.A(sb, "RSA SSA PKCS1 Parameters (variant: ", strValueOf, ", hashType: ", strValueOf2);
        i.A(sb, ", publicExponent: ", strValueOf3, ", and ", i);
        sb.append("-bit modulus)");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zzd != zzhwe.zzd;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final BigInteger zzd() {
        return this.zzc;
    }

    public final zzhwe zze() {
        return this.zzd;
    }

    public final zzhwd zzf() {
        return this.zze;
    }
}
