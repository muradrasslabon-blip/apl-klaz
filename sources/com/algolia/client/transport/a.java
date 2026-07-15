package com.algolia.client.transport;

import com.algolia.client.model.search.p5;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final p5 a;
    public final io.ktor.util.reflect.a b;

    public a(p5 p5Var, io.ktor.util.reflect.a aVar) {
        this.a = p5Var;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a.equals(aVar.a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RequestBody(body=" + this.a + ", bodyType=" + this.b + ")";
    }
}
