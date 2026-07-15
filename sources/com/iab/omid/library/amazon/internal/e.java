package com.iab.omid.library.amazon.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public class e implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ int a;
    public boolean b;
    public boolean c;
    public Object d;

    public void a(boolean z) {
        int i = this.a;
    }

    public boolean d() {
        switch (this.a) {
        }
        return false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        int i = this.a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        int i = this.a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        int i = this.a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        int i = this.a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        int i = this.a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.a) {
            case 0:
                if (!this.c) {
                    this.c = true;
                    if (this.b) {
                        a(true);
                        d dVar = (d) this.d;
                        if (dVar != null) {
                            dVar.a(true);
                        }
                    }
                }
                break;
            default:
                if (!this.c) {
                    this.c = true;
                    if (this.b) {
                        a(true);
                        com.iab.omid.library.prebidorg.internal.d dVar2 = (com.iab.omid.library.prebidorg.internal.d) this.d;
                        if (dVar2 != null) {
                            dVar2.a(true);
                        }
                    }
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        boolean z;
        switch (this.a) {
            case 0:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                z = runningAppProcessInfo.importance == 100 || d();
                if (this.c != z) {
                    this.c = z;
                    if (this.b) {
                        a(z);
                        d dVar = (d) this.d;
                        if (dVar != null) {
                            dVar.a(z);
                        }
                    }
                }
                break;
            default:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo2 = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo2);
                z = runningAppProcessInfo2.importance == 100 || d();
                if (this.c != z) {
                    this.c = z;
                    if (this.b) {
                        a(z);
                        com.iab.omid.library.prebidorg.internal.d dVar2 = (com.iab.omid.library.prebidorg.internal.d) this.d;
                        if (dVar2 != null) {
                            dVar2.a(z);
                        }
                    }
                }
                break;
        }
    }

    private void b(boolean z) {
    }

    private void c(boolean z) {
    }

    private final void g(Activity activity) {
    }

    private final void h(Activity activity) {
    }

    private final void i(Activity activity) {
    }

    private final void j(Activity activity) {
    }

    private final void k(Activity activity) {
    }

    private final void l(Activity activity) {
    }

    private final void e(Activity activity, Bundle bundle) {
    }

    private final void f(Activity activity, Bundle bundle) {
    }

    private final void m(Activity activity, Bundle bundle) {
    }

    private final void n(Activity activity, Bundle bundle) {
    }
}
