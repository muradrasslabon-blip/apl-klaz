package com.google.android.exoplayer2;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements com.google.android.exoplayer2.util.g, AccessibilityViewCommand {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public boolean e(View view) {
        ((SideSheetBehavior) this.b).w(this.a);
        return true;
    }

    @Override // com.google.android.exoplayer2.util.g
    public void invoke(Object obj) {
        ((s0) obj).q((e0) this.b, this.a);
    }
}
