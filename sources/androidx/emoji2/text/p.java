package androidx.emoji2.text;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements o {
    public final int a;
    public int b = -1;
    public int c = -1;

    public p(int i) {
        this.a = i;
    }

    @Override // androidx.emoji2.text.o
    public final boolean a(CharSequence charSequence, int i, int i2, x xVar) {
        int i3 = this.a;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.b = i;
        this.c = i2;
        return false;
    }

    @Override // androidx.emoji2.text.o
    public final Object getResult() {
        return this;
    }
}
