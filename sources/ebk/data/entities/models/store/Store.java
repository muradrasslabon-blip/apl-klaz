package ebk.data.entities.models.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.components.core.internal.data.model.i;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.data.entities.models.contact.v;
import ebk.data.entities.models.user_profile.GaUserAccountType;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.g0;
import kotlin.h;
import kotlin.j;
import kotlin.jvm.internal.n;
import kotlin.k;
import kotlinx.serialization.g;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@g
public final class Store implements Parcelable {
    public static final h[] A;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final String h;
    public final boolean i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final double r;
    public final double s;
    public final List t;
    public final List u;
    public final String v;
    public final List w;
    public final StoreContactPerson x;
    public final GaUserAccountType y;
    public final boolean z;
    public static final b Companion = new b();
    public static final Parcelable.Creator<Store> CREATOR = new v(18);

    static {
        k kVar = k.PUBLICATION;
        A = new h[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, j.e(kVar, new ebk.data.entities.models.returns_warranty.g(23)), j.e(kVar, new ebk.data.entities.models.returns_warranty.g(24)), null, j.e(kVar, new ebk.data.entities.models.returns_warranty.g(25)), null, j.e(kVar, new ebk.data.entities.models.returns_warranty.g(26)), null};
    }

    public /* synthetic */ Store(int i, String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, boolean z2, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, double d, double d2, List list, List list2, String str16, List list3, StoreContactPerson storeContactPerson, GaUserAccountType gaUserAccountType, boolean z3) {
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
            this.g = false;
        } else {
            this.g = z;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
            this.h = "";
        } else {
            this.h = str7;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 0) {
            this.i = false;
        } else {
            this.i = z2;
        }
        if ((i & 512) == 0) {
            this.j = "";
        } else {
            this.j = str8;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_ALL) == 0) {
            this.k = "";
        } else {
            this.k = str9;
        }
        if ((i & APSEvent.EXCEPTION_LOG_SIZE) == 0) {
            this.l = "";
        } else {
            this.l = str10;
        }
        if ((i & 4096) == 0) {
            this.m = "";
        } else {
            this.m = str11;
        }
        if ((i & 8192) == 0) {
            this.n = "";
        } else {
            this.n = str12;
        }
        if ((i & 16384) == 0) {
            this.o = "";
        } else {
            this.o = str13;
        }
        if ((32768 & i) == 0) {
            this.p = "";
        } else {
            this.p = str14;
        }
        if ((65536 & i) == 0) {
            this.q = "";
        } else {
            this.q = str15;
        }
        if ((131072 & i) == 0) {
            this.r = Double.NaN;
        } else {
            this.r = d;
        }
        this.s = (262144 & i) != 0 ? d2 : Double.NaN;
        int i2 = 524288 & i;
        g0 g0Var = g0.a;
        if (i2 == 0) {
            this.t = g0Var;
        } else {
            this.t = list;
        }
        if ((1048576 & i) == 0) {
            this.u = g0Var;
        } else {
            this.u = list2;
        }
        if ((2097152 & i) == 0) {
            this.v = "";
        } else {
            this.v = str16;
        }
        if ((4194304 & i) == 0) {
            this.w = g0Var;
        } else {
            this.w = list3;
        }
        this.x = (8388608 & i) == 0 ? null : storeContactPerson;
        this.y = (16777216 & i) == 0 ? GaUserAccountType.UNKNOWN : gaUserAccountType;
        if ((i & 33554432) == 0) {
            this.z = false;
        } else {
            this.z = z3;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Store)) {
            return false;
        }
        Store store = (Store) obj;
        return n.d(this.a, store.a) && n.d(this.b, store.b) && n.d(this.c, store.c) && n.d(this.d, store.d) && n.d(this.e, store.e) && n.d(this.f, store.f) && this.g == store.g && n.d(this.h, store.h) && this.i == store.i && n.d(this.j, store.j) && n.d(this.k, store.k) && n.d(this.l, store.l) && n.d(this.m, store.m) && n.d(this.n, store.n) && n.d(this.o, store.o) && n.d(this.p, store.p) && n.d(this.q, store.q) && Double.compare(this.r, store.r) == 0 && Double.compare(this.s, store.s) == 0 && n.d(this.t, store.t) && n.d(this.u, store.u) && n.d(this.v, store.v) && n.d(this.w, store.w) && n.d(this.x, store.x) && this.y == store.y && this.z == store.z;
    }

    public final int hashCode() {
        int iD = s.d(g1.c(s.d(s.d(androidx.compose.material.c.b(androidx.compose.material.c.b(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(s.e(g1.c(s.e(g1.c(g1.c(g1.c(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31, this.s), 31, this.t), 31, this.u), 31, this.v), 31, this.w);
        StoreContactPerson storeContactPerson = this.x;
        return Boolean.hashCode(this.z) + ((this.y.hashCode() + ((iD + (storeContactPerson == null ? 0 : storeContactPerson.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("Store(id=", this.a, ", userId=", this.b, ", title=");
        androidx.compose.material.c.A(sbW, this.c, ", description=", this.d, ", logoUrl=");
        androidx.compose.material.c.A(sbW, this.e, ", headerImageUrl=", this.f, ", isActive=");
        i.v(", externalUrl=", this.h, ", isCommercial=", sbW, this.g);
        i.v(", primaryPhoneNumber=", this.j, ", secondaryPhoneNumber=", sbW, this.i);
        androidx.compose.material.c.A(sbW, this.k, ", imprint=", this.l, ", webUrl=");
        androidx.compose.material.c.A(sbW, this.m, ", street=", this.n, ", zipCode=");
        androidx.compose.material.c.A(sbW, this.o, ", city=", this.p, ", radius=");
        sbW.append(this.q);
        sbW.append(", latitude=");
        sbW.append(this.r);
        sbW.append(", longitude=");
        sbW.append(this.s);
        sbW.append(", openingHours=");
        androidx.room.coroutines.f.C(sbW, this.t, ", imageUrls=", this.u, ", summary=");
        androidx.room.coroutines.f.y(this.v, ", usps=", ", storeContactPerson=", sbW, this.w);
        sbW.append(this.x);
        sbW.append(", userAccountType=");
        sbW.append(this.y);
        sbW.append(", hasShowcaseAds=");
        return s.y(sbW, this.z, ")");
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
        parcel.writeInt(this.g ? 1 : 0);
        parcel.writeString(this.h);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        parcel.writeString(this.q);
        parcel.writeDouble(this.r);
        parcel.writeDouble(this.s);
        Iterator itP = i.p(this.t, parcel);
        while (itP.hasNext()) {
            ((StoreOpeningHours) itP.next()).writeToParcel(parcel, i);
        }
        parcel.writeStringList(this.u);
        parcel.writeString(this.v);
        parcel.writeStringList(this.w);
        StoreContactPerson storeContactPerson = this.x;
        if (storeContactPerson == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            storeContactPerson.writeToParcel(parcel, i);
        }
        this.y.writeToParcel(parcel, i);
        parcel.writeInt(this.z ? 1 : 0);
    }

    public Store(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, boolean z2, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, double d, double d2, List list, List list2, String str16, List list3, StoreContactPerson storeContactPerson, GaUserAccountType gaUserAccountType, boolean z3) {
        i.u(str, str2, str3, str4, str5);
        i.u(str6, str7, str8, str9, str10);
        i.u(str11, str12, str13, str14, str15);
        list2.getClass();
        str16.getClass();
        list3.getClass();
        gaUserAccountType.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = z;
        this.h = str7;
        this.i = z2;
        this.j = str8;
        this.k = str9;
        this.l = str10;
        this.m = str11;
        this.n = str12;
        this.o = str13;
        this.p = str14;
        this.q = str15;
        this.r = d;
        this.s = d2;
        this.t = list;
        this.u = list2;
        this.v = str16;
        this.w = list3;
        this.x = storeContactPerson;
        this.y = gaUserAccountType;
        this.z = z3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Store(String str, int i) {
        String str2 = (i & 4) != 0 ? "" : str;
        GaUserAccountType gaUserAccountType = GaUserAccountType.UNKNOWN;
        g0 g0Var = g0.a;
        this("", "", str2, "", "", "", false, "", false, "", "", "", "", "", "", "", "", Double.NaN, Double.NaN, g0Var, g0Var, "", g0Var, null, gaUserAccountType, false);
    }
}
