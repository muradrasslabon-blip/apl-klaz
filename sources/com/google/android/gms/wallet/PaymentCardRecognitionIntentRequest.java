package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class PaymentCardRecognitionIntentRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PaymentCardRecognitionIntentRequest> CREATOR = new zzy();
    int zza;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public final class Builder {
        final /* synthetic */ PaymentCardRecognitionIntentRequest zza;

        public /* synthetic */ Builder(PaymentCardRecognitionIntentRequest paymentCardRecognitionIntentRequest, byte[] bArr) {
            Objects.requireNonNull(paymentCardRecognitionIntentRequest);
            this.zza = paymentCardRecognitionIntentRequest;
        }

        public PaymentCardRecognitionIntentRequest build() {
            PaymentCardRecognitionIntentRequest paymentCardRecognitionIntentRequest = this.zza;
            Preconditions.checkArgument(paymentCardRecognitionIntentRequest.zza != 0, "The paymentCardRecognitionType is required when creating a PaymentCardRecognitionIntentRequest.");
            return paymentCardRecognitionIntentRequest;
        }
    }

    public PaymentCardRecognitionIntentRequest(int i) {
        this.zza = i;
    }

    public static Builder builder() {
        return new Builder(new PaymentCardRecognitionIntentRequest(), null);
    }

    public static PaymentCardRecognitionIntentRequest getDefaultInstance() {
        Builder builder = new Builder(new PaymentCardRecognitionIntentRequest(), null);
        builder.zza.zza = 1;
        return builder.build();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zza);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public PaymentCardRecognitionIntentRequest() {
    }
}
