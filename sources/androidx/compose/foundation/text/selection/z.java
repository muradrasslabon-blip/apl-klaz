package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class z {
    public final long a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final androidx.compose.ui.text.w0 f;

    public z(long j, int i, int i2, int i3, int i4, androidx.compose.ui.text.w0 w0Var) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = w0Var;
    }

    public final b0 a(int i) {
        return new b0(e1.w(this.f, i), i, this.a);
    }

    public final i b() {
        int i = this.c;
        int i2 = this.d;
        return i < i2 ? i.NOT_CROSSED : i > i2 ? i.CROSSED : i.COLLAPSED;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionInfo(id=");
        sb.append(this.a);
        sb.append(", range=(");
        int i = this.c;
        sb.append(i);
        sb.append('-');
        androidx.compose.ui.text.w0 w0Var = this.f;
        sb.append(e1.w(w0Var, i));
        sb.append(',');
        int i2 = this.d;
        sb.append(i2);
        sb.append('-');
        sb.append(e1.w(w0Var, i2));
        sb.append("), prevOffset=");
        return androidx.appcompat.app.s.u(sb, this.e, ')');
    }
}
