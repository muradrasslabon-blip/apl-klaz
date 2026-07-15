package kotlinx.serialization.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 implements kotlinx.serialization.b {
    public static final j0 a = new j0();
    public static final f1 b = new f1("kotlin.Int", kotlinx.serialization.descriptors.d.g);

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        return Integer.valueOf(cVar.j());
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        dVar.C(((Number) obj).intValue());
    }
}
