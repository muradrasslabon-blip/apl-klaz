package com.google.firebase.perf.metrics;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.b0;
import androidx.lifecycle.o0;
import androidx.lifecycle.t;
import androidx.lifecycle.t0;
import com.google.firebase.g;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.transport.f;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.v1.h0;
import com.google.firebase.perf.v1.k0;
import com.google.firebase.perf.v1.l;
import com.google.firebase.perf.v1.n0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks, b0 {
    public static ThreadPoolExecutor A;
    public static final Timer w = new Timer();
    public static final long x = 60000000;
    public static final long y = 50000;
    public static volatile AppStartTrace z;
    public final f b;
    public final com.google.firebase.perf.config.a c;
    public final k0 d;
    public Application e;
    public final Timer g;
    public final Timer h;
    public PerfSession r;
    public boolean a = false;
    public boolean f = false;
    public Timer i = null;
    public Timer j = null;
    public Timer k = null;
    public Timer l = null;
    public Timer m = null;
    public Timer n = null;
    public Timer o = null;
    public Timer p = null;
    public Timer q = null;
    public boolean s = false;
    public int t = 0;
    public final b u = new b(this);
    public boolean v = false;

    public AppStartTrace(f fVar, com.adyen.checkout.sessions.core.internal.data.model.a aVar, com.google.firebase.perf.config.a aVar2, ThreadPoolExecutor threadPoolExecutor) {
        Timer timer = null;
        this.b = fVar;
        this.c = aVar2;
        A = threadPoolExecutor;
        k0 k0VarP = n0.P();
        k0VarP.m("_experiment_app_start_ttid");
        this.d = k0VarP;
        long startElapsedRealtime = Process.getStartElapsedRealtime();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long micros = timeUnit.toMicros(startElapsedRealtime);
        this.g = new Timer((micros - (SystemClock.elapsedRealtimeNanos() / 1000)) + timeUnit.toMicros(System.currentTimeMillis()), micros);
        com.google.firebase.a aVar3 = (com.google.firebase.a) g.c().b(com.google.firebase.a.class);
        if (aVar3 != null) {
            long micros2 = timeUnit.toMicros(aVar3.b);
            timer = new Timer((micros2 - (SystemClock.elapsedRealtimeNanos() / 1000)) + timeUnit.toMicros(System.currentTimeMillis()), micros2);
        }
        this.h = timer;
    }

    public static boolean c(Application application) {
        ActivityManager activityManager = (ActivityManager) application.getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = application.getPackageName();
        String strC = androidx.camera.camera2.adapter.b0.c(packageName, ":");
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && (runningAppProcessInfo.processName.equals(packageName) || runningAppProcessInfo.processName.startsWith(strC))) {
                return true;
            }
        }
        return false;
    }

    public final Timer a() {
        Timer timer = this.h;
        return timer != null ? timer : w;
    }

    public final Timer b() {
        Timer timer = this.g;
        return timer != null ? timer : a();
    }

    public final void f(k0 k0Var) {
        if (this.o == null || this.p == null || this.q == null) {
            return;
        }
        A.execute(new com.google.firebase.components.f(12, this, k0Var));
        g();
    }

    public final synchronized void g() {
        if (this.a) {
            t0.i.f.c(this);
            this.e.unregisterActivityLifecycleCallbacks(this);
            this.a = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            Timer timer = this.j;
            if (timer != null) {
                if (Build.VERSION.SDK_INT < 34 || timer.a() > y) {
                    this.s = true;
                }
                this.j = null;
            }
            if (!this.s && this.i == null) {
                this.v = this.v || c(this.e);
                new WeakReference(activity);
                this.i = new Timer();
                if (b().b(this.i) > x) {
                    this.f = true;
                }
            }
        } finally {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        View viewFindViewById;
        if (this.s || this.f) {
            return;
        }
        com.google.firebase.perf.config.a aVar = this.c;
        aVar.getClass();
        com.google.firebase.perf.util.f fVarG = aVar.g(com.google.firebase.perf.config.d.w0());
        if ((fVarG.b() ? ((Boolean) fVarG.a()).booleanValue() : false) && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
            viewFindViewById.getViewTreeObserver().removeOnDrawListener(this.u);
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.google.firebase.perf.metrics.a] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.firebase.perf.metrics.a] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.google.firebase.perf.metrics.a] */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityResumed(Activity activity) {
        View viewFindViewById;
        try {
            if (!this.s && !this.f) {
                com.google.firebase.perf.config.a aVar = this.c;
                aVar.getClass();
                com.google.firebase.perf.util.f fVarG = aVar.g(com.google.firebase.perf.config.d.w0());
                final int i = 0;
                boolean zBooleanValue = fVarG.b() ? ((Boolean) fVarG.a()).booleanValue() : false;
                if (zBooleanValue && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
                    viewFindViewById.getViewTreeObserver().addOnDrawListener(this.u);
                    com.google.firebase.perf.util.d dVar = new com.google.firebase.perf.util.d(viewFindViewById, new Runnable(this) { // from class: com.google.firebase.perf.metrics.a
                        public final /* synthetic */ AppStartTrace b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i2 = i;
                            AppStartTrace appStartTrace = this.b;
                            switch (i2) {
                                case 0:
                                    k0 k0Var = appStartTrace.d;
                                    if (appStartTrace.q == null) {
                                        appStartTrace.q = new Timer();
                                        k0 k0VarP = n0.P();
                                        k0VarP.m("_experiment_onDrawFoQ");
                                        k0VarP.k(appStartTrace.b().a);
                                        k0VarP.l(appStartTrace.b().b(appStartTrace.q));
                                        k0Var.i((n0) k0VarP.g());
                                        if (appStartTrace.g != null) {
                                            k0 k0VarP2 = n0.P();
                                            k0VarP2.m("_experiment_procStart_to_classLoad");
                                            k0VarP2.k(appStartTrace.b().a);
                                            k0VarP2.l(appStartTrace.b().b(appStartTrace.a()));
                                            k0Var.i((n0) k0VarP2.g());
                                        }
                                        String str = appStartTrace.v ? "true" : "false";
                                        k0Var.h();
                                        n0.A((n0) k0Var.b).put("systemDeterminedForeground", str);
                                        k0Var.j(appStartTrace.t, "onDrawCount");
                                        h0 h0VarA = appStartTrace.r.a();
                                        k0Var.h();
                                        n0.B((n0) k0Var.b, h0VarA);
                                        appStartTrace.f(k0Var);
                                        break;
                                    }
                                    break;
                                case 1:
                                    k0 k0Var2 = appStartTrace.d;
                                    if (appStartTrace.o == null) {
                                        appStartTrace.o = new Timer();
                                        k0Var2.k(appStartTrace.b().a);
                                        k0Var2.l(appStartTrace.b().b(appStartTrace.o));
                                        appStartTrace.f(k0Var2);
                                        break;
                                    }
                                    break;
                                case 2:
                                    k0 k0Var3 = appStartTrace.d;
                                    if (appStartTrace.p == null) {
                                        appStartTrace.p = new Timer();
                                        k0 k0VarP3 = n0.P();
                                        k0VarP3.m("_experiment_preDrawFoQ");
                                        k0VarP3.k(appStartTrace.b().a);
                                        k0VarP3.l(appStartTrace.b().b(appStartTrace.p));
                                        k0Var3.i((n0) k0VarP3.g());
                                        appStartTrace.f(k0Var3);
                                        break;
                                    }
                                    break;
                                default:
                                    Timer timer = AppStartTrace.w;
                                    k0 k0VarP4 = n0.P();
                                    k0VarP4.m(com.google.firebase.perf.util.b.APP_START_TRACE_NAME.toString());
                                    k0VarP4.k(appStartTrace.a().a);
                                    k0VarP4.l(appStartTrace.a().b(appStartTrace.l));
                                    ArrayList arrayList = new ArrayList(3);
                                    k0 k0VarP5 = n0.P();
                                    k0VarP5.m(com.google.firebase.perf.util.b.ON_CREATE_TRACE_NAME.toString());
                                    k0VarP5.k(appStartTrace.a().a);
                                    k0VarP5.l(appStartTrace.a().b(appStartTrace.i));
                                    arrayList.add((n0) k0VarP5.g());
                                    if (appStartTrace.k != null) {
                                        k0 k0VarP6 = n0.P();
                                        k0VarP6.m(com.google.firebase.perf.util.b.ON_START_TRACE_NAME.toString());
                                        k0VarP6.k(appStartTrace.i.a);
                                        k0VarP6.l(appStartTrace.i.b(appStartTrace.k));
                                        arrayList.add((n0) k0VarP6.g());
                                        k0 k0VarP7 = n0.P();
                                        k0VarP7.m(com.google.firebase.perf.util.b.ON_RESUME_TRACE_NAME.toString());
                                        k0VarP7.k(appStartTrace.k.a);
                                        k0VarP7.l(appStartTrace.k.b(appStartTrace.l));
                                        arrayList.add((n0) k0VarP7.g());
                                    }
                                    k0VarP4.h();
                                    n0.z((n0) k0VarP4.b, arrayList);
                                    h0 h0VarA2 = appStartTrace.r.a();
                                    k0VarP4.h();
                                    n0.B((n0) k0VarP4.b, h0VarA2);
                                    appStartTrace.b.c((n0) k0VarP4.g(), l.FOREGROUND_BACKGROUND);
                                    break;
                            }
                        }
                    });
                    if (Build.VERSION.SDK_INT >= 26 || (viewFindViewById.getViewTreeObserver().isAlive() && viewFindViewById.isAttachedToWindow())) {
                        viewFindViewById.getViewTreeObserver().addOnDrawListener(dVar);
                    } else {
                        viewFindViewById.addOnAttachStateChangeListener(new androidx.appcompat.view.menu.f(dVar, 7));
                    }
                    final int i2 = 1;
                    final int i3 = 2;
                    viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new com.google.firebase.perf.util.g(viewFindViewById, new Runnable(this) { // from class: com.google.firebase.perf.metrics.a
                        public final /* synthetic */ AppStartTrace b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i22 = i2;
                            AppStartTrace appStartTrace = this.b;
                            switch (i22) {
                                case 0:
                                    k0 k0Var = appStartTrace.d;
                                    if (appStartTrace.q == null) {
                                        appStartTrace.q = new Timer();
                                        k0 k0VarP = n0.P();
                                        k0VarP.m("_experiment_onDrawFoQ");
                                        k0VarP.k(appStartTrace.b().a);
                                        k0VarP.l(appStartTrace.b().b(appStartTrace.q));
                                        k0Var.i((n0) k0VarP.g());
                                        if (appStartTrace.g != null) {
                                            k0 k0VarP2 = n0.P();
                                            k0VarP2.m("_experiment_procStart_to_classLoad");
                                            k0VarP2.k(appStartTrace.b().a);
                                            k0VarP2.l(appStartTrace.b().b(appStartTrace.a()));
                                            k0Var.i((n0) k0VarP2.g());
                                        }
                                        String str = appStartTrace.v ? "true" : "false";
                                        k0Var.h();
                                        n0.A((n0) k0Var.b).put("systemDeterminedForeground", str);
                                        k0Var.j(appStartTrace.t, "onDrawCount");
                                        h0 h0VarA = appStartTrace.r.a();
                                        k0Var.h();
                                        n0.B((n0) k0Var.b, h0VarA);
                                        appStartTrace.f(k0Var);
                                        break;
                                    }
                                    break;
                                case 1:
                                    k0 k0Var2 = appStartTrace.d;
                                    if (appStartTrace.o == null) {
                                        appStartTrace.o = new Timer();
                                        k0Var2.k(appStartTrace.b().a);
                                        k0Var2.l(appStartTrace.b().b(appStartTrace.o));
                                        appStartTrace.f(k0Var2);
                                        break;
                                    }
                                    break;
                                case 2:
                                    k0 k0Var3 = appStartTrace.d;
                                    if (appStartTrace.p == null) {
                                        appStartTrace.p = new Timer();
                                        k0 k0VarP3 = n0.P();
                                        k0VarP3.m("_experiment_preDrawFoQ");
                                        k0VarP3.k(appStartTrace.b().a);
                                        k0VarP3.l(appStartTrace.b().b(appStartTrace.p));
                                        k0Var3.i((n0) k0VarP3.g());
                                        appStartTrace.f(k0Var3);
                                        break;
                                    }
                                    break;
                                default:
                                    Timer timer = AppStartTrace.w;
                                    k0 k0VarP4 = n0.P();
                                    k0VarP4.m(com.google.firebase.perf.util.b.APP_START_TRACE_NAME.toString());
                                    k0VarP4.k(appStartTrace.a().a);
                                    k0VarP4.l(appStartTrace.a().b(appStartTrace.l));
                                    ArrayList arrayList = new ArrayList(3);
                                    k0 k0VarP5 = n0.P();
                                    k0VarP5.m(com.google.firebase.perf.util.b.ON_CREATE_TRACE_NAME.toString());
                                    k0VarP5.k(appStartTrace.a().a);
                                    k0VarP5.l(appStartTrace.a().b(appStartTrace.i));
                                    arrayList.add((n0) k0VarP5.g());
                                    if (appStartTrace.k != null) {
                                        k0 k0VarP6 = n0.P();
                                        k0VarP6.m(com.google.firebase.perf.util.b.ON_START_TRACE_NAME.toString());
                                        k0VarP6.k(appStartTrace.i.a);
                                        k0VarP6.l(appStartTrace.i.b(appStartTrace.k));
                                        arrayList.add((n0) k0VarP6.g());
                                        k0 k0VarP7 = n0.P();
                                        k0VarP7.m(com.google.firebase.perf.util.b.ON_RESUME_TRACE_NAME.toString());
                                        k0VarP7.k(appStartTrace.k.a);
                                        k0VarP7.l(appStartTrace.k.b(appStartTrace.l));
                                        arrayList.add((n0) k0VarP7.g());
                                    }
                                    k0VarP4.h();
                                    n0.z((n0) k0VarP4.b, arrayList);
                                    h0 h0VarA2 = appStartTrace.r.a();
                                    k0VarP4.h();
                                    n0.B((n0) k0VarP4.b, h0VarA2);
                                    appStartTrace.b.c((n0) k0VarP4.g(), l.FOREGROUND_BACKGROUND);
                                    break;
                            }
                        }
                    }, new Runnable(this) { // from class: com.google.firebase.perf.metrics.a
                        public final /* synthetic */ AppStartTrace b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i22 = i3;
                            AppStartTrace appStartTrace = this.b;
                            switch (i22) {
                                case 0:
                                    k0 k0Var = appStartTrace.d;
                                    if (appStartTrace.q == null) {
                                        appStartTrace.q = new Timer();
                                        k0 k0VarP = n0.P();
                                        k0VarP.m("_experiment_onDrawFoQ");
                                        k0VarP.k(appStartTrace.b().a);
                                        k0VarP.l(appStartTrace.b().b(appStartTrace.q));
                                        k0Var.i((n0) k0VarP.g());
                                        if (appStartTrace.g != null) {
                                            k0 k0VarP2 = n0.P();
                                            k0VarP2.m("_experiment_procStart_to_classLoad");
                                            k0VarP2.k(appStartTrace.b().a);
                                            k0VarP2.l(appStartTrace.b().b(appStartTrace.a()));
                                            k0Var.i((n0) k0VarP2.g());
                                        }
                                        String str = appStartTrace.v ? "true" : "false";
                                        k0Var.h();
                                        n0.A((n0) k0Var.b).put("systemDeterminedForeground", str);
                                        k0Var.j(appStartTrace.t, "onDrawCount");
                                        h0 h0VarA = appStartTrace.r.a();
                                        k0Var.h();
                                        n0.B((n0) k0Var.b, h0VarA);
                                        appStartTrace.f(k0Var);
                                        break;
                                    }
                                    break;
                                case 1:
                                    k0 k0Var2 = appStartTrace.d;
                                    if (appStartTrace.o == null) {
                                        appStartTrace.o = new Timer();
                                        k0Var2.k(appStartTrace.b().a);
                                        k0Var2.l(appStartTrace.b().b(appStartTrace.o));
                                        appStartTrace.f(k0Var2);
                                        break;
                                    }
                                    break;
                                case 2:
                                    k0 k0Var3 = appStartTrace.d;
                                    if (appStartTrace.p == null) {
                                        appStartTrace.p = new Timer();
                                        k0 k0VarP3 = n0.P();
                                        k0VarP3.m("_experiment_preDrawFoQ");
                                        k0VarP3.k(appStartTrace.b().a);
                                        k0VarP3.l(appStartTrace.b().b(appStartTrace.p));
                                        k0Var3.i((n0) k0VarP3.g());
                                        appStartTrace.f(k0Var3);
                                        break;
                                    }
                                    break;
                                default:
                                    Timer timer = AppStartTrace.w;
                                    k0 k0VarP4 = n0.P();
                                    k0VarP4.m(com.google.firebase.perf.util.b.APP_START_TRACE_NAME.toString());
                                    k0VarP4.k(appStartTrace.a().a);
                                    k0VarP4.l(appStartTrace.a().b(appStartTrace.l));
                                    ArrayList arrayList = new ArrayList(3);
                                    k0 k0VarP5 = n0.P();
                                    k0VarP5.m(com.google.firebase.perf.util.b.ON_CREATE_TRACE_NAME.toString());
                                    k0VarP5.k(appStartTrace.a().a);
                                    k0VarP5.l(appStartTrace.a().b(appStartTrace.i));
                                    arrayList.add((n0) k0VarP5.g());
                                    if (appStartTrace.k != null) {
                                        k0 k0VarP6 = n0.P();
                                        k0VarP6.m(com.google.firebase.perf.util.b.ON_START_TRACE_NAME.toString());
                                        k0VarP6.k(appStartTrace.i.a);
                                        k0VarP6.l(appStartTrace.i.b(appStartTrace.k));
                                        arrayList.add((n0) k0VarP6.g());
                                        k0 k0VarP7 = n0.P();
                                        k0VarP7.m(com.google.firebase.perf.util.b.ON_RESUME_TRACE_NAME.toString());
                                        k0VarP7.k(appStartTrace.k.a);
                                        k0VarP7.l(appStartTrace.k.b(appStartTrace.l));
                                        arrayList.add((n0) k0VarP7.g());
                                    }
                                    k0VarP4.h();
                                    n0.z((n0) k0VarP4.b, arrayList);
                                    h0 h0VarA2 = appStartTrace.r.a();
                                    k0VarP4.h();
                                    n0.B((n0) k0VarP4.b, h0VarA2);
                                    appStartTrace.b.c((n0) k0VarP4.g(), l.FOREGROUND_BACKGROUND);
                                    break;
                            }
                        }
                    }));
                }
                if (this.l != null) {
                    return;
                }
                new WeakReference(activity);
                this.l = new Timer();
                this.r = SessionManager.getInstance().perfSession();
                com.google.firebase.perf.logging.a aVarD = com.google.firebase.perf.logging.a.d();
                activity.getClass();
                a().b(this.l);
                aVarD.a();
                final int i4 = 3;
                A.execute(new Runnable(this) { // from class: com.google.firebase.perf.metrics.a
                    public final /* synthetic */ AppStartTrace b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i22 = i4;
                        AppStartTrace appStartTrace = this.b;
                        switch (i22) {
                            case 0:
                                k0 k0Var = appStartTrace.d;
                                if (appStartTrace.q == null) {
                                    appStartTrace.q = new Timer();
                                    k0 k0VarP = n0.P();
                                    k0VarP.m("_experiment_onDrawFoQ");
                                    k0VarP.k(appStartTrace.b().a);
                                    k0VarP.l(appStartTrace.b().b(appStartTrace.q));
                                    k0Var.i((n0) k0VarP.g());
                                    if (appStartTrace.g != null) {
                                        k0 k0VarP2 = n0.P();
                                        k0VarP2.m("_experiment_procStart_to_classLoad");
                                        k0VarP2.k(appStartTrace.b().a);
                                        k0VarP2.l(appStartTrace.b().b(appStartTrace.a()));
                                        k0Var.i((n0) k0VarP2.g());
                                    }
                                    String str = appStartTrace.v ? "true" : "false";
                                    k0Var.h();
                                    n0.A((n0) k0Var.b).put("systemDeterminedForeground", str);
                                    k0Var.j(appStartTrace.t, "onDrawCount");
                                    h0 h0VarA = appStartTrace.r.a();
                                    k0Var.h();
                                    n0.B((n0) k0Var.b, h0VarA);
                                    appStartTrace.f(k0Var);
                                    break;
                                }
                                break;
                            case 1:
                                k0 k0Var2 = appStartTrace.d;
                                if (appStartTrace.o == null) {
                                    appStartTrace.o = new Timer();
                                    k0Var2.k(appStartTrace.b().a);
                                    k0Var2.l(appStartTrace.b().b(appStartTrace.o));
                                    appStartTrace.f(k0Var2);
                                    break;
                                }
                                break;
                            case 2:
                                k0 k0Var3 = appStartTrace.d;
                                if (appStartTrace.p == null) {
                                    appStartTrace.p = new Timer();
                                    k0 k0VarP3 = n0.P();
                                    k0VarP3.m("_experiment_preDrawFoQ");
                                    k0VarP3.k(appStartTrace.b().a);
                                    k0VarP3.l(appStartTrace.b().b(appStartTrace.p));
                                    k0Var3.i((n0) k0VarP3.g());
                                    appStartTrace.f(k0Var3);
                                    break;
                                }
                                break;
                            default:
                                Timer timer = AppStartTrace.w;
                                k0 k0VarP4 = n0.P();
                                k0VarP4.m(com.google.firebase.perf.util.b.APP_START_TRACE_NAME.toString());
                                k0VarP4.k(appStartTrace.a().a);
                                k0VarP4.l(appStartTrace.a().b(appStartTrace.l));
                                ArrayList arrayList = new ArrayList(3);
                                k0 k0VarP5 = n0.P();
                                k0VarP5.m(com.google.firebase.perf.util.b.ON_CREATE_TRACE_NAME.toString());
                                k0VarP5.k(appStartTrace.a().a);
                                k0VarP5.l(appStartTrace.a().b(appStartTrace.i));
                                arrayList.add((n0) k0VarP5.g());
                                if (appStartTrace.k != null) {
                                    k0 k0VarP6 = n0.P();
                                    k0VarP6.m(com.google.firebase.perf.util.b.ON_START_TRACE_NAME.toString());
                                    k0VarP6.k(appStartTrace.i.a);
                                    k0VarP6.l(appStartTrace.i.b(appStartTrace.k));
                                    arrayList.add((n0) k0VarP6.g());
                                    k0 k0VarP7 = n0.P();
                                    k0VarP7.m(com.google.firebase.perf.util.b.ON_RESUME_TRACE_NAME.toString());
                                    k0VarP7.k(appStartTrace.k.a);
                                    k0VarP7.l(appStartTrace.k.b(appStartTrace.l));
                                    arrayList.add((n0) k0VarP7.g());
                                }
                                k0VarP4.h();
                                n0.z((n0) k0VarP4.b, arrayList);
                                h0 h0VarA2 = appStartTrace.r.a();
                                k0VarP4.h();
                                n0.B((n0) k0VarP4.b, h0VarA2);
                                appStartTrace.b.c((n0) k0VarP4.g(), l.FOREGROUND_BACKGROUND);
                                break;
                        }
                    }
                });
                if (!zBooleanValue) {
                    g();
                }
            }
        } finally {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStarted(Activity activity) {
        if (!this.s && this.k == null && !this.f) {
            this.k = new Timer();
        }
    }

    @o0(t.ON_STOP)
    public void onAppEnteredBackground() {
        if (this.s || this.f || this.n != null) {
            return;
        }
        this.n = new Timer();
        k0 k0VarP = n0.P();
        k0VarP.m("_experiment_firstBackgrounding");
        k0VarP.k(b().a);
        k0VarP.l(b().b(this.n));
        this.d.i((n0) k0VarP.g());
    }

    @o0(t.ON_START)
    public void onAppEnteredForeground() {
        if (this.s || this.f || this.m != null) {
            return;
        }
        this.m = new Timer();
        k0 k0VarP = n0.P();
        k0VarP.m("_experiment_firstForegrounding");
        k0VarP.k(b().a);
        k0VarP.l(b().b(this.m));
        this.d.i((n0) k0VarP.g());
    }

    public static void setLauncherActivityOnCreateTime(String str) {
    }

    public static void setLauncherActivityOnResumeTime(String str) {
    }

    public static void setLauncherActivityOnStartTime(String str) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
