package com.kameleoon.data;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final int a;
    public final double b;

    public b(int i, double d) {
        this.a = i;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && Double.compare(this.b, bVar.b) == 0;
    }

    public final int hashCode() {
        int i = this.a + 59;
        long jDoubleToLongBits = Double.doubleToLongBits(this.b);
        return (i * 59) + ((int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits));
    }

    public final String toString() {
        return "CBScores.ScoredVarId(variationId=" + this.a + ", score=" + this.b + ")";
    }
}
