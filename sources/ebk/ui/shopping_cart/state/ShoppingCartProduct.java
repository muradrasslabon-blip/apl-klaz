package ebk.ui.shopping_cart.state;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface ShoppingCartProduct extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AvailabilityRadius implements ShoppingCartProduct {
        public static final AvailabilityRadius a = new AvailabilityRadius();
        public static final Parcelable.Creator<AvailabilityRadius> CREATOR = new d();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AvailabilityRadius);
        }

        public final int hashCode() {
            return 1748082242;
        }

        public final String toString() {
            return "AvailabilityRadius";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class BumpAd implements ShoppingCartProduct {
        public static final BumpAd a = new BumpAd();
        public static final Parcelable.Creator<BumpAd> CREATOR = new e();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BumpAd);
        }

        public final int hashCode() {
            return 1400310766;
        }

        public final String toString() {
            return "BumpAd";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ContTopAd implements ShoppingCartProduct {
        public static final ContTopAd a = new ContTopAd();
        public static final Parcelable.Creator<ContTopAd> CREATOR = new f();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ContTopAd);
        }

        public final int hashCode() {
            return 1281273905;
        }

        public final String toString() {
            return "ContTopAd";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ExtensionFees implements ShoppingCartProduct {
        public static final ExtensionFees a = new ExtensionFees();
        public static final Parcelable.Creator<ExtensionFees> CREATOR = new g();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ExtensionFees);
        }

        public final int hashCode() {
            return 2061904119;
        }

        public final String toString() {
            return "ExtensionFees";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Gallery implements ShoppingCartProduct {
        public static final Gallery a = new Gallery();
        public static final Parcelable.Creator<Gallery> CREATOR = new h();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Gallery);
        }

        public final int hashCode() {
            return 28921341;
        }

        public final String toString() {
            return "Gallery";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Highlight implements ShoppingCartProduct {
        public static final Highlight a = new Highlight();
        public static final Parcelable.Creator<Highlight> CREATOR = new i();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Highlight);
        }

        public final int hashCode() {
            return 1022846111;
        }

        public final String toString() {
            return "Highlight";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class InsertionFees implements ShoppingCartProduct {
        public static final InsertionFees a = new InsertionFees();
        public static final Parcelable.Creator<InsertionFees> CREATOR = new j();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof InsertionFees);
        }

        public final int hashCode() {
            return 202376039;
        }

        public final String toString() {
            return "InsertionFees";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class TopAd implements ShoppingCartProduct {
        public static final TopAd a = new TopAd();
        public static final Parcelable.Creator<TopAd> CREATOR = new k();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TopAd);
        }

        public final int hashCode() {
            return -1878045245;
        }

        public final String toString() {
            return "TopAd";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }
}
