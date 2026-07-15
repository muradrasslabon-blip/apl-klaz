package kotlinx.serialization.descriptors;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements Iterator, kotlin.jvm.internal.markers.a {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ e c;

    public g(e eVar, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.c = eVar;
                this.b = eVar.e();
                break;
            default:
                this.c = eVar;
                this.b = eVar.e();
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.b > 0) {
                }
                break;
            default:
                if (this.b > 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.a;
        e eVar = this.c;
        switch (i) {
            case 0:
                int iE = eVar.e();
                int i2 = this.b;
                this.b = i2 - 1;
                return eVar.h(iE - i2);
            default:
                int iE2 = eVar.e();
                int i3 = this.b;
                this.b = i3 - 1;
                return eVar.f(iE2 - i3);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
