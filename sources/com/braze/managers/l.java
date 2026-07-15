package com.braze.managers;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BrazeGeofenceManager b;

    public /* synthetic */ l(BrazeGeofenceManager brazeGeofenceManager, int i) {
        this.a = i;
        this.b = brazeGeofenceManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        BrazeGeofenceManager brazeGeofenceManager = this.b;
        switch (i) {
            case 0:
                return BrazeGeofenceManager.configureFromServerConfig$lambda$28(brazeGeofenceManager);
            case 1:
                return BrazeGeofenceManager.configureFromServerConfig$lambda$30(brazeGeofenceManager);
            case 2:
                return BrazeGeofenceManager.registerGeofences$lambda$37$lambda$34(brazeGeofenceManager);
            default:
                return BrazeGeofenceManager.registerGeofences$lambda$37$lambda$36(brazeGeofenceManager);
        }
    }
}
