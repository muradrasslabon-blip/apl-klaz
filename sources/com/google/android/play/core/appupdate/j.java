package com.google.android.play.core.appupdate;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public final Context a;

    public j(Context context) {
        this.a = context;
    }

    public static long a(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        long jA = 0;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                jA += a(file2);
            }
        }
        return jA;
    }
}
