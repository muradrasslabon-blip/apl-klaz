package ebk.ui.vip.send_message.pro_seller_composables;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import com.ebay.kleinanzeigen.R;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final kotlinx.collections.immutable.b f;

    public a(String str, String str2, String str3, String str4, kotlinx.collections.immutable.b bVar) {
        str.getClass();
        str3.getClass();
        str4.getClass();
        bVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = R.string.ka_reply_to_seller_pro_subtitle;
        this.e = str4;
        this.f = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && n.d(this.b, aVar.b) && n.d(this.c, aVar.c) && this.d == aVar.d && n.d(this.e, aVar.e) && n.d(this.f, aVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + g1.c(s.c(this.d, g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("ProSellerAccountInfoViewState(profileInitials=", this.a, ", profilePictureUrl=", this.b, ", title=");
        androidx.compose.material.c.w(sbW, this.d, this.c, ", subTitle=", ", location=");
        sbW.append(this.e);
        sbW.append(", badges=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
