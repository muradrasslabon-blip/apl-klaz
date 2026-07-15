package ebk.ui.search2.srp.entities;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class s0 extends ebk.ui.msgbox.messages.entities.view.q {
    public final v0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(v0 v0Var) {
        super(true);
        v0Var.getClass();
        this.b = v0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s0) && this.b == ((s0) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ShippingCarrierType(selectedShippingCarrierType=" + this.b + ")";
    }
}
