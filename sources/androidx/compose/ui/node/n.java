package androidx.compose.ui.node;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && androidx.compose.ui.unit.f.b(10.0f, 10.0f) && androidx.compose.ui.unit.f.b(40.0f, 40.0f) && androidx.compose.ui.unit.f.b(10.0f, 10.0f) && androidx.compose.ui.unit.f.b(40.0f, 40.0f);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + androidx.appcompat.app.s.b(40.0f, androidx.appcompat.app.s.b(10.0f, androidx.appcompat.app.s.b(40.0f, Float.hashCode(10.0f) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "DpTouchBoundsExpansion(start=" + ((Object) androidx.compose.ui.unit.f.c(10.0f)) + ", top=" + ((Object) androidx.compose.ui.unit.f.c(40.0f)) + ", end=" + ((Object) androidx.compose.ui.unit.f.c(10.0f)) + ", bottom=" + ((Object) androidx.compose.ui.unit.f.c(40.0f)) + ", isLayoutDirectionAware=true)";
    }
}
