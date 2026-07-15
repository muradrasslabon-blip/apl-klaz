package com.airbnb.lottie.compose;

import androidx.compose.runtime.o2;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.p implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ i c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(i iVar, int i) {
        super(0);
        this.b = i;
        this.c = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.b;
        i iVar = this.c;
        switch (i) {
            case 0:
                com.airbnb.lottie.i iVarF = iVar.f();
                float f = BitmapDescriptorFactory.HUE_RED;
                if (iVarF != null) {
                    if (iVar.j() < BitmapDescriptorFactory.HUE_RED) {
                        p pVarD = iVar.d();
                        if (pVarD != null) {
                            f = pVarD.a;
                        }
                    } else {
                        iVar.d();
                        f = 1.0f;
                    }
                }
                return Float.valueOf(f);
            case 1:
                return Float.valueOf((((Boolean) ((o2) iVar.d).getValue()).booleanValue() && iVar.h() % 2 == 0) ? -iVar.j() : iVar.j());
            default:
                return Boolean.valueOf(iVar.h() == ((Number) ((o2) iVar.c).getValue()).intValue() && iVar.i() == iVar.g());
        }
    }
}
