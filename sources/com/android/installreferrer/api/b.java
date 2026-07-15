package com.android.installreferrer.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import androidx.transition.l0;
import com.android.installreferrer.commons.InstallReferrerCommons;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements ServiceConnection {
    public final InstallReferrerStateListener a;
    public final /* synthetic */ c b;

    public b(c cVar, InstallReferrerStateListener installReferrerStateListener) {
        this.b = cVar;
        if (installReferrerStateListener != null) {
            this.a = installReferrerStateListener;
        } else {
            l0.l("Please specify a listener to know when setup is done.");
            throw null;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.finsky.externalreferrer.c aVar;
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Install Referrer service connected.");
        int i = com.google.android.finsky.externalreferrer.b.a;
        if (iBinder == null) {
            aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            aVar = iInterfaceQueryLocalInterface instanceof com.google.android.finsky.externalreferrer.c ? (com.google.android.finsky.externalreferrer.c) iInterfaceQueryLocalInterface : new com.google.android.finsky.externalreferrer.a(iBinder);
        }
        c cVar = this.b;
        cVar.c = aVar;
        cVar.a = 2;
        this.a.onInstallReferrerSetupFinished(0);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        InstallReferrerCommons.logWarn("InstallReferrerClient", "Install Referrer service disconnected.");
        c cVar = this.b;
        cVar.c = null;
        cVar.a = 0;
        this.a.onInstallReferrerServiceDisconnected();
    }
}
