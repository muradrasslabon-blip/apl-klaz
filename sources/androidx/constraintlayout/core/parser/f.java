package androidx.constraintlayout.core.parser;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Iterator {
    public g a;
    public int b;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.a.e.size();
    }

    @Override // java.util.Iterator
    public final Object next() {
        d dVar = (d) this.a.e.get(this.b);
        this.b++;
        return dVar;
    }
}
