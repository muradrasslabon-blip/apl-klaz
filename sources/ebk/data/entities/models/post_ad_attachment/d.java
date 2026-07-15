package ebk.data.entities.models.post_ad_attachment;

import androidx.appcompat.app.s;
import kotlin.jvm.internal.n;
import kotlinx.serialization.g;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@g
public final class d {
    public static final c Companion = new c();
    public final String a;

    public /* synthetic */ d(int i, String str) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && n.d(this.a, ((d) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return s.s("UploadDocumentResponse(url=", this.a, ")");
    }
}
