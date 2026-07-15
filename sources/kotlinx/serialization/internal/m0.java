package kotlinx.serialization.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m0 implements kotlinx.serialization.descriptors.e {
    public final kotlinx.serialization.descriptors.e a;

    public m0(kotlinx.serialization.descriptors.e eVar) {
        this.a = eVar;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final int c(String str) {
        str.getClass();
        Integer numJ = kotlin.text.v.j(10, str);
        if (numJ != null) {
            return numJ.intValue();
        }
        com.google.gson.internal.b.n(str.concat(" is not a valid list index"));
        return 0;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final io.ktor.websocket.a d() {
        return kotlinx.serialization.descriptors.j.c;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final int e() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return kotlin.jvm.internal.n.d(this.a, m0Var.a) && kotlin.jvm.internal.n.d(i(), m0Var.i());
    }

    @Override // kotlinx.serialization.descriptors.e
    public final String f(int i) {
        return String.valueOf(i);
    }

    @Override // kotlinx.serialization.descriptors.e
    public final List g(int i) {
        if (i >= 0) {
            return kotlin.collections.g0.a;
        }
        androidx.core.view.accessibility.b.j(androidx.appcompat.app.s.z(i, "Illegal index ", ", "), i(), " expects only non-negative indices");
        return null;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final kotlinx.serialization.descriptors.e h(int i) {
        if (i >= 0) {
            return this.a;
        }
        androidx.core.view.accessibility.b.j(androidx.appcompat.app.s.z(i, "Illegal index ", ", "), i(), " expects only non-negative indices");
        return null;
    }

    public final int hashCode() {
        return i().hashCode() + (this.a.hashCode() * 31);
    }

    @Override // kotlinx.serialization.descriptors.e
    public final boolean j(int i) {
        if (i >= 0) {
            return false;
        }
        androidx.core.view.accessibility.b.j(androidx.appcompat.app.s.z(i, "Illegal index ", ", "), i(), " expects only non-negative indices");
        return false;
    }

    public final String toString() {
        return i() + '(' + this.a + ')';
    }
}
