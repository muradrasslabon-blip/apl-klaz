package androidx.constraintlayout.compose;

import android.os.Handler;
import android.os.Looper;
import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.p implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ m c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(m mVar, int i) {
        super(1);
        this.b = i;
        this.c = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.b;
        c0 c0Var = c0.a;
        m mVar = this.c;
        switch (i) {
            case 0:
                Function0 function0 = (Function0) obj;
                if (!kotlin.jvm.internal.n.d(Looper.myLooper(), Looper.getMainLooper())) {
                    Handler handler = mVar.b;
                    if (handler == null) {
                        handler = new Handler(Looper.getMainLooper());
                        mVar.b = handler;
                    }
                    handler.post(new androidx.compose.foundation.text.contextmenu.internal.c(6, function0));
                } else {
                    function0.invoke();
                }
                break;
            default:
                mVar.d = true;
                break;
        }
        return c0Var;
    }
}
