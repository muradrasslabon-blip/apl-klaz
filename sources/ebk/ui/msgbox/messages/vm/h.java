package ebk.ui.msgbox.messages.vm;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends o {
    public final ebk.data.entities.models.messagebox.w a;

    public h(ebk.data.entities.models.messagebox.w wVar) {
        this.a = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.a.equals(((h) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NavigateToPaymentStatus(paymentData=" + this.a + ")";
    }
}
