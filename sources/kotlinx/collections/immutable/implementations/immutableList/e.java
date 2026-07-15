package kotlinx.collections.immutable.implementations.immutableList;

import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a {
    public final Object[] d;
    public final h e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        super(i, i2, 1);
        objArr.getClass();
        objArr2.getClass();
        this.d = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.e = new h(i > i4 ? i4 : i, i4, i3, objArr);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            q0.a();
            return null;
        }
        h hVar = this.e;
        if (hVar.hasNext()) {
            this.b++;
            return hVar.next();
        }
        int i = this.b;
        this.b = i + 1;
        return this.d[i - hVar.c];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            q0.a();
            return null;
        }
        int i = this.b;
        h hVar = this.e;
        int i2 = hVar.c;
        if (i <= i2) {
            this.b = i - 1;
            return hVar.previous();
        }
        int i3 = i - 1;
        this.b = i3;
        return this.d[i3 - i2];
    }
}
