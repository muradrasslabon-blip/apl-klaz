package kotlinx.datetime.format;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o implements h, b1, j1, kotlinx.datetime.internal.format.parser.c {
    public final e0 a;
    public final f0 b;
    public final g0 c;
    public String d;

    public o(e0 e0Var, f0 f0Var, g0 g0Var, String str) {
        this.a = e0Var;
        this.b = f0Var;
        this.c = g0Var;
        this.d = str;
    }

    @Override // kotlinx.datetime.format.s1
    public final void A(Integer num) {
        this.a.a.a = num;
    }

    @Override // kotlinx.datetime.format.j1
    public final Integer B() {
        return this.c.c;
    }

    @Override // kotlinx.datetime.format.s1
    public final Integer C() {
        return this.a.a.b;
    }

    @Override // kotlinx.datetime.format.b1
    public final void D(Integer num) {
        this.b.a = num;
    }

    @Override // kotlinx.datetime.format.b1
    public final Integer E() {
        return this.b.a;
    }

    @Override // kotlinx.datetime.format.j1
    public final Boolean F() {
        return this.c.a;
    }

    @Override // kotlinx.datetime.format.b1
    public final void a(g gVar) {
        this.b.c = gVar;
    }

    @Override // kotlinx.datetime.format.j1
    public final Integer b() {
        return this.c.d;
    }

    @Override // kotlinx.datetime.format.j1
    public final void c(Integer num) {
        this.c.c = num;
    }

    @Override // kotlinx.datetime.internal.format.parser.c
    public final Object copy() {
        e0 e0VarCopy = this.a.copy();
        f0 f0Var = this.b;
        f0 f0Var2 = new f0(f0Var.a, f0Var.b, f0Var.c, f0Var.d, f0Var.e, f0Var.f);
        g0 g0Var = this.c;
        return new o(e0VarCopy, f0Var2, new g0(g0Var.a, g0Var.b, g0Var.c, g0Var.d), this.d);
    }

    @Override // kotlinx.datetime.format.j1
    public final void d(Integer num) {
        this.c.b = num;
    }

    @Override // kotlinx.datetime.format.h
    public final Integer e() {
        return this.a.c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return oVar.a.equals(this.a) && oVar.b.equals(this.b) && oVar.c.equals(this.c) && kotlin.jvm.internal.n.d(oVar.d, this.d);
    }

    @Override // kotlinx.datetime.format.b1
    public final Integer f() {
        return this.b.f;
    }

    @Override // kotlinx.datetime.format.b1
    public final Integer g() {
        return this.b.b;
    }

    @Override // kotlinx.datetime.format.h
    public final void h(Integer num) {
        this.a.b = num;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ this.b.hashCode()) ^ this.c.hashCode();
        String str = this.d;
        return (str != null ? str.hashCode() : 0) ^ iHashCode;
    }

    @Override // kotlinx.datetime.format.j1
    public final Integer i() {
        return this.c.b;
    }

    @Override // kotlinx.datetime.format.h
    public final void j(Integer num) {
        this.a.c = num;
    }

    @Override // kotlinx.datetime.format.b1
    public final void k(kotlinx.datetime.internal.a aVar) {
        this.b.k(aVar);
    }

    @Override // kotlinx.datetime.format.b1
    public final Integer l() {
        return this.b.e;
    }

    @Override // kotlinx.datetime.format.b1
    public final void m(Integer num) {
        this.b.e = num;
    }

    @Override // kotlinx.datetime.format.h
    public final void n(Integer num) {
        this.a.d = num;
    }

    @Override // kotlinx.datetime.format.b1
    public final g o() {
        return this.b.c;
    }

    @Override // kotlinx.datetime.format.j1
    public final void p(Integer num) {
        this.c.d = num;
    }

    @Override // kotlinx.datetime.format.b1
    public final void q(Integer num) {
        this.b.b = num;
    }

    @Override // kotlinx.datetime.format.b1
    public final void r(Integer num) {
        this.b.f = num;
    }

    @Override // kotlinx.datetime.format.s1
    public final void s(Integer num) {
        this.a.a.b = num;
    }

    @Override // kotlinx.datetime.format.b1
    public final Integer t() {
        return this.b.d;
    }

    @Override // kotlinx.datetime.format.b1
    public final void u(Integer num) {
        this.b.d = num;
    }

    @Override // kotlinx.datetime.format.s1
    public final Integer v() {
        return this.a.a.a;
    }

    @Override // kotlinx.datetime.format.b1
    public final kotlinx.datetime.internal.a w() {
        return this.b.w();
    }

    @Override // kotlinx.datetime.format.j1
    public final void x(Boolean bool) {
        this.c.a = bool;
    }

    @Override // kotlinx.datetime.format.h
    public final Integer y() {
        return this.a.b;
    }

    @Override // kotlinx.datetime.format.h
    public final Integer z() {
        return this.a.d;
    }
}
