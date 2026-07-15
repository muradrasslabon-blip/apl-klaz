package androidx.compose.ui.text.input;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final j g = new j(false, 0, true, 1, 1, androidx.compose.ui.text.intl.b.c);
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final androidx.compose.ui.text.intl.b f;

    public j(boolean z, int i, boolean z2, int i2, int i3, androidx.compose.ui.text.intl.b bVar) {
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = i2;
        this.e = i3;
        this.f = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.a == jVar.a && this.b == jVar.b && this.c == jVar.c && this.d == jVar.d && this.e == jVar.e && kotlin.jvm.internal.n.d(this.f, jVar.f);
    }

    public final int hashCode() {
        return this.f.a.hashCode() + androidx.appcompat.app.s.c(this.e, androidx.appcompat.app.s.c(this.d, androidx.appcompat.app.s.e(androidx.appcompat.app.s.c(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.a + ", capitalization=" + ((Object) k.a(this.b)) + ", autoCorrect=" + this.c + ", keyboardType=" + ((Object) l.a(this.d)) + ", imeAction=" + ((Object) i.a(this.e)) + ", platformImeOptions=null, hintLocales=" + this.f + ')';
    }
}
