package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements View.OnApplyWindowInsetsListener {
    public WindowInsetsCompat a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ w c;

    public r0(View view, w wVar) {
        this.b = view;
        this.c = wVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        WindowInsetsCompat windowInsetsCompatW = WindowInsetsCompat.w(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        w wVar = this.c;
        if (i < 30) {
            s0.a(windowInsets, this.b);
            if (windowInsetsCompatW.equals(this.a)) {
                return wVar.onApplyWindowInsets(view, windowInsetsCompatW).u();
            }
        }
        this.a = windowInsetsCompatW;
        WindowInsetsCompat windowInsetsCompatOnApplyWindowInsets = wVar.onApplyWindowInsets(view, windowInsetsCompatW);
        if (i >= 30) {
            return windowInsetsCompatOnApplyWindowInsets.u();
        }
        ViewCompat.b0(view);
        return windowInsetsCompatOnApplyWindowInsets.u();
    }
}
