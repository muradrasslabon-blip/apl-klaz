package kotlinx.serialization.internal;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i1 implements kotlinx.serialization.descriptors.e, l {
    public final kotlinx.serialization.descriptors.e a;
    public final String b;
    public final Set c;

    public i1(kotlinx.serialization.descriptors.e eVar) {
        eVar.getClass();
        this.a = eVar;
        this.b = eVar.i() + '?';
        this.c = z0.b(eVar);
    }

    @Override // kotlinx.serialization.internal.l
    public final Set a() {
        return this.c;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final boolean b() {
        return true;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final int c(String str) {
        str.getClass();
        return this.a.c(str);
    }

    @Override // kotlinx.serialization.descriptors.e
    public final io.ktor.websocket.a d() {
        return this.a.d();
    }

    @Override // kotlinx.serialization.descriptors.e
    public final int e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i1) {
            return kotlin.jvm.internal.n.d(this.a, ((i1) obj).a);
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final String f(int i) {
        return this.a.f(i);
    }

    @Override // kotlinx.serialization.descriptors.e
    public final List g(int i) {
        return this.a.g(i);
    }

    @Override // kotlinx.serialization.descriptors.e
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // kotlinx.serialization.descriptors.e
    public final kotlinx.serialization.descriptors.e h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final String i() {
        return this.b;
    }

    @Override // kotlinx.serialization.descriptors.e
    public final boolean isInline() {
        return this.a.isInline();
    }

    @Override // kotlinx.serialization.descriptors.e
    public final boolean j(int i) {
        return this.a.j(i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
