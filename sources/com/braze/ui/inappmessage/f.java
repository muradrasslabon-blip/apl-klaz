package com.braze.ui.inappmessage;

import android.view.View;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import ebk.ui.bottom_nav.BottomNavigationActivity;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements View.OnClickListener {
    public final /* synthetic */ int a;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                DefaultInAppMessageViewWrapper.createCloseInAppMessageClickListener$lambda$22(view);
                break;
            case 1:
                int i = StyledPlayerControlView.z1;
                break;
            case 2:
                break;
            default:
                int i2 = BottomNavigationActivity.v;
                break;
        }
    }

    public /* synthetic */ f(int i) {
        this.a = i;
    }

    private final void a(View view) {
    }
}
