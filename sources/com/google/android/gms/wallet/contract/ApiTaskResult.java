package com.google.android.gms.wallet.contract;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class ApiTaskResult<T> {
    private final Object zza;
    private final Status zzb;

    public ApiTaskResult(T t, Status status) {
        this.zza = t;
        this.zzb = status;
    }

    public T getResult() {
        return (T) this.zza;
    }

    public Status getStatus() {
        return this.zzb;
    }

    public String toString() {
        return Objects.toStringHelper(this).add("status", this.zzb).add("result", this.zza).toString();
    }

    public ApiTaskResult(Status status) {
        this(null, status);
    }
}
