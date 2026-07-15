package com.google.firebase.messaging;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.camera.camera2.pipe.compat.e4;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 {
    public final Context a;
    public final o b;
    public final m c;
    public final FirebaseMessaging d;
    public final ScheduledThreadPoolExecutor f;
    public final y h;
    public final androidx.collection.f e = new androidx.collection.f(0);
    public boolean g = false;

    public a0(FirebaseMessaging firebaseMessaging, o oVar, y yVar, m mVar, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.d = firebaseMessaging;
        this.b = oVar;
        this.h = yVar;
        this.c = mVar;
        this.a = context;
        this.f = scheduledThreadPoolExecutor;
    }

    public static void a(Task task) throws IOException {
        try {
            Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e2);
            }
            throw ((RuntimeException) cause);
        }
    }

    public final void b(String str) throws IOException {
        String strBlockingGetToken = this.d.blockingGetToken();
        m mVar = this.c;
        mVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        a(mVar.a(mVar.c(strBlockingGetToken, "/topics/" + str, bundle)));
    }

    public final void c(String str) throws IOException {
        String strBlockingGetToken = this.d.blockingGetToken();
        m mVar = this.c;
        mVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        bundle.putString("delete", "1");
        a(mVar.a(mVar.c(strBlockingGetToken, "/topics/" + str, bundle)));
    }

    public final Task d(x xVar) {
        ArrayDeque arrayDeque;
        y yVar = this.h;
        synchronized (yVar) {
            e4 e4Var = yVar.a;
            String str = xVar.c;
            e4Var.getClass();
            if (!TextUtils.isEmpty(str) && !str.contains((String) e4Var.d)) {
                synchronized (((ArrayDeque) e4Var.e)) {
                    if (((ArrayDeque) e4Var.e).add(str)) {
                        ((ScheduledThreadPoolExecutor) e4Var.f).execute(new com.google.android.material.textfield.b(e4Var, 5));
                    }
                }
            }
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        synchronized (this.e) {
            try {
                String str2 = xVar.c;
                if (this.e.containsKey(str2)) {
                    arrayDeque = (ArrayDeque) this.e.get(str2);
                } else {
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    this.e.put(str2, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(taskCompletionSource);
            } catch (Throwable th) {
                throw th;
            }
        }
        return taskCompletionSource.getTask();
    }

    public final synchronized void e(boolean z) {
        this.g = z;
    }

    public final void f() {
        boolean z;
        if (this.h.a() != null) {
            synchronized (this) {
                z = this.g;
            }
            if (z) {
                return;
            }
            h(0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004e A[Catch: IOException -> 0x003a, TRY_LEAVE, TryCatch #1 {IOException -> 0x003a, blocks: (B:12:0x0018, B:25:0x004e, B:17:0x0029, B:19:0x0031, B:22:0x003d, B:24:0x0045), top: B:77:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean g() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.a0.g():boolean");
    }

    public final void h(long j) {
        this.f.schedule(new c0(this, this.a, this.b, Math.min(Math.max(30L, 2 * j), 28800L)), j, TimeUnit.SECONDS);
        e(true);
    }
}
