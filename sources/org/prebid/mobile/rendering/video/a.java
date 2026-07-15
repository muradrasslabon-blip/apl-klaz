package org.prebid.mobile.rendering.video;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ VideoCreativeView b;

    public /* synthetic */ a(VideoCreativeView videoCreativeView, int i) {
        this.a = i;
        this.b = videoCreativeView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.a;
        VideoCreativeView videoCreativeView = this.b;
        switch (i) {
            case 0:
                int i2 = VideoCreativeView.k;
                videoCreativeView.a();
                break;
            default:
                int i3 = VideoCreativeView.k;
                videoCreativeView.a();
                break;
        }
    }
}
