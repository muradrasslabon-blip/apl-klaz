package org.prebid.mobile;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class NativeImage {
    public final int a;
    public final String b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Type {
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type CUSTOM;
        public static final Type ICON;
        public static final Type MAIN_IMAGE;

        static {
            Type type = new Type("ICON", 0);
            ICON = type;
            Type type2 = new Type("MAIN_IMAGE", 1);
            MAIN_IMAGE = type2;
            Type type3 = new Type("CUSTOM", 2);
            CUSTOM = type3;
            $VALUES = new Type[]{type, type2, type3};
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public NativeImage(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            NativeImage nativeImage = (NativeImage) obj;
            if (this.a == nativeImage.a && this.b.equals(nativeImage.b)) {
                return true;
            }
        }
        return false;
    }
}
