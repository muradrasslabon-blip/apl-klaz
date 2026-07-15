package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgid extends zzgik {
    private final Context zza;

    public zzgid(zzaxf zzaxfVar, zzghg zzghgVar, Context context, zzgpu zzgpuVar) {
        super("Gw9By3kOjW1dlKqpMN9Ru+bAsi5RkhHpFGEM1BbgghZLy9dbjqQnjubzrMDb//Uh", "gb20XjpeCPjPPPz5rLevwoV0OQNDhI+r1LgAZVFNL3Y=", zzaxfVar, zzghgVar, zzgpuVar.zza(119));
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzgik
    public final void zza(Method method, zzaxf zzaxfVar) {
        Object[] objArr = (Object[]) method.invoke("", this.zza);
        objArr.getClass();
        synchronized (zzaxfVar) {
            zzaxfVar.zzc(((Long) objArr[0]).longValue());
            zzaxfVar.zzP(((Long) objArr[1]).longValue());
        }
    }
}
