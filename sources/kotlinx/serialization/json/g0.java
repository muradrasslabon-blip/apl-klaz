package kotlinx.serialization.json;

import kotlin.jvm.internal.k0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 implements kotlinx.serialization.b {
    public static final g0 a = new g0();
    public static final kotlinx.serialization.descriptors.f b = io.ktor.utils.io.core.b.e("kotlinx.serialization.json.JsonPrimitive", kotlinx.serialization.descriptors.d.j, new kotlinx.serialization.descriptors.e[0]);

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        l lVarB = io.reactivex.rxjava3.plugins.a.b(cVar);
        n nVarI = lVarB.i();
        if (nVarI instanceof f0) {
            return (f0) nVarI;
        }
        throw new JsonDecodingException(kotlinx.serialization.json.internal.r.j("Unexpected JSON element, expected JsonPrimitive, had " + k0.a(nVarI.getClass()), null, null, lVarB.d().a.m ? kotlinx.serialization.json.internal.r.o(nVarI.toString(), -1).toString() : null, -1));
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f0 f0Var = (f0) obj;
        f0Var.getClass();
        io.reactivex.rxjava3.plugins.a.a(dVar);
        if (f0Var instanceof x) {
            dVar.o(y.a, x.INSTANCE);
        } else {
            dVar.o(v.a, (u) f0Var);
        }
    }
}
