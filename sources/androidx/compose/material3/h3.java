package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h3 implements androidx.compose.ui.text.input.f0 {
    public final int a;
    public final int b;
    public int c;
    public final Object d;
    public Object e;

    public h3(int i, int i2, int i3) {
        String string;
        if (i != Integer.MIN_VALUE) {
            StringBuilder sb = new StringBuilder(12);
            sb.append(i);
            sb.append("/");
            string = sb.toString();
        } else {
            string = "";
        }
        this.d = string;
        this.a = i2;
        this.b = i3;
        this.c = Integer.MIN_VALUE;
        this.e = "";
    }

    @Override // androidx.compose.ui.text.input.f0
    public androidx.compose.ui.text.input.d0 a(androidx.compose.ui.text.h hVar) {
        int length = hVar.b.length();
        int i = this.c;
        String strG0 = hVar.b;
        int i2 = 0;
        if (length > i) {
            strG0 = kotlin.text.x.g0(strG0, io.ktor.util.r.r(0, i));
        }
        String string = "";
        int i3 = 0;
        while (i2 < strG0.length()) {
            int i4 = i3 + 1;
            string = string + strG0.charAt(i2);
            if (i4 == this.a || i3 + 2 == this.b) {
                StringBuilder sbF = androidx.camera.camera2.adapter.b0.f(string);
                sbF.append(((androidx.compose.material3.internal.i0) this.d).b);
                string = sbF.toString();
            }
            i2++;
            i3 = i4;
        }
        return new androidx.compose.ui.text.input.d0(new androidx.compose.ui.text.h(string), (com.adyen.checkout.ui.core.internal.a) this.e);
    }

    public void b() {
        int i = this.c;
        int i2 = i == Integer.MIN_VALUE ? this.a : i + this.b;
        this.c = i2;
        String str = (String) this.d;
        StringBuilder sb = new StringBuilder(com.adyen.checkout.components.core.internal.data.model.i.a(11, str));
        sb.append(str);
        sb.append(i2);
        this.e = sb.toString();
    }

    public void c() {
        if (this.c != Integer.MIN_VALUE) {
            return;
        }
        com.braze.l1.a("generateNewId() must be called before retrieving ids.");
    }

    public h3(int i, int i2) {
        this(Integer.MIN_VALUE, i, i2);
    }

    public h3(androidx.compose.material3.internal.i0 i0Var) {
        this.d = i0Var;
        String str = i0Var.a;
        char c = i0Var.b;
        this.a = kotlin.text.x.G(str, c, 0, 6);
        this.b = kotlin.text.x.M(str, c, 0, 6);
        this.c = i0Var.c.length();
        this.e = new com.adyen.checkout.ui.core.internal.a(this);
    }
}
