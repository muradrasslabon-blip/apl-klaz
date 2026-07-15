package kotlinx.serialization.internal;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements kotlinx.serialization.b {
    public abstract Object b();

    public abstract int c(Object obj);

    public abstract Iterator d(Object obj);

    @Override // kotlinx.serialization.b
    public Object deserialize(kotlinx.serialization.encoding.c cVar) {
        return f(cVar);
    }

    public abstract int e(Object obj);

    public final Object f(kotlinx.serialization.encoding.c cVar) {
        Object objB = b();
        int iC = c(objB);
        kotlinx.serialization.encoding.a aVarB = cVar.b(getDescriptor());
        while (true) {
            int iN = aVarB.n(getDescriptor());
            if (iN == -1) {
                aVarB.c(getDescriptor());
                return i(objB);
            }
            g(aVarB, iN + iC, objB);
        }
    }

    public abstract void g(kotlinx.serialization.encoding.a aVar, int i, Object obj);

    public abstract Object h(Object obj);

    public abstract Object i(Object obj);
}
