package ebk.ui.post_ad.state;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public final kotlinx.collections.immutable.b a;
    public final String b;

    public e(String str, kotlinx.collections.immutable.b bVar) {
        bVar.getClass();
        this.a = bVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return n.d(this.a, eVar.a) && n.d(this.b, eVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ShippingOptionsSelectViewState(selectedShippingOptions=" + this.a + ", errorText=" + this.b + ")";
    }
}
