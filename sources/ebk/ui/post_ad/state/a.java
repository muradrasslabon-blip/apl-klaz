package ebk.ui.post_ad.state;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import com.adyen.checkout.components.core.internal.data.model.i;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final boolean a;
    public final boolean b;
    public final String c;

    public a(String str, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && n.d(this.c, aVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + s.e(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return b0.d(this.c, ")", i.m("PostAdAiCompletionBannerViewState(shouldShowBanner=", ", shouldShowIcon=", ", message=", this.a, this.b));
    }

    public /* synthetic */ a() {
        this("", false, false);
    }
}
