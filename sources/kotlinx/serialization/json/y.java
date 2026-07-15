package kotlinx.serialization.json;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class y implements kotlinx.serialization.b {
    public static final y a = new y();
    public static final kotlinx.serialization.descriptors.f b = io.ktor.utils.io.core.b.e("kotlinx.serialization.json.JsonNull", kotlinx.serialization.descriptors.i.b, new kotlinx.serialization.descriptors.e[0]);

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        io.reactivex.rxjava3.plugins.a.b(cVar);
        if (cVar.z()) {
            throw new JsonDecodingException(kotlinx.serialization.json.internal.r.j("Expected 'null' literal", null, null, null, -1));
        }
        return x.INSTANCE;
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        ((x) obj).getClass();
        io.reactivex.rxjava3.plugins.a.a(dVar);
        dVar.r();
    }
}
