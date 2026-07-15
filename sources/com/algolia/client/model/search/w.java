package com.algolia.client.model.search;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class w {
    public static final v Companion = new v();
    public final z a;
    public final f0 b;

    public /* synthetic */ w(int i, z zVar, f0 f0Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = zVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = f0Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.n.d(this.a, wVar.a) && kotlin.jvm.internal.n.d(this.b, wVar.b);
    }

    public final int hashCode() {
        z zVar = this.a;
        int iHashCode = (zVar == null ? 0 : zVar.hashCode()) * 31;
        f0 f0Var = this.b;
        return iHashCode + (f0Var != null ? f0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Banner(image=" + this.a + ", link=" + this.b + ")";
    }
}
