package ebk.ui.adp.state;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public final kotlinx.collections.immutable.b a;
    public final int b;
    public final String c;

    public d(int i, String str, kotlinx.collections.immutable.b bVar) {
        bVar.getClass();
        this.a = bVar;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.n.d(this.a, dVar.a) && this.b == dVar.b && this.c.equals(dVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + s.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ADPImagePagerViewState(galleryImages=");
        sb.append(this.a);
        sb.append(", selectedPositionInGallery=");
        sb.append(this.b);
        sb.append(", pageIndicatorTextGallery=");
        return b0.d(this.c, ")", sb);
    }
}
