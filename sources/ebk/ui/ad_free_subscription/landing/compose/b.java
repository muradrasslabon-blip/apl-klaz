package ebk.ui.ad_free_subscription.landing.compose;

import ebk.design.compose.components.textlink.f;
import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ b(int i, String str, String str2, Function0 function0) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        c0 c0Var = c0.a;
        Function0 function0 = this.d;
        String str = this.c;
        String str2 = this.b;
        f fVar = (f) obj;
        switch (i) {
            case 0:
                fVar.getClass();
                fVar.a(str2);
                fVar.a(" ");
                f.b(fVar, str, true, function0, 4);
                break;
            default:
                fVar.getClass();
                fVar.a(str2);
                fVar.a(" ");
                f.b(fVar, str, true, function0, 4);
                break;
        }
        return c0Var;
    }
}
