package androidx.navigation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends o0 {
    public final Class s;

    public k0(Class cls) {
        super(cls, 0);
        if (cls.isEnum()) {
            this.s = cls;
        } else {
            UjDApXYJO.a.h(cls, " is not an Enum type.");
            throw null;
        }
    }

    @Override // androidx.navigation.o0, androidx.navigation.p0
    public final String b() {
        return this.s.getName();
    }

    @Override // androidx.navigation.o0
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Enum d(String str) {
        Object obj;
        str.getClass();
        Class cls = this.s;
        Object[] enumConstants = cls.getEnumConstants();
        enumConstants.getClass();
        int length = enumConstants.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i];
            if (kotlin.text.w.s(((Enum) obj).name(), str, true)) {
                break;
            }
            i++;
        }
        Enum r3 = (Enum) obj;
        if (r3 != null) {
            return r3;
        }
        StringBuilder sbG = androidx.camera.camera2.adapter.b0.g("Enum value ", str, " not found for type ");
        sbG.append(cls.getName());
        sbG.append('.');
        throw new IllegalArgumentException(sbG.toString());
    }
}
