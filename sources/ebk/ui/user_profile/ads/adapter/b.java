package ebk.ui.user_profile.ads.adapter;

import ebk.ui.custom_views.EBKEmptyView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends i {
    public final EBKEmptyView.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(EBKEmptyView.a aVar) {
        super(4, p.FULL_ROW);
        aVar.getClass();
        this.c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.c == ((b) obj).c;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "EmptyViewItem(emptyViewType=" + this.c + ")";
    }
}
