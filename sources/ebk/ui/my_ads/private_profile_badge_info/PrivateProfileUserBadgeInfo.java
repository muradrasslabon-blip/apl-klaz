package ebk.ui.my_ads.private_profile_badge_info;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import com.adyen.checkout.components.core.internal.data.model.i;
import ebk.data.entities.models.user_profile.m0;
import ebk.ui.my_ads.extension_fee.h;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class PrivateProfileUserBadgeInfo implements Parcelable {
    public static final Parcelable.Creator<PrivateProfileUserBadgeInfo> CREATOR = new h(2);
    public final boolean a;
    public final m0 b;
    public final List c;

    public PrivateProfileUserBadgeInfo(boolean z, m0 m0Var, List list) {
        m0Var.getClass();
        this.a = z;
        this.b = m0Var;
        this.c = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivateProfileUserBadgeInfo)) {
            return false;
        }
        PrivateProfileUserBadgeInfo privateProfileUserBadgeInfo = (PrivateProfileUserBadgeInfo) obj;
        return this.a == privateProfileUserBadgeInfo.a && this.b == privateProfileUserBadgeInfo.b && this.c.equals(privateProfileUserBadgeInfo.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrivateProfileUserBadgeInfo(shouldUseFormalTexts=");
        sb.append(this.a);
        sb.append(", selectedUserBadgeType=");
        sb.append(this.b);
        sb.append(", userBadges=");
        return s.w(sb, this.c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.a ? 1 : 0);
        parcel.writeString(this.b.name());
        Iterator itP = i.p(this.c, parcel);
        while (itP.hasNext()) {
            parcel.writeParcelable((Parcelable) itP.next(), i);
        }
    }
}
