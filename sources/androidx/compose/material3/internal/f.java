package androidx.compose.material3.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements d1 {
    public final androidx.compose.ui.i a;
    public final androidx.compose.ui.i b;
    public final int c;

    public f(androidx.compose.ui.i iVar, androidx.compose.ui.i iVar2, int i) {
        this.a = iVar;
        this.b = iVar2;
        this.c = i;
    }

    @Override // androidx.compose.material3.internal.d1
    public final int a(androidx.compose.ui.unit.k kVar, long j, int i) {
        int iA = this.b.a(0, kVar.b());
        return kVar.b + iA + (-this.a.a(0, i)) + this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a.equals(fVar.a) && this.b.equals(fVar.b) && this.c == fVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + androidx.appcompat.app.s.b(this.b.a, Float.hashCode(this.a.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vertical(menuAlignment=");
        sb.append(this.a);
        sb.append(", anchorAlignment=");
        sb.append(this.b);
        sb.append(", offset=");
        return androidx.appcompat.app.s.u(sb, this.c, ')');
    }
}
