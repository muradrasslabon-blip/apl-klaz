package ebk.ui.location2.picker.util;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.g;
import com.google.android.gms.maps.MapView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements g {
    public final WeakReference a;

    public a(MapView mapView) {
        this.a = new WeakReference(mapView);
    }

    @Override // androidx.lifecycle.g
    public final void d(LifecycleOwner lifecycleOwner) {
        MapView mapView = (MapView) this.a.get();
        if (mapView != null) {
            mapView.onCreate(null);
        }
    }

    @Override // androidx.lifecycle.g
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        MapView mapView = (MapView) this.a.get();
        if (mapView != null) {
            mapView.onDestroy();
        }
    }

    @Override // androidx.lifecycle.g
    public final void onPause(LifecycleOwner lifecycleOwner) {
        MapView mapView = (MapView) this.a.get();
        if (mapView != null) {
            mapView.onPause();
        }
    }

    @Override // androidx.lifecycle.g
    public final void onResume(LifecycleOwner lifecycleOwner) {
        MapView mapView = (MapView) this.a.get();
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override // androidx.lifecycle.g
    public final void onStart(LifecycleOwner lifecycleOwner) {
        MapView mapView = (MapView) this.a.get();
        if (mapView != null) {
            mapView.onStart();
        }
    }

    @Override // androidx.lifecycle.g
    public final void onStop(LifecycleOwner lifecycleOwner) {
        MapView mapView = (MapView) this.a.get();
        if (mapView != null) {
            mapView.onStop();
        }
    }
}
