package ebk.ui.vip.state;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final boolean f;

    public d(String str, String str2, String str3, boolean z, String str4, boolean z2) {
        com.adyen.checkout.components.core.internal.data.model.i.t(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = str4;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.n.d(this.a, dVar.a) && kotlin.jvm.internal.n.d(this.b, dVar.b) && kotlin.jvm.internal.n.d(this.c, dVar.c) && this.d == dVar.d && kotlin.jvm.internal.n.d(this.e, dVar.e) && this.f == dVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + g1.c(androidx.appcompat.app.s.e(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("VIPAdShareViewState(adId=", this.a, ", title=", this.b, ", priceAmount=");
        androidx.room.coroutines.f.z(this.c, ", isPriceTypeFree=", ", publicLink=", sbW, this.d);
        return de.kleinanzeigen.imagepicker.editor.composables.i.r(this.e, ", isUserAd=", ")", sbW, this.f);
    }
}
