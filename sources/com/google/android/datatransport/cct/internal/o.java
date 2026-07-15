package com.google.android.datatransport.cct.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class o extends a0 {
    public final r a;
    public final z b;

    public o(r rVar, z zVar) {
        this.a = rVar;
        this.b = zVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (!this.a.equals(((o) a0Var).a)) {
            return false;
        }
        z zVar = this.b;
        return zVar == null ? ((o) a0Var).b == null : zVar.equals(((o) a0Var).b);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        z zVar = this.b;
        return (zVar == null ? 0 : zVar.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + this.b + "}";
    }
}
