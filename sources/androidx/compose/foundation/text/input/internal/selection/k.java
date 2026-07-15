package androidx.compose.foundation.text.input.internal.selection;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.i0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ i0 b;
    public final /* synthetic */ i0 c;
    public final /* synthetic */ z d;

    public /* synthetic */ k(i0 i0Var, z zVar, i0 i0Var2, int i) {
        this.a = i;
        this.b = i0Var;
        this.d = zVar;
        this.c = i0Var2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        i0 i0Var = this.c;
        z zVar = this.d;
        i0 i0Var2 = this.b;
        switch (i) {
            case 0:
                z.l(zVar, i0Var2, i0Var);
                break;
            case 1:
                z.l(zVar, i0Var2, i0Var);
                break;
            case 2:
                z.m(zVar, i0Var2, i0Var);
                break;
            default:
                z.m(zVar, i0Var2, i0Var);
                break;
        }
        return c0Var;
    }

    public /* synthetic */ k(i0 i0Var, i0 i0Var2, z zVar, int i) {
        this.a = i;
        this.b = i0Var;
        this.c = i0Var2;
        this.d = zVar;
    }
}
