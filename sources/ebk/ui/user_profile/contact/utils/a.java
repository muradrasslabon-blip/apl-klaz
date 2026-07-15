package ebk.ui.user_profile.contact.utils;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final Function1 a;
    public final Function1 b;
    public final n c;

    public a(Function1 function1, Function1 function12, n nVar) {
        function1.getClass();
        function12.getClass();
        nVar.getClass();
        this.a = function1;
        this.b = function12;
        this.c = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.n.d(this.a, aVar.a) && kotlin.jvm.internal.n.d(this.b, aVar.b) && kotlin.jvm.internal.n.d(this.c, aVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ContactScreenViewEvents(launchDialer=" + this.a + ", openInCustomTab=" + this.b + ", openInGoogleMaps=" + this.c + ")";
    }
}
