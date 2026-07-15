package de.kleinanzeigen.imagepicker.imageslider;

import androidx.compose.runtime.b1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ f b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ b1 e;

    public /* synthetic */ m(f fVar, int i, String str, b1 b1Var, int i2) {
        this.a = i2;
        this.b = fVar;
        this.c = i;
        this.d = str;
        this.e = b1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.d;
        b1 b1Var = this.e;
        int i2 = this.c;
        f fVar = this.b;
        switch (i) {
            case 0:
                fVar.c(i2, i2 - 1);
                b1Var.setValue(str);
                break;
            default:
                fVar.c(i2, i2 + 1);
                b1Var.setValue(str);
                break;
        }
        return Boolean.TRUE;
    }
}
