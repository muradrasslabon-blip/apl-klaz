package androidx.compose.ui.layout;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    public final /* synthetic */ int a;
    public final q b;
    public final q c;
    public final q d;
    public final q e;
    public final Serializable f;

    /* JADX WARN: Multi-variable type inference failed */
    public r(r[] rVarArr) {
        int i = 0;
        this.a = 0;
        this.f = rVarArr;
        int length = rVarArr.length;
        q[] qVarArr = new q[length];
        for (int i2 = 0; i2 < length; i2++) {
            qVarArr[i2] = ((r[]) this.f)[i2].b();
        }
        int i3 = 1;
        this.b = new q(1, new g2(qVarArr, i));
        int length2 = ((r[]) this.f).length;
        q[] qVarArr2 = new q[length2];
        for (int i4 = 0; i4 < length2; i4++) {
            qVarArr2[i4] = ((r[]) this.f)[i4].d();
        }
        this.c = new q(0, new p(qVarArr2, i));
        int length3 = ((r[]) this.f).length;
        q[] qVarArr3 = new q[length3];
        for (int i5 = 0; i5 < length3; i5++) {
            qVarArr3[i5] = ((r[]) this.f)[i5].c();
        }
        this.d = new q(1, new g2(qVarArr3, i3));
        int length4 = ((r[]) this.f).length;
        q[] qVarArr4 = new q[length4];
        for (int i6 = 0; i6 < length4; i6++) {
            qVarArr4[i6] = ((r[]) this.f)[i6].a();
        }
        this.e = new q(0, new p(qVarArr4, i3));
    }

    public final q a() {
        int i = this.a;
        return this.e;
    }

    public final q b() {
        int i = this.a;
        return this.b;
    }

    public final q c() {
        int i = this.a;
        return this.d;
    }

    public final q d() {
        int i = this.a;
        return this.c;
    }

    public final String toString() {
        int i = this.a;
        Object obj = this.f;
        switch (i) {
            case 0:
                return kotlin.collections.t.F((r[]) obj, null, "innermostOf(", ")", null, 57);
            default:
                return androidx.appcompat.app.s.k(')', "RectRulers(", (String) obj);
        }
    }

    public r(String str) {
        this.a = 1;
        this.f = str;
        this.b = new q(1, null);
        this.c = new q(0, null);
        this.d = new q(1, null);
        this.e = new q(0, null);
    }
}
