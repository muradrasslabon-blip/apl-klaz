package androidx.compose.material;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {
    public final long a = androidx.compose.ui.graphics.w.j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d1) {
            return androidx.compose.ui.graphics.w.c(this.a, ((d1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        int i = androidx.compose.ui.graphics.w.k;
        return Long.hashCode(this.a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) androidx.compose.ui.graphics.w.i(this.a)) + ", rippleAlpha=null)";
    }
}
