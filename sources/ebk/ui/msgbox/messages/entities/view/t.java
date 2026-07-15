package ebk.ui.msgbox.messages.entities.view;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class t {
    public final String a;
    public final boolean b;
    public final boolean c;

    public t(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.a.equals(tVar.a) && this.b == tVar.b && this.c == tVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + androidx.appcompat.app.s.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.appcompat.app.s.y(com.adyen.checkout.components.core.internal.data.model.i.l("SellerActionsState(reserveAdActionText=", this.a, ", isReserveActionLoading=", this.b, ", isDeleteActionLoading="), this.c, ")");
    }
}
