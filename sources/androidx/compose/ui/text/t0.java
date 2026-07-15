package androidx.compose.ui.text;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 implements c {
    public final String a;

    public /* synthetic */ t0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t0) {
            return kotlin.jvm.internal.n.d(this.a, ((t0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return androidx.appcompat.app.s.k(')', "StringAnnotation(value=", this.a);
    }
}
