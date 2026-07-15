package coil3.compose;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements h {
    public final androidx.compose.ui.graphics.painter.c a;

    public f(androidx.compose.ui.graphics.painter.c cVar) {
        this.a = cVar;
    }

    @Override // coil3.compose.h
    public final androidx.compose.ui.graphics.painter.c a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && kotlin.jvm.internal.n.d(this.a, ((f) obj).a);
    }

    public final int hashCode() {
        androidx.compose.ui.graphics.painter.c cVar = this.a;
        if (cVar == null) {
            return 0;
        }
        return cVar.hashCode();
    }

    public final String toString() {
        return "Loading(painter=" + this.a + ")";
    }
}
