package com.algolia.client.model.search;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class i1 {
    public static final h1 Companion = new h1();
    public final Double a;
    public final Double b;
    public final Double c;
    public final Double d;

    public /* synthetic */ i1(int i, Double d, Double d2, Double d3, Double d4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = d;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = d2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = d3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = d4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return kotlin.jvm.internal.n.d(this.a, i1Var.a) && kotlin.jvm.internal.n.d(this.b, i1Var.b) && kotlin.jvm.internal.n.d(this.c, i1Var.c) && kotlin.jvm.internal.n.d(this.d, i1Var.d);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.b;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.c;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.d;
        return iHashCode3 + (d4 != null ? d4.hashCode() : 0);
    }

    public final String toString() {
        return "FacetStats(min=" + this.a + ", max=" + this.b + ", avg=" + this.c + ", sum=" + this.d + ")";
    }
}
