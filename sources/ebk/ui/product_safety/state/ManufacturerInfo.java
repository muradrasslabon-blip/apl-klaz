package ebk.ui.product_safety.state;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import androidx.compose.material.c;
import com.adyen.checkout.components.core.internal.data.model.i;
import ebk.ui.preferences.settings.settings_and_help.about_us.e;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ManufacturerInfo implements Parcelable {
    public static final Parcelable.Creator<ManufacturerInfo> CREATOR = new e(20);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final String f;
    public final String g;
    public final String h;
    public final boolean i;

    public ManufacturerInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2) {
        i.t(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = z2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManufacturerInfo)) {
            return false;
        }
        ManufacturerInfo manufacturerInfo = (ManufacturerInfo) obj;
        return n.d(this.a, manufacturerInfo.a) && n.d(this.b, manufacturerInfo.b) && n.d(this.c, manufacturerInfo.c) && n.d(this.d, manufacturerInfo.d) && this.e == manufacturerInfo.e && n.d(this.f, manufacturerInfo.f) && n.d(this.g, manufacturerInfo.g) && n.d(this.h, manufacturerInfo.h) && this.i == manufacturerInfo.i;
    }

    public final int hashCode() {
        int iE = s.e(g1.c(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        String str = this.f;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        return Boolean.hashCode(this.i) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("ManufacturerInfo(id=", this.a, ", name=", this.b, ", address=");
        c.A(sbW, this.c, ", contact=", this.d, ", isWithinEU=");
        i.v(", euPersonName=", this.f, ", euPersonAddress=", sbW, this.e);
        c.A(sbW, this.g, ", euPersonContact=", this.h, ", isSelected=");
        return s.y(sbW, this.i, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeInt(this.e ? 1 : 0);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeInt(this.i ? 1 : 0);
    }
}
