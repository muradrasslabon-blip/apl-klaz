package com.google.pay.button;

import android.view.View;
import ebk.design.android.bottom_sheet.BottomSheetContentLayout;
import ebk.design.android.custom_views.FloatingStatusBarButton;
import ebk.design.android.custom_views.KdsSearchbar;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ e(int i, Function0 function0) {
        this.a = i;
        this.b = function0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.a;
        Function0 function0 = this.b;
        switch (i) {
            case 0:
                function0.invoke();
                break;
            case 1:
                int i2 = BottomSheetContentLayout.u;
                function0.invoke();
                break;
            case 2:
                int i3 = BottomSheetContentLayout.u;
                function0.invoke();
                break;
            case 3:
                int i4 = BottomSheetContentLayout.u;
                function0.invoke();
                break;
            case 4:
                int i5 = BottomSheetContentLayout.u;
                function0.invoke();
                break;
            case 5:
                int i6 = BottomSheetContentLayout.u;
                function0.invoke();
                break;
            case 6:
                int i7 = FloatingStatusBarButton.b;
                function0.invoke();
                break;
            case 7:
                int i8 = KdsSearchbar.d;
                function0.invoke();
                break;
            case 8:
                int i9 = KdsSearchbar.d;
                function0.invoke();
                break;
            case 9:
                int i10 = KdsSearchbar.d;
                function0.invoke();
                break;
            default:
                function0.invoke();
                break;
        }
    }
}
