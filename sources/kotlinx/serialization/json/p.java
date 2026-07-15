package kotlinx.serialization.json;

import androidx.transition.l0;
import kotlinx.datetime.format.m1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements kotlinx.serialization.b {
    public static final p a = new p();
    public static final kotlinx.serialization.descriptors.f b = io.ktor.utils.io.core.b.d("kotlinx.serialization.json.JsonElement", kotlinx.serialization.descriptors.c.c, new kotlinx.serialization.descriptors.e[0], new m1(4));

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        return io.reactivex.rxjava3.plugins.a.b(cVar).i();
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        n nVar = (n) obj;
        nVar.getClass();
        io.reactivex.rxjava3.plugins.a.a(dVar);
        if (nVar instanceof f0) {
            dVar.o(g0.a, nVar);
            return;
        }
        if (nVar instanceof a0) {
            dVar.o(d0.a, nVar);
        } else if (nVar instanceof f) {
            dVar.o(h.a, nVar);
        } else {
            l0.r();
        }
    }
}
