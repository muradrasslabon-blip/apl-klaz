package com.braze.events;

import com.braze.images.DefaultBrazeImageLoader;
import com.braze.managers.BrazeGeofenceManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ h(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return a.S();
            case 1:
                return a.T();
            case 2:
                return a.J();
            case 3:
                return a.K();
            case 4:
                return a.P();
            case 5:
                return a.Q();
            case 6:
                return a.Y();
            case 7:
                return a.Z();
            case 8:
                return d.b();
            case 9:
                return com.braze.events.internal.dispatchmanager.a.a();
            case 10:
                return DefaultBrazeImageLoader.renderUrlIntoView$lambda$1();
            case 11:
                return DefaultBrazeImageLoader.getBitmapFromUrl$lambda$8();
            case 12:
                return DefaultBrazeImageLoader.getBitmapFromUrl$lambda$10();
            case 13:
                return com.braze.images.a.b();
            case 14:
                return com.braze.images.d.a();
            case 15:
                return com.braze.images.d.b();
            case 16:
                return com.braze.images.d.c();
            case 17:
                return com.braze.images.d.d();
            case 18:
                return BrazeGeofenceManager._init_$lambda$0();
            case 19:
                return BrazeGeofenceManager.setUpGeofences$lambda$13();
            case 20:
                return BrazeGeofenceManager.configureFromServerConfig$lambda$29(false);
            case 21:
                return BrazeGeofenceManager.registerGeofences$lambda$31();
            case 22:
                return BrazeGeofenceManager._init_$lambda$1();
            case 23:
                return BrazeGeofenceManager.tearDownGeofences$lambda$15();
            case 24:
                return BrazeGeofenceManager.tearDownGeofences$lambda$16();
            case 25:
                return BrazeGeofenceManager.tearDownGeofences$lambda$18$lambda$17();
            case 26:
                return BrazeGeofenceManager.requestGeofenceRefresh$lambda$26();
            case 27:
                return BrazeGeofenceManager.unregisterGeofences$lambda$38();
            case 28:
                return BrazeGeofenceManager.unregisterGeofences$lambda$39();
            default:
                return BrazeGeofenceManager.isGeofencesEnabledFromEnvironment$lambda$4();
        }
    }
}
