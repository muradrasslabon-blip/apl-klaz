package kotlinx.datetime.internal.format;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements q {
    public final ArrayList a;

    public g(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // kotlinx.datetime.internal.format.q
    public final boolean test(Object obj) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((q) it.next()).test(obj)) {
                return false;
            }
        }
        return true;
    }
}
