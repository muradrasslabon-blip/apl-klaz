package ebk.ui.post_ad.entities;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public abstract class SelectedShippingOption implements Parcelable {
    public static final t Companion = new t();
    public static final kotlin.h a = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.ui.post_ad.d(21));

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    @kotlinx.serialization.g
    public static final class NoShipping extends SelectedShippingOption {
        public static final NoShipping INSTANCE = new NoShipping();
        public static final Parcelable.Creator<NoShipping> CREATOR = new x();
        public static final /* synthetic */ kotlin.h b = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.ui.post_ad.d(22));

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NoShipping);
        }

        public final int hashCode() {
            return 1104598200;
        }

        public final kotlinx.serialization.b serializer() {
            return (kotlinx.serialization.b) b.getValue();
        }

        public final String toString() {
            return "NoShipping";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    @kotlinx.serialization.g
    public static final class Individual extends SelectedShippingOption {
        public final int b;
        public static final v Companion = new v();
        public static final Parcelable.Creator<Individual> CREATOR = new w();

        public /* synthetic */ Individual(int i, int i2) {
            if (1 == (i & 1)) {
                this.b = i2;
            } else {
                z0.j(i, 1, u.a.getDescriptor());
                throw null;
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
            return (obj instanceof Individual) && this.b == ((Individual) obj).b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.appcompat.app.s.m(this.b, "Individual(priceInCents=", ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(this.b);
        }

        public Individual(int i) {
            this.b = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    @kotlinx.serialization.g
    public static final class Package extends SelectedShippingOption {
        public final List b;
        public static final z Companion = new z();
        public static final Parcelable.Creator<Package> CREATOR = new a0();
        public static final kotlin.h[] c = {kotlin.j.e(kotlin.k.PUBLICATION, new ebk.ui.post_ad.d(23))};

        public /* synthetic */ Package(int i, List list) {
            if (1 == (i & 1)) {
                this.b = list;
            } else {
                z0.j(i, 1, y.a.getDescriptor());
                throw null;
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
            return (obj instanceof Package) && kotlin.jvm.internal.n.d(this.b, ((Package) obj).b);
        }

        public final int hashCode() {
            return this.b.hashCode();
        }

        public final String toString() {
            return androidx.room.coroutines.f.o("Package(packageIds=", ")", this.b);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeStringList(this.b);
        }

        public Package(ArrayList arrayList) {
            arrayList.getClass();
            this.b = arrayList;
        }
    }
}
