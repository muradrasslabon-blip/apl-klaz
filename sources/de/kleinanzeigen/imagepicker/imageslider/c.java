package de.kleinanzeigen.imagepicker.imageslider;

import androidx.compose.runtime.j2;
import androidx.compose.ui.layout.b0;
import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ j2 b;

    public /* synthetic */ c(j2 j2Var, int i) {
        this.a = i;
        this.b = j2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        c0 c0Var = c0.a;
        j2 j2Var = this.b;
        switch (i) {
            case 0:
                ((coil3.compose.e) obj).getClass();
                j2Var.k(1.0f);
                break;
            case 1:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                b0 b0VarL = b0Var.L();
                j2Var.k(Float.intBitsToFloat((int) ((b0VarL != null ? b0VarL.d(b0Var, 0L) : 0L) >> 32)));
                break;
            case 2:
                ((b0) obj).getClass();
                j2Var.k((int) (r6.h() >> 32));
                break;
            case 3:
                ((b0) obj).getClass();
                j2Var.k((int) (r6.h() >> 32));
                break;
            case 4:
                j2Var.k((int) (((androidx.compose.ui.unit.l) obj).a >> 32));
                break;
            default:
                j2Var.k(((Float) obj).floatValue());
                break;
        }
        return c0Var;
    }
}
