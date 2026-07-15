package androidx.compose.material3;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ androidx.compose.runtime.l2 b;

    public /* synthetic */ u6(androidx.compose.runtime.l2 l2Var, int i) {
        this.a = i;
        this.b = l2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        androidx.compose.runtime.l2 l2Var = this.b;
        switch (i) {
            case 0:
                l2Var.k((int) (((androidx.compose.ui.unit.l) obj).a >> 32));
                break;
            case 1:
                androidx.compose.ui.layout.b0 b0Var = (androidx.compose.ui.layout.b0) obj;
                b0Var.getClass();
                l2Var.k((int) (b0Var.h() & 4294967295L));
                break;
            case 2:
                l2Var.k(((Integer) obj).intValue());
                break;
            case 3:
                l2Var.k(((Integer) obj).intValue());
                break;
            case 4:
                l2Var.k(((Integer) obj).intValue());
                break;
            case 5:
                l2Var.k(((Integer) obj).intValue());
                break;
            case 6:
                androidx.compose.ui.layout.b0 b0Var2 = (androidx.compose.ui.layout.b0) obj;
                b0Var2.getClass();
                l2Var.k((int) (b0Var2.h() & 4294967295L));
                break;
            case 7:
                l2Var.k(((Integer) obj).intValue());
                break;
            case 8:
                l2Var.k((int) (((androidx.compose.ui.unit.l) obj).a & 4294967295L));
                break;
            case 9:
                androidx.compose.ui.layout.b0 b0Var3 = (androidx.compose.ui.layout.b0) obj;
                b0Var3.getClass();
                l2Var.k((int) (b0Var3.h() & 4294967295L));
                break;
            case 10:
                androidx.compose.ui.layout.b0 b0Var4 = (androidx.compose.ui.layout.b0) obj;
                b0Var4.getClass();
                l2Var.k((int) Float.intBitsToFloat((int) (b0Var4.O(0L) & 4294967295L)));
                break;
            case 11:
                androidx.compose.ui.layout.b0 b0Var5 = (androidx.compose.ui.layout.b0) obj;
                b0Var5.getClass();
                l2Var.k((int) (b0Var5.h() & 4294967295L));
                break;
            case 12:
                androidx.compose.ui.layout.b0 b0Var6 = (androidx.compose.ui.layout.b0) obj;
                b0Var6.getClass();
                l2Var.k((int) (b0Var6.h() >> 32));
                break;
            case 13:
                androidx.compose.ui.layout.b0 b0Var7 = (androidx.compose.ui.layout.b0) obj;
                b0Var7.getClass();
                l2Var.k((int) (b0Var7.h() & 4294967295L));
                break;
            default:
                l2Var.k(((Integer) obj).intValue());
                break;
        }
        return c0Var;
    }
}
