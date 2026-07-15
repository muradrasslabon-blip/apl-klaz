package androidx.compose.foundation.selection;

import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ h(int i, Function1 function1, boolean z) {
        this.a = i;
        this.b = function1;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        boolean z = this.c;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                function1.invoke(Boolean.valueOf(!z));
                break;
            case 1:
                function1.invoke(Boolean.valueOf(!z));
                break;
            case 2:
                function1.invoke(Boolean.valueOf(!z));
                break;
            case 3:
                function1.invoke(Boolean.valueOf(!z));
                break;
            case 4:
                function1.invoke(Boolean.valueOf(!z));
                break;
            default:
                function1.invoke(Boolean.valueOf(!z));
                break;
        }
        return c0Var;
    }
}
