package com.braze.models.response;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements d {
    public final String a;
    public final com.braze.requests.o b;

    public e(String str, com.braze.requests.o oVar) {
        oVar.getClass();
        this.a = str;
        this.b = oVar;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.n.d(this.a, eVar.a) && kotlin.jvm.internal.n.d(this.b, eVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "InvalidApiKeyError(errorMessage=" + this.a + ", originalRequest=" + this.b + ")";
    }
}
