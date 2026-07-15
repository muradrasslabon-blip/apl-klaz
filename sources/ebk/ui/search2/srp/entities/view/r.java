package ebk.ui.search2.srp.entities.view;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r extends s {
    public final boolean b;

    public r(boolean z) {
        super(true);
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && this.b == ((r) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return com.adyen.checkout.components.core.internal.data.model.i.g("ZeroResults(showSearchIsSaved=", ")", this.b);
    }
}
