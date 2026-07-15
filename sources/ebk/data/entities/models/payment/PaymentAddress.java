package ebk.data.entities.models.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class PaymentAddress implements Parcelable {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final boolean i;
    public final String j;
    public final List k;
    public static final k0 Companion = new k0();
    public static final Parcelable.Creator<PaymentAddress> CREATOR = new c(5);
    public static final kotlin.h[] l = {null, null, null, null, null, null, null, null, null, null, kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.multiple_startpage.g(10))};
    public static final PaymentAddress m = new PaymentAddress();

    public /* synthetic */ PaymentAddress(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, String str9, List list) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = "";
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = "";
        } else {
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = "";
        } else {
            this.f = str6;
        }
        if ((i & 64) == 0) {
            this.g = "";
        } else {
            this.g = str7;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
            this.h = "";
        } else {
            this.h = str8;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 0) {
            this.i = false;
        } else {
            this.i = z;
        }
        if ((i & 512) == 0) {
            this.j = "";
        } else {
            this.j = str9;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_ALL) == 0) {
            this.k = kotlin.collections.g0.a;
        } else {
            this.k = list;
        }
    }

    public static PaymentAddress a(PaymentAddress paymentAddress, String str) {
        String str2 = paymentAddress.b;
        String str3 = paymentAddress.c;
        String str4 = paymentAddress.d;
        String str5 = paymentAddress.e;
        String str6 = paymentAddress.f;
        String str7 = paymentAddress.g;
        String str8 = paymentAddress.h;
        boolean z = paymentAddress.i;
        String str9 = paymentAddress.j;
        List list = paymentAddress.k;
        paymentAddress.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        com.adyen.checkout.components.core.internal.data.model.i.u(str5, str6, str7, str8, str9);
        list.getClass();
        return new PaymentAddress(str, str2, str3, str4, str5, str6, str7, str8, z, str9, list);
    }

    public final boolean b() {
        return !equals(m);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentAddress)) {
            return false;
        }
        PaymentAddress paymentAddress = (PaymentAddress) obj;
        return kotlin.jvm.internal.n.d(this.a, paymentAddress.a) && kotlin.jvm.internal.n.d(this.b, paymentAddress.b) && kotlin.jvm.internal.n.d(this.c, paymentAddress.c) && kotlin.jvm.internal.n.d(this.d, paymentAddress.d) && kotlin.jvm.internal.n.d(this.e, paymentAddress.e) && kotlin.jvm.internal.n.d(this.f, paymentAddress.f) && kotlin.jvm.internal.n.d(this.g, paymentAddress.g) && kotlin.jvm.internal.n.d(this.h, paymentAddress.h) && this.i == paymentAddress.i && kotlin.jvm.internal.n.d(this.j, paymentAddress.j) && kotlin.jvm.internal.n.d(this.k, paymentAddress.k);
    }

    public final int hashCode() {
        return this.k.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.e(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.d + " " + this.f);
        sb.append('\n');
        String str = this.b;
        if (com.microsoft.clarity.models.display.common.b.J(str)) {
            sb.append(str);
            sb.append('\n');
        }
        sb.append(this.g + " " + this.e);
        sb.append('\n');
        sb.append(this.h + " " + this.c);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeString(this.j);
        parcel.writeStringList(this.k);
    }

    public PaymentAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, String str9, List list) {
        com.adyen.checkout.components.core.internal.data.model.i.u(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = z;
        this.j = str9;
        this.k = list;
    }

    public /* synthetic */ PaymentAddress() {
        this("", "", "", "", "", "", "", "", false, "", kotlin.collections.g0.a);
    }
}
