package ebk.util.ab_testing;

import java.util.Iterator;
import kotlin.text.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static d a(String str) {
        Object next;
        str.getClass();
        Iterator<E> it = d.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (w.s(((d) next).getTestName(), str, true)) {
                break;
            }
        }
        return (d) next;
    }
}
