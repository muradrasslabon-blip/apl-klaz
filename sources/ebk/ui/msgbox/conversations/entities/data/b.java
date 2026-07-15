package ebk.ui.msgbox.conversations.entities.data;

import androidx.appcompat.app.s;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements e {
    public final String a;

    public b(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && n.d(this.a, ((b) obj).a);
    }

    @Override // ebk.ui.msgbox.conversations.entities.data.e
    public final String getUrl() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return s.s("NextPageAvailable(url=", this.a, ")");
    }
}
