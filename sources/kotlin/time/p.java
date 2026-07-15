package kotlin.time;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements q {
    public static final p b = new p(0);
    public final /* synthetic */ int a;

    public /* synthetic */ p(int i) {
        this.a = i;
    }

    @Override // kotlin.time.q
    public o a() {
        return new o(n.b());
    }

    public String toString() {
        switch (this.a) {
            case 0:
                int i = n.b;
                return "TimeSource(System.nanoTime())";
            default:
                return super.toString();
        }
    }
}
