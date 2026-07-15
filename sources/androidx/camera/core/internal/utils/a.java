package androidx.camera.core.internal.utils;

import android.util.Size;
import com.amazon.device.ads.DtbConstants;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Size a = new Size(0, 0);
    public static final Size b = new Size(DtbConstants.DEFAULT_PLAYER_WIDTH, 240);
    public static final Size c = new Size(640, DtbConstants.DEFAULT_PLAYER_HEIGHT);
    public static final Size d = new Size(720, DtbConstants.DEFAULT_PLAYER_HEIGHT);
    public static final Size e = new Size(1280, 720);
    public static final Size f = new Size(1920, 1080);
    public static final Size g = new Size(1920, 1440);

    static {
        new Size(2560, 1440);
        new Size(3840, 2160);
    }

    public static int a(Size size) {
        return size.getHeight() * size.getWidth();
    }
}
