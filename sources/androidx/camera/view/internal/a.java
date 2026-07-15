package androidx.camera.view.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final /* synthetic */ a[] $VALUES;
    public static final a PREVIEW_VIEW;
    public static final a SCREEN_FLASH_VIEW;

    static {
        a aVar = new a("PREVIEW_VIEW", 0);
        PREVIEW_VIEW = aVar;
        a aVar2 = new a("SCREEN_FLASH_VIEW", 1);
        SCREEN_FLASH_VIEW = aVar2;
        $VALUES = new a[]{aVar, aVar2};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
