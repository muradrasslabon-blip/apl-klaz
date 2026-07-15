package ebk.ui.msgbox.payment.composables.model;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final String a;
    public final boolean b;

    public b(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }

    public static b a(b bVar) {
        String str = bVar.a;
        str.getClass();
        return new b(str, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return n.d(this.a, bVar.a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.room.coroutines.f.n("PaymentMessageViewDescriptionState(text=", this.a, ", hasInfoIcon=", this.b, ")");
    }
}
