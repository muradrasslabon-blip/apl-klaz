package com.braze.managers;

import com.braze.models.BrazeGeofence;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BrazeGeofence b;

    public /* synthetic */ i0(BrazeGeofence brazeGeofence, int i) {
        this.a = i;
        this.b = brazeGeofence;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        BrazeGeofence brazeGeofence = this.b;
        switch (i) {
            case 0:
                return BrazeGeofenceManager.registerGeofences$lambda$37$lambda$35(brazeGeofence);
            default:
                return com.braze.storage.b2.a(brazeGeofence);
        }
    }
}
