package com.uid2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public final com.uid2.data.f a;
    public final com.uid2.data.e b;

    public g(com.uid2.data.f fVar, com.uid2.data.e eVar) {
        eVar.getClass();
        this.a = fVar;
        this.b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.n.d(this.a, gVar.a) && this.b == gVar.b;
    }

    public final int hashCode() {
        com.uid2.data.f fVar = this.a;
        return this.b.hashCode() + ((fVar == null ? 0 : fVar.hashCode()) * 31);
    }

    public final String toString() {
        return "RefreshResult(identity=" + this.a + ", status=" + this.b + ')';
    }
}
