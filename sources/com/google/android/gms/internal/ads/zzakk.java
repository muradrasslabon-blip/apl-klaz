package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import com.google.android.exoplayer2.metadata.icy.b;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzakk {
    public final int zza;
    public final int zzb;
    public final float zzc;

    private zzakk(int i, int i2, float f) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = f;
    }

    public static /* synthetic */ zzakk zza(int i) {
        int i2 = i >> 13;
        if (i2 == 0) {
            return null;
        }
        return new zzakk(i2, (i >> 10) & 7, ((i & 511) * ((i & 512) != 0 ? -1 : 1)) / 10.0f);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzakk)) {
            return false;
        }
        zzakk zzakkVar = (zzakk) obj;
        return this.zza == zzakkVar.zza && this.zzb == zzakkVar.zzb && Float.compare(this.zzc, zzakkVar.zzc) == 0;
    }

    public final int hashCode() {
        int i = this.zza;
        float f = this.zzc;
        return Float.hashCode(f) + (((i * 31) + this.zzb) * 31);
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        int i2 = this.zzb;
        int length2 = String.valueOf(i2).length();
        float f = this.zzc;
        StringBuilder sb = new StringBuilder(b.d(length, 28, length2, 7, String.valueOf(f).length()) + 1);
        c.x(sb, "GainField{name=", i, ", originator=", i2);
        sb.append(", gain=");
        sb.append(f);
        sb.append("}");
        return sb.toString();
    }
}
