package ebk.ui.payment.promotion.model;

import java.util.Iterator;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static d a(String str) {
        Object next;
        Iterator<E> it = d.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (n.d(((d) next).getColorName(), str)) {
                break;
            }
        }
        d dVar = (d) next;
        return dVar == null ? d.DEFAULT : dVar;
    }
}
