package androidx.compose.foundation.layout;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g2 implements e2 {
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public g2(float f, float f2, float f3, float f4) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        if (!((f >= BitmapDescriptorFactory.HUE_RED) & (f2 >= BitmapDescriptorFactory.HUE_RED) & (f3 >= BitmapDescriptorFactory.HUE_RED)) || !(f4 >= BitmapDescriptorFactory.HUE_RED)) {
            androidx.compose.foundation.layout.internal.a.a("Padding must be non-negative");
        }
    }

    @Override // androidx.compose.foundation.layout.e2
    public final float a() {
        return this.e;
    }

    @Override // androidx.compose.foundation.layout.e2
    public final float b(androidx.compose.ui.unit.m mVar) {
        return mVar == androidx.compose.ui.unit.m.Ltr ? this.b : this.d;
    }

    @Override // androidx.compose.foundation.layout.e2
    public final float c(androidx.compose.ui.unit.m mVar) {
        return mVar == androidx.compose.ui.unit.m.Ltr ? this.d : this.b;
    }

    @Override // androidx.compose.foundation.layout.e2
    public final float d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g2)) {
            return false;
        }
        g2 g2Var = (g2) obj;
        return androidx.compose.ui.unit.f.b(this.b, g2Var.b) && androidx.compose.ui.unit.f.b(this.c, g2Var.c) && androidx.compose.ui.unit.f.b(this.d, g2Var.d) && androidx.compose.ui.unit.f.b(this.e, g2Var.e);
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + androidx.appcompat.app.s.b(this.d, androidx.appcompat.app.s.b(this.c, Float.hashCode(this.b) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) androidx.compose.ui.unit.f.c(this.b)) + ", top=" + ((Object) androidx.compose.ui.unit.f.c(this.c)) + ", end=" + ((Object) androidx.compose.ui.unit.f.c(this.d)) + ", bottom=" + ((Object) androidx.compose.ui.unit.f.c(this.e)) + ')';
    }
}
