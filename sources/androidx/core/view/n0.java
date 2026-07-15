package androidx.core.view;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends p0 {
    public final /* synthetic */ int e;

    public n0(int i, Class cls, int i2, int i3, int i4) {
        this.e = i4;
        this.a = i;
        this.d = cls;
        this.c = i2;
        this.b = i3;
    }

    @Override // androidx.core.view.p0
    public final Object c(View view) {
        switch (this.e) {
            case 0:
                return Boolean.valueOf(w0.c(view));
            case 1:
                return w0.a(view);
            case 2:
                return y0.b(view);
            default:
                return Boolean.valueOf(w0.b(view));
        }
    }

    @Override // androidx.core.view.p0
    public final void d(View view, Object obj) {
        switch (this.e) {
            case 0:
                w0.f(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                w0.e(view, (CharSequence) obj);
                break;
            case 2:
                y0.d(view, (CharSequence) obj);
                break;
            default:
                w0.d(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // androidx.core.view.p0
    public final boolean h(Object obj, Object obj2) {
        boolean zEquals;
        switch (this.e) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            case 2:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
        return !zEquals;
    }
}
