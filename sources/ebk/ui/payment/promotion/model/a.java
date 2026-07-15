package ebk.ui.payment.promotion.model;

import java.util.Iterator;
import kotlin.text.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static b a(String str) {
        Object next;
        Iterator<E> it = b.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (w.s(((b) next).getAnimationName(), str, true)) {
                break;
            }
        }
        return (b) next;
    }
}
