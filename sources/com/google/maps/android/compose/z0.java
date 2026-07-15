package com.google.maps.android.compose;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public z0(int i) {
        boolean z = (i & 4) != 0;
        boolean z2 = (i & 8) != 0;
        boolean z3 = (i & 32) != 0;
        boolean z4 = (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0;
        boolean z5 = (i & 512) != 0;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return this.a == z0Var.a && this.b == z0Var.b && this.c == z0Var.c && this.d == z0Var.d && this.e == z0Var.e;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(bool, bool, Boolean.valueOf(this.a), Boolean.valueOf(this.b), bool, Boolean.valueOf(this.c), bool, bool, Boolean.valueOf(this.d), Boolean.valueOf(this.e));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapUiSettings(compassEnabled=true, indoorLevelPickerEnabled=true, mapToolbarEnabled=");
        sb.append(this.a);
        sb.append(", myLocationButtonEnabled=");
        sb.append(this.b);
        sb.append(", rotationGesturesEnabled=true, scrollGesturesEnabled=");
        sb.append(this.c);
        sb.append(", scrollGesturesEnabledDuringRotateOrZoom=true, tiltGesturesEnabled=true, zoomControlsEnabled=");
        sb.append(this.d);
        sb.append(", zoomGesturesEnabled=");
        return androidx.appcompat.app.s.x(sb, this.e, ')');
    }
}
