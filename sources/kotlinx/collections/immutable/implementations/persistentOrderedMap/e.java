package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements Iterator, kotlin.jvm.internal.markers.a {
    public final /* synthetic */ int a;
    public final f b;

    public e(d dVar, int i) {
        this.a = i;
        switch (i) {
            case 1:
                dVar.getClass();
                this.b = new f(dVar.b, dVar);
                break;
            case 2:
                dVar.getClass();
                this.b = new f(dVar.b, dVar);
                break;
            default:
                dVar.getClass();
                this.b = new f(dVar.b, dVar);
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.a;
        f fVar = this.b;
        switch (i) {
            case 0:
                return new kotlinx.collections.immutable.implementations.immutableMap.a(fVar.b.d, fVar.c, fVar.next());
            case 1:
                fVar.next();
                return fVar.c;
            default:
                return fVar.next().a;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                this.b.remove();
                break;
            case 1:
                this.b.remove();
                break;
            default:
                this.b.remove();
                break;
        }
    }
}
