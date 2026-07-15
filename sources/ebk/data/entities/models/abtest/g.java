package ebk.data.entities.models.abtest;

import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g {
    public static final f Companion = new f();
    public final String a;
    public final String b;

    public /* synthetic */ g(int i, String str, String str2) {
        if (3 != (i & 3)) {
            z0.j(i, 3, e.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public static g a(g gVar, String str) {
        String str2 = gVar.a;
        str2.getClass();
        str.getClass();
        return new g(str2, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return n.d(this.a, gVar.a) && n.d(this.b, gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.material.c.i("TestVariation(groupKey=", this.a, ", groupDescription=", this.b, ")");
    }

    public g(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }
}
