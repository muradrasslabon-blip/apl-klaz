package ebk.ui.user_profile.contact.vm;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements i {
    public final String a;
    public final double b;
    public final double c;

    public e(String str, double d, double d2) {
        str.getClass();
        this.a = str;
        this.b = d;
        this.c = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return n.d(this.a, eVar.a) && Double.compare(this.b, eVar.b) == 0 && Double.compare(this.c, eVar.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + androidx.compose.material.c.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "OpenMap(title=" + this.a + ", lat=" + this.b + ", lng=" + this.c + ")";
    }
}
