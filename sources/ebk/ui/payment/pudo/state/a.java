package ebk.ui.payment.pudo.state;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final String a;
    public final androidx.compose.ui.text.h b;
    public final String c;

    public a(String str, androidx.compose.ui.text.h hVar, String str2) {
        str.getClass();
        this.a = str;
        this.b = hVar;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.n.d(this.a, aVar.a) && this.b.equals(aVar.b) && this.c.equals(aVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AddressSuggestionUiModel(id=");
        sb.append(this.a);
        sb.append(", displayText=");
        sb.append((Object) this.b);
        sb.append(", subtitle=");
        return b0.d(this.c, ")", sb);
    }
}
