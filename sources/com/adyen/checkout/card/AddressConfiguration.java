package com.adyen.checkout.card;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AddressConfiguration implements Parcelable {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static abstract class CardAddressFieldPolicy implements Parcelable {

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class Optional extends CardAddressFieldPolicy {
            public static final Parcelable.Creator<Optional> CREATOR = new a();

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeInt(1);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class OptionalForCardTypes extends CardAddressFieldPolicy {
            public static final Parcelable.Creator<OptionalForCardTypes> CREATOR = new b();
            public final List a;

            public OptionalForCardTypes(ArrayList arrayList) {
                arrayList.getClass();
                this.a = arrayList;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof OptionalForCardTypes) && kotlin.jvm.internal.n.d(this.a, ((OptionalForCardTypes) obj).a);
            }

            public final int hashCode() {
                return this.a.hashCode();
            }

            public final String toString() {
                return androidx.room.coroutines.f.o("OptionalForCardTypes(brands=", ")", this.a);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeStringList(this.a);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class Required extends CardAddressFieldPolicy {
            public static final Parcelable.Creator<Required> CREATOR = new c();

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeInt(1);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class FullAddress extends AddressConfiguration {
        public static final Parcelable.Creator<FullAddress> CREATOR = new d();
        public final String a;
        public final List b;
        public final CardAddressFieldPolicy c;

        public FullAddress(String str, ArrayList arrayList, CardAddressFieldPolicy cardAddressFieldPolicy) {
            arrayList.getClass();
            cardAddressFieldPolicy.getClass();
            this.a = str;
            this.b = arrayList;
            this.c = cardAddressFieldPolicy;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FullAddress)) {
                return false;
            }
            FullAddress fullAddress = (FullAddress) obj;
            return kotlin.jvm.internal.n.d(this.a, fullAddress.a) && kotlin.jvm.internal.n.d(this.b, fullAddress.b) && kotlin.jvm.internal.n.d(this.c, fullAddress.c);
        }

        public final int hashCode() {
            String str = this.a;
            return this.c.hashCode() + s.d((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        }

        public final String toString() {
            StringBuilder sbQ = androidx.room.coroutines.f.q("FullAddress(defaultCountryCode=", this.a, ", supportedCountryCodes=", ", addressFieldPolicy=", this.b);
            sbQ.append(this.c);
            sbQ.append(")");
            return sbQ.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
            parcel.writeStringList(this.b);
            parcel.writeParcelable(this.c, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Lookup extends AddressConfiguration {
        public static final Parcelable.Creator<Lookup> CREATOR = new e();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class None extends AddressConfiguration {
        public static final None a = new None();
        public static final Parcelable.Creator<None> CREATOR = new f();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PostalCode extends AddressConfiguration {
        public static final Parcelable.Creator<PostalCode> CREATOR = new g();
        public final CardAddressFieldPolicy a;

        public PostalCode(CardAddressFieldPolicy cardAddressFieldPolicy) {
            cardAddressFieldPolicy.getClass();
            this.a = cardAddressFieldPolicy;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PostalCode) && kotlin.jvm.internal.n.d(this.a, ((PostalCode) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return "PostalCode(addressFieldPolicy=" + this.a + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeParcelable(this.a, i);
        }
    }
}
