package ebk.ui.msgbox.messages.state;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final Boolean a;
    public final String b;
    public final String c;
    public final ebk.ui.msgbox.messages.entities.chatbox_ai.a d;

    public a(Boolean bool, String str, String str2, ebk.ui.msgbox.messages.entities.chatbox_ai.a aVar) {
        this.a = bool;
        this.b = str;
        this.c = str2;
        this.d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && n.d(this.b, aVar.b) && n.d(this.c, aVar.c) && this.d == aVar.d;
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ebk.ui.msgbox.messages.entities.chatbox_ai.a aVar = this.d;
        return iHashCode3 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "ChatboxAIModelState(isEnabled=" + this.a + ", suggestedMessage=" + this.b + ", traceId=" + this.c + ", status=" + this.d + ")";
    }

    public /* synthetic */ a(Boolean bool, int i) {
        this((i & 1) != 0 ? null : bool, null, null, null);
    }
}
