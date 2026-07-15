package com.google.android.gms.wallet.callback;

import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
final class zze implements OnCompleteListener {
    private final OnCompleteListener zza;

    public zze(OnCompleteListener onCompleteListener) {
        this.zza = onCompleteListener;
    }

    @Override // com.google.android.gms.wallet.callback.OnCompleteListener
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized void complete(PaymentAuthorizationResult paymentAuthorizationResult) {
        CallbackOutput callbackOutput = CallbackOutput.zza().zza;
        callbackOutput.zza = 1;
        callbackOutput.zzb = 1;
        callbackOutput.zzc = SafeParcelableSerializer.serializeToBytes(paymentAuthorizationResult);
        this.zza.complete(callbackOutput);
    }
}
