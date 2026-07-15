package androidx.compose.ui.text;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final Object a;
    public final int b;
    public int c;
    public final String d;

    public /* synthetic */ d(int i, int i2, int i3, Object obj, String str) {
        this(i, (i3 & 4) != 0 ? Integer.MIN_VALUE : i2, obj, (i3 & 8) != 0 ? "" : str);
    }

    public final f a(int i) {
        int i2 = this.c;
        if (i2 != Integer.MIN_VALUE) {
            i = i2;
        }
        if (!(i != Integer.MIN_VALUE)) {
            androidx.compose.ui.text.internal.a.c("Item.end should be set first");
        }
        return new f(this.b, i, this.a, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.n.d(this.a, dVar.a) && this.b == dVar.b && this.c == dVar.c && kotlin.jvm.internal.n.d(this.d, dVar.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + androidx.appcompat.app.s.c(this.c, androidx.appcompat.app.s.c(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MutableRange(item=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        sb.append(this.c);
        sb.append(", tag=");
        return androidx.appcompat.app.s.v(sb, this.d, ')');
    }

    public d(int i, int i2, Object obj, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
    }
}
