package ebk.data.entities.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class Article implements Parcelable {
    public static final kotlin.h[] n;
    public final String a;
    public final String b;
    public final String c;
    public final BigDecimal d;
    public final BigDecimal e;
    public final String f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final String j;
    public final int k;
    public final boolean l;
    public final boolean m;
    public static final k Companion = new k();
    public static final Parcelable.Creator<Article> CREATOR = new de.kleinanzeigen.imagepicker.capture.vm.a(15);

    static {
        kotlin.k kVar = kotlin.k.PUBLICATION;
        n = new kotlin.h[]{null, null, null, kotlin.j.e(kVar, new ebk.core.service_locator.j(12)), kotlin.j.e(kVar, new ebk.core.service_locator.j(13)), null, null, null, null, null};
    }

    public /* synthetic */ Article(int i, String str, String str2, String str3, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str4, String str5, boolean z, String str6, int i2) {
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
            this.d = null;
        } else {
            this.d = bigDecimal;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = bigDecimal2;
        }
        if ((i & 32) == 0) {
            this.f = "";
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
            this.h = false;
        } else {
            this.h = z;
        }
        this.i = false;
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 0) {
            this.j = "";
        } else {
            this.j = str6;
        }
        if ((i & 512) == 0) {
            this.k = 0;
        } else {
            this.k = i2;
        }
        this.l = false;
        this.m = false;
    }

    public static Article a(Article article, boolean z, int i) {
        String str = article.a;
        String str2 = article.b;
        String str3 = article.c;
        BigDecimal bigDecimal = article.d;
        BigDecimal bigDecimal2 = article.e;
        String str4 = article.f;
        String str5 = article.g;
        boolean z2 = (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? article.h : false;
        boolean z3 = (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? article.i : z;
        String str6 = article.j;
        int i2 = article.k;
        boolean z4 = article.l;
        boolean z5 = article.m;
        article.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str6.getClass();
        return new Article(str, str2, str3, bigDecimal, bigDecimal2, str4, str5, z2, z3, str6, i2, z4, z5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        Article article = obj instanceof Article ? (Article) obj : null;
        return kotlin.jvm.internal.n.d(article != null ? article.a : null, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sbW = androidx.camera.camera2.pipe.g1.w("Article(articleId=", this.a, ", title=", this.b, ", description=");
        sbW.append(this.c);
        sbW.append(", grossPriceAmount=");
        sbW.append(this.d);
        sbW.append(", netPriceAmount=");
        sbW.append(this.e);
        sbW.append(", featureType=");
        sbW.append(this.f);
        sbW.append(", featureRuntime=");
        androidx.room.coroutines.f.z(this.g, ", isBookable=", ", isChecked=", sbW, this.h);
        com.adyen.checkout.components.core.internal.data.model.i.v(", sku=", this.j, ", includedInFeaturePackage=", sbW, this.i);
        com.adyen.checkout.components.core.internal.data.model.i.x(sbW, this.k, ", automatic=", this.l, ", noSlotsAvailable=");
        return androidx.appcompat.app.s.y(sbW, this.m, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeSerializable(this.d);
        parcel.writeSerializable(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeString(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l ? 1 : 0);
        parcel.writeInt(this.m ? 1 : 0);
    }

    public Article(String str, String str2, String str3, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str4, String str5, boolean z, boolean z2, String str6, int i, boolean z3, boolean z4) {
        com.adyen.checkout.components.core.internal.data.model.i.u(str, str2, str3, str4, str6);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = bigDecimal;
        this.e = bigDecimal2;
        this.f = str4;
        this.g = str5;
        this.h = z;
        this.i = z2;
        this.j = str6;
        this.k = i;
        this.l = z3;
        this.m = z4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Article(String str, String str2, String str3, String str4, boolean z, boolean z2, int i, boolean z3, boolean z4, int i2) {
        BigDecimal bigDecimal = BigDecimal.ZERO;
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : bigDecimal, (i2 & 16) != 0 ? null : bigDecimal, (i2 & 32) != 0 ? "" : str4, null, (i2 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? false : z, (i2 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? false : z2, "", (i2 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? 0 : i, (i2 & APSEvent.EXCEPTION_LOG_SIZE) != 0 ? false : z3, (i2 & 4096) != 0 ? false : z4);
    }
}
