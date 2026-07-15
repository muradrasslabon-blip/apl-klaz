package com.braze.ui.contentcards.adapters;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ContentCardAdapter c;

    public /* synthetic */ a(int i, int i2, ContentCardAdapter contentCardAdapter) {
        this.a = i2;
        this.b = i;
        this.c = contentCardAdapter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        ContentCardAdapter contentCardAdapter = this.c;
        int i2 = this.b;
        switch (i) {
            case 0:
                return ContentCardAdapter.onItemDismiss$lambda$0(i2, contentCardAdapter);
            default:
                return ContentCardAdapter.getCardAtIndex$lambda$7(i2, contentCardAdapter);
        }
    }
}
