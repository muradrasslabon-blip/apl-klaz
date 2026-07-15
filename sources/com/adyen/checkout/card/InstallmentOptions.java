package com.adyen.checkout.card;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import com.adyen.checkout.core.CardBrand;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class InstallmentOptions implements Parcelable {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class CardBasedInstallmentOptions extends InstallmentOptions {
        public static final Parcelable.Creator<CardBasedInstallmentOptions> CREATOR = new l();
        public final ArrayList a;
        public final boolean b;
        public final CardBrand c;

        public CardBasedInstallmentOptions(CardBrand cardBrand, ArrayList arrayList, boolean z) {
            cardBrand.getClass();
            this.a = arrayList;
            this.b = z;
            this.c = cardBrand;
        }

        @Override // com.adyen.checkout.card.InstallmentOptions
        public final List a() {
            return this.a;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CardBasedInstallmentOptions)) {
                return false;
            }
            CardBasedInstallmentOptions cardBasedInstallmentOptions = (CardBasedInstallmentOptions) obj;
            return this.a.equals(cardBasedInstallmentOptions.a) && this.b == cardBasedInstallmentOptions.b && kotlin.jvm.internal.n.d(this.c, cardBasedInstallmentOptions.c);
        }

        public final int hashCode() {
            return this.c.a.hashCode() + s.e(this.a.hashCode() * 31, 31, this.b);
        }

        public final String toString() {
            return "CardBasedInstallmentOptions(values=" + this.a + ", includeRevolving=" + this.b + ", cardBrand=" + this.c + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            ArrayList arrayList = this.a;
            parcel.writeInt(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                parcel.writeInt(((Number) it.next()).intValue());
            }
            parcel.writeInt(this.b ? 1 : 0);
            parcel.writeParcelable(this.c, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class DefaultInstallmentOptions extends InstallmentOptions {
        public static final Parcelable.Creator<DefaultInstallmentOptions> CREATOR = new m();
        public final ArrayList a;
        public final boolean b;

        public DefaultInstallmentOptions(ArrayList arrayList, boolean z) {
            this.a = arrayList;
            this.b = z;
        }

        @Override // com.adyen.checkout.card.InstallmentOptions
        public final List a() {
            return this.a;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DefaultInstallmentOptions)) {
                return false;
            }
            DefaultInstallmentOptions defaultInstallmentOptions = (DefaultInstallmentOptions) obj;
            return this.a.equals(defaultInstallmentOptions.a) && this.b == defaultInstallmentOptions.b;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
        }

        public final String toString() {
            return "DefaultInstallmentOptions(values=" + this.a + ", includeRevolving=" + this.b + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            ArrayList arrayList = this.a;
            parcel.writeInt(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                parcel.writeInt(((Number) it.next()).intValue());
            }
            parcel.writeInt(this.b ? 1 : 0);
        }
    }

    public abstract List a();
}
