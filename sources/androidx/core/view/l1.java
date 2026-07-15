package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.ebay.kleinanzeigen.R;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l1 extends p1 {
    public static final PathInterpolator e = new PathInterpolator(BitmapDescriptorFactory.HUE_RED, 1.1f, BitmapDescriptorFactory.HUE_RED, 1.0f);
    public static final androidx.interpolator.view.animation.a f = new androidx.interpolator.view.animation.a(0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void f(View view, q1 q1Var) {
        WindowInsetsAnimationCompat$Callback windowInsetsAnimationCompat$CallbackK = k(view);
        if (windowInsetsAnimationCompat$CallbackK != null) {
            windowInsetsAnimationCompat$CallbackK.b(q1Var);
            if (windowInsetsAnimationCompat$CallbackK.a() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), q1Var);
            }
        }
    }

    public static void g(View view, q1 q1Var, WindowInsetsCompat windowInsetsCompat, boolean z) {
        WindowInsetsAnimationCompat$Callback windowInsetsAnimationCompat$CallbackK = k(view);
        if (windowInsetsAnimationCompat$CallbackK != null) {
            windowInsetsAnimationCompat$CallbackK.a = windowInsetsCompat;
            if (!z) {
                windowInsetsAnimationCompat$CallbackK.c(q1Var);
                z = windowInsetsAnimationCompat$CallbackK.a() == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), q1Var, windowInsetsCompat, z);
            }
        }
    }

    public static void h(View view, WindowInsetsCompat windowInsetsCompat, List list) {
        WindowInsetsAnimationCompat$Callback windowInsetsAnimationCompat$CallbackK = k(view);
        if (windowInsetsAnimationCompat$CallbackK != null) {
            windowInsetsCompat = windowInsetsAnimationCompat$CallbackK.d(windowInsetsCompat, list);
            if (windowInsetsAnimationCompat$CallbackK.a() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i), windowInsetsCompat, list);
            }
        }
    }

    public static void i(View view, q1 q1Var, i1 i1Var) {
        WindowInsetsAnimationCompat$Callback windowInsetsAnimationCompat$CallbackK = k(view);
        if (windowInsetsAnimationCompat$CallbackK != null) {
            windowInsetsAnimationCompat$CallbackK.e(q1Var, i1Var);
            if (windowInsetsAnimationCompat$CallbackK.a() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                i(viewGroup.getChildAt(i), q1Var, i1Var);
            }
        }
    }

    public static WindowInsets j(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static WindowInsetsAnimationCompat$Callback k(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof k1) {
            return ((k1) tag).a;
        }
        return null;
    }
}
