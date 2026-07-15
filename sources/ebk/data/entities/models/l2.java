package ebk.data.entities.models;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class l2 {
    public static final k2 Companion = new k2();
    public static final kotlin.h[] f;
    public final p0 a;
    public final p0 b;
    public final p0 c;
    public final List d;
    public final List e;

    static {
        kotlin.k kVar = kotlin.k.PUBLICATION;
        f = new kotlin.h[]{null, null, null, kotlin.j.e(kVar, new n1(7)), kotlin.j.e(kVar, new n1(8))};
    }

    public /* synthetic */ l2(int i, p0 p0Var, p0 p0Var2, p0 p0Var3, List list, List list2) {
        this.a = (i & 1) == 0 ? new p0() : p0Var;
        if ((i & 2) == 0) {
            this.b = new p0();
        } else {
            this.b = p0Var2;
        }
        if ((i & 4) == 0) {
            this.c = new p0();
        } else {
            this.c = p0Var3;
        }
        int i2 = i & 8;
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        if (i2 == 0) {
            this.d = g0Var;
        } else {
            this.d = list;
        }
        if ((i & 16) == 0) {
            this.e = g0Var;
        } else {
            this.e = list2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        return kotlin.jvm.internal.n.d(this.a, l2Var.a) && kotlin.jvm.internal.n.d(this.b, l2Var.b) && kotlin.jvm.internal.n.d(this.c, l2Var.c) && kotlin.jvm.internal.n.d(this.d, l2Var.d) && kotlin.jvm.internal.n.d(this.e, l2Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + androidx.appcompat.app.s.d((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PromotionCommunication(buyNow=");
        sb.append(this.a);
        sb.append(", offer=");
        sb.append(this.b);
        sb.append(", conversation=");
        sb.append(this.c);
        sb.append(", interstitials=");
        sb.append(this.d);
        sb.append(", conversationBanners=");
        return androidx.appcompat.app.s.w(sb, this.e, ")");
    }

    public l2(p0 p0Var, p0 p0Var2, p0 p0Var3, List list, List list2) {
        p0Var.getClass();
        p0Var2.getClass();
        p0Var3.getClass();
        list2.getClass();
        this.a = p0Var;
        this.b = p0Var2;
        this.c = p0Var3;
        this.d = list;
        this.e = list2;
    }

    public /* synthetic */ l2() {
        p0 p0Var = new p0();
        p0 p0Var2 = new p0();
        p0 p0Var3 = new p0();
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        this(p0Var, p0Var2, p0Var3, g0Var, g0Var);
    }
}
