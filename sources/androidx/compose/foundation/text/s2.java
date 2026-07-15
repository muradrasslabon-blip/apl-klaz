package androidx.compose.foundation.text;

import android.R;
import android.content.res.Resources;
import android.os.Build;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ s2[] $VALUES;
    public static final s2 Autofill;
    public static final s2 Copy;
    public static final s2 Cut;
    public static final s2 Paste;
    public static final s2 SelectAll;
    private final int drawableId;
    private final Object key;
    private final int stringId;

    static {
        s2 s2Var = new s2(0, R.string.cut, R.attr.actionModeCutDrawable, androidx.compose.foundation.text.contextmenu.data.e.a, "Cut");
        Cut = s2Var;
        s2 s2Var2 = new s2(1, R.string.copy, R.attr.actionModeCopyDrawable, androidx.compose.foundation.text.contextmenu.data.e.b, "Copy");
        Copy = s2Var2;
        s2 s2Var3 = new s2(2, R.string.paste, R.attr.actionModePasteDrawable, androidx.compose.foundation.text.contextmenu.data.e.c, "Paste");
        Paste = s2Var3;
        s2 s2Var4 = new s2(3, R.string.selectAll, R.attr.actionModeSelectAllDrawable, androidx.compose.foundation.text.contextmenu.data.e.d, "SelectAll");
        SelectAll = s2Var4;
        s2 s2Var5 = new s2(4, Build.VERSION.SDK_INT <= 26 ? com.ebay.kleinanzeigen.R.string.androidx_compose_foundation_autofill : R.string.autofill, 0, androidx.compose.foundation.text.contextmenu.data.e.e, "Autofill");
        Autofill = s2Var5;
        s2[] s2VarArr = {s2Var, s2Var2, s2Var3, s2Var4, s2Var5};
        $VALUES = s2VarArr;
        $ENTRIES = new kotlin.enums.b(s2VarArr);
    }

    public s2(int i, int i2, int i3, Object obj, String str) {
        this.key = obj;
        this.stringId = i2;
        this.drawableId = i3;
    }

    public static s2 valueOf(String str) {
        return (s2) Enum.valueOf(s2.class, str);
    }

    public static s2[] values() {
        return (s2[]) $VALUES.clone();
    }

    public final int a() {
        return this.drawableId;
    }

    public final Object b() {
        return this.key;
    }

    public final int c() {
        return this.stringId;
    }

    public final String d(androidx.compose.runtime.r rVar) {
        return ((Resources) rVar.k(AndroidCompositionLocals_androidKt.c)).getString(this.stringId);
    }
}
