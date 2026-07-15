package ebk.ui.msgbox.messages.ui;

import kotlin.c0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends kotlin.coroutines.jvm.internal.i implements Function2 {
    public final /* synthetic */ int j;
    public final /* synthetic */ androidx.compose.ui.focus.l k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(androidx.compose.ui.focus.l lVar, Continuation continuation, int i) {
        super(2, continuation);
        this.j = i;
        this.k = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.j) {
            case 0:
                return new c(this.k, continuation, 0);
            default:
                return new c(this.k, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.j;
        c0 c0Var = c0.a;
        a0 a0Var = (a0) obj;
        Continuation continuation = (Continuation) obj2;
        switch (i) {
            case 0:
                ((c) create(a0Var, continuation)).invokeSuspend(c0Var);
                break;
            default:
                ((c) create(a0Var, continuation)).invokeSuspend(c0Var);
                break;
        }
        return c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        int i = this.j;
        c0 c0Var = c0.a;
        androidx.compose.ui.focus.l lVar = this.k;
        switch (i) {
            case 0:
                kotlin.p.n(obj);
                ((androidx.compose.ui.focus.q) lVar).b(false);
                break;
            default:
                kotlin.p.n(obj);
                ((androidx.compose.ui.focus.q) lVar).b(false);
                break;
        }
        return c0Var;
    }
}
