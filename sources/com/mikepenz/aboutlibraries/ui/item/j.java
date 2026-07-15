package com.mikepenz.aboutlibraries.ui.item;

import android.view.View;
import androidx.recyclerview.widget.d2;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends com.mikepenz.fastadapter.items.a {
    @Override // com.mikepenz.fastadapter.items.a
    public final int b() {
        return R.layout.listloader_opensource;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public final int c() {
        return R.id.loader_item_id;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public final d2 d(View view) {
        return new i(view);
    }
}
