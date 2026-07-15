package ebk.ui.msgbox.conversations.entities.view;

import de.kleinanzeigen.liberty.f;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements c {
    public final f a;

    public b(f fVar) {
        fVar.getClass();
        this.a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && n.d(this.a, ((b) obj).a);
    }

    @Override // ebk.ui.msgbox.conversations.entities.view.c
    public final String getId() {
        return this.a.i;
    }

    public final int hashCode() {
        return this.a.i.hashCode();
    }

    public final String toString() {
        return "SponsoredAdItem(libertyAdSlot=" + this.a + ")";
    }
}
