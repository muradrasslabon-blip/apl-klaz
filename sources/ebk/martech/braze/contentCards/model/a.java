package ebk.martech.braze.contentCards.model;

import java.util.Iterator;
import kotlin.text.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static b a(a aVar, String str) {
        Object next;
        b bVar = b.CAROUSEL;
        aVar.getClass();
        bVar.getClass();
        Iterator<E> it = b.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (w.s(((b) next).getRawValue(), str, true)) {
                break;
            }
        }
        b bVar2 = (b) next;
        if (bVar2 != null) {
            return bVar2;
        }
        timber.log.c.a.l("Failed to parse destination value: " + str + ", falling back to " + bVar, new Object[0]);
        return bVar;
    }
}
