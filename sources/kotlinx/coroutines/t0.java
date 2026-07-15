package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t0 implements e1 {
    public final boolean a;

    public t0(boolean z) {
        this.a = z;
    }

    @Override // kotlinx.coroutines.e1
    public final x1 c() {
        return null;
    }

    @Override // kotlinx.coroutines.e1
    public final boolean d() {
        return this.a;
    }

    public final String toString() {
        return androidx.appcompat.app.s.v(new StringBuilder("Empty{"), this.a ? "Active" : "New", '}');
    }
}
