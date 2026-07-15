package ebk.ui.search2.srp.entities;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends ebk.ui.msgbox.messages.entities.view.q {
    public final g b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(g gVar) {
        super(true);
        gVar.getClass();
        this.b = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m0) && this.b == ((m0) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "GlobalShippingType(selectedGlobalShippingType=" + this.b + ")";
    }
}
