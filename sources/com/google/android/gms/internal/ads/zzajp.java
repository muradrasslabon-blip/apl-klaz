package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzajp {
    public final long zza;
    public final long zzb;
    public final int zzc;

    public zzajp(long j, long j2, int i) {
        zzgsw.zza(j < j2);
        this.zza = j;
        this.zzb = j2;
        this.zzc = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajp.class == obj.getClass()) {
            zzajp zzajpVar = (zzajp) obj;
            if (this.zza == zzajpVar.zza && this.zzb == zzajpVar.zzb && this.zzc == zzajpVar.zzc) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.zza), Long.valueOf(this.zzb), Integer.valueOf(this.zzc));
    }

    public final String toString() {
        long j = this.zza;
        long j2 = this.zzb;
        int i = this.zzc;
        String str = zzfk.zza;
        Locale locale = Locale.US;
        StringBuilder sbM = c.m("Segment: startTimeMs=", ", endTimeMs=", j);
        sbM.append(j2);
        sbM.append(", speedDivisor=");
        sbM.append(i);
        return sbM.toString();
    }
}
