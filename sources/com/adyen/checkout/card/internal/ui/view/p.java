package com.adyen.checkout.card.internal.ui.view;

import android.content.Context;
import android.widget.Filter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends Filter {
    public final Context a;
    public final ArrayList b;

    public p(Context context, ArrayList arrayList) {
        context.getClass();
        this.a = context;
        this.b = arrayList;
    }

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        r rVar = obj instanceof r ? (r) obj : null;
        String strA = rVar != null ? com.adyen.checkout.card.internal.util.h.a(this.a, rVar) : null;
        return strA == null ? "" : strA;
    }

    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        Filter.FilterResults filterResults = new Filter.FilterResults();
        ArrayList arrayList = this.b;
        filterResults.values = arrayList;
        filterResults.count = arrayList.size();
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
    }
}
