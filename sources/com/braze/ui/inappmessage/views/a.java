package com.braze.ui.inappmessage.views;

import android.os.Handler;
import android.os.Looper;
import com.braze.ui.support.ViewUtils;
import com.braze.ui.support.WebViewUtilsKt;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.maps.android.compose.h;
import java.lang.annotation.Annotation;
import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.k0;
import kotlinx.serialization.d;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ a(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return InAppMessageHtmlBaseView._get_messageWebView_$lambda$1();
            case 1:
                return InAppMessageHtmlBaseView._get_messageWebView_$lambda$3();
            case 2:
                return InAppMessageHtmlBaseView._get_messageWebView_$lambda$4();
            case 3:
                return InAppMessageHtmlBaseView.setWebViewContent$lambda$7();
            case 4:
                return InAppMessageHtmlBaseView.finishWebViewDisplay$lambda$5();
            case 5:
                return InAppMessageHtmlBaseView$messageWebView$6.onCreateWindow$lambda$1();
            case 6:
                return InAppMessageHtmlBaseView$messageWebView$6.onCreateWindow$lambda$2();
            case 7:
                return InAppMessageImageView.clipCanvasToPath$lambda$0();
            case 8:
                return InAppMessageImageView.clipCanvasToPath$lambda$1();
            case 9:
                return InAppMessageImmersiveBaseView.setupDirectionalNavigation$lambda$0();
            case 10:
                return InAppMessageImmersiveBaseView.setLargerCloseButtonClickArea$lambda$7();
            case 11:
                return InAppMessageModalView.resetMessageMargins$lambda$1$lambda$0();
            case 12:
                return InAppMessageSlideupView.applyWindowInsets$lambda$2();
            case 13:
                return ViewUtils.setFocusableInTouchModeAndRequestFocus$lambda$3();
            case 14:
                return ViewUtils.removeViewFromParent$lambda$0();
            case 15:
                return ViewUtils.removeViewFromParent$lambda$2();
            case 16:
                return ViewUtils.isCurrentOrientationValid$lambda$5();
            case 17:
                return ViewUtils.isCurrentOrientationValid$lambda$6();
            case 18:
                return WebViewUtilsKt.setWebViewSettings$lambda$0();
            case 19:
                return new Handler(Looper.getMainLooper());
            case 20:
                return new h(new CameraPosition(new LatLng(0.0d, 0.0d), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED));
            case 21:
                return new GoogleMapOptions();
            case 22:
                return new d(k0.a(kotlinx.collections.immutable.b.class), new Annotation[0]);
            case 23:
                return new d(k0.a(kotlinx.collections.immutable.c.class), new Annotation[0]);
            case 24:
                return new d(k0.a(kotlinx.collections.immutable.b.class), new Annotation[0]);
            case 25:
                return new d(k0.a(kotlinx.collections.immutable.c.class), new Annotation[0]);
            case 26:
                return new d(k0.a(kotlinx.collections.immutable.c.class), new Annotation[0]);
            case 27:
                return new com.mikepenz.aboutlibraries.util.a();
            case 28:
                int i = com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.d.h;
                return c0.a;
            default:
                return "Android-2.1.0";
        }
    }
}
