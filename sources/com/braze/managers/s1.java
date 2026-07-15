package com.braze.managers;

import com.braze.models.Banner;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Banner b;

    public /* synthetic */ s1(Banner banner, int i) {
        this.a = i;
        this.b = banner;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Banner banner = this.b;
        switch (i) {
            case 0:
                return j.c(banner);
            case 1:
                return j.b(banner);
            default:
                return j.a(banner);
        }
    }
}
