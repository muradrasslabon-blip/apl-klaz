package ebk.ui.common.compose;

import androidx.compose.material3.l8;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements l8 {
    public final /* synthetic */ Long a;
    public final /* synthetic */ Long b;

    public k(Long l, Long l2) {
        this.a = l;
        this.b = l2;
    }

    @Override // androidx.compose.material3.l8
    public final boolean a(long j) {
        Long l = this.a;
        if (l != null && j > l.longValue()) {
            return false;
        }
        Long l2 = this.b;
        return l2 == null || j >= l2.longValue();
    }
}
