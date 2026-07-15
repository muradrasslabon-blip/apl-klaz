package ebk.ui.msgbox.payment.composables;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final String a;
    public final ebk.ui.msgbox.messages.entities.chatbox_ai.b b;

    public c(String str, ebk.ui.msgbox.messages.entities.chatbox_ai.b bVar) {
        str.getClass();
        bVar.getClass();
        this.a = str;
        this.b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.n.d(this.a, cVar.a) && this.b == cVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ChatboxAIMessageViewState(text=" + this.a + ", type=" + this.b + ")";
    }
}
