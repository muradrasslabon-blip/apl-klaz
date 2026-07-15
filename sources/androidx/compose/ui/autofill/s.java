package androidx.compose.ui.autofill;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s {
    public final Object a;

    public s(int i) {
        this.a = new com.adyen.checkout.core.internal.ui.c(i, 0);
    }

    public void a() {
        ((AutofillManager) this.a).commit();
    }

    public void b(androidx.compose.ui.platform.t tVar, int i, AutofillValue autofillValue) {
        ((AutofillManager) this.a).notifyValueChanged(tVar, i, autofillValue);
    }

    public void c(androidx.compose.ui.platform.t tVar, int i, Rect rect) {
        ((AutofillManager) this.a).notifyViewEntered(tVar, i, rect);
    }

    public void d(androidx.compose.ui.platform.t tVar, int i) {
        ((AutofillManager) this.a).notifyViewExited(tVar, i);
    }

    public void e(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 27) {
            k.a(view, (AutofillManager) this.a, i, z);
        }
    }

    public void f(androidx.compose.ui.platform.t tVar, int i, Rect rect) {
        ((AutofillManager) this.a).requestAutofill(tVar, i, rect);
    }

    public void g(String str, Bitmap bitmap) {
        int height;
        str.getClass();
        try {
            height = bitmap.getAllocationByteCount();
        } catch (Exception unused) {
            height = (bitmap.getConfig() == Bitmap.Config.ALPHA_8 ? 1 : (bitmap.getConfig() == Bitmap.Config.RGB_565 || bitmap.getConfig() == Bitmap.Config.ARGB_4444) ? 2 : (Build.VERSION.SDK_INT < 26 || bitmap.getConfig() != Bitmap.Config.RGBA_F16) ? 4 : 8) * bitmap.getHeight() * bitmap.getWidth();
        }
        ((com.adyen.checkout.core.internal.ui.c) this.a).put(str, new com.adyen.checkout.core.internal.ui.b(bitmap, height));
    }

    public AutofillId h() {
        return androidx.compose.ui.graphics.colorspace.c.h(this.a);
    }

    public /* synthetic */ s(Object obj) {
        this.a = obj;
    }
}
