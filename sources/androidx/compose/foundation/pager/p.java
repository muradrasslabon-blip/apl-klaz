package androidx.compose.foundation.pager;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements androidx.compose.foundation.lazy.layout.t {
    public final Function1 a;
    public final kotlin.jvm.functions.o b;

    public p(Function1 function1, kotlin.jvm.functions.o oVar) {
        this.a = function1;
        this.b = oVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.t
    public final Function1 getKey() {
        return this.a;
    }
}
