package de.kleinanzeigen.imagepicker.imageslider;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class t {
    public final kotlinx.collections.immutable.b a;
    public final boolean b;
    public final float c;

    public t(kotlinx.collections.immutable.b bVar, boolean z, float f) {
        bVar.getClass();
        this.a = bVar;
        this.b = z;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return kotlin.jvm.internal.n.d(this.a, tVar.a) && this.b == tVar.b && androidx.compose.ui.unit.f.b(this.c, tVar.c);
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(this.a.hashCode() * 31, 31, this.b), 31, true);
    }

    public final String toString() {
        String strC = androidx.compose.ui.unit.f.c(this.c);
        StringBuilder sb = new StringBuilder("ImageSliderViewState(images=");
        sb.append(this.a);
        sb.append(", isDeleteIconVisible=");
        sb.append(this.b);
        sb.append(", isSelectionSupported=true, thumbSize=");
        return b0.d(strC, ")", sb);
    }
}
