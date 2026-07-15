package androidx.compose.ui.input.pointer;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f0 implements PointerInputEventHandler, kotlin.jvm.internal.h {
    public final /* synthetic */ Function2 a;

    public f0(Function2 function2) {
        this.a = function2;
    }

    @Override // kotlin.jvm.internal.h
    public final kotlin.e c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PointerInputEventHandler) || !(obj instanceof kotlin.jvm.internal.h)) {
            return false;
        }
        return kotlin.jvm.internal.n.d(this.a, ((kotlin.jvm.internal.h) obj).c());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final /* synthetic */ Object invoke(w wVar, Continuation continuation) {
        return this.a.invoke(wVar, continuation);
    }
}
