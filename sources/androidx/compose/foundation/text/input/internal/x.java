package androidx.compose.foundation.text.input.internal;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kotlin.jvm.internal.h0 b;
    public final /* synthetic */ kotlin.jvm.internal.h0 c;

    public /* synthetic */ x(kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, int i) {
        this.a = i;
        this.b = h0Var;
        this.c = h0Var2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        kotlin.jvm.internal.h0 h0Var = this.c;
        kotlin.jvm.internal.h0 h0Var2 = this.b;
        kotlin.text.j jVar = (kotlin.text.j) obj;
        switch (i) {
            case 0:
                if (h0Var2.a == -1) {
                    h0Var2.a = ((kotlin.text.k) jVar).b().a;
                }
                h0Var.a = ((kotlin.text.k) jVar).b().b + 1;
                break;
            default:
                if (h0Var2.a == -1) {
                    h0Var2.a = ((kotlin.text.k) jVar).b().a;
                }
                h0Var.a = ((kotlin.text.k) jVar).b().b + 1;
                break;
        }
        return "";
    }
}
