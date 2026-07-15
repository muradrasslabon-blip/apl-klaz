package com.google.android.play.core.appupdate.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.transition.l0;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q {
    public static final HashMap n = new HashMap();
    public final Context a;
    public final k b;
    public boolean g;
    public final Intent h;
    public p l;
    public h m;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final m j = new IBinder.DeathRecipient() { // from class: com.google.android.play.core.appupdate.internal.m
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            q qVar = this.a;
            qVar.b.h("reportBinderDeath", new Object[0]);
            if (qVar.i.get() != null) {
                l0.o();
                return;
            }
            qVar.b.h("%s : Binder has died.", qVar.c);
            for (l lVar : qVar.d) {
                RemoteException remoteException = new RemoteException(String.valueOf(qVar.c).concat(" : Binder has died."));
                TaskCompletionSource taskCompletionSource = lVar.a;
                if (taskCompletionSource != null) {
                    taskCompletionSource.trySetException(remoteException);
                }
            }
            qVar.d.clear();
            synchronized (qVar.f) {
                qVar.d();
            }
        }
    };
    public final AtomicInteger k = new AtomicInteger(0);
    public final String c = "AppUpdateService";
    public final WeakReference i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.play.core.appupdate.internal.m] */
    public q(Context context, k kVar, Intent intent) {
        this.a = context;
        this.b = kVar;
        this.h = intent;
    }

    public static void b(q qVar, l lVar) {
        h hVar = qVar.m;
        k kVar = qVar.b;
        ArrayList<l> arrayList = qVar.d;
        if (hVar != null || qVar.g) {
            if (!qVar.g) {
                lVar.run();
                return;
            } else {
                kVar.h("Waiting to bind to the service.", new Object[0]);
                arrayList.add(lVar);
                return;
            }
        }
        kVar.h("Initiate binding to the service.", new Object[0]);
        arrayList.add(lVar);
        p pVar = new p(qVar);
        qVar.l = pVar;
        qVar.g = true;
        if (qVar.a.bindService(qVar.h, pVar, 1)) {
            return;
        }
        kVar.h("Failed to bind to the service.", new Object[0]);
        qVar.g = false;
        for (l lVar2 : arrayList) {
            zzy zzyVar = new zzy("Failed to bind to the service.");
            TaskCompletionSource taskCompletionSource = lVar2.a;
            if (taskCompletionSource != null) {
                taskCompletionSource.trySetException(zzyVar);
            }
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.c)) {
                    HandlerThread handlerThread = new HandlerThread(this.c, 10);
                    handlerThread.start();
                    map.put(this.c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new n(this, 0));
    }

    public final void d() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
