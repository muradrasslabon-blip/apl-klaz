package coil3.compose;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements h {
    public final androidx.compose.ui.graphics.painter.c a;
    public final coil3.request.p b;

    public g(androidx.compose.ui.graphics.painter.c cVar, coil3.request.p pVar) {
        this.a = cVar;
        this.b = pVar;
    }

    @Override // coil3.compose.h
    public final androidx.compose.ui.graphics.painter.c a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.a.equals(gVar.a) && this.b.equals(gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(painter=" + this.a + ", result=" + this.b + ")";
    }
}
