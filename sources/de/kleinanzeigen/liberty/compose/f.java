package de.kleinanzeigen.liberty.compose;

import androidx.compose.runtime.b1;
import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ b1 c;

    public /* synthetic */ f(int i, b1 b1Var, Function0 function0) {
        this.a = i;
        this.b = function0;
        this.c = b1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        b1 b1Var = this.c;
        Function0 function0 = this.b;
        switch (i) {
            case 0:
                b1Var.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 1:
                function0.invoke();
                b1Var.setValue(Boolean.TRUE);
                break;
            case 2:
                b1Var.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 3:
                b1Var.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 4:
                break;
            case 5:
                b1Var.setValue(Boolean.TRUE);
                function0.invoke();
                break;
            case 6:
                function0.invoke();
                b1Var.setValue(Boolean.TRUE);
                break;
            case 7:
                function0.invoke();
                b1Var.setValue(Boolean.FALSE);
                break;
            case 8:
                function0.invoke();
                b1Var.setValue(Boolean.FALSE);
                break;
            case 9:
                function0.invoke();
                b1Var.setValue(Boolean.FALSE);
                break;
            case 10:
                function0.invoke();
                b1Var.setValue(Boolean.FALSE);
                break;
            default:
                function0.invoke();
                b1Var.setValue(Boolean.FALSE);
                break;
        }
        return c0Var;
    }
}
