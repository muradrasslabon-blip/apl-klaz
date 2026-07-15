package androidx.compose.ui.window;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.p implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ z c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(z zVar, int i) {
        super(1);
        this.b = i;
        this.c = zVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.b;
        kotlin.c0 c0Var = kotlin.c0.a;
        z zVar = this.c;
        switch (i) {
            case 0:
                androidx.compose.ui.layout.b0 b0VarL = ((androidx.compose.ui.layout.b0) obj).L();
                b0VarL.getClass();
                zVar.l(b0VarL);
                break;
            case 1:
                zVar.m14setPopupContentSizefhxjrPA(new androidx.compose.ui.unit.l(((androidx.compose.ui.unit.l) obj).a));
                zVar.m();
                break;
            default:
                Function0 function0 = (Function0) obj;
                Handler handler = zVar.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = zVar.getHandler();
                    if (handler2 != null) {
                        handler2.post(new androidx.compose.foundation.text.contextmenu.internal.c(5, function0));
                    }
                } else {
                    function0.invoke();
                }
                break;
        }
        return c0Var;
    }
}
