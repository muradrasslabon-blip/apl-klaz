package ebk.ui.payment.dispute.create_dispute.state;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public final String a;
    public final boolean b;

    public h(int i, String str, boolean z) {
        str = (i & 1) != 0 ? "" : str;
        z = (i & 4) != 0 ? false : z;
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.a.equals(hVar.a) && this.b == hVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + s.e(this.a.hashCode() * 31, 31, false);
    }

    public final String toString() {
        return androidx.room.coroutines.f.n("CreateDisputeStep2ScreenViewState(userInputText=", this.a, ", isLoading=false, hasValidationError=", this.b, ")");
    }
}
