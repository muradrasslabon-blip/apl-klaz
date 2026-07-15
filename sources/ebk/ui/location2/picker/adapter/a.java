package ebk.ui.location2.picker.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.d2;
import androidx.recyclerview.widget.r0;
import com.ebay.kleinanzeigen.R;
import com.ebay.kleinanzeigen.databinding.y2;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends r0 {
    public final ebk.ui.location2.picker.b b;
    public final ebk.ui.location2.picker.a c;
    public final ebk.ui.location2.picker.a d;

    public a(ebk.ui.location2.picker.b bVar, ebk.ui.location2.picker.a aVar, ebk.ui.location2.picker.a aVar2) {
        super(new ebk.ui.help.gdpr.data_declaration_details.adapter.a(1));
        this.b = bVar;
        this.c = aVar;
        this.d = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.b, aVar.b) && n.d(this.c, aVar.c) && n.d(this.d, aVar.d);
    }

    @Override // androidx.recyclerview.widget.a1
    public final int getItemViewType(int i) {
        return a(i).getClass().hashCode();
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    @Override // androidx.recyclerview.widget.a1
    public final void onBindViewHolder(d2 d2Var, int i) {
        d2Var.getClass();
        g gVar = (g) a(i);
        if (gVar instanceof f) {
            i iVar = d2Var instanceof i ? (i) d2Var : null;
            if (iVar != null) {
                f fVar = (f) gVar;
                com.adyen.checkout.await.databinding.a aVar = iVar.a;
                ((ConstraintLayout) aVar.b).setOnClickListener(new com.adyen.checkout.card.internal.ui.view.c(22, iVar, fVar));
                ((ImageView) aVar.c).setImageResource(R.drawable.ic_24_line_location_pin);
                ((TextView) aVar.d).setText(fVar.a.b);
                return;
            }
            return;
        }
        if (gVar instanceof e) {
            h hVar = d2Var instanceof h ? (h) d2Var : null;
            if (hVar != null) {
                com.adyen.checkout.await.databinding.a aVar2 = hVar.a;
                ((ConstraintLayout) aVar2.b).setOnClickListener(new ebk.ui.developer_options.tracking.b(hVar, 8));
                ((ImageView) aVar2.c).setImageResource(R.drawable.ic_24_line_current_location);
                ((TextView) aVar2.d).setText(R.string.ka_refine_search_option_location_filter_locate_me);
                return;
            }
            return;
        }
        if (gVar instanceof c) {
            b bVar = d2Var instanceof b ? (b) d2Var : null;
            if (bVar != null) {
                com.adyen.checkout.await.databinding.a aVar3 = bVar.a;
                ((ConstraintLayout) aVar3.b).setOnClickListener(new ebk.ui.developer_options.tracking.b(bVar, 7));
                ((ImageView) aVar3.c).setImageResource(R.drawable.ka_ic_24_line_entire_country);
                ((TextView) aVar3.d).setText(R.string.ka_refine_search_option_location_filter_entire_country);
            }
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final d2 onCreateViewHolder(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        if (i == d.class.hashCode()) {
            Context context = viewGroup.getContext();
            context.getClass();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            layoutInflaterFrom.getClass();
            return new com.mikepenz.aboutlibraries.ui.item.i(y2.a(layoutInflaterFrom, viewGroup).b);
        }
        if (i == f.class.hashCode()) {
            Context context2 = viewGroup.getContext();
            context2.getClass();
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context2);
            layoutInflaterFrom2.getClass();
            return new i(com.adyen.checkout.await.databinding.a.a(layoutInflaterFrom2, viewGroup), this.b);
        }
        if (i == e.class.hashCode()) {
            Context context3 = viewGroup.getContext();
            context3.getClass();
            LayoutInflater layoutInflaterFrom3 = LayoutInflater.from(context3);
            layoutInflaterFrom3.getClass();
            return new h(com.adyen.checkout.await.databinding.a.a(layoutInflaterFrom3, viewGroup), this.c);
        }
        if (i == c.class.hashCode()) {
            Context context4 = viewGroup.getContext();
            context4.getClass();
            LayoutInflater layoutInflaterFrom4 = LayoutInflater.from(context4);
            layoutInflaterFrom4.getClass();
            return new b(com.adyen.checkout.await.databinding.a.a(layoutInflaterFrom4, viewGroup), this.d);
        }
        Context context5 = viewGroup.getContext();
        context5.getClass();
        LayoutInflater layoutInflaterFrom5 = LayoutInflater.from(context5);
        layoutInflaterFrom5.getClass();
        return new com.mikepenz.aboutlibraries.ui.item.i(y2.a(layoutInflaterFrom5, viewGroup).b);
    }

    public final String toString() {
        return "LocationPickerSuggestionsAdapter(onSuggestedLocationClicked=" + this.b + ", onLocateMeClicked=" + this.c + ", onEntireCountryClicked=" + this.d + ")";
    }
}
