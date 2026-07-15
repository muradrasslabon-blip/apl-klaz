package ebk.ui.post_ad.drafts;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;
import com.amazon.aps.shared.analytics.APSEvent;
import ebk.data.entities.models.ad.a8;
import ebk.data.entities.models.ad.u0;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class PostAdDraft implements Parcelable {
    public static final Parcelable.Creator<PostAdDraft> CREATOR = new ebk.ui.post_ad.a(18);
    public final String a;
    public final u0 b;
    public final String c;
    public final Integer d;
    public final Map e;
    public final String f;
    public final List g;
    public final String h;
    public final a8 i;
    public final Boolean j;
    public final List k;
    public final String l;
    public final Date m;

    public /* synthetic */ PostAdDraft(String str, u0 u0Var, String str2, Integer num, Map map, String str3, List list, String str4, a8 a8Var, Boolean bool, List list2, String str5, Date date, int i) {
        this((i & 1) != 0 ? null : str, u0Var, str2, num, map, str3, (i & 64) != 0 ? kotlin.collections.g0.a : list, str4, a8Var, bool, list2, (i & APSEvent.EXCEPTION_LOG_SIZE) != 0 ? null : str5, (i & 4096) != 0 ? null : date);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostAdDraft)) {
            return false;
        }
        PostAdDraft postAdDraft = (PostAdDraft) obj;
        return kotlin.jvm.internal.n.d(this.a, postAdDraft.a) && this.b == postAdDraft.b && kotlin.jvm.internal.n.d(this.c, postAdDraft.c) && kotlin.jvm.internal.n.d(this.d, postAdDraft.d) && kotlin.jvm.internal.n.d(this.e, postAdDraft.e) && kotlin.jvm.internal.n.d(this.f, postAdDraft.f) && kotlin.jvm.internal.n.d(this.g, postAdDraft.g) && kotlin.jvm.internal.n.d(this.h, postAdDraft.h) && this.i == postAdDraft.i && kotlin.jvm.internal.n.d(this.j, postAdDraft.j) && kotlin.jvm.internal.n.d(this.k, postAdDraft.k) && kotlin.jvm.internal.n.d(this.l, postAdDraft.l) && kotlin.jvm.internal.n.d(this.m, postAdDraft.m);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        u0 u0Var = this.b;
        int iHashCode2 = (iHashCode + (u0Var == null ? 0 : u0Var.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.d;
        int iF = androidx.appcompat.app.s.f((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31, this.e, 31);
        String str3 = this.f;
        int iD = androidx.appcompat.app.s.d((iF + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.g);
        String str4 = this.h;
        int iHashCode4 = (iD + (str4 == null ? 0 : str4.hashCode())) * 31;
        a8 a8Var = this.i;
        int iHashCode5 = (iHashCode4 + (a8Var == null ? 0 : a8Var.hashCode())) * 31;
        Boolean bool = this.j;
        int iD2 = androidx.appcompat.app.s.d((iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.k);
        String str5 = this.l;
        int iHashCode6 = (iD2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Date date = this.m;
        return iHashCode6 + (date != null ? date.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostAdDraft(id=");
        sb.append(this.a);
        sb.append(", adType=");
        sb.append(this.b);
        sb.append(", title=");
        androidx.room.coroutines.f.B(sb, this.c, ", categoryId=", this.d, ", attributeMap=");
        sb.append(this.e);
        sb.append(", description=");
        sb.append(this.f);
        sb.append(", shippingOptions=");
        g1.D(", priceAmount=", this.h, ", priceType=", sb, this.g);
        sb.append(this.i);
        sb.append(", buyNow=");
        sb.append(this.j);
        sb.append(", adImages=");
        g1.D(", creationPlatform=", this.l, ", expiryDate=", sb, this.k);
        sb.append(this.m);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        u0 u0Var = this.b;
        if (u0Var == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(u0Var.name());
        }
        parcel.writeString(this.c);
        Integer num = this.d;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            androidx.room.coroutines.f.u(parcel, 1, num);
        }
        Map map = this.e;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            parcel.writeString((String) entry.getKey());
            parcel.writeString((String) entry.getValue());
        }
        parcel.writeString(this.f);
        Iterator itP = com.adyen.checkout.components.core.internal.data.model.i.p(this.g, parcel);
        while (itP.hasNext()) {
            ((DraftShippingOption) itP.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.h);
        a8 a8Var = this.i;
        if (a8Var == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(a8Var.name());
        }
        Boolean bool = this.j;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            androidx.room.coroutines.f.t(parcel, 1, bool);
        }
        Iterator itP2 = com.adyen.checkout.components.core.internal.data.model.i.p(this.k, parcel);
        while (itP2.hasNext()) {
            ((DraftImage) itP2.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.l);
        parcel.writeSerializable(this.m);
    }

    public PostAdDraft(String str, u0 u0Var, String str2, Integer num, Map map, String str3, List list, String str4, a8 a8Var, Boolean bool, List list2, String str5, Date date) {
        map.getClass();
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = u0Var;
        this.c = str2;
        this.d = num;
        this.e = map;
        this.f = str3;
        this.g = list;
        this.h = str4;
        this.i = a8Var;
        this.j = bool;
        this.k = list2;
        this.l = str5;
        this.m = date;
    }
}
