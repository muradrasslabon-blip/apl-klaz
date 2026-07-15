package com.google.android.gms.wallet.callback;

import android.os.Messenger;
import android.util.Log;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
final class zzc implements Runnable {
    final /* synthetic */ zzd zza;
    private final CallbackInput zzb;
    private final String zzc;
    private final zzb zzd;

    public zzc(zzd zzdVar, CallbackInput callbackInput, Messenger messenger, String str, int i) {
        Objects.requireNonNull(zzdVar);
        this.zza = zzdVar;
        this.zzb = callbackInput;
        this.zzc = str;
        this.zzd = new zzb(messenger, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Log.isLoggable("BaseCallbackTaskService", 4)) {
            String str = this.zzc;
            Locale locale = Locale.US;
            new StringBuilder("Running Callback Task w/ tag ").append(str);
        }
        try {
            this.zza.onRunTask(this.zzc, this.zzb, this.zzd);
        } catch (Throwable th) {
            zzb zzbVar = this.zzd;
            CallbackInput callbackInput = this.zzb;
            CallbackOutput callbackOutput = CallbackOutput.zza().zza;
            callbackOutput.zza = callbackInput.zza;
            callbackOutput.zzb = 5;
            callbackOutput.zzd = th.getMessage();
            zzbVar.complete(callbackOutput);
            throw th;
        }
    }
}
