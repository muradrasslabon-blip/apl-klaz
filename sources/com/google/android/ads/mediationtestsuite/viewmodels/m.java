package com.google.android.ads.mediationtestsuite.viewmodels;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.d2;
import com.ebay.kleinanzeigen.R;
import com.google.android.flexbox.FlexboxLayout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends d2 {
    public final TextView a;
    public final TextView b;
    public final CheckBox c;
    public final FlexboxLayout d;
    public final View e;

    public m(View view) {
        super(view);
        this.e = view;
        this.a = (TextView) view.findViewById(R.id.gmts_title_text);
        this.b = (TextView) view.findViewById(R.id.gmts_detail_text);
        this.c = (CheckBox) view.findViewById(R.id.gmts_checkbox);
        this.d = (FlexboxLayout) view.findViewById(R.id.gmts_captions_container);
    }
}
