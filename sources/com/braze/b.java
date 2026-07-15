package com.braze;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Braze c;
    public final /* synthetic */ String d;

    public /* synthetic */ b(Braze braze, String str, String str2) {
        this.a = 3;
        this.c = braze;
        this.b = str;
        this.d = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.d;
        String str2 = this.b;
        Braze braze = this.c;
        switch (i) {
            case 0:
                return Braze.logPushStoryPageClicked$lambda$71(str2, str, braze);
            case 1:
                return Braze.addSerializedCardJsonToStorage$lambda$170(str2, braze, str);
            case 2:
                return Braze.changeUser$lambda$137(str2, braze, str);
            default:
                return Braze.logBannerClick$lambda$98(braze, str2, str);
        }
    }

    public /* synthetic */ b(String str, Braze braze, String str2, int i) {
        this.a = i;
        this.b = str;
        this.c = braze;
        this.d = str2;
    }

    public /* synthetic */ b(String str, String str2, Braze braze) {
        this.a = 0;
        this.b = str;
        this.d = str2;
        this.c = braze;
    }
}
