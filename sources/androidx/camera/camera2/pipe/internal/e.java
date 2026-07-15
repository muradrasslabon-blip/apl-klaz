package androidx.camera.camera2.pipe.internal;

import com.surveymonkey.surveymonkeyandroidsdk.utils.SMConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e CAMERA;
    public static final e SCOPE;
    public static final e THREAD;

    static {
        e eVar = new e(SMConstants.CAMERA, 0);
        CAMERA = eVar;
        e eVar2 = new e("SCOPE", 1);
        SCOPE = eVar2;
        e eVar3 = new e("THREAD", 2);
        THREAD = eVar3;
        e[] eVarArr = {eVar, eVar2, eVar3};
        $VALUES = eVarArr;
        $ENTRIES = new kotlin.enums.b(eVarArr);
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
