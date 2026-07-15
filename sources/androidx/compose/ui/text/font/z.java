package androidx.compose.ui.text.font;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class z {
    public final int a;
    public final s b;
    public final r c;

    public z(int i, s sVar, r rVar) {
        this.a = i;
        this.b = sVar;
        this.c = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.a == zVar.a && kotlin.jvm.internal.n.d(this.b, zVar.b) && this.c.equals(zVar.c);
    }

    public final int hashCode() {
        return this.c.a.hashCode() + androidx.appcompat.app.s.c(0, androidx.appcompat.app.s.c(0, ((this.a * 31) + this.b.a) * 31, 31), 31);
    }

    public final String toString() {
        return "ResourceFont(resId=" + this.a + ", weight=" + this.b + ", style=" + ((Object) "Normal") + ", loadingStrategy=Blocking)";
    }
}
