package ebk.ui.msgbox.messages.entities.view;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final r e;

    public s(int i, boolean z, boolean z2, boolean z3, r rVar) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.a == sVar.a && this.b == sVar.b && this.c == sVar.c && this.d == sVar.d && kotlin.jvm.internal.n.d(this.e, sVar.e);
    }

    public final int hashCode() {
        int iE = androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        r rVar = this.e;
        return iE + (rVar == null ? 0 : rVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MessagesBottomBarViewState(pickedAttachmentsCount=");
        sb.append(this.a);
        sb.append(", areAttachmentsEnabled=");
        sb.append(this.b);
        sb.append(", showBuyerActions=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sb, this.c, ", showBuyNow=", this.d, ", ratingBannerViewState=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
