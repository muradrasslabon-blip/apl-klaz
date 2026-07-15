package com.braze.support;

import android.view.Window;
import android.widget.ImageView;
import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function0 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g(float f, ImageView imageView) {
        this.b = f;
        this.c = imageView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Window window;
        int i = this.a;
        float f = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                return BrazeImageUtils.resizeToBitmapDimensions$lambda$3(f, (ImageView) obj);
            default:
                androidx.compose.ui.window.u uVar = (androidx.compose.ui.window.u) obj;
                if (uVar != null && (window = uVar.getWindow()) != null) {
                    window.setDimAmount(f);
                }
                return c0.a;
        }
    }

    public /* synthetic */ g(androidx.compose.ui.window.u uVar, float f) {
        this.c = uVar;
        this.b = f;
    }
}
