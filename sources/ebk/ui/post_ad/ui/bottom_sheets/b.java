package ebk.ui.post_ad.ui.bottom_sheets;

import android.view.View;
import kotlin.c0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.p;
import kotlinx.coroutines.a0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends kotlin.coroutines.jvm.internal.i implements Function2 {
    public final /* synthetic */ int j;
    public final /* synthetic */ View k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(View view, String str, Continuation continuation, int i) {
        super(2, continuation);
        this.j = i;
        this.k = view;
        this.l = str;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.j;
        String str = this.l;
        View view = this.k;
        switch (i) {
            case 0:
                return new b(view, str, continuation, 0);
            case 1:
                return new b(view, str, continuation, 1);
            default:
                return new b(view, str, continuation, 2);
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
                ((b) create(a0Var, continuation)).invokeSuspend(c0Var);
                break;
            case 1:
                ((b) create(a0Var, continuation)).invokeSuspend(c0Var);
                break;
            default:
                ((b) create(a0Var, continuation)).invokeSuspend(c0Var);
                break;
        }
        return c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        int i = this.j;
        c0 c0Var = c0.a;
        String str = this.l;
        View view = this.k;
        switch (i) {
            case 0:
                p.n(obj);
                view.announceForAccessibility(str);
                view.clearFocus();
                break;
            case 1:
                p.n(obj);
                view.announceForAccessibility(str);
                break;
            default:
                p.n(obj);
                view.announceForAccessibility(str);
                break;
        }
        return c0Var;
    }
}
