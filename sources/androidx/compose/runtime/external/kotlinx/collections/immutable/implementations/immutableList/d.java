package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends a {
    public final /* synthetic */ int d = 1;
    public final Object e;

    public d(Object obj, int i) {
        super(i, 1, 0);
        this.e = obj;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                if (!hasNext()) {
                    q0.a();
                } else {
                    int i2 = this.b;
                    this.b = i2 + 1;
                }
                break;
            default:
                if (!hasNext()) {
                    q0.a();
                } else {
                    this.b++;
                }
                break;
        }
        return null;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                if (!hasPrevious()) {
                    q0.a();
                } else {
                    int i2 = this.b - 1;
                    this.b = i2;
                }
                break;
            default:
                if (!hasPrevious()) {
                    q0.a();
                } else {
                    this.b--;
                }
                break;
        }
        return null;
    }

    public d(Object[] objArr, int i, int i2) {
        super(i, i2, 0);
        this.e = objArr;
    }
}
