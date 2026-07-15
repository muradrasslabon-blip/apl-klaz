package de.kleinanzeigen.imagepicker.gallery.composables;

import de.kleinanzeigen.imagepicker.gallery.vm.n;
import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ n b;

    public /* synthetic */ e(n nVar, int i) {
        this.a = i;
        this.b = nVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        c0 c0Var = c0.a;
        n nVar = this.b;
        switch (i) {
            case 0:
                nVar.C0();
                break;
            default:
                nVar.j2(((Integer) obj).intValue() == 1);
                break;
        }
        return c0Var;
    }
}
