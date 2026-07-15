package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import com.google.common.collect.i0;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzww {
    public final String toString() {
        return TextUtils.join(" -> ", zza());
    }

    public abstract i0 zza();

    public abstract i0 zzb();

    public abstract UUID zzc();

    public abstract long zzd();
}
