package ebk.ui.payment.bank_transfer_details.compose;

import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function2 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ c(Function2 function2, String str, String str2, int i) {
        this.a = i;
        this.b = function2;
        this.c = str;
        this.d = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        String str = this.d;
        String str2 = this.c;
        Function2 function2 = this.b;
        switch (i) {
            case 0:
                function2.invoke(str2, str);
                break;
            default:
                function2.invoke(str2, str);
                break;
        }
        return c0Var;
    }
}
