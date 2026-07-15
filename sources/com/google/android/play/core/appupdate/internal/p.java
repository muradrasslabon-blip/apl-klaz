package com.google.android.play.core.appupdate.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements ServiceConnection {
    public final /* synthetic */ q a;

    public /* synthetic */ p(q qVar) {
        this.a = qVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        q qVar = this.a;
        qVar.b.h("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        qVar.a().post(new o(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        q qVar = this.a;
        qVar.b.h("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        qVar.a().post(new n(this, 1));
    }
}
