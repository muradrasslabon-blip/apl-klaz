package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfe implements zzdx {
    private Message zza;

    public /* synthetic */ zzfe(byte[] bArr) {
    }

    @Override // com.google.android.gms.internal.ads.zzdx
    public final void zza() {
        Message message = this.zza;
        message.getClass();
        message.sendToTarget();
        this.zza = null;
        zzff.zzo(this);
    }

    public final zzfe zzb(Message message, zzff zzffVar) {
        this.zza = message;
        return this;
    }

    public final boolean zzc(Handler handler) {
        Message message = this.zza;
        message.getClass();
        boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue(message);
        this.zza = null;
        zzff.zzo(this);
        return zSendMessageAtFrontOfQueue;
    }

    private zzfe() {
        throw null;
    }
}
