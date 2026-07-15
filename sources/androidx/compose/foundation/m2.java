package androidx.compose.foundation;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ o2 b;

    public /* synthetic */ m2(o2 o2Var, int i) {
        this.a = i;
        this.b = o2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iJ;
        int i = this.a;
        o2 o2Var = this.b;
        switch (i) {
            case 0:
                return Boolean.valueOf(o2Var.a.j() < o2Var.e.j());
            case 1:
                return Boolean.valueOf(o2Var.a.j() > 0);
            case 2:
                iJ = o2Var.a.j();
                break;
            default:
                iJ = o2Var.e.j();
                break;
        }
        return Float.valueOf(iJ);
    }
}
