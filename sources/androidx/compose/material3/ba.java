package androidx.compose.material3;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ba implements Function1 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ androidx.compose.ui.layout.s1 b;
    public final /* synthetic */ androidx.compose.ui.layout.s1 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ androidx.compose.ui.layout.s1 g;
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;

    public /* synthetic */ ba(androidx.compose.ui.layout.s1 s1Var, int i, androidx.compose.ui.layout.s1 s1Var2, int i2, int i3, androidx.compose.ui.layout.s1 s1Var3, int i4, int i5) {
        this.b = s1Var;
        this.d = i;
        this.c = s1Var2;
        this.e = i2;
        this.f = i3;
        this.g = s1Var3;
        this.h = i4;
        this.i = i5;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        int i2 = this.i;
        int i3 = this.h;
        androidx.compose.ui.layout.s1 s1Var = this.g;
        int i4 = this.f;
        int i5 = this.e;
        int i6 = this.d;
        androidx.compose.ui.layout.s1 s1Var2 = this.c;
        androidx.compose.ui.layout.s1 s1Var3 = this.b;
        androidx.compose.ui.layout.r1 r1Var = (androidx.compose.ui.layout.r1) obj;
        switch (i) {
            case 0:
                androidx.compose.ui.layout.r1.j(r1Var, s1Var3, 0, i6);
                if (s1Var2 != null) {
                    androidx.compose.ui.layout.r1.j(r1Var, s1Var2, i5, i4);
                }
                if (s1Var != null) {
                    androidx.compose.ui.layout.r1.j(r1Var, s1Var, i3, i2);
                }
                break;
            default:
                r1Var.getClass();
                if (s1Var3 != null) {
                    int i7 = (i2 - s1Var3.b) / 2;
                    if (i7 < 0) {
                        i7 = 0;
                    }
                    androidx.compose.ui.layout.r1.j(r1Var, s1Var3, 0, i7);
                }
                if (s1Var2 != null) {
                    int i8 = (i6 - i5) - i4;
                    int i9 = (i2 - s1Var2.b) / 2;
                    if (i9 < 0) {
                        i9 = 0;
                    }
                    androidx.compose.ui.layout.r1.j(r1Var, s1Var2, i8, i9);
                }
                int i10 = (i2 - s1Var.b) / 2;
                androidx.compose.ui.layout.r1.j(r1Var, s1Var, i3, i10 >= 0 ? i10 : 0);
                break;
        }
        return c0Var;
    }

    public /* synthetic */ ba(androidx.compose.ui.layout.s1 s1Var, androidx.compose.ui.layout.s1 s1Var2, int i, int i2, int i3, androidx.compose.ui.layout.s1 s1Var3, int i4, int i5) {
        this.b = s1Var;
        this.c = s1Var2;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = s1Var3;
        this.h = i4;
        this.i = i5;
    }
}
