package ebk.data.entities.models;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class q1 {
    public static final p1 Companion = new p1();
    public static final kotlin.h[] c = {kotlin.j.e(kotlin.k.PUBLICATION, new n1(0)), null};
    public final List a;
    public final int b;

    public /* synthetic */ q1(int i, int i2, List list) {
        this.a = (i & 1) == 0 ? kotlin.collections.g0.a : list;
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return kotlin.jvm.internal.n.d(this.a, q1Var.a) && this.b == q1Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FollowsUserResponse(users=" + this.a + ", total=" + this.b + ")";
    }

    public q1() {
        this.a = kotlin.collections.g0.a;
        this.b = 0;
    }
}
