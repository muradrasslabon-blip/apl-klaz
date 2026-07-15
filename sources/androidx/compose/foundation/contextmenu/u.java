package androidx.compose.foundation.contextmenu;

import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ u(boolean z, Function0 function0, int i) {
        this.a = i;
        this.b = z;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        Function0 function0 = this.c;
        boolean z = this.b;
        switch (i) {
            case 0:
                if (z) {
                    function0.invoke();
                }
                break;
            default:
                if (z) {
                    function0.invoke();
                }
                break;
        }
        return c0Var;
    }
}
