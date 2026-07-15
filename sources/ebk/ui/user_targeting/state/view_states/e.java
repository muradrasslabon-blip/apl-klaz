package ebk.ui.user_targeting.state.view_states;

import androidx.appcompat.app.s;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public final boolean a;
    public final boolean b;
    public final ArrayList c;

    public e(boolean z, boolean z2, ArrayList arrayList) {
        this.a = z;
        this.b = z2;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.b == eVar.b && this.c.equals(eVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + s.e(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbM = com.adyen.checkout.components.core.internal.data.model.i.m("UserTargetingHistoryViewState(isLoadMoreVisible=", ", isMoreDataIsLoading=", ", histogram=", this.a, this.b);
        sbM.append(this.c);
        sbM.append(")");
        return sbM.toString();
    }
}
