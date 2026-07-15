package kotlinx.serialization.internal;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r extends a {
    public final kotlinx.serialization.b a;

    public r(kotlinx.serialization.b bVar) {
        this.a = bVar;
    }

    @Override // kotlinx.serialization.internal.a
    public void g(kotlinx.serialization.encoding.a aVar, int i, Object obj) {
        j(i, obj, aVar.D(getDescriptor(), i, this.a, null));
    }

    public abstract void j(int i, Object obj, Object obj2);

    @Override // kotlinx.serialization.b
    public void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        dVar.getClass();
        int iE = e(obj);
        kotlinx.serialization.descriptors.e descriptor = getDescriptor();
        descriptor.getClass();
        kotlinx.serialization.encoding.b bVarB = dVar.b(descriptor);
        Iterator itD = d(obj);
        for (int i = 0; i < iE; i++) {
            bVarB.g(getDescriptor(), i, this.a, itD.next());
        }
        bVarB.c(descriptor);
    }
}
