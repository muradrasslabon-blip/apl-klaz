package androidx.compose.foundation.shape;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements a {
    public final float a;

    public b(float f) {
        this.a = f;
    }

    @Override // androidx.compose.foundation.shape.a
    public final float a(long j, androidx.compose.ui.unit.c cVar) {
        return cVar.B0(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && androidx.compose.ui.unit.f.b(this.a, ((b) obj).a);
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return g1.l(this.a, ".dp)", new StringBuilder("CornerSize(size = "));
    }
}
