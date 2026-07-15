package ebk.util.resource;

import android.content.Context;
import android.content.res.Resources;
import ebk.ui.user_targeting.ui.screens.d;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.t;
import kotlin.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final Context a;
    public final r b = new r(new d(this, 13));

    public a(Context context) {
        this.a = context;
    }

    public final int a(int i) {
        return this.a.getResources().getColor(i, null);
    }

    public final int b(int i) {
        return e().getDimensionPixelSize(i);
    }

    public final String c(int i, int i2) {
        String quantityString = e().getQuantityString(i, i2);
        quantityString.getClass();
        return quantityString;
    }

    public final String d(Object[] objArr, int i, int i2) {
        String quantityString = e().getQuantityString(i, i2, Arrays.copyOf(objArr, objArr.length));
        quantityString.getClass();
        return quantityString;
    }

    public final Resources e() {
        return (Resources) this.b.getValue();
    }

    public final String f(int i) {
        String string = e().getString(i);
        string.getClass();
        return string;
    }

    public final String g(int i, Object... objArr) {
        String string = e().getString(i, Arrays.copyOf(objArr, objArr.length));
        string.getClass();
        return string;
    }

    public final List h(int i) {
        String[] stringArray = e().getStringArray(i);
        stringArray.getClass();
        return t.L(stringArray);
    }
}
