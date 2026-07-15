package androidx.camera.video;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {
    public static final p c = new p(Collections.EMPTY_LIST, b.c);
    public final List a;
    public final b b;

    public p(List list, b bVar) {
        this.a = Collections.unmodifiableList(new ArrayList(list));
        this.b = bVar;
    }

    public static p a(List list, b bVar) {
        androidx.core.util.e.f(list, "qualities cannot be null");
        androidx.core.util.e.f(bVar, "fallbackStrategy cannot be null");
        androidx.core.util.e.b("qualities cannot be empty", !list.isEmpty());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            androidx.core.util.e.b("qualities contain invalid quality: " + dVar, d.l.contains(dVar));
        }
        return new p(list, bVar);
    }

    public final String toString() {
        return "QualitySelector{preferredQualities=" + this.a + ", fallbackStrategy=" + this.b + "}";
    }
}
