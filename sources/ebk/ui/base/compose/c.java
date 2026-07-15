package ebk.ui.base.compose;

import kotlin.c0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements i {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ int c;

    public c(int i, int i2, Function1 function1) {
        this.a = i;
        this.b = function1;
        this.c = i2;
    }

    @Override // kotlinx.coroutines.flow.i
    public final Object emit(Object obj, Continuation continuation) {
        int iIntValue = ((Number) obj).intValue();
        int i = this.a;
        if (i > 0) {
            this.b.invoke(new Integer((iIntValue - this.c) % i));
        }
        return c0.a;
    }
}
