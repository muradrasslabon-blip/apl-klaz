package androidx.compose.material3;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ma implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ androidx.compose.ui.unit.c b;

    public /* synthetic */ ma(androidx.compose.ui.unit.c cVar, int i) {
        this.a = i;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        androidx.compose.ui.unit.c cVar = this.b;
        switch (i) {
            case 0:
                ((Float) obj).getClass();
                return Float.valueOf(cVar.B0(56.0f));
            default:
                ((Integer) obj).getClass();
                return Integer.valueOf(cVar.X(96.0f));
        }
    }
}
