package androidx.compose.material3;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u8 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ x8 b;

    public /* synthetic */ u8(x8 x8Var, int i) {
        this.a = i;
        this.b = x8Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        x8 x8Var = this.b;
        switch (i) {
            case 0:
                return x8Var.c;
            default:
                return Boolean.valueOf(x8Var.d());
        }
    }
}
