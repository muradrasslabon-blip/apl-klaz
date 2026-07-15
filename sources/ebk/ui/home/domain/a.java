package ebk.ui.home.domain;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements g {
    public final int a;
    public final h b;

    public a(int i) {
        h hVar = h.UNKNOWN;
        hVar.getClass();
        this.a = i;
        this.b = hVar;
    }

    @Override // ebk.ui.home.domain.g
    public final boolean a() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Group(maxItems=" + this.a + ", ratio=" + this.b + ")";
    }
}
