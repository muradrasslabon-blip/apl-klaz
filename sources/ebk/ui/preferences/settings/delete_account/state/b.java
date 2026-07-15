package ebk.ui.preferences.settings.delete_account.state;

import androidx.appcompat.app.s;
import ebk.ui.preferences.settings.delete_account.g;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final boolean a;
    public final g b;
    public final boolean c;

    public b(boolean z, g gVar, boolean z2) {
        gVar.getClass();
        this.a = z;
        this.b = gVar;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteAccountViewState(toolbarVisible=");
        sb.append(this.a);
        sb.append(", currentStep=");
        sb.append(this.b);
        sb.append(", loading=");
        return s.y(sb, this.c, ")");
    }
}
