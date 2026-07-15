package ebk.ui.adp.compose;

import androidx.compose.animation.core.m1;
import androidx.compose.runtime.k0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.google.accompanist.systemuicontroller.a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ w(com.google.accompanist.systemuicontroller.a aVar, boolean z, int i) {
        this.a = i;
        this.b = aVar;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        k0 k0Var = (k0) obj;
        switch (this.a) {
            case 0:
                k0Var.getClass();
                com.google.accompanist.systemuicontroller.a.a(this.b, androidx.compose.ui.graphics.w.i, this.c);
                return new m1(1);
            default:
                k0Var.getClass();
                com.google.accompanist.systemuicontroller.a.a(this.b, androidx.compose.ui.graphics.w.i, this.c);
                return new m1(3);
        }
    }
}
