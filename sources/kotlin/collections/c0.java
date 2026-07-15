package kotlin.collections;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class c0 extends b0 {
    public static final int A(int i, List list) {
        if (i >= 0 && i <= list.size() - 1) {
            return (list.size() - 1) - i;
        }
        StringBuilder sbZ = androidx.appcompat.app.s.z(i, "Element index ", " must be in range [");
        sbZ.append(new kotlin.ranges.f(0, list.size() - 1, 1));
        sbZ.append("].");
        throw new IndexOutOfBoundsException(sbZ.toString());
    }

    public static final int B(int i, List list) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        StringBuilder sbZ = androidx.appcompat.app.s.z(i, "Position index ", " must be in range [");
        sbZ.append(new kotlin.ranges.f(0, list.size(), 1));
        sbZ.append("].");
        throw new IndexOutOfBoundsException(sbZ.toString());
    }
}
