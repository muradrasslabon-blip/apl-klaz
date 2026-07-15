package androidx.constraintlayout.compose;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {
    public final String a;
    public final String b;

    public /* synthetic */ o(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public androidx.constraintlayout.core.parser.c a() {
        String str = this.a;
        if (str != null) {
            return androidx.constraintlayout.core.parser.h.i(str);
        }
        Log.e("CCL", "DimensionDescription: Null value & symbol for " + this.b + ". Using WrapContent.");
        return androidx.constraintlayout.core.parser.h.i("wrap");
    }
}
