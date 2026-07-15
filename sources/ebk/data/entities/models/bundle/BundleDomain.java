package ebk.data.entities.models.bundle;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class BundleDomain implements Parcelable {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final BundleOptionsDomain g;
    public final BundleFeaturesDomain h;
    public static final v Companion = new v();
    public static final Parcelable.Creator<BundleDomain> CREATOR = new ebk.data.entities.models.ad.x0(24);

    public /* synthetic */ BundleDomain(int i, String str, String str2, String str3, String str4, boolean z, boolean z2, BundleOptionsDomain bundleOptionsDomain, BundleFeaturesDomain bundleFeaturesDomain) {
        if (255 != (i & 255)) {
            kotlinx.serialization.internal.z0.j(i, 255, u.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = z2;
        this.g = bundleOptionsDomain;
        this.h = bundleFeaturesDomain;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BundleDomain)) {
            return false;
        }
        BundleDomain bundleDomain = (BundleDomain) obj;
        return kotlin.jvm.internal.n.d(this.a, bundleDomain.a) && kotlin.jvm.internal.n.d(this.b, bundleDomain.b) && kotlin.jvm.internal.n.d(this.c, bundleDomain.c) && kotlin.jvm.internal.n.d(this.d, bundleDomain.d) && this.e == bundleDomain.e && this.f == bundleDomain.f && kotlin.jvm.internal.n.d(this.g, bundleDomain.g) && kotlin.jvm.internal.n.d(this.h, bundleDomain.h);
    }

    public final int hashCode() {
        int iC = g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iE = androidx.appcompat.app.s.e(androidx.appcompat.app.s.e((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31, this.f);
        BundleOptionsDomain bundleOptionsDomain = this.g;
        int iHashCode = (iE + (bundleOptionsDomain == null ? 0 : bundleOptionsDomain.hashCode())) * 31;
        BundleFeaturesDomain bundleFeaturesDomain = this.h;
        return iHashCode + (bundleFeaturesDomain != null ? bundleFeaturesDomain.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("BundleDomain(id=", this.a, ", title=", this.b, ", description=");
        androidx.compose.material.c.A(sbW, this.c, ", hint=", this.d, ", isRecommended=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sbW, this.e, ", isDefault=", this.f, ", options=");
        sbW.append(this.g);
        sbW.append(", features=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeInt(this.e ? 1 : 0);
        parcel.writeInt(this.f ? 1 : 0);
        BundleOptionsDomain bundleOptionsDomain = this.g;
        if (bundleOptionsDomain == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bundleOptionsDomain.writeToParcel(parcel, i);
        }
        BundleFeaturesDomain bundleFeaturesDomain = this.h;
        if (bundleFeaturesDomain == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bundleFeaturesDomain.writeToParcel(parcel, i);
        }
    }

    public BundleDomain(String str, String str2, String str3, String str4, boolean z, boolean z2, BundleOptionsDomain bundleOptionsDomain, BundleFeaturesDomain bundleFeaturesDomain) {
        androidx.room.coroutines.f.x(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = z2;
        this.g = bundleOptionsDomain;
        this.h = bundleFeaturesDomain;
    }
}
