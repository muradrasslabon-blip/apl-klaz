package com.google.android.gms.internal.ads;

import com.adyen.checkout.components.core.internal.data.model.i;
import com.braze.l1;
import com.google.android.exoplayer2.metadata.icy.b;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhnz extends zzhoq {
    private final int zza;
    private final int zzb;
    private final zzhny zzc;

    public /* synthetic */ zzhnz(int i, int i2, zzhny zzhnyVar, byte[] bArr) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = zzhnyVar;
    }

    public static zzhnx zzb() {
        return new zzhnx(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhnz)) {
            return false;
        }
        zzhnz zzhnzVar = (zzhnz) obj;
        return zzhnzVar.zza == this.zza && zzhnzVar.zze() == zze() && zzhnzVar.zzc == this.zzc;
    }

    public final int hashCode() {
        return Objects.hash(zzhnz.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzc);
        int length = strValueOf.length();
        int i = this.zzb;
        int length2 = String.valueOf(i).length();
        int i2 = this.zza;
        StringBuilder sb = new StringBuilder(b.d(length, 32, length2, 16, String.valueOf(i2).length()) + 10);
        i.A(sb, "AES-CMAC Parameters (variant: ", strValueOf, ", ", i);
        return b.o(sb, "-byte tags, and ", i2, "-byte key)");
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zzc != zzhny.zzd;
    }

    public final int zzc() {
        return this.zza;
    }

    public final int zzd() {
        return this.zzb;
    }

    public final int zze() {
        zzhny zzhnyVar = this.zzc;
        if (zzhnyVar == zzhny.zzd) {
            return this.zzb;
        }
        if (zzhnyVar == zzhny.zza || zzhnyVar == zzhny.zzb || zzhnyVar == zzhny.zzc) {
            return this.zzb + 5;
        }
        l1.a("Unknown variant");
        return 0;
    }

    public final zzhny zzf() {
        return this.zzc;
    }
}
