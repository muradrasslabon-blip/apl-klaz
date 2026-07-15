package ebk.ui.category.category_bottom_sheet.ui;

import ebk.ui.developer_options.remote_configs.DevOptionsRemoteConfigsActivity;
import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ e(String str, Function1 function1) {
        this.a = 3;
        this.c = str;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        String str = this.c;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                function1.invoke(str);
                break;
            case 1:
                function1.invoke(str);
                break;
            case 2:
                int i2 = DevOptionsRemoteConfigsActivity.q;
                function1.invoke(str);
                break;
            case 3:
                if (str.length() > 0) {
                    function1.invoke(str);
                }
                break;
            case 4:
                function1.invoke(str);
                break;
            case 5:
                function1.invoke(str);
                break;
            case 6:
                function1.invoke(str);
                break;
            case 7:
                function1.invoke(str);
                break;
            case 8:
                function1.invoke(str);
                break;
            case 9:
                function1.invoke(str);
                break;
            default:
                function1.invoke(str);
                break;
        }
        return c0Var;
    }

    public /* synthetic */ e(Function1 function1, String str, int i) {
        this.a = i;
        this.b = function1;
        this.c = str;
    }
}
