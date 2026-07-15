package ebk.design.examples.xml;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.d2;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends a1 {
    public final /* synthetic */ int a;
    public final int b;

    public /* synthetic */ e(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    @Override // androidx.recyclerview.widget.a1
    public final int getItemCount() {
        switch (this.a) {
        }
        return this.b;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void onBindViewHolder(d2 d2Var, int i) {
        switch (this.a) {
            case 0:
                ((f) d2Var).getClass();
                break;
            default:
                ((l) d2Var).getClass();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final d2 onCreateViewHolder(ViewGroup viewGroup, int i) {
        switch (this.a) {
            case 0:
                viewGroup.getClass();
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_design_system_sheets_element, viewGroup, false);
                viewInflate.getClass();
                return new f(viewInflate);
            default:
                viewGroup.getClass();
                View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_design_system_sheets_element, viewGroup, false);
                viewInflate2.getClass();
                return new l(viewInflate2);
        }
    }
}
