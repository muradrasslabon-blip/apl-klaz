package com.google.gson.internal;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.i2;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnMapsSdkInitializedCallback;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.tasks.OnFailureListener;
import ebk.Main;
import ebk.ui.fullscreen_maps.FullScreenMapActivity;
import ebk.ui.splash.SplashActivity;
import java.util.ArrayDeque;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.KotlinNothingValueException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements n, OnMapsSdkInitializedCallback, OnFailureListener, GoogleMap.OnMarkerClickListener, androidx.core.view.w, androidx.core.splashscreen.g {
    public final /* synthetic */ int a;

    public static /* synthetic */ void d() {
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void e(int i, int i2, Object obj, String str) {
        throw new IllegalArgumentException((str + i + obj + i2 + ')').toString());
    }

    public static /* synthetic */ void f(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + obj);
    }

    public static /* synthetic */ void g(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void h(int i, String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + ((char) i));
    }

    public static /* synthetic */ void i(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void j(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    public static /* synthetic */ void k(Object obj, int i, Object obj2, Object obj3, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(i);
        sb.append(obj3);
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void l(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void m(Object obj, String str, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void n(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void o(String str, int i, Object obj) {
        throw new IllegalArgumentException((str + obj + ((char) i)).toString());
    }

    public static /* synthetic */ void p(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void q(String str, Object[] objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static /* synthetic */ void r() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void s(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void t(String str) {
        throw new NoSuchElementException(str);
    }

    public static /* synthetic */ void u() {
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ void v(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public Object a(com.google.firebase.remoteconfig.internal.rollouts.b bVar) {
        List list;
        switch (this.a) {
            case 6:
                String str = null;
                if (Objects.equals((Integer) bVar.c, 304)) {
                    return new com.kameleoon.network.services.e(null, null);
                }
                TreeMap treeMap = (TreeMap) bVar.e;
                if (treeMap != null && (list = (List) treeMap.get("Last-Modified")) != null && !list.isEmpty()) {
                    str = (String) list.get(0);
                }
                return new com.kameleoon.network.services.e(new JSONObject((String) bVar.d), str);
            default:
                return (String) bVar.d;
        }
    }

    @Override // androidx.core.splashscreen.g
    public boolean b() {
        int i = SplashActivity.f;
        return true;
    }

    @Override // com.google.gson.internal.n
    public Object c() {
        switch (this.a) {
            case 0:
                return new TreeSet();
            default:
                return new ArrayDeque();
        }
    }

    @Override // androidx.core.view.w
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        view.getClass();
        windowInsetsCompat.getClass();
        androidx.core.graphics.d dVarE = windowInsetsCompat.e(i2.c());
        dVarE.getClass();
        androidx.core.graphics.d dVarE2 = windowInsetsCompat.e(i2.h());
        dVarE2.getClass();
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), Math.max(dVarE.d, dVarE2.d));
        return windowInsetsCompat;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        exc.getClass();
        timber.log.c.a.d(exc);
    }

    @Override // com.google.android.gms.maps.OnMapsSdkInitializedCallback
    public void onMapsSdkInitialized(MapsInitializer.Renderer renderer) {
        com.kameleoon.network.j jVar = Main.e;
        renderer.getClass();
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnMarkerClickListener
    public boolean onMarkerClick(Marker marker) {
        int i = FullScreenMapActivity.t;
        marker.getClass();
        marker.showInfoWindow();
        return true;
    }

    public /* synthetic */ b(int i) {
        this.a = i;
    }
}
