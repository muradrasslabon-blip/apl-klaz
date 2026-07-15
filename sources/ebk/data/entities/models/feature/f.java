package ebk.data.entities.models.feature;

import java.util.List;
import kotlin.collections.g0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f {
    public static final e Companion = new e();
    public static final kotlin.h[] c;
    public final List a;
    public final List b;

    static {
        kotlin.k kVar = kotlin.k.PUBLICATION;
        c = new kotlin.h[]{kotlin.j.e(kVar, new ebk.data.entities.models.contact.p(8)), kotlin.j.e(kVar, new ebk.data.entities.models.contact.p(9))};
    }

    public /* synthetic */ f(int i, List list, List list2) {
        int i2 = i & 1;
        g0 g0Var = g0.a;
        if (i2 == 0) {
            this.a = g0Var;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = g0Var;
        } else {
            this.b = list2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.n.d(this.a, fVar.a) && kotlin.jvm.internal.n.d(this.b, fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ActivateFeaturesResultWrapper(activatedFeatures=" + this.a + ", payableFeatures=" + this.b + ")";
    }

    public f(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.a = list;
        this.b = list2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ f(List list, int i) {
        int i2 = i & 1;
        g0 g0Var = g0.a;
        this(i2 != 0 ? g0Var : list, g0Var);
    }
}
