package com.adyen.checkout.core;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import com.adyen.checkout.components.core.internal.data.model.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class CardBrand implements Parcelable {
    public static final Parcelable.Creator<CardBrand> CREATOR = new n(29);
    public final String a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CardBrand(e eVar) {
        this(eVar.a());
        eVar.getClass();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CardBrand) && kotlin.jvm.internal.n.d(this.a, ((CardBrand) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return s.s("CardBrand(txVariant=", this.a, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
    }

    public CardBrand(String str) {
        str.getClass();
        this.a = str;
    }
}
