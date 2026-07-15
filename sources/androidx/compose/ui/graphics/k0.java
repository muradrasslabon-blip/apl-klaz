package androidx.compose.ui.graphics;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends m0 {
    public final androidx.compose.ui.geometry.c a;

    public k0(androidx.compose.ui.geometry.c cVar) {
        this.a = cVar;
    }

    @Override // androidx.compose.ui.graphics.m0
    public final androidx.compose.ui.geometry.c a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k0) {
            return this.a.equals(((k0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
