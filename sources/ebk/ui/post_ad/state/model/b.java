package ebk.ui.post_ad.state.model;

import androidx.camera.camera2.pipe.g1;
import ebk.ui.post_ad.entities.CategoryPath;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final String a;
    public final String b;
    public final CategoryPath c;

    static {
        ebk.ui.post_ad.entities.b bVar = CategoryPath.Companion;
    }

    public b(String str, String str2, CategoryPath categoryPath) {
        str.getClass();
        str2.getClass();
        categoryPath.getClass();
        this.a = str;
        this.b = str2;
        this.c = categoryPath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.n.d(this.a, bVar.a) && kotlin.jvm.internal.n.d(this.b, bVar.b) && kotlin.jvm.internal.n.d(this.c, bVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + g1.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("PostAdAiChanges(title=", this.a, ", description=", this.b, ", categoryPath=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
