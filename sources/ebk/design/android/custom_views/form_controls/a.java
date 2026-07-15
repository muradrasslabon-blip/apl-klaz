package ebk.design.android.custom_views.form_controls;

import android.content.Context;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import androidx.cursoradapter.widget.b;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends ArrayAdapter {
    public final String[] a;
    public final b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, String[] strArr) {
        super(context, R.layout.form_input_dropdown_list_item, strArr);
        strArr.getClass();
        this.a = strArr;
        this.b = new b(this, 3);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Filterable
    public final Filter getFilter() {
        return this.b;
    }
}
