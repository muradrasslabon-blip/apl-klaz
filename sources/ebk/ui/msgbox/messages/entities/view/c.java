package ebk.ui.msgbox.messages.entities.view;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k {
    public final String a;
    public final ebk.ui.msgbox.payment.composables.model.e b;

    public c(String str, ebk.ui.msgbox.payment.composables.model.e eVar) {
        str.getClass();
        this.a = str;
        this.b = eVar;
    }

    @Override // ebk.ui.msgbox.messages.entities.view.k
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.n.d(this.a, cVar.a) && this.b.equals(cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PaymentMessage(id=" + this.a + ", paymentMessageViewState=" + this.b + ")";
    }
}
