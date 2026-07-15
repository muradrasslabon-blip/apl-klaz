package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.ui.graphics.vector.f0;
import androidx.compose.ui.graphics.vector.h0;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Iterator, kotlin.jvm.internal.markers.a {
    public final /* synthetic */ int a = 0;
    public final Iterator b;

    public g(kotlinx.collections.immutable.implementations.immutableMap.d dVar) {
        dVar.getClass();
        n[] nVarArr = new n[8];
        for (int i = 0; i < 8; i++) {
            nVarArr[i] = new kotlinx.collections.immutable.implementations.immutableMap.m(this);
        }
        this.b = new kotlinx.collections.immutable.implementations.immutableMap.e(dVar, nVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                return ((e) this.b).c;
            case 1:
                return this.b.hasNext();
            default:
                return ((kotlinx.collections.immutable.implementations.immutableMap.e) this.b).c;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.a) {
            case 0:
                return (Map.Entry) ((e) this.b).next();
            case 1:
                return (h0) this.b.next();
            default:
                return (Map.Entry) ((kotlinx.collections.immutable.implementations.immutableMap.e) this.b).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                ((e) this.b).remove();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                ((kotlinx.collections.immutable.implementations.immutableMap.e) this.b).remove();
                return;
        }
    }

    public g(d dVar) {
        n[] nVarArr = new n[8];
        for (int i = 0; i < 8; i++) {
            nVarArr[i] = new p(this);
        }
        this.b = new e(dVar, nVarArr);
    }

    public g(f0 f0Var) {
        this.b = f0Var.j.iterator();
    }
}
