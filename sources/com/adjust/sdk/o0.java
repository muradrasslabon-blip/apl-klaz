package com.adjust.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o0 implements ServiceConnection {
    public final long a;
    public boolean b = false;
    public final LinkedBlockingQueue c = new LinkedBlockingQueue(1);

    public o0(long j) {
        this.a = j;
    }

    public final IBinder a() {
        if (this.b) {
            com.google.gson.internal.b.r();
            return null;
        }
        this.b = true;
        return (IBinder) this.c.poll(this.a, TimeUnit.MILLISECONDS);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.c.put(iBinder);
        } catch (InterruptedException unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
