package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h1 extends l1 {
    public final Function1 h;

    public h1(Function1 function1) {
        this.h = function1;
    }

    @Override // kotlinx.coroutines.l1
    public final boolean r() {
        return false;
    }

    @Override // kotlinx.coroutines.l1
    public final void s(Throwable th) {
        this.h.invoke(th);
    }
}
