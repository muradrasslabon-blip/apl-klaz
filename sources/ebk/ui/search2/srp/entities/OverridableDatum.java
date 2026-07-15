package ebk.ui.search2.srp.entities;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class OverridableDatum<T> implements Parcelable {
    public static final kotlinx.serialization.internal.b1 d;
    public final Object a;
    public final a b;
    public static final b Companion = new b();
    public static final Parcelable.Creator<OverridableDatum<?>> CREATOR = new c();
    public static final kotlin.h[] c = {null, kotlin.j.e(kotlin.k.PUBLICATION, new ebk.ui.push_opt_in.bottom_sheet.b(6))};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a USER_DEFINED = new a("USER_DEFINED", 0);
        public static final a SERVER_OVERRIDDEN = new a("SERVER_OVERRIDDEN", 1);

        private static final /* synthetic */ a[] $values() {
            return new a[]{USER_DEFINED, SERVER_OVERRIDDEN};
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

    static {
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.ui.search2.srp.entities.OverridableDatum", null, 2);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, false);
        b1Var.k("source", true);
        d = b1Var;
    }

    public /* synthetic */ OverridableDatum(int i, Object obj, a aVar) {
        if (1 != (i & 1)) {
            kotlinx.serialization.internal.z0.j(i, 1, d);
            throw null;
        }
        this.a = obj;
        if ((i & 2) == 0) {
            this.b = a.USER_DEFINED;
        } else {
            this.b = aVar;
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
        if (!(obj instanceof OverridableDatum)) {
            return false;
        }
        OverridableDatum overridableDatum = (OverridableDatum) obj;
        return kotlin.jvm.internal.n.d(this.a, overridableDatum.a) && this.b == overridableDatum.b;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        a aVar = this.b;
        return iHashCode + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "OverridableDatum(value=" + this.a + ", source=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeValue(this.a);
        a aVar = this.b;
        if (aVar == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(aVar.name());
        }
    }

    public OverridableDatum(Object obj, a aVar) {
        this.a = obj;
        this.b = aVar;
    }

    public /* synthetic */ OverridableDatum(Object obj) {
        this(obj, a.USER_DEFINED);
    }
}
