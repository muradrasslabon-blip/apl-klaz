package kotlinx.datetime.format;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 implements s1, kotlinx.datetime.internal.format.parser.c {
    public Integer a;
    public Integer b;

    public h0(Integer num, Integer num2) {
        this.a = num;
        this.b = num2;
    }

    @Override // kotlinx.datetime.format.s1
    public final void A(Integer num) {
        this.a = num;
    }

    @Override // kotlinx.datetime.format.s1
    public final Integer C() {
        return this.b;
    }

    @Override // kotlinx.datetime.internal.format.parser.c
    public final Object copy() {
        return new h0(this.a, this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return kotlin.jvm.internal.n.d(this.a, h0Var.a) && kotlin.jvm.internal.n.d(this.b, h0Var.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @Override // kotlinx.datetime.format.s1
    public final void s(Integer num) {
        this.b = num;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Object obj = this.a;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append('-');
        Integer num = this.b;
        sb.append(num != null ? num : "??");
        return sb.toString();
    }

    @Override // kotlinx.datetime.format.s1
    public final Integer v() {
        return this.a;
    }
}
