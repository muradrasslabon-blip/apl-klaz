package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.braze.l1;
import com.google.common.base.h;
import com.google.common.base.l;
import com.google.common.util.concurrent.y0;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import kotlin.math.a;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzlk {
    public static final /* synthetic */ int zza = 0;
    private static final Object zzb = new Object();
    private static final AtomicReference zzc = new AtomicReference();
    private static volatile zzlk zzd = null;
    private static volatile zzlk zze = null;
    private static final l zzf = a.a0(zzlp.zza);
    private final zzoh zzg = new zzol();
    private final Context zzh;
    private final l zzi;
    private final l zzj;
    private final l zzk;
    private final l zzl;
    private final zzrf zzm;
    private final l zzn;
    private final zzqe zzo;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public interface zza {
        h zza();
    }

    public zzlk(Context context, l lVar, l lVar2, final l lVar3, l lVar4, l lVar5, byte[] bArr) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        lVar.getClass();
        lVar2.getClass();
        lVar3.getClass();
        lVar4.getClass();
        lVar5.getClass();
        l lVarA0 = a.a0(lVar);
        l lVarA02 = a.a0(lVar2);
        l lVarA03 = a.a0(new l() { // from class: com.google.android.gms.internal.measurement.zzlq
            @Override // com.google.common.base.l
            public final /* synthetic */ Object get() {
                int i = zzlk.zza;
                return (zzqm) ((h) lVar3.get()).d();
            }
        });
        l lVarA04 = a.a0(lVar4);
        l lVarA05 = a.a0(lVar5);
        this.zzh = applicationContext;
        this.zzi = lVarA0;
        this.zzj = lVarA02;
        this.zzk = lVarA03;
        this.zzl = lVarA04;
        this.zzm = new zzrf(applicationContext, lVarA0, lVarA04, lVarA02);
        this.zzn = lVarA05;
        this.zzo = new zzqe(applicationContext, lVarA0, lVarA03, lVarA02);
    }

    public static void zza(Context context) {
        Context applicationContext;
        if (zzc.get() != null) {
            return;
        }
        try {
            applicationContext = context.getApplicationContext();
        } catch (NullPointerException unused) {
            zzl();
            zzlz.zza(Level.WARNING, (Executor) zzf.get(), "context.getApplicationContext() yielded NullPointerException", new Object[0]);
            applicationContext = null;
        }
        if (applicationContext != null) {
            AtomicReference atomicReference = zzc;
            while (!atomicReference.compareAndSet(null, applicationContext) && atomicReference.get() == null) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzlk zzb() {
        boolean z;
        zzlk zzlkVar;
        zzls.zza();
        zzls.zzc();
        Context context = (Context) zzc.get();
        if (context == null) {
            zzls.zzb();
            l1.a("Must call PhenotypeContext.setContext() first");
            return null;
        }
        zzlk zzlkVar2 = zzd;
        if (zzlkVar2 != null) {
            return zzlkVar2;
        }
        final Context applicationContext = context.getApplicationContext();
        try {
            applicationContext.getClass();
            Object applicationContext2 = applicationContext.getApplicationContext();
            applicationContext2.getClass();
            if (!(applicationContext2 instanceof zzagp)) {
                Class<?> cls = applicationContext2.getClass();
                new StringBuilder(String.valueOf(cls).length() + 72);
                cls.toString();
                throw new IllegalStateException("Given application context does not implement GeneratedComponentManager: ".concat(String.valueOf(cls)));
            }
            try {
                Object objCast = zza.class.cast(((zzagp) applicationContext2).zza());
                objCast.getClass();
                h hVarZza = ((zza) objCast).zza();
                z = true;
                try {
                    if (hVarZza.b()) {
                        return (zzlk) hVarZza.a();
                    }
                } catch (IllegalStateException unused) {
                }
            } catch (ClassCastException e) {
                throw new IllegalStateException("Failed to get an entry point. Did you mark your interface with @SingletonEntryPoint?", e);
            }
        } catch (IllegalStateException unused2) {
            z = false;
        }
        synchronized (zzb) {
            try {
                if (zzd != null) {
                    zzlkVar = zzd;
                } else {
                    h hVarZza2 = com.google.common.base.a.a;
                    boolean z2 = applicationContext instanceof zza;
                    if (z2) {
                        hVarZza2 = ((zza) applicationContext).zza();
                    }
                    zzlkVar = (zzlk) hVarZza2.c(new l() { // from class: com.google.android.gms.internal.measurement.zzll
                        @Override // com.google.common.base.l
                        public final /* synthetic */ Object get() {
                            int i = zzlk.zza;
                            zzlj zzljVar = new zzlj(null);
                            zzljVar.zza(applicationContext);
                            return zzljVar.zzb();
                        }
                    });
                    zzd = zzlkVar;
                    if (!z && !z2) {
                        zzlz.zza(Level.CONFIG, zzlkVar.zzg(), "Application doesn't implement PhenotypeApplication interface, falling back to globally set context. See go/phenotype-flag#process-stable-init for more info.", new Object[0]);
                    }
                }
            } finally {
            }
        }
        return zzlkVar;
    }

    public static boolean zzl() {
        zzls.zzb();
        if (zzc.get() == null) {
            zzls.zzd();
        }
        return false;
    }

    public final Context zzc() {
        return this.zzh;
    }

    public final zzrf zzd() {
        return this.zzm;
    }

    public final h zze() {
        return (h) this.zzn.get();
    }

    public final zzqe zzf() {
        return this.zzo;
    }

    public final y0 zzg() {
        return (y0) this.zzi.get();
    }

    public final zzmj zzh() {
        return (zzmj) this.zzj.get();
    }

    public final zzru zzi() {
        return (zzru) this.zzl.get();
    }

    public final zzqm zzj() {
        return (zzqm) this.zzk.get();
    }

    public final zzoh zzk() {
        return this.zzg;
    }
}
