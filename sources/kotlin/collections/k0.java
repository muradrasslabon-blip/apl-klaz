package kotlin.collections;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 implements Iterator, kotlin.jvm.internal.markers.a {
    public final /* synthetic */ int a = 0;
    public final Iterator b;
    public int c;

    public k0(kotlin.sequences.b bVar, byte b) {
        this.c = bVar.c;
        this.b = bVar.b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a;
        Iterator it = this.b;
        switch (i) {
            case 0:
                return it.hasNext();
            case 1:
                break;
            default:
                return this.c > 0 && it.hasNext();
        }
        while (this.c > 0 && it.hasNext()) {
            it.next();
            this.c--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.a;
        Iterator it = this.b;
        switch (i) {
            case 0:
                int i2 = this.c;
                this.c = i2 + 1;
                if (i2 >= 0) {
                    return new j0(i2, it.next());
                }
                w.n();
                throw null;
            case 1:
                break;
            default:
                int i3 = this.c;
                if (i3 != 0) {
                    this.c = i3 - 1;
                    return it.next();
                }
                retrofit2.q0.a();
                return null;
        }
        while (this.c > 0 && it.hasNext()) {
            it.next();
            this.c--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public k0(Iterator it) {
        it.getClass();
        this.b = it;
    }

    public k0(kotlin.sequences.b bVar) {
        this.b = bVar.b.iterator();
        this.c = bVar.c;
    }
}
