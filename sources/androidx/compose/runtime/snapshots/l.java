package androidx.compose.runtime.snapshots;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ l(Function1 function1, Function1 function12, int i) {
        this.a = i;
        this.b = function1;
        this.c = function12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        Function1 function1 = this.c;
        Function1 function12 = this.b;
        switch (i) {
            case 0:
                function12.invoke(obj);
                function1.invoke(obj);
                break;
            case 1:
                function12.invoke(obj);
                function1.invoke(obj);
                break;
            case 2:
                function12.invoke(obj);
                function1.invoke(Boolean.FALSE);
                break;
            default:
                obj.getClass();
                if (function12 != null) {
                    function12.invoke(obj);
                }
                function1.invoke(obj);
                break;
        }
        return c0Var;
    }
}
