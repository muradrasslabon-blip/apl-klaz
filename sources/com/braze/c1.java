package com.braze;

import com.braze.support.BrazeFileUtils;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;

    public /* synthetic */ c1(int i, String str) {
        this.a = 2;
        this.c = i;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.b;
        int i2 = this.c;
        switch (i) {
            case 0:
                return BrazeUser.incrementCustomUserAttribute$lambda$58(str, i2);
            case 1:
                return com.braze.models.outgoing.event.a.b(str, i2);
            default:
                return BrazeFileUtils.downloadFileToPath$lambda$11(i2, str);
        }
    }

    public /* synthetic */ c1(String str, int i, int i2) {
        this.a = i2;
        this.b = str;
        this.c = i;
    }
}
