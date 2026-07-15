package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ d1 b;

    public /* synthetic */ c1(d1 d1Var, int i) {
        this.a = i;
        this.b = d1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        d1 d1Var = this.b;
        switch (i) {
            case 0:
                return Float.valueOf(d1Var.p.e());
            case 1:
                return Float.valueOf(d1Var.p.b());
            default:
                return Float.valueOf(d1Var.p.d() - d1Var.p.a());
        }
    }
}
