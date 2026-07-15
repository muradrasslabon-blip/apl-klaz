package ebk.ui.common.image_gallery.state;

import kotlin.jvm.internal.n;
import kotlinx.collections.immutable.b;
import kotlinx.collections.immutable.implementations.immutableList.g;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final b a;
    public final int b;

    public a(int i, b bVar) {
        bVar.getClass();
        this.a = bVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ImageGalleryViewState(imageUris=" + this.a + ", selectedIndex=" + this.b + ")";
    }

    public a() {
        this(0, g.b);
    }
}
