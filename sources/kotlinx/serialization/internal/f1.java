package kotlinx.serialization.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f1 implements kotlinx.serialization.descriptors.e {
    public final String a;
    public final kotlinx.serialization.descriptors.d b;

    public f1(String str, kotlinx.serialization.descriptors.d dVar) {
        dVar.getClass();
        this.a = str;
        this.b = dVar;
    }

    public final void a() {
        throw new IllegalStateException(androidx.camera.camera2.adapter.b0.d(this.a, " does not have elements", new StringBuilder("Primitive descriptor ")));
    }

    @Override // kotlinx.serialization.descriptors.e
    public final int c(String str) {
        str.getClass();
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final io.ktor.websocket.a d() {
        return this.b;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final int e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return this.a.equals(f1Var.a) && kotlin.jvm.internal.n.d(this.b, f1Var.b);
    }

    @Override // kotlinx.serialization.descriptors.e
    public final String f(int i) {
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final List g(int i) {
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final kotlinx.serialization.descriptors.e h(int i) {
        a();
        throw null;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // kotlinx.serialization.descriptors.e
    public final String i() {
        return this.a;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final boolean j(int i) {
        a();
        throw null;
    }

    public final String toString() {
        return androidx.appcompat.app.s.v(new StringBuilder("PrimitiveDescriptor("), this.a, ')');
    }
}
