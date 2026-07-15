package ebk.ui.preferences.settings.delete_account.state;

import ebk.ui.preferences.settings.delete_account.g;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final g a;
    public final boolean b;

    public a(g gVar, boolean z) {
        gVar.getClass();
        this.a = gVar;
        this.b = z;
    }

    public static a a(a aVar, g gVar, boolean z, int i) {
        if ((i & 1) != 0) {
            gVar = aVar.a;
        }
        if ((i & 2) != 0) {
            z = aVar.b;
        }
        aVar.getClass();
        gVar.getClass();
        return new a(gVar, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DeleteAccountModelState(currentStep=" + this.a + ", loading=" + this.b + ")";
    }
}
