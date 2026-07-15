package androidx.compose.ui.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n0 implements androidx.compose.runtime.saveable.i {
    public final /* synthetic */ Function2 a;
    public final /* synthetic */ Function1 b;

    public n0(Function1 function1, Function2 function2) {
        this.a = function2;
        this.b = function1;
    }

    @Override // androidx.compose.runtime.saveable.i
    public final Object h(androidx.compose.runtime.saveable.a aVar, Object obj) {
        return this.a.invoke(aVar, obj);
    }

    @Override // androidx.compose.runtime.saveable.i
    public final Object i(Object obj) {
        return this.b.invoke(obj);
    }
}
