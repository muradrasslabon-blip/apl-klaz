package com.google.maps.android.compose;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {
    public final y0 a;
    public final float b;
    public final float c;

    public t0() {
        y0 y0Var = y0.NORMAL;
        y0Var.getClass();
        this.a = y0Var;
        this.b = 21.0f;
        this.c = 3.0f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.a == t0Var.a && this.b == t0Var.b && this.c == t0Var.c;
    }

    public final int hashCode() {
        Boolean bool = Boolean.FALSE;
        return Objects.hash(bool, bool, bool, bool, null, null, this.a, Float.valueOf(this.b), Float.valueOf(this.c));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapProperties(isBuildingEnabled=false, isIndoorEnabled=false, isMyLocationEnabled=false, isTrafficEnabled=false, latLngBoundsForCameraTarget=null, mapStyleOptions=null, mapType=");
        sb.append(this.a);
        sb.append(", maxZoomPreference=");
        sb.append(this.b);
        sb.append(", minZoomPreference=");
        return androidx.appcompat.app.s.t(sb, this.c, ')');
    }
}
