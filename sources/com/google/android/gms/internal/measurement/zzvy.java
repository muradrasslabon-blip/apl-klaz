package com.google.android.gms.internal.measurement;

import android.os.Build;
import android.os.Trace;
import com.google.common.collect.h1;
import com.google.common.collect.n0;
import java.util.ArrayDeque;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzvy {
    public static final /* synthetic */ int zzb = 0;
    private static final n0 zzc = n0.k(5, "androidx.fragment.app.FragmentViewLifecycleOwner.handleLifecycleEvent", "com.google.android.libraries.logging.logger.transmitters.clearcut", "com.google.android.libraries.performance.primes.transmitter.clearcut", "com.google.android.libraries.performance.primes.metrics.crash.CrashMetricServiceImpl", "com.google.android.libraries.performance.primes.metrics.crash.applicationexit.ApplicationExitMetricServiceImpl");
    private static final AtomicReference zzd = new AtomicReference(h1.j);
    static final zzrg zza = new zzrg("tiktok_systrace");
    private static final WeakHashMap zze = new WeakHashMap();
    private static final zzvx zzf = new zzvx();

    static {
        new ArrayDeque();
        new ArrayDeque();
    }

    public static n0 zza() {
        return (n0) zzd.get();
    }

    public static zzws zzb(boolean z) {
        zzwq zzwqVarZzd = zzd();
        zzws zzwsVar = zzwqVarZzd.zzb;
        return (zzwsVar == null || zzwsVar == zzwg.zza) ? zzwd.zzi(zzwqVarZzd) : zzwsVar;
    }

    public static zzws zzc(zzwq zzwqVar, zzws zzwsVar) {
        zzxb zzxbVar = zzwqVar.zzc;
        zzws zzwsVar2 = zzwqVar.zzb;
        if (zzwsVar2 != zzwsVar) {
            if (zzwsVar2 == null) {
                zzwqVar.zza = Build.VERSION.SDK_INT >= 29 ? Trace.isEnabled() : zzrk.zza(zza);
            }
            if (zzwqVar.zza) {
                zzwr.zza(zzwsVar2, zzwsVar);
            }
            if (zzwsVar2 != zzwsVar) {
                zzwqVar.zzb = zzwsVar;
                return zzwsVar2;
            }
        }
        return zzwsVar;
    }

    public static zzwq zzd() {
        return (zzwq) zzf.get();
    }
}
