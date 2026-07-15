package androidx.compose.ui.text;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public f(int i, int i2, Object obj, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
        if (i <= i2) {
            return;
        }
        androidx.compose.ui.text.internal.a.a("Reversed range is not supported");
    }

    public static f a(f fVar, c cVar, int i, int i2, int i3) {
        Object obj = cVar;
        if ((i3 & 1) != 0) {
            obj = fVar.a;
        }
        if ((i3 & 2) != 0) {
            i = fVar.b;
        }
        if ((i3 & 4) != 0) {
            i2 = fVar.c;
        }
        String str = fVar.d;
        fVar.getClass();
        return new f(i, i2, obj, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.n.d(this.a, fVar.a) && this.b == fVar.b && this.c == fVar.c && kotlin.jvm.internal.n.d(this.d, fVar.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + androidx.appcompat.app.s.c(this.c, androidx.appcompat.app.s.c(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Range(item=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        sb.append(this.c);
        sb.append(", tag=");
        return androidx.appcompat.app.s.v(sb, this.d, ')');
    }

    public f(Object obj, int i, int i2) {
        this(i, i2, obj, "");
    }
}
