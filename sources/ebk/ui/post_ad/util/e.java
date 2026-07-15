package ebk.ui.post_ad.util;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends f {
    public final ArrayList b;

    public e(ArrayList arrayList) {
        super(arrayList);
        this.b = arrayList;
    }

    @Override // ebk.ui.post_ad.util.f
    public final List a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.b.equals(((e) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "InProgress(items=" + this.b + ")";
    }
}
