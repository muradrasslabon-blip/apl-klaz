package androidx.compose.foundation.text.input.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ m1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ e1(m1 m1Var, int i, int i2) {
        this.a = i2;
        this.b = m1Var;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        int i2 = this.c;
        m1 m1Var = this.b;
        switch (i) {
            case 0:
                m1Var.J.a.h1(i2);
                return kotlin.c0.a;
            default:
                m1Var.l1(i2);
                return Boolean.TRUE;
        }
    }
}
