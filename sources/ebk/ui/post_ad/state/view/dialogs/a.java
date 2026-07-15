package ebk.ui.post_ad.state.view.dialogs;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final String a;
    public final Integer b;
    public final ebk.ui.pnp.pro_package.compose.f c;

    public a(String str, Integer num, ebk.ui.pnp.pro_package.compose.f fVar) {
        str.getClass();
        this.a = str;
        this.b = num;
        this.c = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return kotlin.jvm.internal.n.d(this.a, aVar.a) && this.b.equals(aVar.b) && this.c == aVar.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "InsertionFeeDialogViewState(message=" + this.a + ", helpTitle=" + this.b + ", onHelpClicked=" + this.c + ")";
    }
}
