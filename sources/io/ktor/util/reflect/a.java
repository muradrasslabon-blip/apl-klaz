package io.ktor.util.reflect;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.n;
import kotlin.reflect.j;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final f a;
    public final j b;

    public a(f fVar, j jVar) {
        this.a = fVar;
        this.b = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        j jVar = this.b;
        if (jVar == null) {
            a aVar = (a) obj;
            if (aVar.b == null) {
                return this.a.equals(aVar.a);
            }
        }
        return n.d(jVar, ((a) obj).b);
    }

    public final int hashCode() {
        j jVar = this.b;
        return jVar != null ? jVar.hashCode() : this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypeInfo(");
        Object obj = this.b;
        if (obj == null) {
            obj = this.a;
        }
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }
}
