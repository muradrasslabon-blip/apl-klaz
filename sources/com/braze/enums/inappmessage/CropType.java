package com.braze.enums.inappmessage;

import io.ktor.http.g0;
import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class CropType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CropType[] $VALUES;
    public static final CropType FIT_CENTER = new CropType("FIT_CENTER", 0);
    public static final CropType CENTER_CROP = new CropType("CENTER_CROP", 1);

    private static final /* synthetic */ CropType[] $values() {
        return new CropType[]{FIT_CENTER, CENTER_CROP};
    }

    static {
        CropType[] cropTypeArr$values = $values();
        $VALUES = cropTypeArr$values;
        $ENTRIES = g0.d(cropTypeArr$values);
    }

    private CropType(String str, int i) {
    }

    public static CropType valueOf(String str) {
        return (CropType) Enum.valueOf(CropType.class, str);
    }

    public static CropType[] values() {
        return (CropType[]) $VALUES.clone();
    }
}
