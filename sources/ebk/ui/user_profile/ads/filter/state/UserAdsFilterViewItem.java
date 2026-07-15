package ebk.ui.user_profile.ads.filter.state;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.components.core.internal.data.model.i;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class UserAdsFilterViewItem implements Parcelable {
    public final String a;

    public UserAdsFilterViewItem(String str) {
        this.a = str;
    }

    public String a() {
        return this.a;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class CategoryFilter extends UserAdsFilterViewItem {
        public static final Parcelable.Creator<CategoryFilter> CREATOR = new c();
        public final String b;
        public final String c;
        public final List d;

        public /* synthetic */ CategoryFilter(int i, String str, String str2, List list) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? g0.a : list);
        }

        public static CategoryFilter b(CategoryFilter categoryFilter, String str, List list, int i) {
            if ((i & 1) != 0) {
                str = categoryFilter.b;
            }
            String str2 = categoryFilter.c;
            if ((i & 4) != 0) {
                list = categoryFilter.d;
            }
            categoryFilter.getClass();
            str.getClass();
            list.getClass();
            return new CategoryFilter(str, str2, list);
        }

        @Override // ebk.ui.user_profile.ads.filter.state.UserAdsFilterViewItem
        public final String a() {
            return this.b;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CategoryFilter)) {
                return false;
            }
            CategoryFilter categoryFilter = (CategoryFilter) obj;
            return n.d(this.b, categoryFilter.b) && n.d(this.c, categoryFilter.c) && n.d(this.d, categoryFilter.d);
        }

        public final int hashCode() {
            int iHashCode = this.b.hashCode() * 31;
            String str = this.c;
            return this.d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        public final String toString() {
            return s.w(g1.w("CategoryFilter(header=", this.b, ", id=", this.c, ", list="), this.d, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.b);
            parcel.writeString(this.c);
            Iterator itP = i.p(this.d, parcel);
            while (itP.hasNext()) {
                parcel.writeParcelable((Parcelable) itP.next(), i);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CategoryFilter(String str, String str2, List list) {
            super(str);
            str.getClass();
            list.getClass();
            this.b = str;
            this.c = str2;
            this.d = list;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PriceFilter extends UserAdsFilterViewItem {
        public static final Parcelable.Creator<PriceFilter> CREATOR = new d();
        public final String b;
        public final String c;
        public final String d;

        public /* synthetic */ PriceFilter(int i, String str, String str2, String str3) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }

        @Override // ebk.ui.user_profile.ads.filter.state.UserAdsFilterViewItem
        public final String a() {
            return this.b;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PriceFilter)) {
                return false;
            }
            PriceFilter priceFilter = (PriceFilter) obj;
            return n.d(this.b, priceFilter.b) && n.d(this.c, priceFilter.c) && n.d(this.d, priceFilter.d);
        }

        public final int hashCode() {
            int iHashCode = this.b.hashCode() * 31;
            String str = this.c;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.d;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            return b0.d(this.d, ")", g1.w("PriceFilter(header=", this.b, ", priceFrom=", this.c, ", priceTo="));
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.b);
            parcel.writeString(this.c);
            parcel.writeString(this.d);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PriceFilter(String str, String str2, String str3) {
            super(str);
            str.getClass();
            this.b = str;
            this.c = str2;
            this.d = str3;
        }
    }
}
