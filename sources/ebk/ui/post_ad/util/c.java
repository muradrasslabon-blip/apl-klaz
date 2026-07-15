package ebk.ui.post_ad.util;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends f {
    public final List b;
    public final Exception c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(List list, Exception exc) {
        super(list);
        list.getClass();
        this.b = list;
        this.c = exc;
    }

    @Override // ebk.ui.post_ad.util.f
    public final List a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.n.d(this.b, cVar.b) && this.c.equals(cVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Failure(items=" + this.b + ", error=" + this.c + ")";
    }
}
