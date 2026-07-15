package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhby extends zzhbu implements zzhbt {
    final ScheduledExecutorService zza;

    public zzhby(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        scheduledExecutorService.getClass();
        this.zza = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzhbt, java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: zzd */
    public final zzhbr schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        ScheduledExecutorService scheduledExecutorService = this.zza;
        zzhch zzhchVarZze = zzhch.zze(runnable, null);
        return new zzhbw(zzhchVarZze, scheduledExecutorService.schedule(zzhchVarZze, j, timeUnit));
    }

    @Override // com.google.android.gms.internal.ads.zzhbt, java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: zze */
    public final zzhbr schedule(Callable callable, long j, TimeUnit timeUnit) {
        zzhch zzhchVar = new zzhch(callable);
        return new zzhbw(zzhchVar, this.zza.schedule(zzhchVar, j, timeUnit));
    }

    @Override // com.google.android.gms.internal.ads.zzhbt, java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: zzf */
    public final zzhbr scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        zzhbx zzhbxVar = new zzhbx(runnable);
        return new zzhbw(zzhbxVar, this.zza.scheduleAtFixedRate(zzhbxVar, j, j2, timeUnit));
    }

    @Override // com.google.android.gms.internal.ads.zzhbt, java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: zzg */
    public final zzhbr scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        zzhbx zzhbxVar = new zzhbx(runnable);
        return new zzhbw(zzhbxVar, this.zza.scheduleWithFixedDelay(zzhbxVar, j, j2, timeUnit));
    }
}
