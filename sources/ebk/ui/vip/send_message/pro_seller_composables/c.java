package ebk.ui.vip.send_message.pro_seller_composables;

import androidx.camera.camera2.pipe.g1;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public final String a;
    public final String b;
    public final String c;
    public final b d;

    public c(String str, String str2, String str3, b bVar) {
        androidx.room.coroutines.f.x(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return n.d(this.a, cVar.a) && n.d(this.b, cVar.b) && n.d(this.c, cVar.c) && n.d(this.d, cVar.d);
    }

    public final int hashCode() {
        int iC = g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        b bVar = this.d;
        return iC + (bVar == null ? 0 : bVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = g1.w("ProSellerAdInfoViewState(adLogoUrl=", this.a, ", adTitle=", this.b, ", adPrice=");
        sbW.append(this.c);
        sbW.append(", attributeViewState=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
