package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class z1 {
    public final a0 a;
    public o b;
    public o c;
    public o d;
    public final float e;

    public z1(a0 a0Var) {
        this.a = a0Var;
        this.e = a0Var.f();
    }

    public final o a(long j, o oVar, o oVar2) {
        if (this.c == null) {
            this.c = oVar.c();
        }
        o oVar3 = this.c;
        if (oVar3 == null) {
            kotlin.jvm.internal.n.i("velocityVector");
            throw null;
        }
        int iB = oVar3.b();
        int i = 0;
        while (true) {
            o oVar4 = this.c;
            if (i >= iB) {
                if (oVar4 != null) {
                    return oVar4;
                }
                kotlin.jvm.internal.n.i("velocityVector");
                throw null;
            }
            if (oVar4 == null) {
                kotlin.jvm.internal.n.i("velocityVector");
                throw null;
            }
            oVar.getClass();
            oVar4.e(this.a.j(j, oVar2.a(i)), i);
            i++;
        }
    }
}
