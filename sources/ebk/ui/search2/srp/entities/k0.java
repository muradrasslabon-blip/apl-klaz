package ebk.ui.search2.srp.entities;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 extends ebk.ui.msgbox.messages.entities.view.q {
    public final ArrayList b;

    public k0(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k0) && this.b.equals(((k0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ClickableOptions(selectedItems=" + this.b + ")";
    }
}
