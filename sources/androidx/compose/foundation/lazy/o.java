package androidx.compose.foundation.lazy;

import androidx.compose.material3.d4;
import androidx.compose.runtime.b1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b1 b;

    public /* synthetic */ o(b1 b1Var, int i) {
        this.a = i;
        this.b = b1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        b1 b1Var = this.b;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                if (b1Var != null) {
                }
                break;
            case 4:
                Boolean bool = (Boolean) b1Var.getValue();
                bool.booleanValue();
                break;
            case 5:
                androidx.compose.ui.layout.b0 b0Var = (androidx.compose.ui.layout.b0) b1Var.getValue();
                if (b0Var == null) {
                    androidx.compose.foundation.internal.a.d("Required value was null.");
                    com.google.gson.internal.b.u();
                }
                break;
            case 6:
                androidx.compose.ui.layout.b0 b0Var2 = (androidx.compose.ui.layout.b0) b1Var.getValue();
                if (b0Var2 == null) {
                    androidx.compose.foundation.internal.a.d("Required value was null.");
                    com.google.gson.internal.b.u();
                }
                break;
            case 7:
                androidx.compose.ui.layout.b0 b0Var3 = (androidx.compose.ui.layout.b0) b1Var.getValue();
                if (b0Var3 == null) {
                    androidx.compose.foundation.internal.a.d("Required value was null.");
                    com.google.gson.internal.b.u();
                }
                break;
            case 8:
                b1Var.setValue(Boolean.valueOf(!((Boolean) b1Var.getValue()).booleanValue()));
                break;
            case 9:
                if (((d4) b1Var.getValue()).a.equals("SecondaryEditable")) {
                    b1Var.setValue(new d4("SecondaryEditable"));
                }
                break;
            case 10:
                break;
            case 11:
                b1Var.setValue("");
                break;
            case 12:
                b1Var.setValue(Boolean.TRUE);
                break;
            case 13:
                b1Var.setValue(Boolean.FALSE);
                break;
            case 14:
                b1Var.setValue(ebk.design.compose.components.slider.p.NONE);
                break;
            case 15:
                b1Var.setValue(Boolean.FALSE);
                break;
            case 16:
                b1Var.setValue(Boolean.FALSE);
                break;
            case 17:
                b1Var.setValue(Boolean.FALSE);
                break;
            case 18:
                b1Var.setValue(Boolean.FALSE);
                break;
            case 19:
                b1Var.setValue(Boolean.FALSE);
                break;
            case 20:
                b1Var.setValue(Boolean.TRUE);
                break;
            case 21:
                b1Var.setValue(Boolean.TRUE);
                break;
            case 22:
                b1Var.setValue(Boolean.FALSE);
                break;
            case 23:
                b1Var.setValue(Boolean.FALSE);
                break;
            case 24:
                b1Var.setValue(Boolean.FALSE);
                break;
            case 25:
                b1Var.setValue(Boolean.FALSE);
                break;
            case 26:
                b1Var.setValue(Boolean.valueOf(!((Boolean) b1Var.getValue()).booleanValue()));
                break;
            case 27:
                b1Var.setValue(Boolean.valueOf(!((Boolean) b1Var.getValue()).booleanValue()));
                break;
            case 28:
                b1Var.setValue(Boolean.valueOf(!((Boolean) b1Var.getValue()).booleanValue()));
                break;
            default:
                b1Var.setValue(Boolean.valueOf(!((Boolean) b1Var.getValue()).booleanValue()));
                break;
        }
        return c0Var;
    }
}
