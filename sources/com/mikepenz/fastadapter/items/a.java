package com.mikepenz.fastadapter.items;

import android.view.View;
import androidx.recyclerview.widget.d2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public long a = -1;

    public void a(d2 d2Var, List list) {
        d2Var.itemView.setSelected(false);
    }

    public abstract int b();

    public abstract int c();

    public abstract d2 d(View view);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass().equals(obj.getClass())) {
            a aVar = obj instanceof a ? (a) obj : null;
            if (aVar != null && this.a == aVar.a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }
}
