package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.view.View;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzghn extends zzgik {
    private final Activity zza;
    private final View zzb;

    public zzghn(zzaxf zzaxfVar, zzghg zzghgVar, View view, Activity activity, zzgpu zzgpuVar) {
        super("qGCVuShxHi5g5oTbZqgVVaJuUKd5rb8b1VKlKDgilb3gFEvhZMYJ189BaQpMBwgM", "9XpuTyqSOEOyEnWk9spV5pvYAc4fToDwGrqzwR+6M2Q=", zzaxfVar, zzghgVar, zzgpuVar.zza(FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION));
        this.zzb = view;
        this.zza = activity;
    }

    @Override // com.google.android.gms.internal.ads.zzgik
    public final void zza(Method method, zzaxf zzaxfVar) {
        Object[] objArr = (Object[]) method.invoke("", this.zzb, this.zza);
        objArr.getClass();
        synchronized (zzaxfVar) {
            zzaxfVar.zzS(((Long) objArr[0]).longValue());
            zzaxfVar.zzT(((Long) objArr[1]).longValue());
            zzaxfVar.zzU((String) objArr[2]);
        }
    }
}
