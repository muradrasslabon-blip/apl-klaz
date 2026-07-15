package de.kleinanzeigen.liberty.compose;

import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ de.kleinanzeigen.liberty.g b;

    public /* synthetic */ c(de.kleinanzeigen.liberty.g gVar, int i) {
        this.a = i;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        de.kleinanzeigen.liberty.g gVar = this.b;
        switch (i) {
            case 0:
                gVar.A0();
                gVar.M3("BingSecondClick");
                break;
            case 1:
                gVar.M3("AdvertisingInfoEvent");
                break;
            case 2:
                gVar.M3("AdvertisingInfoEvent");
                break;
            case 3:
                gVar.M3("AdvertisingInfoEvent");
                break;
            case 4:
                gVar.M3("AdvertisingInfoEvent");
                break;
            case 5:
                gVar.M3("AdvertisingInfoEvent");
                break;
            case 6:
                gVar.M3("AdvertisingInfoEvent");
                break;
            default:
                gVar.M3("AdvertisingInfoEvent");
                break;
        }
        return c0Var;
    }
}
