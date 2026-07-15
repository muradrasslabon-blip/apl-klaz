package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class PaymentMetadataRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PaymentMetadataRequest> CREATOR = new zzad();
    final String zza;

    public PaymentMetadataRequest(String str) {
        this.zza = (String) Preconditions.checkNotNull(str, "paymentMetadataRequestJson cannot be null!");
    }

    public static PaymentMetadataRequest fromJson(String str) {
        return new PaymentMetadataRequest(str);
    }

    public String toJson() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, str, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
