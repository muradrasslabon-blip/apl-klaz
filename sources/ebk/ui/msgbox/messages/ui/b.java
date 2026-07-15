package ebk.ui.msgbox.messages.ui;

import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function1 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ b(int i, Function1 function1) {
        this.c = i;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        c0 c0Var = c0.a;
        int i2 = this.c;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                Integer num = (Integer) obj;
                num.intValue();
                if (i2 > 0) {
                    function1.invoke(num);
                }
                break;
            default:
                ((Boolean) obj).booleanValue();
                function1.invoke(Integer.valueOf(i2));
                break;
        }
        return c0Var;
    }

    public /* synthetic */ b(Function1 function1, int i) {
        this.b = function1;
        this.c = i;
    }
}
