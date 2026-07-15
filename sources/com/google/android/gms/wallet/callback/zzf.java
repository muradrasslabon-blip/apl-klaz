package com.google.android.gms.wallet.callback;

import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
final class zzf implements OnCompleteListener {
    private final OnCompleteListener zza;

    public zzf(OnCompleteListener onCompleteListener) {
        this.zza = onCompleteListener;
    }

    @Override // com.google.android.gms.wallet.callback.OnCompleteListener
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized void complete(PaymentDataRequestUpdate paymentDataRequestUpdate) {
        CallbackOutput callbackOutput = CallbackOutput.zza().zza;
        callbackOutput.zza = 2;
        callbackOutput.zzb = 1;
        callbackOutput.zzc = SafeParcelableSerializer.serializeToBytes(paymentDataRequestUpdate);
        this.zza.complete(callbackOutput);
    }
}
