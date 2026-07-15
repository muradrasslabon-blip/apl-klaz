package androidx.compose.material;

import android.view.View;
import androidx.recyclerview.widget.d2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {
    public final /* synthetic */ int a;
    public int b;
    public int c;

    public /* synthetic */ r0(int i, int i2, int i3) {
        this.a = i3;
        this.b = i;
        this.c = i2;
    }

    public void a(d2 d2Var) {
        View view = d2Var.itemView;
        this.b = view.getLeft();
        this.c = view.getTop();
        view.getRight();
        view.getBottom();
    }

    public String toString() {
        switch (this.a) {
            case 9:
                StringBuilder sb = new StringBuilder("MutableRange(start=");
                sb.append(this.b);
                sb.append(", end=");
                return androidx.appcompat.app.s.u(sb, this.c, ')');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ r0(int i) {
        this.a = i;
    }
}
