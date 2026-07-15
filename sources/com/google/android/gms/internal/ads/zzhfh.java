package com.google.android.gms.internal.ads;

import androidx.camera.camera2.adapter.b0;
import com.adyen.checkout.components.core.internal.data.model.i;
import com.google.android.exoplayer2.metadata.icy.b;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhfh extends zzhel {
    private final int zza;
    private final int zzb;
    private final int zzc = 16;
    private final zzhfg zzd;

    public /* synthetic */ zzhfh(int i, int i2, int i3, zzhfg zzhfgVar, byte[] bArr) {
        this.zza = i;
        this.zzb = i2;
        this.zzd = zzhfgVar;
    }

    public static zzhff zzb() {
        return new zzhff(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhfh)) {
            return false;
        }
        zzhfh zzhfhVar = (zzhfh) obj;
        return zzhfhVar.zza == this.zza && zzhfhVar.zzb == this.zzb && zzhfhVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzhfh.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), 16, this.zzd);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzd);
        int length = strValueOf.length();
        int i = this.zzb;
        int length2 = String.valueOf(i).length();
        int length3 = String.valueOf(16).length();
        int i2 = this.zza;
        StringBuilder sb = new StringBuilder(b0.r(b.d(length, 30, length2, 10, length3), 15, String.valueOf(i2).length(), 10));
        i.A(sb, "AesEax Parameters (variant: ", strValueOf, ", ", i);
        return b.o(sb, "-byte IV, 16-byte tag, and ", i2, "-byte key)");
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zzd != zzhfg.zzc;
    }

    public final int zzc() {
        return this.zza;
    }

    public final int zzd() {
        return this.zzb;
    }

    public final zzhfg zze() {
        return this.zzd;
    }
}
