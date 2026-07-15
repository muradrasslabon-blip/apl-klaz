package ebk.ui.auth.authentication.compose;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ebk.ui.auth.authentication.vm.u e;

    public /* synthetic */ x(String str, String str2, boolean z, ebk.ui.auth.authentication.vm.u uVar, int i) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = uVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        final ebk.ui.auth.authentication.vm.u uVar = this.e;
        final boolean z = this.d;
        String str = this.c;
        String str2 = this.b;
        final int i2 = 0;
        ebk.design.compose.components.textlink.f fVar = (ebk.design.compose.components.textlink.f) obj;
        fVar.getClass();
        switch (i) {
            case 0:
                fVar.a(str2);
                fVar.a(" ");
                final int i3 = 1;
                ebk.design.compose.components.textlink.f.b(fVar, str, false, new Function0() { // from class: ebk.ui.auth.authentication.compose.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        kotlin.c0 c0Var2 = kotlin.c0.a;
                        ebk.ui.auth.authentication.vm.u uVar2 = uVar;
                        boolean z2 = z;
                        switch (i4) {
                            case 0:
                                if (z2) {
                                    uVar2.I(ebk.ui.auth.authentication.d.STEP_2_REGISTER);
                                }
                                break;
                            default:
                                if (z2) {
                                    uVar2.I(ebk.ui.auth.authentication.d.STEP_3_FORGOT_PASSWORD);
                                }
                                break;
                        }
                        return c0Var2;
                    }
                }, 4);
                break;
            default:
                fVar.a(str2);
                fVar.a(" ");
                ebk.design.compose.components.textlink.f.b(fVar, str, false, new Function0() { // from class: ebk.ui.auth.authentication.compose.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i2;
                        kotlin.c0 c0Var2 = kotlin.c0.a;
                        ebk.ui.auth.authentication.vm.u uVar2 = uVar;
                        boolean z2 = z;
                        switch (i4) {
                            case 0:
                                if (z2) {
                                    uVar2.I(ebk.ui.auth.authentication.d.STEP_2_REGISTER);
                                }
                                break;
                            default:
                                if (z2) {
                                    uVar2.I(ebk.ui.auth.authentication.d.STEP_3_FORGOT_PASSWORD);
                                }
                                break;
                        }
                        return c0Var2;
                    }
                }, 4);
                break;
        }
        return c0Var;
    }
}
