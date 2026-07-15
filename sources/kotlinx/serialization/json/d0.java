package kotlinx.serialization.json;

import java.util.Map;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 implements kotlinx.serialization.b {
    public static final d0 a = new d0();
    public static final c0 b = c0.b;

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        io.reactivex.rxjava3.plugins.a.b(cVar);
        return new a0((Map) io.ktor.utils.io.charsets.b.a(o1.a, p.a).deserialize(cVar));
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        a0 a0Var = (a0) obj;
        a0Var.getClass();
        io.reactivex.rxjava3.plugins.a.a(dVar);
        io.ktor.utils.io.charsets.b.a(o1.a, p.a).serialize(dVar, a0Var);
    }
}
