package kotlin.sequences;

import com.braze.l1;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements h {
    public final AtomicReference a;

    public a(h hVar) {
        this.a = new AtomicReference(hVar);
    }

    @Override // kotlin.sequences.h
    public final Iterator iterator() {
        h hVar = (h) this.a.getAndSet(null);
        if (hVar != null) {
            return hVar.iterator();
        }
        l1.a("This sequence can be consumed only once.");
        return null;
    }
}
