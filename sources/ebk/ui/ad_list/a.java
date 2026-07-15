package ebk.ui.ad_list;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.d2;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends d2 {
    public final View a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;
    public final View e;
    public final View f;
    public final TextView g;
    public final TextView h;
    public final ImageView i;
    public final LinearLayout j;
    public final TextView k;

    public a(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.list_item_ads_bg);
        this.a = viewFindViewById == null ? view : viewFindViewById;
        this.b = (TextView) view.findViewById(R.id.list_item_ads_title);
        this.c = (TextView) view.findViewById(R.id.list_item_ads_price);
        this.d = (ImageView) view.findViewById(android.R.id.icon);
        this.e = view.findViewById(R.id.container_virtual_tour_indicator);
        this.f = view.findViewById(R.id.container_video_indicator);
        this.g = (TextView) view.findViewById(R.id.list_item_picture_count_indicator);
        this.h = (TextView) view.findViewById(R.id.list_item_ads_neighborhood);
        this.i = (ImageView) view.findViewById(R.id.watchlist_star);
        this.j = (LinearLayout) view.findViewById(R.id.list_item_ads_tags);
        this.k = (TextView) view.findViewById(R.id.list_item_ads_time);
    }
}
