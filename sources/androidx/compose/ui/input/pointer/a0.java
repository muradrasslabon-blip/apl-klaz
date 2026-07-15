package androidx.compose.ui.input.pointer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {
    public final int a;

    public /* synthetic */ a0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a0) {
            return this.a == ((a0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return androidx.appcompat.app.s.q("PointerKeyboardModifiers(packedValue=", this.a, ')');
    }
}
