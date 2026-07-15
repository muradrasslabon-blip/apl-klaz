package kotlinx.serialization.json;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements kotlinx.serialization.b {
    public static final h a = new h();
    public static final g b = g.b;

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        io.reactivex.rxjava3.plugins.a.b(cVar);
        return new f((List) new kotlinx.serialization.internal.d(p.a, 0).f(cVar));
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        io.reactivex.rxjava3.plugins.a.a(dVar);
        p pVar = p.a;
        kotlinx.serialization.descriptors.e descriptor = pVar.getDescriptor();
        descriptor.getClass();
        kotlinx.serialization.internal.c cVar = new kotlinx.serialization.internal.c(descriptor, 1);
        int size = fVar.size();
        kotlinx.serialization.encoding.b bVarB = dVar.b(cVar);
        Iterator<n> it = fVar.iterator();
        for (int i = 0; i < size; i++) {
            bVarB.g(cVar, i, pVar, it.next());
        }
        bVarB.c(cVar);
    }
}
