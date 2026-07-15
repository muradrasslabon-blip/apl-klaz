package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d2 extends ListPopupWindow implements z1 {
    public static final Method D;
    public androidx.appcompat.view.menu.h C;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                D = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    @Override // androidx.appcompat.widget.z1
    public final void c(androidx.appcompat.view.menu.p pVar, androidx.appcompat.view.menu.r rVar) {
        androidx.appcompat.view.menu.h hVar = this.C;
        if (hVar != null) {
            hVar.c(pVar, rVar);
        }
    }

    @Override // androidx.appcompat.widget.z1
    public final void m(androidx.appcompat.view.menu.p pVar, MenuItem menuItem) {
        androidx.appcompat.view.menu.h hVar = this.C;
        if (hVar != null) {
            hVar.m(pVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    public final o1 p(Context context, boolean z) {
        c2 c2Var = new c2(context, z);
        c2Var.setHoverListener(this);
        return c2Var;
    }
}
