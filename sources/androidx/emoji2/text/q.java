package androidx.emoji2.text;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q implements o {
    public final String a;

    @Override // androidx.emoji2.text.o
    public boolean a(CharSequence charSequence, int i, int i2, x xVar) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.a)) {
            return true;
        }
        xVar.c = (xVar.c & 3) | 4;
        return false;
    }

    @Override // androidx.emoji2.text.o
    public Object getResult() {
        return this;
    }
}
