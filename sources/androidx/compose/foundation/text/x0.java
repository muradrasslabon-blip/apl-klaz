package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ androidx.compose.foundation.contextmenu.s b;

    public /* synthetic */ x0(androidx.compose.foundation.contextmenu.s sVar, int i) {
        this.a = i;
        this.b = sVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        androidx.compose.foundation.contextmenu.p pVar = androidx.compose.foundation.contextmenu.p.a;
        androidx.compose.foundation.contextmenu.s sVar = this.b;
        switch (i) {
            case 0:
                ((androidx.compose.runtime.o2) sVar.a).setValue(pVar);
                break;
            case 1:
                ((androidx.compose.runtime.o2) sVar.a).setValue(pVar);
                break;
            default:
                ((androidx.compose.runtime.o2) sVar.a).setValue(pVar);
                break;
        }
        return c0Var;
    }
}
