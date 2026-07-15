package de.kleinanzeigen.liberty;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f {
    public final de.kleinanzeigen.liberty.ads_configuration.c a;
    public final List b;
    public final de.kleinanzeigen.liberty.plugin.base.c c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final boolean h;
    public final String i;

    public f(de.kleinanzeigen.liberty.ads_configuration.c cVar, List list, de.kleinanzeigen.liberty.plugin.base.c cVar2, int i, int i2, String str, String str2, boolean z) {
        cVar.getClass();
        list.getClass();
        cVar2.getClass();
        str.getClass();
        str2.getClass();
        this.a = cVar;
        this.b = list;
        this.c = cVar2;
        this.d = i;
        this.e = i2;
        this.f = str;
        this.g = str2;
        this.h = z;
        this.i = cVar.name() + ";" + str + ";" + i2 + ";" + i + ";" + str2;
    }

    public static f a(f fVar, int i, String str, int i2) {
        de.kleinanzeigen.liberty.ads_configuration.c cVar = fVar.a;
        List list = fVar.b;
        de.kleinanzeigen.liberty.plugin.base.c cVar2 = fVar.c;
        int i3 = fVar.d;
        if ((i2 & 16) != 0) {
            i = fVar.e;
        }
        String str2 = fVar.f;
        boolean z = fVar.h;
        fVar.getClass();
        cVar.getClass();
        list.getClass();
        cVar2.getClass();
        str2.getClass();
        str.getClass();
        return new f(cVar, list, cVar2, i3, i, str2, str, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a == fVar.a && n.d(this.f, fVar.f) && this.d == fVar.d && this.e == fVar.e && n.d(this.g, fVar.g);
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibertyAdSlot(pageType=");
        sb.append(this.a);
        sb.append(", networkConfigurations=");
        sb.append(this.b);
        sb.append(", eventListener=");
        sb.append(this.c);
        sb.append(", libertyConfigPosition=");
        sb.append(this.d);
        sb.append(", absolutePosition=");
        com.adyen.checkout.components.core.internal.data.model.i.w(sb, this.e, ", categoryId=", this.f, ", cacheKey=");
        return de.kleinanzeigen.imagepicker.editor.composables.i.r(this.g, ", requestAdOnCreation=", ")", sb, this.h);
    }

    public /* synthetic */ f(de.kleinanzeigen.liberty.ads_configuration.c cVar, List list, de.kleinanzeigen.liberty.plugin.base.c cVar2, int i, int i2, String str, String str2, boolean z, int i3) {
        this(cVar, list, cVar2, i, (i3 & 16) != 0 ? i : i2, str, (i3 & 64) != 0 ? "" : str2, (i3 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? true : z);
    }
}
