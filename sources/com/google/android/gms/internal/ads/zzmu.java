package com.google.android.gms.internal.ads;

import com.google.android.gms.location.DeviceOrientationRequest;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public interface zzmu extends zzmp {
    String zzU();

    default long zzV(long j, long j2) {
        if (zze() != 1) {
            return DeviceOrientationRequest.OUTPUT_PERIOD_MEDIUM;
        }
        if (zzaa() || zzab()) {
            return 1000000L;
        }
        return DeviceOrientationRequest.OUTPUT_PERIOD_MEDIUM;
    }

    default boolean zzW(long j) {
        return false;
    }

    void zzZ(long j, long j2);

    int zza();

    boolean zzaa();

    boolean zzab();

    zzmw zzb();

    void zzc(int i, zzpz zzpzVar, zzdo zzdoVar);

    void zzcT();

    void zzcU(zzv[] zzvVarArr, zzyu zzyuVar, long j, long j2, zzxc zzxcVar);

    zzyu zzcV();

    boolean zzcW();

    zzlv zzd();

    int zze();

    void zzf(zzmx zzmxVar, zzv[] zzvVarArr, zzyu zzyuVar, long j, boolean z, boolean z2, long j2, long j3, zzxc zzxcVar);

    long zzk();

    void zzl();

    boolean zzm();

    void zzn();

    void zzo(zzbf zzbfVar);

    void zzp(long j, boolean z);

    void zzq();

    void zzr();

    void zzs();

    default void zzY() {
    }

    default void zzt() {
    }

    default void zzX(float f, float f2) {
    }
}
