package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends a {
    public final Object[] d;
    public final j e;

    public g(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        super(i, i2, 0);
        this.d = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.e = new j(i > i4 ? i4 : i, i4, i3, objArr);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            q0.a();
            return null;
        }
        j jVar = this.e;
        if (jVar.hasNext()) {
            this.b++;
            return jVar.next();
        }
        int i = this.b;
        this.b = i + 1;
        return this.d[i - jVar.c];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            q0.a();
            return null;
        }
        int i = this.b;
        j jVar = this.e;
        int i2 = jVar.c;
        if (i <= i2) {
            this.b = i - 1;
            return jVar.previous();
        }
        int i3 = i - 1;
        this.b = i3;
        return this.d[i3 - i2];
    }
}
