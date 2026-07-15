package androidx.camera.core.impl;

import android.util.Size;
import com.amazon.device.ads.DtbConstants;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ o2[] $VALUES;
    public static final o2 MAXIMUM;
    public static final o2 MAXIMUM_16_9;
    public static final o2 MAXIMUM_4_3;
    public static final o2 NOT_SUPPORT;
    public static final o2 PREVIEW;
    public static final o2 RECORD;
    public static final o2 S1080P_16_9;
    public static final o2 S1080P_4_3;
    public static final o2 S1440P_16_9;
    public static final o2 S1440P_4_3;
    public static final o2 S720P_16_9;
    public static final o2 UHD;
    public static final o2 ULTRA_MAXIMUM;
    public static final o2 VGA;
    public static final o2 X_VGA;
    private final int id;
    private final Size relatedFixedSize;

    static {
        o2 o2Var = new o2("VGA", 0, 0, new Size(640, DtbConstants.DEFAULT_PLAYER_HEIGHT));
        VGA = o2Var;
        o2 o2Var2 = new o2("X_VGA", 1, 1, new Size(UserVerificationMethods.USER_VERIFY_ALL, 768));
        X_VGA = o2Var2;
        o2 o2Var3 = new o2("S720P_16_9", 2, 2, new Size(1280, 720));
        S720P_16_9 = o2Var3;
        o2 o2Var4 = new o2("PREVIEW", 3, 3, null);
        PREVIEW = o2Var4;
        o2 o2Var5 = new o2("S1080P_4_3", 4, 4, new Size(1440, 1080));
        S1080P_4_3 = o2Var5;
        o2 o2Var6 = new o2("S1080P_16_9", 5, 5, new Size(1920, 1080));
        S1080P_16_9 = o2Var6;
        o2 o2Var7 = new o2("S1440P_4_3", 6, 6, new Size(1920, 1440));
        S1440P_4_3 = o2Var7;
        o2 o2Var8 = new o2("S1440P_16_9", 7, 7, new Size(2560, 1440));
        S1440P_16_9 = o2Var8;
        o2 o2Var9 = new o2("UHD", 8, 8, new Size(3840, 2160));
        UHD = o2Var9;
        o2 o2Var10 = new o2("RECORD", 9, 9, null);
        RECORD = o2Var10;
        o2 o2Var11 = new o2("MAXIMUM", 10, 10, null);
        MAXIMUM = o2Var11;
        o2 o2Var12 = new o2("MAXIMUM_4_3", 11, 11, null);
        MAXIMUM_4_3 = o2Var12;
        o2 o2Var13 = new o2("MAXIMUM_16_9", 12, 12, null);
        MAXIMUM_16_9 = o2Var13;
        o2 o2Var14 = new o2("ULTRA_MAXIMUM", 13, 13, null);
        ULTRA_MAXIMUM = o2Var14;
        o2 o2Var15 = new o2("NOT_SUPPORT", 14, 14, null);
        NOT_SUPPORT = o2Var15;
        o2[] o2VarArr = {o2Var, o2Var2, o2Var3, o2Var4, o2Var5, o2Var6, o2Var7, o2Var8, o2Var9, o2Var10, o2Var11, o2Var12, o2Var13, o2Var14, o2Var15};
        $VALUES = o2VarArr;
        $ENTRIES = new kotlin.enums.b(o2VarArr);
    }

    public o2(String str, int i, int i2, Size size) {
        this.id = i2;
        this.relatedFixedSize = size;
    }

    public static o2 valueOf(String str) {
        return (o2) Enum.valueOf(o2.class, str);
    }

    public static o2[] values() {
        return (o2[]) $VALUES.clone();
    }

    public final int a() {
        return this.id;
    }

    public final Size b() {
        return this.relatedFixedSize;
    }
}
