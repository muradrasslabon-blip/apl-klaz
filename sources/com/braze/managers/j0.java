package com.braze.managers;

import com.braze.managers.BrazeGeofenceManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j0 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ j0(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return BrazeGeofenceManager.isGeofencesEnabledFromEnvironment$lambda$5();
            case 1:
                return BrazeGeofenceManager.isGeofencesEnabledFromEnvironment$lambda$6();
            case 2:
                return BrazeGeofenceManager.isGeofencesEnabledFromEnvironment$lambda$7();
            case 3:
                return BrazeGeofenceManager.isGeofencesEnabledFromEnvironment$lambda$8();
            case 4:
                return BrazeGeofenceManager.retrieveBrazeGeofencesFromLocalStorage$lambda$43();
            case 5:
                return BrazeGeofenceManager.setUpGeofences$lambda$11();
            case 6:
                return BrazeGeofenceManager.Companion.getGeofencesEnabledFromServerConfig$lambda$0();
            case 7:
                return BrazeGeofenceManager.Companion.getGeofencesEnabledFromServerConfig$lambda$1();
            case 8:
                return BrazeGeofenceManager.Companion.getGeofencesEnabledFromServerConfig$lambda$2();
            case 9:
                return b.b();
            case 10:
                return b0.a();
            case 11:
                return c.b();
            case 12:
                return c1.a();
            case 13:
                return c1.b();
            case 14:
                return g.a();
            case 15:
                return g0.b();
            case 16:
                return g0.i();
            case 17:
                return g0.h();
            case 18:
                return g0.c();
            case 19:
                return g0.f();
            case 20:
                return g0.d();
            case 21:
                return g0.e();
            case 22:
                return h0.a();
            case 23:
                return h0.b();
            case 24:
                return h1.j();
            case 25:
                return h1.e();
            case 26:
                return h1.f();
            case 27:
                return h1.d();
            case 28:
                return h1.b();
            default:
                return h1.h();
        }
    }
}
