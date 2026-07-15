package de.kleinanzeigen.liberty.pro_seller_rendering.model;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.components.core.internal.data.model.i;
import java.util.List;
import kotlin.h;
import kotlin.j;
import kotlin.jvm.internal.n;
import kotlin.k;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g {
    public static final f Companion = new f();
    public static final h[] i = {null, null, null, null, null, null, null, j.e(k.PUBLICATION, new de.kleinanzeigen.liberty.liberty_configuration.a(29))};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final String g;
    public final List h;

    public /* synthetic */ g(int i2, String str, String str2, String str3, String str4, int i3, String str5, String str6, List list) {
        if (255 != (i2 & 255)) {
            z0.j(i2, 255, e.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i3;
        this.f = str5;
        this.g = str6;
        this.h = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return n.d(this.a, gVar.a) && n.d(this.b, gVar.b) && n.d(this.c, gVar.c) && n.d(this.d, gVar.d) && this.e == gVar.e && n.d(this.f, gVar.f) && n.d(this.g, gVar.g) && n.d(this.h, gVar.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + g1.c(g1.c(s.c(this.e, g1.c(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("ProSellerResponse(brandingId=", this.a, ", userId=", this.b, ", brandingTitle=");
        androidx.compose.material.c.A(sbW, this.c, ", brandingLogoUrl=", this.d, ", totalNumberOfAds=");
        i.w(sbW, this.e, ", brandingUrl=", this.f, ", brandingLocation=");
        sbW.append(this.g);
        sbW.append(", ads=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }
}
