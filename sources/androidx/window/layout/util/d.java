package androidx.window.layout.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;
import androidx.window.layout.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements b, g {
    public static final d b = new d();
    public static final d c = new d();

    @Override // androidx.window.layout.util.b
    public Rect a(Activity activity) {
        Rect bounds = ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return bounds;
    }

    @Override // androidx.window.layout.util.g
    public i b(Context context, e eVar) {
        eVar.getClass();
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        float f = context.getResources().getDisplayMetrics().density;
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return new i(bounds, f);
    }

    @Override // androidx.window.layout.util.g
    public i c(Activity activity, e eVar) {
        eVar.getClass();
        b.a.getClass();
        return new i(new androidx.window.core.b(a.a().a(activity)), eVar.d(activity));
    }
}
