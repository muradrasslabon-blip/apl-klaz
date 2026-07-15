package ebk.ui.plp.state;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;
import ebk.data.entities.models.probookingfunnel.BottomSheetEntry;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ProBookingBottomSheetState implements Parcelable {
    public static final Parcelable.Creator<ProBookingBottomSheetState> CREATOR = new k();
    public final List a;
    public final int b;
    public final String c;
    public final a d;
    public final Integer e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a AdQuota = new a("AdQuota", 0);
        public static final a ProPackage = new a("ProPackage", 1);
        public static final a Country = new a("Country", 2);
        public static final a CountryCode = new a("CountryCode", 3);
        public static final a Salutation = new a("Salutation", 4);

        private static final /* synthetic */ a[] $values() {
            return new a[]{AdQuota, ProPackage, Country, CountryCode, Salutation};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = io.ktor.http.g0.d(aVarArr$values);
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

    public ProBookingBottomSheetState(List list, int i, String str, a aVar, Integer num) {
        str.getClass();
        aVar.getClass();
        this.a = list;
        this.b = i;
        this.c = str;
        this.d = aVar;
        this.e = num;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProBookingBottomSheetState)) {
            return false;
        }
        ProBookingBottomSheetState proBookingBottomSheetState = (ProBookingBottomSheetState) obj;
        return kotlin.jvm.internal.n.d(this.a, proBookingBottomSheetState.a) && this.b == proBookingBottomSheetState.b && kotlin.jvm.internal.n.d(this.c, proBookingBottomSheetState.c) && this.d == proBookingBottomSheetState.d && kotlin.jvm.internal.n.d(this.e, proBookingBottomSheetState.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + g1.c(androidx.appcompat.app.s.c(this.b, this.a.hashCode() * 31, 31), 31, this.c)) * 31;
        Integer num = this.e;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProBookingBottomSheetState(entries=");
        sb.append(this.a);
        sb.append(", currentSelection=");
        sb.append(this.b);
        sb.append(", titleText=");
        sb.append(this.c);
        sb.append(", type=");
        sb.append(this.d);
        sb.append(", amountOfAds=");
        return com.adyen.checkout.components.core.internal.data.model.i.i(sb, this.e, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Iterator itP = com.adyen.checkout.components.core.internal.data.model.i.p(this.a, parcel);
        while (itP.hasNext()) {
            ((BottomSheetEntry) itP.next()).writeToParcel(parcel, i);
        }
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d.name());
        Integer num = this.e;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            androidx.room.coroutines.f.u(parcel, 1, num);
        }
    }
}
