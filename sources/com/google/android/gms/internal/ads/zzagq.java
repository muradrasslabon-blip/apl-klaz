package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import com.google.android.exoplayer2.metadata.icy.b;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzagq {
    public final zzagt zza;
    public final zzagt zzb;

    public zzagq(zzagt zzagtVar, zzagt zzagtVar2) {
        this.zza = zzagtVar;
        this.zzb = zzagtVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzagq.class == obj.getClass()) {
            zzagq zzagqVar = (zzagq) obj;
            if (this.zza.equals(zzagqVar.zza) && this.zzb.equals(zzagqVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb.hashCode() + (this.zza.hashCode() * 31);
    }

    public final String toString() {
        zzagt zzagtVar = this.zza;
        zzagt zzagtVar2 = this.zzb;
        String string = zzagtVar.toString();
        String strConcat = zzagtVar.equals(zzagtVar2) ? "" : ", ".concat(zzagtVar2.toString());
        return c.l(new StringBuilder(b.e(string.length() + 1, 1, strConcat)), "[", string, strConcat, "]");
    }
}
