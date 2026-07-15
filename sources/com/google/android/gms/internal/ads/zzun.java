package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzun extends Handler {
    final /* synthetic */ zzup zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzun(zzup zzupVar, Looper looper) {
        super(looper);
        Objects.requireNonNull(zzupVar);
        this.zza = zzupVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        this.zza.zzh(message);
    }
}
