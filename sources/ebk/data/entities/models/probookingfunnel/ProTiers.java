package ebk.data.entities.models.probookingfunnel;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import com.ebay.kleinanzeigen.R;
import ebk.data.entities.models.user_profile.i;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ProTiers implements Parcelable {
    public final int a;
    public final int b;
    public final Integer c;
    public final String d;
    public final i e;

    public ProTiers(int i, int i2, Integer num, int i3) {
        num = (i3 & 4) != 0 ? null : num;
        i iVar = i.PRO;
        this.a = i;
        this.b = i2;
        this.c = num;
        this.d = "";
        this.e = iVar;
    }

    public i a() {
        return this.e;
    }

    public Integer b() {
        return this.c;
    }

    public int c() {
        return this.b;
    }

    public int e() {
        return this.a;
    }

    public String f() {
        return this.d;
    }

    public int getOrder() {
        return 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class BASIC extends ProTiers {
        public static final Parcelable.Creator<BASIC> CREATOR = new d();
        public final String f;
        public final i g;
        public final int h;
        public final int i;
        public final int j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BASIC(String str, i iVar, int i, int i2, int i3) {
            super(i2, i3, null, 60);
            str.getClass();
            iVar.getClass();
            this.f = str;
            this.g = iVar;
            this.h = i;
            this.i = i2;
            this.j = i3;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final i a() {
            return this.g;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final int c() {
            return this.j;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final int e() {
            return this.i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BASIC)) {
                return false;
            }
            BASIC basic = (BASIC) obj;
            return n.d(this.f, basic.f) && this.g == basic.g && this.h == basic.h && this.i == basic.i && this.j == basic.j;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final String f() {
            return this.f;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final int getOrder() {
            return this.h;
        }

        public final int hashCode() {
            return Integer.hashCode(this.j) + s.c(this.i, s.c(this.h, (this.g.hashCode() + (this.f.hashCode() * 31)) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BASIC(trackingName=");
            sb.append(this.f);
            sb.append(", bizProductName=");
            sb.append(this.g);
            sb.append(", order=");
            androidx.compose.material.c.v(sb, this.h, ", titleResId=", this.i, ", subTitleResId=");
            return s.n(this.j, ")", sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.f);
            parcel.writeString(this.g.name());
            parcel.writeInt(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
        }

        public /* synthetic */ BASIC() {
            this("Basic", i.PRO_BASIC, 0, R.string.ka_plp_packages_basic_title, R.string.ka_plp_packages_basic_subtitle);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class POWER extends ProTiers {
        public static final Parcelable.Creator<POWER> CREATOR = new e();
        public final String f;
        public final i g;
        public final int h;
        public final int i;
        public final int j;
        public final int k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public POWER(String str, i iVar, int i, int i2, int i3, int i4) {
            super(i2, i3, Integer.valueOf(i4), 56);
            str.getClass();
            iVar.getClass();
            this.f = str;
            this.g = iVar;
            this.h = i;
            this.i = i2;
            this.j = i3;
            this.k = i4;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final i a() {
            return this.g;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final Integer b() {
            return Integer.valueOf(this.k);
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final int c() {
            return this.j;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final int e() {
            return this.i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof POWER)) {
                return false;
            }
            POWER power = (POWER) obj;
            return n.d(this.f, power.f) && this.g == power.g && this.h == power.h && this.i == power.i && this.j == power.j && this.k == power.k;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final String f() {
            return this.f;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final int getOrder() {
            return this.h;
        }

        public final int hashCode() {
            return Integer.hashCode(this.k) + s.c(this.j, s.c(this.i, s.c(this.h, (this.g.hashCode() + (this.f.hashCode() * 31)) * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("POWER(trackingName=");
            sb.append(this.f);
            sb.append(", bizProductName=");
            sb.append(this.g);
            sb.append(", order=");
            androidx.compose.material.c.v(sb, this.h, ", titleResId=", this.i, ", subTitleResId=");
            return androidx.compose.material.c.j(sb, this.j, ", expandPreviousFeaturesToggle=", this.k, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.f);
            parcel.writeString(this.g.name());
            parcel.writeInt(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
        }

        public /* synthetic */ POWER() {
            this("Power", i.PRO_POWER, 1, R.string.ka_plp_packages_power_title, R.string.ka_plp_packages_power_subtitle, R.string.ka_plp_feature_basic_show_all);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PREMIUM extends ProTiers {
        public static final Parcelable.Creator<PREMIUM> CREATOR = new f();
        public final String f;
        public final i g;
        public final int h;
        public final int i;
        public final int j;
        public final int k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PREMIUM(String str, i iVar, int i, int i2, int i3, int i4) {
            super(i2, i3, Integer.valueOf(i4), 56);
            str.getClass();
            iVar.getClass();
            this.f = str;
            this.g = iVar;
            this.h = i;
            this.i = i2;
            this.j = i3;
            this.k = i4;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final i a() {
            return this.g;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final Integer b() {
            return Integer.valueOf(this.k);
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final int c() {
            return this.j;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final int e() {
            return this.i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PREMIUM)) {
                return false;
            }
            PREMIUM premium = (PREMIUM) obj;
            return n.d(this.f, premium.f) && this.g == premium.g && this.h == premium.h && this.i == premium.i && this.j == premium.j && this.k == premium.k;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final String f() {
            return this.f;
        }

        @Override // ebk.data.entities.models.probookingfunnel.ProTiers
        public final int getOrder() {
            return this.h;
        }

        public final int hashCode() {
            return Integer.hashCode(this.k) + s.c(this.j, s.c(this.i, s.c(this.h, (this.g.hashCode() + (this.f.hashCode() * 31)) * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PREMIUM(trackingName=");
            sb.append(this.f);
            sb.append(", bizProductName=");
            sb.append(this.g);
            sb.append(", order=");
            androidx.compose.material.c.v(sb, this.h, ", titleResId=", this.i, ", subTitleResId=");
            return androidx.compose.material.c.j(sb, this.j, ", expandPreviousFeaturesToggle=", this.k, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.f);
            parcel.writeString(this.g.name());
            parcel.writeInt(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
        }

        public /* synthetic */ PREMIUM() {
            this("Premium", i.PRO_PREMIUM, 2, R.string.ka_plp_packages_premium_title, R.string.ka_plp_packages_premium_subtitle, R.string.ka_plp_feature_power_show_all);
        }
    }
}
