package de.kleinanzeigen.imagepicker.utils.permission;

import android.os.Build;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static final String[] a;

    static {
        int i = Build.VERSION.SDK_INT;
        a = i >= 34 ? new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"} : i >= 33 ? new String[]{"android.permission.READ_MEDIA_IMAGES"} : i >= 29 ? new String[]{"android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
    }

    public static boolean a(Set set) {
        set.getClass();
        int i = Build.VERSION.SDK_INT;
        return i >= 33 ? set.contains("android.permission.READ_MEDIA_IMAGES") : i >= 29 ? set.contains("android.permission.READ_EXTERNAL_STORAGE") : set.contains("android.permission.WRITE_EXTERNAL_STORAGE");
    }
}
