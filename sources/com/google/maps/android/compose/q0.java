package com.google.maps.android.compose;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.maps.MapView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 implements androidx.lifecycle.a0 {
    public final MapView a;
    public Lifecycle.State b;

    public q0(MapView mapView) {
        mapView.getClass();
        this.a = mapView;
        this.b = Lifecycle.State.INITIALIZED;
    }

    public final void a(androidx.lifecycle.t tVar) {
        int i = p0.a[tVar.ordinal()];
        MapView mapView = this.a;
        switch (i) {
            case 1:
                mapView.onDestroy();
                break;
            case 2:
                mapView.onCreate(new Bundle());
                break;
            case 3:
                mapView.onStart();
                break;
            case 4:
                mapView.onResume();
                break;
            case 5:
                mapView.onPause();
                break;
            case 6:
                mapView.onStop();
                break;
            default:
                com.google.gson.internal.b.l(tVar, "Unsupported lifecycle event: ");
                return;
        }
        this.b = tVar.a();
    }

    public final void b(Lifecycle.State state) {
        while (true) {
            Lifecycle.State state2 = this.b;
            if (state2 == state) {
                return;
            }
            int iCompareTo = state2.compareTo(state);
            Lifecycle.State state3 = this.b;
            if (iCompareTo < 0) {
                androidx.lifecycle.t.Companion.getClass();
                androidx.lifecycle.t tVarB = androidx.lifecycle.r.b(state3);
                if (tVarB == null) {
                    androidx.core.view.accessibility.b.e(this.b, "no event up from ");
                    return;
                }
                a(tVarB);
            } else if (state3.compareTo(state) > 0) {
                androidx.lifecycle.r rVar = androidx.lifecycle.t.Companion;
                Lifecycle.State state4 = this.b;
                rVar.getClass();
                androidx.lifecycle.t tVarA = androidx.lifecycle.r.a(state4);
                if (tVarA == null) {
                    androidx.core.view.accessibility.b.e(this.b, "no event down from ");
                    return;
                }
                a(tVarA);
            } else {
                continue;
            }
        }
    }

    @Override // androidx.lifecycle.a0
    public final void e(LifecycleOwner lifecycleOwner, androidx.lifecycle.t tVar) {
        if (p0.a[tVar.ordinal()] != 1) {
            b(tVar.a());
            return;
        }
        Lifecycle.State state = this.b;
        Lifecycle.State state2 = Lifecycle.State.CREATED;
        if (state.compareTo(state2) > 0) {
            b(state2);
        }
    }
}
