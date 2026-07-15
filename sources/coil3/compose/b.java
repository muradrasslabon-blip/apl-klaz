package coil3.compose;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final b a = new b();

    public final boolean a(Object obj, Object obj2) {
        if (this == obj2) {
            return true;
        }
        if (!(obj instanceof coil3.request.h) || !(obj2 instanceof coil3.request.h)) {
            return kotlin.jvm.internal.n.d(obj, obj2);
        }
        coil3.request.h hVar = (coil3.request.h) obj;
        coil3.request.h hVar2 = (coil3.request.h) obj2;
        return kotlin.jvm.internal.n.d(hVar.a, hVar2.a) && hVar.b.equals(hVar2.b) && kotlin.jvm.internal.n.d(hVar.d, hVar2.d) && hVar.e.equals(hVar2.e) && kotlin.jvm.internal.n.d(hVar.p, hVar2.p) && hVar.q == hVar2.q && hVar.r == hVar2.r;
    }

    public final int b(Object obj) {
        if (!(obj instanceof coil3.request.h)) {
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }
        coil3.request.h hVar = (coil3.request.h) obj;
        int iHashCode = (hVar.b.hashCode() + (hVar.a.hashCode() * 31)) * 31;
        String str = hVar.d;
        return hVar.r.hashCode() + ((hVar.q.hashCode() + ((hVar.p.hashCode() + androidx.appcompat.app.s.f((iHashCode + (str != null ? str.hashCode() : 0)) * 31, hVar.e, 961)) * 31)) * 31);
    }

    public final String toString() {
        return "AsyncImageModelEqualityDelegate.Default";
    }
}
