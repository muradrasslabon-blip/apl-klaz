package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class w9 implements ha {
    public final String a;
    public final SnackbarDuration b;

    public w9(String str, SnackbarDuration snackbarDuration) {
        this.a = str;
        this.b = snackbarDuration;
    }

    @Override // androidx.compose.material3.ha
    public final String a() {
        return null;
    }

    @Override // androidx.compose.material3.ha
    public final boolean b() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w9.class != obj.getClass()) {
            return false;
        }
        w9 w9Var = (w9) obj;
        return kotlin.jvm.internal.n.d(this.a, w9Var.a) && this.b == w9Var.b;
    }

    @Override // androidx.compose.material3.ha
    public final SnackbarDuration getDuration() {
        return this.b;
    }

    @Override // androidx.compose.material3.ha
    public final String getMessage() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + androidx.appcompat.app.s.e(this.a.hashCode() * 961, 31, false);
    }
}
