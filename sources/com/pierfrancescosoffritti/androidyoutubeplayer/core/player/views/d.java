package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views;

import android.content.Context;
import android.net.ConnectivityManager;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.u;
import com.adyen.checkout.sessions.core.internal.p;
import com.braze.l1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends SixteenByNineFrameLayout {
    public static final /* synthetic */ int h = 0;
    public final f a;
    public final p b;
    public final com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.d c;
    public boolean d;
    public Function0 e;
    public final LinkedHashSet f;
    public boolean g;

    public d(Context context, com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.b bVar) {
        super(context, null, 0);
        f fVar = new f(context, bVar);
        this.a = fVar;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        p pVar = new p(applicationContext, 22);
        this.b = pVar;
        com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.d dVar = new com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.d();
        this.c = dVar;
        this.e = new com.braze.ui.inappmessage.views.a(28);
        this.f = new LinkedHashSet();
        this.g = true;
        addView(fVar, new FrameLayout.LayoutParams(-1, -1));
        g gVar = fVar.c;
        gVar.a(dVar);
        gVar.a(new b(this, 0));
        gVar.a(new b(this, 1));
        ((ArrayList) pVar.b).add(new c(this));
    }

    public final void a(com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.a aVar, boolean z, u uVar, String str) throws JSONException, IOException {
        if (this.d) {
            l1.a("This YouTubePlayerView has already been initialized.");
            return;
        }
        if (z) {
            p pVar = this.b;
            Context context = (Context) pVar.a;
            com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.b bVar = new com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.b(pVar);
            pVar.c = bVar;
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            ((ConnectivityManager) systemService).registerDefaultNetworkCallback(bVar);
        }
        androidx.camera.camera2.adapter.f fVar = new androidx.camera.camera2.adapter.f(this, uVar, str, aVar, 10);
        this.e = fVar;
        if (z) {
            return;
        }
        fVar.invoke();
    }

    public final boolean getCanPlay$core_release() {
        return this.g;
    }

    public final f getWebViewYouTubePlayer$core_release() {
        return this.a;
    }

    public final void setCustomPlayerUi(View view) {
        view.getClass();
        removeViews(1, getChildCount() - 1);
        addView(view);
    }

    public final void setYouTubePlayerReady$core_release(boolean z) {
        this.d = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        this(context, a.a);
        context.getClass();
    }
}
