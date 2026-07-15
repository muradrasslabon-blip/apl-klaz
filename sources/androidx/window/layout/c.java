package androidx.window.layout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final androidx.window.core.b a;
    public final b b;
    public final b c;

    public c(androidx.window.core.b bVar, b bVar2, b bVar3) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        if (bVar.b() == 0 && bVar.a() == 0) {
            com.google.gson.internal.b.n("Bounds must be non zero");
            throw null;
        }
        if (bVar.a == 0 || bVar.b == 0) {
            return;
        }
        com.google.gson.internal.b.n("Bounding rectangle must start at the top or left window edge for folding features");
        throw null;
    }

    public final boolean a() {
        b bVar = b.i;
        b bVar2 = this.b;
        return bVar2 == bVar || (bVar2 == b.h && this.c == b.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (c.class.equals(obj != null ? obj.getClass() : null)) {
            obj.getClass();
            c cVar = (c) obj;
            return this.a.equals(cVar.a) && this.b == cVar.b && this.c == cVar.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return c.class.getSimpleName() + " { " + this.a + ", type=" + this.b + ", state=" + this.c + " }";
    }
}
