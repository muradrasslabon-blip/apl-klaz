package ebk.ui.payment.promotion.model;

import com.ebay.kleinanzeigen.R;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final a Companion;
    public static final b HERMES_Q1_2025 = new b("HERMES_Q1_2025", 0, "hermesQ12025", R.raw.ka_anim_hermes_q1_2025, "hermes_q1_2025");
    public static final b XMAS_NEW_USER_ANIMATION = new b("XMAS_NEW_USER_ANIMATION", 1, "XmasNewUserAnimation", R.raw.ka_anim_xmas_animation, "xmas_promotion_animation");
    private final String animationName;
    private final int animationRawResId;
    private final String imageAssetsFolderName;

    private static final /* synthetic */ b[] $values() {
        return new b[]{HERMES_Q1_2025, XMAS_NEW_USER_ANIMATION};
    }

    static {
        b[] bVarArr$values = $values();
        $VALUES = bVarArr$values;
        $ENTRIES = g0.d(bVarArr$values);
        Companion = new a();
    }

    private b(String str, int i, String str2, int i2, String str3) {
        this.animationName = str2;
        this.animationRawResId = i2;
        this.imageAssetsFolderName = str3;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final String getAnimationName() {
        return this.animationName;
    }

    public final int getAnimationRawResId() {
        return this.animationRawResId;
    }

    public final String getImageAssetsFolderName() {
        return this.imageAssetsFolderName;
    }
}
