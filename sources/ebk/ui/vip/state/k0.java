package ebk.ui.vip.state;

import androidx.camera.camera2.pipe.g1;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.data.entities.models.ad.AdViewport;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 extends o0 {
    public final String a;
    public final String b;
    public final AdViewport c;
    public final int d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final kotlinx.collections.immutable.b i;

    public k0(String str, String str2, AdViewport adViewport, int i, int i2, boolean z, boolean z2, boolean z3, kotlinx.collections.immutable.b bVar, int i3) {
        this(str, str2, (i3 & 4) != 0 ? null : adViewport, (i3 & 8) != 0 ? -1 : i, (i3 & 16) != 0 ? -1 : i2, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? false : z2, (i3 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? false : z3, (i3 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? kotlinx.collections.immutable.implementations.immutableList.g.b : bVar);
    }

    @Override // ebk.ui.vip.state.o0
    public final boolean b() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return kotlin.jvm.internal.n.d(this.a, k0Var.a) && kotlin.jvm.internal.n.d(this.b, k0Var.b) && kotlin.jvm.internal.n.d(this.c, k0Var.c) && this.d == k0Var.d && this.e == k0Var.e && this.f == k0Var.f && this.g == k0Var.g && this.h == k0Var.h && kotlin.jvm.internal.n.d(this.i, k0Var.i);
    }

    public final int hashCode() {
        int iC = g1.c(this.a.hashCode() * 31, 31, this.b);
        AdViewport adViewport = this.c;
        return this.i.hashCode() + androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.c(this.e, androidx.appcompat.app.s.c(this.d, (iC + (adViewport == null ? 0 : adViewport.hashCode())) * 31, 31), 31), 31, this.f), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("Image(imageUrl=", this.a, ", title=", this.b, ", viewport=");
        sbW.append(this.c);
        sbW.append(", overlayIcon=");
        sbW.append(this.d);
        sbW.append(", overlayText=");
        com.adyen.checkout.components.core.internal.data.model.i.x(sbW, this.e, ", animateImage=", this.f, ", showNonCroppedImage=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sbW, this.g, ", isPlanImage=", this.h, ", virtualStyles=");
        sbW.append(this.i);
        sbW.append(")");
        return sbW.toString();
    }

    public k0(String str, String str2, AdViewport adViewport, int i, int i2, boolean z, boolean z2, boolean z3, kotlinx.collections.immutable.b bVar) {
        str.getClass();
        str2.getClass();
        bVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = adViewport;
        this.d = i;
        this.e = i2;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = bVar;
    }
}
