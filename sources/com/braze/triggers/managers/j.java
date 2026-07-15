package com.braze.triggers.managers;

import com.braze.ui.UserJavascriptInterfaceBase;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ j(String str, String str2, int i) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.c;
        String str2 = this.b;
        switch (i) {
            case 0:
                return a.a(str2, str);
            case 1:
                return b.a(str2, str);
            case 2:
                return b.d(str2, str);
            case 3:
                return b.b(str2, str);
            case 4:
                return b.c(str2, str);
            case 5:
                return UserJavascriptInterfaceBase.setCustomAttribute$lambda$31(str2, str);
            default:
                return UserJavascriptInterfaceBase.setCustomAttribute$lambda$32(str2, str);
        }
    }
}
