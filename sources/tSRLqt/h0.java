package tSRLqt;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Pair;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 implements Application.ActivityLifecycleCallbacks {
    public static String b = j1.a("c|{dRpNVDMmQKCXfb^OoeB");
    public static String c = j1.a("`~lfCkUZ\n[MT[@IO9\u0010");
    public static String d = j1.a("`~lfCkUZ\nYIR]HH\u0011#");
    public final ArrayList a = new ArrayList();

    public final String a() {
        ArrayList<Pair> arrayList = this.a;
        StringBuilder sb = new StringBuilder();
        try {
            try {
                try {
                    for (Pair pair : arrayList) {
                        sb.append((String) pair.first);
                        sb.append(",");
                        sb.append(pair.second);
                        sb.append(";");
                    }
                } catch (Exception e) {
                    s0.a(e);
                }
            } finally {
                arrayList.clear();
            }
        } catch (Exception e2) {
            s0.a(e2);
        }
        return sb.toString();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        ArrayList arrayList = this.a;
        try {
            if (arrayList.size() < 10) {
                arrayList.add(new Pair("2", Long.valueOf(System.currentTimeMillis())));
            }
            IeltIF.a.d(b, d + activity.getLocalClassName(), new Throwable[0]);
        } catch (Exception e) {
            s0.a(e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        ArrayList arrayList = this.a;
        try {
            if (arrayList.size() < 10) {
                arrayList.add(new Pair("3", Long.valueOf(System.currentTimeMillis())));
            }
            IeltIF.a.d(b, c + activity.getLocalClassName(), new Throwable[0]);
        } catch (Exception e) {
            s0.a(e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
