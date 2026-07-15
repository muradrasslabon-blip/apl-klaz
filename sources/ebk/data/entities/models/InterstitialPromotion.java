package ebk.data.entities.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class InterstitialPromotion implements Parcelable {
    public final List a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final long i;
    public final int j;
    public final Date k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final boolean q;
    public final String r;
    public final String s;
    public static final a2 Companion = new a2();
    public static final Parcelable.Creator<InterstitialPromotion> CREATOR = new de.kleinanzeigen.imagepicker.capture.vm.a(23);
    public static final kotlin.h[] t = {kotlin.j.e(kotlin.k.PUBLICATION, new n1(2)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};

    public /* synthetic */ InterstitialPromotion(int i, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i2, Date date, String str8, String str9, String str10, String str11, String str12, boolean z, String str13, String str14) {
        this.a = (i & 1) == 0 ? kotlin.collections.g0.a : list;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = "";
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = "";
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = "";
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = "";
        } else {
            this.g = str6;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
            this.h = "";
        } else {
            this.h = str7;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 0) {
            this.i = 0L;
        } else {
            this.i = j;
        }
        if ((i & 512) == 0) {
            this.j = 0;
        } else {
            this.j = i2;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_ALL) == 0) {
            this.k = new Date(0L);
        } else {
            this.k = date;
        }
        if ((i & APSEvent.EXCEPTION_LOG_SIZE) == 0) {
            this.l = "";
        } else {
            this.l = str8;
        }
        if ((i & 4096) == 0) {
            this.m = "";
        } else {
            this.m = str9;
        }
        if ((i & 8192) == 0) {
            this.n = "";
        } else {
            this.n = str10;
        }
        if ((i & 16384) == 0) {
            this.o = "";
        } else {
            this.o = str11;
        }
        if ((32768 & i) == 0) {
            this.p = "";
        } else {
            this.p = str12;
        }
        if ((65536 & i) == 0) {
            this.q = false;
        } else {
            this.q = z;
        }
        if ((131072 & i) == 0) {
            this.r = "";
        } else {
            this.r = str13;
        }
        if ((i & 262144) == 0) {
            this.s = "";
        } else {
            this.s = str14;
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
        if (!(obj instanceof InterstitialPromotion)) {
            return false;
        }
        InterstitialPromotion interstitialPromotion = (InterstitialPromotion) obj;
        return kotlin.jvm.internal.n.d(this.a, interstitialPromotion.a) && kotlin.jvm.internal.n.d(this.b, interstitialPromotion.b) && kotlin.jvm.internal.n.d(this.c, interstitialPromotion.c) && kotlin.jvm.internal.n.d(this.d, interstitialPromotion.d) && kotlin.jvm.internal.n.d(this.e, interstitialPromotion.e) && kotlin.jvm.internal.n.d(this.f, interstitialPromotion.f) && kotlin.jvm.internal.n.d(this.g, interstitialPromotion.g) && kotlin.jvm.internal.n.d(this.h, interstitialPromotion.h) && this.i == interstitialPromotion.i && this.j == interstitialPromotion.j && kotlin.jvm.internal.n.d(this.k, interstitialPromotion.k) && kotlin.jvm.internal.n.d(this.l, interstitialPromotion.l) && kotlin.jvm.internal.n.d(this.m, interstitialPromotion.m) && kotlin.jvm.internal.n.d(this.n, interstitialPromotion.n) && kotlin.jvm.internal.n.d(this.o, interstitialPromotion.o) && kotlin.jvm.internal.n.d(this.p, interstitialPromotion.p) && this.q == interstitialPromotion.q && kotlin.jvm.internal.n.d(this.r, interstitialPromotion.r) && kotlin.jvm.internal.n.d(this.s, interstitialPromotion.s);
    }

    public final int hashCode() {
        return this.s.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.e(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c((this.k.hashCode() + androidx.appcompat.app.s.c(this.j, androidx.camera.camera2.pipe.g1.a(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31)) * 31, 31, this.l), 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InterstitialPromotion(additionalButtons=");
        sb.append(this.a);
        sb.append(", body=");
        sb.append(this.b);
        sb.append(", campaignId=");
        androidx.compose.material.c.A(sb, this.c, ", campaignName=", this.d, ", couponCode=");
        androidx.compose.material.c.A(sb, this.e, ", footnote=", this.f, ", icon=");
        androidx.compose.material.c.A(sb, this.g, ", title=", this.h, ", frequencyInSeconds=");
        sb.append(this.i);
        sb.append(", repetition=");
        sb.append(this.j);
        sb.append(", campaignEndDateTime=");
        sb.append(this.k);
        sb.append(", iconHeader=");
        sb.append(this.l);
        androidx.compose.material.c.A(sb, ", iconTitle=", this.m, ", iconText=", this.n);
        androidx.compose.material.c.A(sb, ", backgroundColor=", this.o, ", animationName=", this.p);
        sb.append(", isOffBoarding=");
        sb.append(this.q);
        sb.append(", campaignNameTrackingIdentifier=");
        sb.append(this.r);
        return androidx.compose.material.c.k(sb, ", campaignContentTrackingIdentifier=", this.s, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Iterator itP = com.adyen.checkout.components.core.internal.data.model.i.p(this.a, parcel);
        while (itP.hasNext()) {
            ((AdditionalButton) itP.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeLong(this.i);
        parcel.writeInt(this.j);
        parcel.writeSerializable(this.k);
        parcel.writeString(this.l);
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        parcel.writeInt(this.q ? 1 : 0);
        parcel.writeString(this.r);
        parcel.writeString(this.s);
    }

    public InterstitialPromotion(List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i, Date date, String str8, String str9, String str10, String str11, String str12, boolean z, String str13, String str14) {
        list.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        date.getClass();
        str8.getClass();
        com.adyen.checkout.components.core.internal.data.model.i.u(str9, str10, str11, str12, str13);
        str14.getClass();
        this.a = list;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = j;
        this.j = i;
        this.k = date;
        this.l = str8;
        this.m = str9;
        this.n = str10;
        this.o = str11;
        this.p = str12;
        this.q = z;
        this.r = str13;
        this.s = str14;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InterstitialPromotion(List list, String str, String str2, Date date, String str3, String str4, String str5, String str6, int i) {
        String str7;
        List list2 = (i & 1) != 0 ? kotlin.collections.g0.a : list;
        String str8 = (i & 2) != 0 ? "" : "Nutze unsere **Bezahlfunktion** erstmals mit **Apple Pay** und erhalte den Versand geschenkt.";
        String str9 = (i & 8) != 0 ? "" : str;
        String str10 = (i & 16) != 0 ? "" : str2;
        String str11 = (i & 32) != 0 ? "" : "*Vom 9. - 12. Juni gibt es bei den ersten 30.000 abgeschlossenen Käufen, bei denen die Kleinanzeigen Bezahlfunktion genutzt und der Aktionscode “HELDEN” eingegeben wird, kostenlosen Versand per DHL. Die Versandkosten von DHL bezahlt in diesem Fall Kleinanzeigen. Gilt für alle auf Kleinanzeigen angebotenen Paketgrößen von DHL. Angebot gilt nur für Kategorien, in denen die Bezahlfunktion angeboten wird. Nur einmalig einlösbar, nicht übertragbar, keine Barauszahlung, keine Gutschrift.";
        String str12 = (i & 64) != 0 ? "" : "https://promotion-engine.ek-promotion-p.classifiedscloud.io/promotion/_img/promo_interst_applepay_oct_2025.png";
        String str13 = (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? "" : "Kleinanzeigen schenkt dir den DHL Versand!*";
        Date date2 = (i & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? new Date(0L) : date;
        String str14 = (i & APSEvent.EXCEPTION_LOG_SIZE) != 0 ? "" : str3;
        String str15 = (i & 4096) != 0 ? "" : "Kleinanzeigen schenkt dir den DHL Versand!*";
        String str16 = (i & 8192) != 0 ? "" : str4;
        if ((i & 16384) != 0) {
            str7 = "";
        } else {
            str7 = "primaryContainer";
        }
        this(list2, str8, "", str9, str10, str11, str12, str13, 0L, 0, date2, str14, str15, str16, str7, "", false, (131072 & i) != 0 ? "" : str5, (i & 262144) != 0 ? "" : str6);
    }
}
