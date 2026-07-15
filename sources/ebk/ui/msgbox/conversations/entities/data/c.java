package ebk.ui.msgbox.conversations.entities.data;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements e {
    public final String a;
    public final Throwable b;

    public c(String str, Throwable th) {
        str.getClass();
        this.a = str;
        this.b = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return n.d(this.a, cVar.a) && this.b.equals(cVar.b);
    }

    @Override // ebk.ui.msgbox.conversations.entities.data.e
    public final String getUrl() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NextPageLoadingFailed(url=" + this.a + ", error=" + this.b + ")";
    }
}
