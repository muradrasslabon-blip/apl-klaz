package androidx.compose.ui.platform;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a1 {
    public final int a;

    public /* synthetic */ a1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a1) {
            return this.a == ((a1) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return androidx.appcompat.app.s.q("AutoClearFocusBehavior(value=", this.a, ')');
    }
}
