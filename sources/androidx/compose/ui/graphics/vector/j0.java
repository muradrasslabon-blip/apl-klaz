package androidx.compose.ui.graphics.vector;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends h0 {
    public final String a;
    public final List b;
    public final int c;
    public final androidx.compose.ui.graphics.s d;
    public final float e;
    public final androidx.compose.ui.graphics.s f;
    public final float g;
    public final float h;
    public final int i;
    public final int j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;

    public j0(String str, List list, int i, androidx.compose.ui.graphics.s sVar, float f, androidx.compose.ui.graphics.s sVar2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = sVar;
        this.e = f;
        this.f = sVar2;
        this.g = f2;
        this.h = f3;
        this.i = i2;
        this.j = i3;
        this.k = f4;
        this.l = f5;
        this.m = f6;
        this.n = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j0.class != obj.getClass()) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return this.a.equals(j0Var.a) && kotlin.jvm.internal.n.d(this.d, j0Var.d) && this.e == j0Var.e && kotlin.jvm.internal.n.d(this.f, j0Var.f) && this.g == j0Var.g && this.h == j0Var.h && this.i == j0Var.i && this.j == j0Var.j && this.k == j0Var.k && this.l == j0Var.l && this.m == j0Var.m && this.n == j0Var.n && this.c == j0Var.c && kotlin.jvm.internal.n.d(this.b, j0Var.b);
    }

    public final int hashCode() {
        int iD = androidx.appcompat.app.s.d(this.a.hashCode() * 31, 31, this.b);
        androidx.compose.ui.graphics.s sVar = this.d;
        int iB = androidx.appcompat.app.s.b(this.e, (iD + (sVar != null ? sVar.hashCode() : 0)) * 31, 31);
        androidx.compose.ui.graphics.s sVar2 = this.f;
        return Integer.hashCode(this.c) + androidx.appcompat.app.s.b(this.n, androidx.appcompat.app.s.b(this.m, androidx.appcompat.app.s.b(this.l, androidx.appcompat.app.s.b(this.k, androidx.appcompat.app.s.c(this.j, androidx.appcompat.app.s.c(this.i, androidx.appcompat.app.s.b(this.h, androidx.appcompat.app.s.b(this.g, (iB + (sVar2 != null ? sVar2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
