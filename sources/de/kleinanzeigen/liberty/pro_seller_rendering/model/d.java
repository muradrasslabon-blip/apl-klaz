package de.kleinanzeigen.liberty.pro_seller_rendering.model;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.components.core.internal.data.model.i;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements de.kleinanzeigen.liberty.model.b {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final String g;
    public final List h;

    public d(String str, String str2, String str3, String str4, int i, String str5, String str6, List list) {
        i.u(str, str2, str3, str4, str5);
        str6.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = str5;
        this.g = str6;
        this.h = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return n.d(this.a, dVar.a) && n.d(this.b, dVar.b) && n.d(this.c, dVar.c) && n.d(this.d, dVar.d) && this.e == dVar.e && n.d(this.f, dVar.f) && n.d(this.g, dVar.g) && n.d(this.h, dVar.h);
    }

    @Override // de.kleinanzeigen.liberty.model.b
    public final /* bridge */ /* synthetic */ String getData() {
        return null;
    }

    public final int hashCode() {
        return this.h.hashCode() + g1.c(g1.c(s.c(this.e, g1.c(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("ProSellerAdData(brandingId=", this.a, ", userId=", this.b, ", brandingTitle=");
        androidx.compose.material.c.A(sbW, this.c, ", brandingLogoUrl=", this.d, ", totalNumberOfAds=");
        i.w(sbW, this.e, ", brandingUrl=", this.f, ", brandingLocation=");
        sbW.append(this.g);
        sbW.append(", ads=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }
}
