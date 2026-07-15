package com.google.android.datatransport.cct.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends y {
    public final x a;
    public final l b;

    public n(x xVar, l lVar) {
        this.a = xVar;
        this.b = lVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        x xVar = this.a;
        if (xVar == null) {
            if (((n) yVar).a != null) {
                return false;
            }
        } else if (!xVar.equals(((n) yVar).a)) {
            return false;
        }
        return this.b.equals(((n) yVar).b);
    }

    public final int hashCode() {
        x xVar = this.a;
        return this.b.hashCode() ^ (((xVar == null ? 0 : xVar.hashCode()) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.a + ", androidClientInfo=" + this.b + "}";
    }
}
