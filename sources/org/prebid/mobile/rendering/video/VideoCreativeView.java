package org.prebid.mobile.rendering.video;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.RelativeLayout;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.api.data.AdFormat;
import org.prebid.mobile.configuration.AdUnitConfiguration;
import org.prebid.mobile.rendering.models.ViewPool;
import org.prebid.mobile.rendering.utils.url.UrlHandler;
import org.prebid.mobile.rendering.utils.url.action.BrowserAction;
import org.prebid.mobile.rendering.utils.url.action.DeepLinkAction;
import org.prebid.mobile.rendering.utils.url.action.DeepLinkPlusAction;
import org.prebid.mobile.rendering.views.VolumeControlView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class VideoCreativeView extends RelativeLayout {
    public static final /* synthetic */ int k = 0;
    public final VideoCreative a;
    public View b;
    public final ExoPlayerView c;
    public VolumeControlView d;
    public AdUnitConfiguration e;
    public String f;
    public boolean g;
    public int h;
    public boolean i;
    public boolean j;

    public VideoCreativeView(Context context, VideoCreative videoCreative, AdUnitConfiguration adUnitConfiguration) {
        super(context);
        this.i = true;
        this.j = false;
        this.e = adUnitConfiguration;
        this.a = videoCreative;
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        ExoPlayerView exoPlayerView = (ExoPlayerView) ViewPool.a().b(getContext(), videoCreative, AdFormat.VAST, null);
        this.c = exoPlayerView;
        exoPlayerView.setAdUnitConfiguration(this.e);
        addView(this.c);
    }

    public final void a() {
        if (this.g) {
            LogUtil.e(3, "VideoCreativeView", "handleCallToActionClick: Skipping. Url handle in progress");
            return;
        }
        this.g = true;
        UrlHandler.Builder builder = new UrlHandler.Builder();
        builder.a.add(new DeepLinkPlusAction());
        builder.a.add(new DeepLinkAction());
        builder.a.add(new BrowserAction(this.h));
        new UrlHandler(builder.a, new UrlHandler.UrlHandlerResultListener() { // from class: org.prebid.mobile.rendering.video.VideoCreativeView.1
            @Override // org.prebid.mobile.rendering.utils.url.UrlHandler.UrlHandlerResultListener
            public final void a() {
                VideoCreativeView.this.g = false;
            }

            @Override // org.prebid.mobile.rendering.utils.url.UrlHandler.UrlHandlerResultListener
            public final void b(String str) {
                VideoCreativeView.this.g = false;
                int i = VideoCreativeView.k;
                LogUtil.e(3, "VideoCreativeView", "Failed to handleUrl: " + str + ". Handling fallback");
            }
        }).b(getContext(), this.f, null);
        this.a.w(VideoAdEvent$Event.AD_CLICK);
    }

    public String getCallToActionUrl() {
        return this.f;
    }

    public VideoPlayerView getVideoPlayerView() {
        return this.c;
    }

    public float getVolume() {
        return this.c.getVolume();
    }

    public VolumeControlView getVolumeControlView() {
        return this.d;
    }

    public void setAdUnitConfiguration(AdUnitConfiguration adUnitConfiguration) {
        this.e = adUnitConfiguration;
    }

    public void setBroadcastId(int i) {
        this.h = i;
    }

    public void setCallToActionUrl(String str) {
        this.f = str;
    }

    public void setStartIsMutedProperty(boolean z) {
        if (this.i) {
            this.i = false;
            ExoPlayerView exoPlayerView = this.c;
            if (z) {
                this.j = true;
                exoPlayerView.setVolume(BitmapDescriptorFactory.HUE_RED);
                VolumeControlView volumeControlView = this.d;
                if (volumeControlView != null) {
                    volumeControlView.setImageResource(2131231371);
                    return;
                }
                return;
            }
            this.j = false;
            exoPlayerView.setVolume(1.0f);
            VolumeControlView.VolumeState volumeState = VolumeControlView.VolumeState.UN_MUTED;
            VolumeControlView volumeControlView2 = this.d;
            if (volumeControlView2 != null) {
                if (volumeState == VolumeControlView.VolumeState.MUTED) {
                    volumeControlView2.setImageResource(2131231371);
                } else {
                    volumeControlView2.setImageResource(2131231372);
                }
            }
        }
    }

    public void setVastVideoDuration(long j) {
        this.c.setVastVideoDuration(j);
    }

    public void setVideoUri(Uri uri) {
        if (uri == null) {
            LogUtil.c("VideoCreativeView", "setVideoUri: Failed. Provided uri is null.");
        } else {
            this.c.setVideoUri(uri);
        }
    }
}
