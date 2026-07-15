package com.google.android.gms.internal.ads;

import com.adyen.checkout.components.core.internal.data.model.i;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhfz extends zzhel {
    private final int zza;
    private final zzhfy zzb;

    public /* synthetic */ zzhfz(int i, zzhfy zzhfyVar, byte[] bArr) {
        this.zza = i;
        this.zzb = zzhfyVar;
    }

    public static zzhfx zzb() {
        return new zzhfx(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhfz)) {
            return false;
        }
        zzhfz zzhfzVar = (zzhfz) obj;
        return zzhfzVar.zza == this.zza && zzhfzVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(zzhfz.class, Integer.valueOf(this.zza), this.zzb);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzb);
        int length = strValueOf.length();
        int i = this.zza;
        StringBuilder sb = new StringBuilder(length + 33 + String.valueOf(i).length() + 10);
        i.A(sb, "AesGcmSiv Parameters (variant: ", strValueOf, ", ", i);
        sb.append("-byte key)");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zzb != zzhfy.zzc;
    }

    public final int zzc() {
        return this.zza;
    }

    public final zzhfy zzd() {
        return this.zzb;
    }
}
