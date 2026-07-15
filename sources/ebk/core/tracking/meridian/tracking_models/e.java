package ebk.core.tracking.meridian.tracking_models;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements h {
    public final String a;
    public final Map b;
    public final Map c;

    public e(Map map, String str, Map map2) {
        this.a = str;
        this.b = map;
        this.c = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a.equals(eVar.a) && this.b.equals(eVar.b) && this.c.equals(eVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + androidx.appcompat.app.s.f(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return "L3Category(categoryId=" + this.a + ", attributes=" + this.b + ", localizedAttributes=" + this.c + ")";
    }
}
