package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements kotlin.coroutines.e, p2 {
    public static final androidx.camera.core.internal.c b = new androidx.camera.core.internal.c(20);
    public static final /* synthetic */ g c = new g(1);
    public static final g d = new g(2);
    public static final g e = new g(3);
    public static final g f = new g(4);
    public static final g g = new g(5);
    public final /* synthetic */ int a;

    public /* synthetic */ g(int i) {
        this.a = i;
    }

    @Override // androidx.compose.runtime.p2
    public boolean b(Object obj, Object obj2) {
        switch (this.a) {
            case 2:
                return false;
            case 3:
                return obj == obj2;
            default:
                return kotlin.jvm.internal.n.d(obj, obj2);
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "NeverEqualPolicy";
            case 3:
                return "ReferentialEqualityPolicy";
            case 4:
            case 6:
            default:
                return super.toString();
            case 5:
                return "StructuralEqualityPolicy";
            case 7:
                return "Empty";
        }
    }
}
