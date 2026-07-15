package androidx.media3.muxer;

import androidx.media3.common.c;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class MuxerException extends Exception {
    static {
        HashSet hashSet = c.a;
        synchronized (c.class) {
            if (c.a.add("media3.muxer")) {
                c.b += ", media3.muxer";
            }
        }
    }
}
