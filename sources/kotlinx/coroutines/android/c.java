package kotlinx.coroutines.android;

import android.os.Message;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.c0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.selects.f;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.mraid.handler.FetchPropertiesHandler;
import org.prebid.mobile.rendering.video.AdViewProgressUpdateTask;
import org.prebid.mobile.rendering.video.ExoPlayerView;
import org.prebid.mobile.rendering.video.VideoCreative;
import org.prebid.mobile.rendering.video.VideoCreativeView;
import org.prebid.mobile.rendering.video.VideoPlayerView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((l) obj2).F((d) obj);
                break;
            case 1:
                ((f) obj2).k((kotlinx.coroutines.selects.b) obj, c0.a);
                break;
            case 2:
                Message message = (Message) obj;
                FetchPropertiesHandler.FetchPropertyCallback fetchPropertyCallback = ((FetchPropertiesHandler) obj2).a;
                try {
                    fetchPropertyCallback.a(message.getData().getString(AppMeasurementSdk.ConditionalUserProperty.VALUE));
                } catch (Exception e) {
                    fetchPropertyCallback.b(e);
                    return;
                }
                break;
            default:
                AdViewProgressUpdateTask adViewProgressUpdateTask = (AdViewProgressUpdateTask) obj2;
                VideoCreativeView videoCreativeView = (VideoCreativeView) obj;
                Integer num = adViewProgressUpdateTask.m;
                long j = adViewProgressUpdateTask.c;
                try {
                    VideoPlayerView videoPlayerView = videoCreativeView.getVideoPlayerView();
                    if (videoPlayerView != null) {
                        long currentPosition = videoPlayerView.getCurrentPosition();
                        long j2 = adViewProgressUpdateTask.i;
                        if (j2 != -1 && currentPosition >= j2) {
                            LogUtil.e(3, VideoCreativeView.class.getName(), "VAST duration reached, video interrupted. VAST duration:" + adViewProgressUpdateTask.i + " ms, Video duration: " + j + " ms");
                            ExoPlayerView exoPlayerView = (ExoPlayerView) videoPlayerView;
                            exoPlayerView.n();
                            ((VideoCreative) exoPlayerView.B).u();
                        }
                        if (num != null && currentPosition >= num.intValue()) {
                            LogUtil.a("Auto close time reached. Auto close time: " + num + " ms");
                            ExoPlayerView exoPlayerView2 = (ExoPlayerView) videoPlayerView;
                            exoPlayerView2.n();
                            ((VideoCreative) exoPlayerView2.B).u();
                        }
                        if (currentPosition == 0 && adViewProgressUpdateTask.a > 0) {
                            adViewProgressUpdateTask.a = j;
                        } else {
                            adViewProgressUpdateTask.a = currentPosition;
                        }
                    }
                } catch (Exception e2) {
                    org.bouncycastle.pqc.crypto.util.a.g("AdViewProgressUpdateTask", new StringBuilder("Getting currentPosition from VideoCreativeView  failed: "), e2);
                }
                break;
        }
    }
}
