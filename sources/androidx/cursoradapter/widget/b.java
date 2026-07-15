package androidx.cursoradapter.widget;

import android.database.Cursor;
import android.widget.Filter;
import android.widget.Filterable;
import com.google.android.ads.mediationtestsuite.adapters.f;
import ebk.data.entities.models.location.EbkLocation;
import ebk.ui.post_ad.location.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Filter {
    public final /* synthetic */ int a;
    public Object b;

    public b(ArrayList arrayList) {
        this.a = 1;
        this.b = arrayList;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        switch (this.a) {
            case 0:
                return ((a) this.b).c((Cursor) obj);
            case 1:
                com.adyen.checkout.ui.core.internal.ui.model.a aVar = obj instanceof com.adyen.checkout.ui.core.internal.ui.model.a ? (com.adyen.checkout.ui.core.internal.ui.model.a) obj : null;
                String str = aVar != null ? aVar.a : null;
                return str == null ? "" : str;
            case 2:
            case 3:
            default:
                return super.convertResultToString(obj);
            case 4:
                obj.getClass();
                return ((EbkLocation) obj).b;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0112  */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList] */
    @Override // android.widget.Filter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r8) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.cursoradapter.widget.b.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        switch (this.a) {
            case 0:
                a aVar = (a) this.b;
                Cursor cursor = aVar.c;
                Object obj = filterResults.values;
                if (obj != null && obj != cursor) {
                    aVar.b((Cursor) obj);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                f fVar = (f) this.b;
                Object obj2 = filterResults.values;
                if (obj2 == null || !com.google.android.ads.mediationtestsuite.adapters.b.class.isAssignableFrom(obj2.getClass())) {
                    fVar.b = fVar.a;
                } else {
                    fVar.b = ((com.google.android.ads.mediationtestsuite.adapters.b) obj2).a;
                }
                fVar.notifyDataSetChanged();
                break;
            case 3:
                ((ebk.design.android.custom_views.form_controls.a) this.b).notifyDataSetChanged();
                break;
            case 4:
                ((e) this.b).notifyDataSetChanged();
                break;
            default:
                ebk.ui.developer_options.shared_prefs.adapter.a aVar2 = (ebk.ui.developer_options.shared_prefs.adapter.a) this.b;
                Object obj3 = filterResults != null ? filterResults.values : null;
                aVar2.c(obj3 instanceof List ? (List) obj3 : null, true);
                break;
        }
    }

    public /* synthetic */ b(Filterable filterable, int i) {
        this.a = i;
        this.b = filterable;
    }

    public /* synthetic */ b() {
        this.a = 0;
    }

    private final void a(CharSequence charSequence, Filter.FilterResults filterResults) {
    }
}
