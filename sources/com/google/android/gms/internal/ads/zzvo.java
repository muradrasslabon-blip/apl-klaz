package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.camera.camera2.adapter.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzvo {
    public final String zza;
    public final boolean zzb;
    public final boolean zzc;

    public zzvo(String str, boolean z, boolean z2) {
        this.zza = str;
        this.zzb = z;
        this.zzc = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == zzvo.class) {
            zzvo zzvoVar = (zzvo) obj;
            if (TextUtils.equals(this.zza, zzvoVar.zza) && this.zzb == zzvoVar.zzb && this.zzc == zzvoVar.zzc) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return b0.q(this.zza.hashCode() + 31, 31, true != this.zzb ? 1237 : 1231, 31) + (true != this.zzc ? 1237 : 1231);
    }
}
