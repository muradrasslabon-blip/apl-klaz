package kotlinx.serialization.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w0 implements kotlinx.serialization.b {
    public final kotlinx.serialization.b a;
    public final i1 b;

    public w0(kotlinx.serialization.b bVar) {
        bVar.getClass();
        this.a = bVar;
        this.b = new i1(bVar.getDescriptor());
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        if (cVar.z()) {
            return cVar.y(this.a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && w0.class == obj.getClass() && kotlin.jvm.internal.n.d(this.a, ((w0) obj).a);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return this.b;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        if (obj != null) {
            dVar.o(this.a, obj);
        } else {
            dVar.r();
        }
    }
}
