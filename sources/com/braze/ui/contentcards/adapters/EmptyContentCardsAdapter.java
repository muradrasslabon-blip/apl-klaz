package com.braze.ui.contentcards.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.d2;
import com.braze.ui.R$layout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class EmptyContentCardsAdapter extends a1 {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class NetworkUnavailableViewHolder extends d2 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NetworkUnavailableViewHolder(View view) {
            super(view);
            view.getClass();
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public int getItemCount() {
        return 1;
    }

    @Override // androidx.recyclerview.widget.a1
    public void onBindViewHolder(d2 d2Var, int i) {
        d2Var.getClass();
    }

    @Override // androidx.recyclerview.widget.a1
    public d2 onCreateViewHolder(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.com_braze_content_cards_empty, viewGroup, false);
        viewInflate.getClass();
        return new NetworkUnavailableViewHolder(viewInflate);
    }
}
