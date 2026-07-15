package com.google.android.gms.internal.ads;

import androidx.camera.camera2.adapter.b0;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzakl implements zzao {
    public final float zza;
    public final zzakk zzb;
    public final zzakk zzc;

    private zzakl(float f, zzakk zzakkVar, zzakk zzakkVar2) {
        this.zza = f;
        this.zzb = zzakkVar;
        this.zzc = zzakkVar2;
    }

    public static zzakl zzb(float f, int i, int i2) {
        zzakk zzakkVarZza = zzakk.zza(i);
        zzakk zzakkVarZza2 = zzakk.zza(i2);
        if (f <= BitmapDescriptorFactory.HUE_RED && zzakkVarZza == null && zzakkVarZza2 == null) {
            return null;
        }
        return new zzakl(f, zzakkVarZza, zzakkVarZza2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzakl)) {
            return false;
        }
        zzakl zzaklVar = (zzakl) obj;
        return Float.compare(this.zza, zzaklVar.zza) == 0 && Objects.equals(this.zzb, zzaklVar.zzb) && Objects.equals(this.zzc, zzaklVar.zzc);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.zza) * 31;
        zzakk zzakkVar = this.zzb;
        int iHashCode2 = (iHashCode + (zzakkVar != null ? zzakkVar.hashCode() : 0)) * 31;
        zzakk zzakkVar2 = this.zzc;
        return iHashCode2 + (zzakkVar2 != null ? zzakkVar2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzb);
        String strValueOf2 = String.valueOf(this.zzc);
        float f = this.zza;
        int length = String.valueOf(f).length();
        StringBuilder sb = new StringBuilder(length + 37 + strValueOf.length() + 10 + strValueOf2.length());
        sb.append("ReplayGain Xing/Info: peak=");
        sb.append(f);
        sb.append(", field 1=");
        sb.append(strValueOf);
        return b0.d(", field 2=", strValueOf2, sb);
    }
}
