package org.prebid.mobile;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class NativeData {
    public final int a;
    public final String b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Type {
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type CALL_TO_ACTION;
        public static final Type CUSTOM;
        public static final Type DESCRIPTION;
        public static final Type RATING;
        public static final Type SPONSORED_BY;

        static {
            Type type = new Type("SPONSORED_BY", 0);
            SPONSORED_BY = type;
            Type type2 = new Type("DESCRIPTION", 1);
            DESCRIPTION = type2;
            Type type3 = new Type("CALL_TO_ACTION", 2);
            CALL_TO_ACTION = type3;
            Type type4 = new Type("RATING", 3);
            RATING = type4;
            Type type5 = new Type("CUSTOM", 4);
            CUSTOM = type5;
            $VALUES = new Type[]{type, type2, type3, type4, type5};
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public NativeData(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final Type a() {
        int i = this.a;
        return i != 1 ? i != 2 ? i != 3 ? i != 12 ? Type.CUSTOM : Type.CALL_TO_ACTION : Type.RATING : Type.DESCRIPTION : Type.SPONSORED_BY;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            NativeData nativeData = (NativeData) obj;
            if (this.a == nativeData.a && this.b.equals(nativeData.b)) {
                return true;
            }
        }
        return false;
    }
}
