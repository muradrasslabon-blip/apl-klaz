package androidx.compose.ui.platform;

import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class u2 extends kotlin.jvm.internal.p implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ kotlin.jvm.internal.j0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u2(int i, kotlin.jvm.internal.j0 j0Var) {
        super(0);
        this.b = i;
        this.c = j0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CountDownLatch countDownLatch;
        int i = this.b;
        kotlin.c0 c0Var = kotlin.c0.a;
        kotlin.jvm.internal.j0 j0Var = this.c;
        switch (i) {
            case 0:
                ((Function0) j0Var.a).invoke();
                break;
            default:
                com.microsoft.clarity.helpers.x xVar = (com.microsoft.clarity.helpers.x) j0Var.a;
                if (xVar != null && (countDownLatch = xVar.d) != null) {
                    countDownLatch.countDown();
                }
                break;
        }
        return c0Var;
    }
}
