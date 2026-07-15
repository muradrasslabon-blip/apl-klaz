package com.braze.images;

import android.content.Context;
import androidx.camera.camera2.pipe.g1;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static File a(Context context, String str) {
        context.getClass();
        str.getClass();
        return new File(g1.q(context.getCacheDir().getPath(), File.separator, str));
    }
}
