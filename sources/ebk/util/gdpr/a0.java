package ebk.util.gdpr;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 {
    public static b0 a(int i) {
        Object next;
        Iterator<E> it = b0.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((b0) next).getValue() == i) {
                break;
            }
        }
        b0 b0Var = (b0) next;
        return b0Var == null ? b0.UNKNOWN : b0Var;
    }
}
