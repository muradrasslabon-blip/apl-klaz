package coil3.compose;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements h {
    public final androidx.compose.ui.graphics.painter.c a;
    public final coil3.request.d b;

    public e(androidx.compose.ui.graphics.painter.c cVar, coil3.request.d dVar) {
        this.a = cVar;
        this.b = dVar;
    }

    @Override // coil3.compose.h
    public final androidx.compose.ui.graphics.painter.c a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.n.d(this.a, eVar.a) && this.b.equals(eVar.b);
    }

    public final int hashCode() {
        androidx.compose.ui.graphics.painter.c cVar = this.a;
        return this.b.hashCode() + ((cVar == null ? 0 : cVar.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.a + ", result=" + this.b + ")";
    }
}
