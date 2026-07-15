package com.google.android.gms.internal.ads;

import androidx.camera.camera2.adapter.b0;
import com.adyen.checkout.components.core.internal.data.model.i;
import com.google.android.exoplayer2.metadata.icy.b;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhfq extends zzhel {
    private final int zza;
    private final int zzb = 12;
    private final int zzc = 16;
    private final zzhfp zzd;

    public /* synthetic */ zzhfq(int i, int i2, int i3, zzhfp zzhfpVar, byte[] bArr) {
        this.zza = i;
        this.zzd = zzhfpVar;
    }

    public static zzhfo zzb() {
        return new zzhfo(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhfq)) {
            return false;
        }
        zzhfq zzhfqVar = (zzhfq) obj;
        return zzhfqVar.zza == this.zza && zzhfqVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzhfq.class, Integer.valueOf(this.zza), 12, 16, this.zzd);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzd);
        int length = strValueOf.length();
        int length2 = String.valueOf(12).length();
        int length3 = String.valueOf(16).length();
        int i = this.zza;
        StringBuilder sb = new StringBuilder(b0.r(b.d(length, 30, length2, 10, length3), 15, String.valueOf(i).length(), 10));
        i.A(sb, "AesGcm Parameters (variant: ", strValueOf, ", 12-byte IV, 16-byte tag, and ", i);
        sb.append("-byte key)");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zzd != zzhfp.zzc;
    }

    public final int zzc() {
        return this.zza;
    }

    public final zzhfp zzd() {
        return this.zzd;
    }
}
