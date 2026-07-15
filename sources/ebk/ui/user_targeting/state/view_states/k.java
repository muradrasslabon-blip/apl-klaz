package ebk.ui.user_targeting.state.view_states;

import androidx.camera.camera2.pipe.g1;
import com.ebay.kleinanzeigen.R;
import java.util.List;
import kotlin.collections.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;

    public k(String str, String str2, String str3, String str4, int i, String str5) {
        str = (i & 1) != 0 ? "" : str;
        str2 = (i & 2) != 0 ? "" : str2;
        str3 = (i & 4) != 0 ? "" : str3;
        str4 = (i & 8) != 0 ? "" : str4;
        str5 = (i & 16) != 0 ? "" : str5;
        List listH = w.h(new f(1, R.string.ka_pro_user_targeting_preview_step_1_title, Integer.valueOf(R.string.ka_pro_user_targeting_preview_step_1_description), true), new f(2, R.string.ka_pro_user_targeting_preview_step_2_title, Integer.valueOf(R.string.ka_pro_user_targeting_preview_step_2_description), true), new f(3, R.string.ka_pro_user_targeting_preview_step_3_title, Integer.valueOf(R.string.ka_pro_user_targeting_preview_step_3_description), false));
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = listH;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.n.d(this.a, kVar.a) && kotlin.jvm.internal.n.d(this.b, kVar.b) && kotlin.jvm.internal.n.d(this.c, kVar.c) && kotlin.jvm.internal.n.d(this.d, kVar.d) && kotlin.jvm.internal.n.d(this.e, kVar.e) && kotlin.jvm.internal.n.d(this.f, kVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + g1.c(g1.c(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("UserTargetingPreviewViewState(adIconUrl=", this.a, ", receiverTitle=", this.b, ", adTitle=");
        androidx.compose.material.c.A(sbW, this.c, ", message=", this.d, ", date=");
        sbW.append(this.e);
        sbW.append(", steps=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
