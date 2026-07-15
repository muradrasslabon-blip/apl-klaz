package ebk.data.entities.models.payment;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f6 {
    public static g6 a(String str) {
        Object next;
        Iterator<E> it = g6.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.n.d(((g6) next).getRawValue(), str)) {
                break;
            }
        }
        g6 g6Var = (g6) next;
        return g6Var == null ? g6.UNKNOWN : g6Var;
    }

    public final kotlinx.serialization.b serializer() {
        return (kotlinx.serialization.b) g6.$cachedSerializer$delegate.getValue();
    }
}
