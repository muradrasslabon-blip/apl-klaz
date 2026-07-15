package ebk.ui.user_profile.ads.adapter;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends i {
    public final ebk.ui.user_profile.profile_gallery.c c;

    public c(ebk.ui.user_profile.profile_gallery.c cVar) {
        super(3, p.FULL_ROW);
        this.c = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && kotlin.jvm.internal.n.d(this.c, ((c) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "GalleryViewItem(viewState=" + this.c + ")";
    }
}
