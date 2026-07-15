package com.google.android.play.core.appupdate.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends l {
    public final /* synthetic */ IBinder b;
    public final /* synthetic */ p c;

    public o(p pVar, IBinder iBinder) {
        this.c = pVar;
        this.b = iBinder;
    }

    @Override // com.google.android.play.core.appupdate.internal.l
    public final void a() {
        h fVar;
        q qVar = this.c.a;
        int i = g.a;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            fVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
            fVar = iInterfaceQueryLocalInterface instanceof h ? (h) iInterfaceQueryLocalInterface : new f(iBinder);
        }
        qVar.m = fVar;
        k kVar = qVar.b;
        kVar.h("linkToDeath", new Object[0]);
        try {
            qVar.m.asBinder().linkToDeath(qVar.j, 0);
        } catch (RemoteException e) {
            kVar.g(e, "linkToDeath failed", new Object[0]);
        }
        qVar.g = false;
        Iterator it = qVar.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        qVar.d.clear();
    }
}
