package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhnl {
    private final Class zza;
    private final zziam zzb;

    public /* synthetic */ zzhnl(Class cls, zziam zziamVar, byte[] bArr) {
        this.zza = cls;
        this.zzb = zziamVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhnl)) {
            return false;
        }
        zzhnl zzhnlVar = (zzhnl) obj;
        return zzhnlVar.zza.equals(this.zza) && zzhnlVar.zzb.equals(this.zzb);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb);
    }

    public final String toString() {
        zziam zziamVar = this.zzb;
        String simpleName = this.zza.getSimpleName();
        String strValueOf = String.valueOf(zziamVar);
        return c.k(new StringBuilder(simpleName.length() + 21 + strValueOf.length()), simpleName, ", object identifier: ", strValueOf);
    }
}
