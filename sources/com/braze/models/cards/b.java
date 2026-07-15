package com.braze.models.cards;

import com.braze.ui.contentcards.adapters.ContentCardAdapter;
import com.braze.ui.widget.BaseCardView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Card b;

    public /* synthetic */ b(Card card, int i) {
        this.a = i;
        this.b = card;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Card card = this.b;
        switch (i) {
            case 0:
                return Card.logClick$lambda$10(card);
            case 1:
                return Card.logClick$lambda$11(card);
            case 2:
                return Card.logClick$lambda$12(card);
            case 3:
                return Card.logImpression$lambda$4(card);
            case 4:
                return Card.logImpression$lambda$6(card);
            case 5:
                return Card.logImpression$lambda$8(card);
            case 6:
                return ContentCardAdapter.logImpression$lambda$8(card);
            case 7:
                return ContentCardAdapter.logImpression$lambda$9(card);
            case 8:
                return BaseCardView.handleCardClick$lambda$0(card);
            case 9:
                return BaseCardView.handleCardClick$lambda$1(card);
            case 10:
                return BaseCardView.handleCardClick$lambda$2(card);
            case 11:
                return BaseCardView.handleCardClick$lambda$3(card);
            default:
                return BaseCardView.handleCardClick$lambda$4(card);
        }
    }
}
