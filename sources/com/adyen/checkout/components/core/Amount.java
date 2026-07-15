package com.adyen.checkout.components.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.core.internal.data.model.ModelObject;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class Amount extends ModelObject {
    private static final String CURRENCY = "currency";
    private static final String VALUE = "value";
    private String currency;
    private long value;
    public static final d Companion = new d();
    public static final Parcelable.Creator<Amount> CREATOR = new android.support.v4.media.e(23);
    public static final com.adyen.checkout.core.internal.data.model.c SERIALIZER = new com.adyen.checkout.ui.core.internal.util.k(15);

    public /* synthetic */ Amount(String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? 0L : j);
    }

    public static /* synthetic */ Amount copy$default(Amount amount, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = amount.currency;
        }
        if ((i & 2) != 0) {
            j = amount.value;
        }
        return amount.copy(str, j);
    }

    public final String component1() {
        return this.currency;
    }

    public final long component2() {
        return this.value;
    }

    public final Amount copy(String str, long j) {
        return new Amount(str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Amount)) {
            return false;
        }
        Amount amount = (Amount) obj;
        return kotlin.jvm.internal.n.d(this.currency, amount.currency) && this.value == amount.value;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final long getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.currency;
        return Long.hashCode(this.value) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final void setCurrency(String str) {
        this.currency = str;
    }

    public final void setValue(long j) {
        this.value = j;
    }

    public String toString() {
        return "Amount(currency=" + this.currency + ", value=" + this.value + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.currency);
        parcel.writeLong(this.value);
    }

    public Amount() {
        this(null, 0L, 3, null);
    }

    public Amount(String str, long j) {
        this.currency = str;
        this.value = j;
    }
}
