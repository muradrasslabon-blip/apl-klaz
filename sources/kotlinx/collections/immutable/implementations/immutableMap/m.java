package kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends n {
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.g e;

    public m(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.g gVar) {
        super(1);
        this.e = gVar;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.d;
        this.d = i + 2;
        Object[] objArr = this.b;
        return new a(this.e, objArr[i], objArr[i + 1]);
    }
}
