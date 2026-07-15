package com.adyen.checkout.card;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.card.InstallmentOptions;
import com.adyen.checkout.core.CardBrand;
import com.adyen.checkout.core.exception.CheckoutException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.e0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class InstallmentConfiguration implements Parcelable {
    public static final Parcelable.Creator<InstallmentConfiguration> CREATOR = new k();
    public final InstallmentOptions.DefaultInstallmentOptions a;
    public final ArrayList b;
    public final boolean c;

    public InstallmentConfiguration(InstallmentOptions.DefaultInstallmentOptions defaultInstallmentOptions, ArrayList arrayList, boolean z) {
        this.a = defaultInstallmentOptions;
        this.b = arrayList;
        this.c = z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList) {
            CardBrand cardBrand = ((InstallmentOptions.CardBasedInstallmentOptions) obj).c;
            Object arrayList2 = linkedHashMap.get(cardBrand);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(cardBrand, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        Collection collectionValues = linkedHashMap.values();
        if (collectionValues != null) {
            Collection collection = collectionValues;
            if (!collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (((List) it.next()).size() > 1) {
                        throw new CheckoutException("Installment Configuration has multiple rules for same card type.", null);
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(this.a);
        arrayList3.addAll(this.b);
        ArrayList arrayListI = e0.I(arrayList3);
        if (arrayListI.isEmpty()) {
            return;
        }
        Iterator it2 = arrayListI.iterator();
        while (it2.hasNext()) {
            List listA = ((InstallmentOptions) it2.next()).a();
            if (listA == null || !listA.isEmpty()) {
                Iterator it3 = listA.iterator();
                while (it3.hasNext()) {
                    if (((Number) it3.next()).intValue() <= 1) {
                        throw new CheckoutException("Installment Configuration contains invalid values for options. Values must be greater than 1.", null);
                    }
                }
            }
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
        if (!(obj instanceof InstallmentConfiguration)) {
            return false;
        }
        InstallmentConfiguration installmentConfiguration = (InstallmentConfiguration) obj;
        return kotlin.jvm.internal.n.d(this.a, installmentConfiguration.a) && this.b.equals(installmentConfiguration.b) && this.c == installmentConfiguration.c;
    }

    public final int hashCode() {
        InstallmentOptions.DefaultInstallmentOptions defaultInstallmentOptions = this.a;
        return Boolean.hashCode(this.c) + g1.d(this.b, (defaultInstallmentOptions == null ? 0 : defaultInstallmentOptions.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallmentConfiguration(defaultOptions=");
        sb.append(this.a);
        sb.append(", cardBasedOptions=");
        sb.append(this.b);
        sb.append(", showInstallmentAmount=");
        return s.y(sb, this.c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        InstallmentOptions.DefaultInstallmentOptions defaultInstallmentOptions = this.a;
        if (defaultInstallmentOptions == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            defaultInstallmentOptions.writeToParcel(parcel, i);
        }
        ArrayList arrayList = this.b;
        parcel.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InstallmentOptions.CardBasedInstallmentOptions) it.next()).writeToParcel(parcel, i);
        }
        parcel.writeInt(this.c ? 1 : 0);
    }
}
