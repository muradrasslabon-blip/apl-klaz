package ebk.ui.post_ad.location;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import ebk.data.entities.models.location.EbkLocation;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends BaseAdapter implements Filterable {
    public final List a;
    public final androidx.cursoradapter.widget.b b;

    public e(List list) {
        list.getClass();
        this.a = list;
        this.b = new androidx.cursoradapter.widget.b(this, 4);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        return this.b;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return (EbkLocation) this.a.get(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return Long.parseLong(((EbkLocation) this.a.get(i)).a);
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        d dVar;
        viewGroup.getClass();
        if (view == null) {
            d dVar2 = new d();
            Object systemService = viewGroup.getContext().getSystemService("layout_inflater");
            systemService.getClass();
            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.simple_list_item_1, viewGroup, false);
            View viewFindViewById = viewInflate.findViewById(R.id.text1);
            viewFindViewById.getClass();
            dVar2.a = (TextView) viewFindViewById;
            viewInflate.setTag(dVar2);
            dVar = dVar2;
            view = viewInflate;
        } else {
            Object tag = view.getTag();
            tag.getClass();
            dVar = (d) tag;
        }
        dVar.a.setText(((EbkLocation) this.a.get(i)).b);
        dVar.a.setTextColor(view.getContext().getColor(com.ebay.kleinanzeigen.R.color.kds_sema_color_on_surface));
        return view;
    }
}
