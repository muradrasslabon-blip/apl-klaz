package ebk.ui.post_ad.custom_views.shipping_option_picker.state;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import androidx.room.coroutines.f;
import com.adyen.checkout.components.core.internal.data.model.i;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.data.entities.models.ad.Ad;
import ebk.data.entities.models.ad.shipping.ShippingOptionSizeGroup;
import io.ktor.http.g0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ShippingOptionsPickerState implements Parcelable {
    public static final Parcelable.Creator<ShippingOptionsPickerState> CREATOR = new ebk.ui.post_ad.custom_views.shipping_option_picker.state.a();
    public final String a;
    public final List b;
    public final List c;
    public final String d;
    public final List e;
    public final ShippingOptionSizeGroup f;
    public final boolean g;
    public final int h;
    public final a i;
    public final Ad j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a SuggestedAndNoShippingScreen = new a("SuggestedAndNoShippingScreen", 0);
        public static final a SizeSelectionScreen = new a("SizeSelectionScreen", 1);
        public static final a PackageTypeSelectionScreen = new a("PackageTypeSelectionScreen", 2);

        private static final /* synthetic */ a[] $values() {
            return new a[]{SuggestedAndNoShippingScreen, SizeSelectionScreen, PackageTypeSelectionScreen};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = g0.d(aVarArr$values);
        }

        private a(String str, int i) {
        }

        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public ShippingOptionsPickerState(String str, List list, List list2, String str2, List list3, ShippingOptionSizeGroup shippingOptionSizeGroup, boolean z, int i, a aVar, Ad ad) {
        str.getClass();
        list.getClass();
        list2.getClass();
        str2.getClass();
        list3.getClass();
        aVar.getClass();
        ad.getClass();
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = str2;
        this.e = list3;
        this.f = shippingOptionSizeGroup;
        this.g = z;
        this.h = i;
        this.i = aVar;
        this.j = ad;
    }

    public static ShippingOptionsPickerState a(ShippingOptionsPickerState shippingOptionsPickerState, List list, ShippingOptionSizeGroup shippingOptionSizeGroup, boolean z, int i, a aVar, int i2) {
        String str = shippingOptionsPickerState.a;
        List list2 = shippingOptionsPickerState.b;
        List list3 = shippingOptionsPickerState.c;
        String str2 = shippingOptionsPickerState.d;
        if ((i2 & 16) != 0) {
            list = shippingOptionsPickerState.e;
        }
        List list4 = list;
        if ((i2 & 32) != 0) {
            shippingOptionSizeGroup = shippingOptionsPickerState.f;
        }
        ShippingOptionSizeGroup shippingOptionSizeGroup2 = shippingOptionSizeGroup;
        if ((i2 & 64) != 0) {
            z = shippingOptionsPickerState.g;
        }
        boolean z2 = z;
        int i3 = (i2 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? shippingOptionsPickerState.h : i;
        a aVar2 = (i2 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? shippingOptionsPickerState.i : aVar;
        Ad ad = shippingOptionsPickerState.j;
        shippingOptionsPickerState.getClass();
        str.getClass();
        list2.getClass();
        list3.getClass();
        str2.getClass();
        list4.getClass();
        aVar2.getClass();
        ad.getClass();
        return new ShippingOptionsPickerState(str, list2, list3, str2, list4, shippingOptionSizeGroup2, z2, i3, aVar2, ad);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShippingOptionsPickerState)) {
            return false;
        }
        ShippingOptionsPickerState shippingOptionsPickerState = (ShippingOptionsPickerState) obj;
        return n.d(this.a, shippingOptionsPickerState.a) && n.d(this.b, shippingOptionsPickerState.b) && n.d(this.c, shippingOptionsPickerState.c) && n.d(this.d, shippingOptionsPickerState.d) && n.d(this.e, shippingOptionsPickerState.e) && n.d(this.f, shippingOptionsPickerState.f) && this.g == shippingOptionsPickerState.g && this.h == shippingOptionsPickerState.h && this.i == shippingOptionsPickerState.i && n.d(this.j, shippingOptionsPickerState.j);
    }

    public final int hashCode() {
        int iD = s.d(g1.c(s.d(s.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        ShippingOptionSizeGroup shippingOptionSizeGroup = this.f;
        return this.j.hashCode() + ((this.i.hashCode() + s.c(this.h, s.e((iD + (shippingOptionSizeGroup == null ? 0 : shippingOptionSizeGroup.hashCode())) * 31, 31, this.g), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbQ = f.q("ShippingOptionsPickerState(title=", this.a, ", shippingOptions=", ", sizeGroups=", this.b);
        g1.D(", suggestedSizeGroup=", this.d, ", selectedShippingOptions=", sbQ, this.c);
        sbQ.append(this.e);
        sbQ.append(", selectedSizeGroup=");
        sbQ.append(this.f);
        sbQ.append(", individualShippingSelected=");
        i.B(sbQ, this.g, ", individualShippingPriceInCent=", this.h, ", currentPage=");
        sbQ.append(this.i);
        sbQ.append(", adForTracking=");
        sbQ.append(this.j);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        Iterator itP = i.p(this.b, parcel);
        while (itP.hasNext()) {
            parcel.writeParcelable((Parcelable) itP.next(), i);
        }
        Iterator itP2 = i.p(this.c, parcel);
        while (itP2.hasNext()) {
            ((ShippingOptionSizeGroup) itP2.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.d);
        Iterator itP3 = i.p(this.e, parcel);
        while (itP3.hasNext()) {
            parcel.writeParcelable((Parcelable) itP3.next(), i);
        }
        ShippingOptionSizeGroup shippingOptionSizeGroup = this.f;
        if (shippingOptionSizeGroup == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            shippingOptionSizeGroup.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.g ? 1 : 0);
        parcel.writeInt(this.h);
        parcel.writeString(this.i.name());
        parcel.writeParcelable(this.j, i);
    }
}
