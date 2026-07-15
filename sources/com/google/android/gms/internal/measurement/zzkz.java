package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
final class zzkz extends s {
    Object zza;

    public zzkz(Object obj, Runnable runnable) {
        this.zza = obj;
    }

    @Override // com.google.common.util.concurrent.s
    public final void afterDone() {
        this.zza = null;
    }

    @Override // com.google.common.util.concurrent.s
    public final String pendingToString() {
        Object obj = this.zza;
        return obj == null ? "" : obj.toString();
    }

    @Override // com.google.common.util.concurrent.s
    public final boolean set(Object obj) {
        return super.set(obj);
    }

    @Override // com.google.common.util.concurrent.s
    public final boolean setException(Throwable th) {
        return super.setException(th);
    }
}
