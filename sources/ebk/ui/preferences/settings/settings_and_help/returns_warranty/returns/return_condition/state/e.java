package ebk.ui.preferences.settings.settings_and_help.returns_warranty.returns.return_condition.state;

import androidx.camera.camera2.adapter.b0;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public final List a;
    public final f b;
    public final String c;

    public e(List list, f fVar, String str) {
        list.getClass();
        this.a = list;
        this.b = fVar;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return n.d(this.a, eVar.a) && this.b == eVar.b && this.c.equals(eVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        f fVar = this.b;
        return this.c.hashCode() + ((iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReturnDurationViewState(durations=");
        sb.append(this.a);
        sb.append(", selectedDuration=");
        sb.append(this.b);
        sb.append(", error=");
        return b0.d(this.c, ")", sb);
    }
}
