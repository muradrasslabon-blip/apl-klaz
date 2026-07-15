package ebk.ui.msgbox.messages.entities.view;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends k {
    public final h a;

    public i(h hVar) {
        this.a = hVar;
    }

    @Override // ebk.ui.msgbox.messages.entities.view.k
    public final String a() {
        return "rating_message";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.a.equals(((i) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + 27656507;
    }

    public final String toString() {
        return "RatingMessage(id=rating_message, variant=" + this.a + ")";
    }
}
