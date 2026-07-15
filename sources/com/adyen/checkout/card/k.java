package com.adyen.checkout.card;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.card.InstallmentOptions;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        InstallmentOptions.DefaultInstallmentOptions defaultInstallmentOptionsCreateFromParcel = parcel.readInt() == 0 ? null : InstallmentOptions.DefaultInstallmentOptions.CREATOR.createFromParcel(parcel);
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        int iF = 0;
        while (iF != i) {
            iF = androidx.room.coroutines.f.f(InstallmentOptions.CardBasedInstallmentOptions.CREATOR, parcel, arrayList, iF, 1);
        }
        return new InstallmentConfiguration(defaultInstallmentOptionsCreateFromParcel, arrayList, parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new InstallmentConfiguration[i];
    }
}
