package androidx.datastore.preferences.protobuf;

import com.google.android.gms.auth.api.phone.IncomingCallRetriever;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT64' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class u1 {
    private static final /* synthetic */ u1[] $VALUES;
    public static final u1 BOOL;
    public static final u1 BYTES;
    public static final u1 DOUBLE;
    public static final u1 ENUM;
    public static final u1 FIXED32;
    public static final u1 FIXED64;
    public static final u1 FLOAT;
    public static final u1 GROUP;
    public static final u1 INT32;
    public static final u1 INT64;
    public static final u1 MESSAGE;
    public static final u1 SFIXED32;
    public static final u1 SFIXED64;
    public static final u1 SINT32;
    public static final u1 SINT64;
    public static final u1 STRING;
    public static final u1 UINT32;
    public static final u1 UINT64;
    private final v1 javaType;
    private final int wireType;

    static {
        u1 u1Var = new u1("DOUBLE", 0, v1.DOUBLE, 1);
        DOUBLE = u1Var;
        u1 u1Var2 = new u1("FLOAT", 1, v1.FLOAT, 5);
        FLOAT = u1Var2;
        v1 v1Var = v1.LONG;
        u1 u1Var3 = new u1("INT64", 2, v1Var, 0);
        INT64 = u1Var3;
        u1 u1Var4 = new u1("UINT64", 3, v1Var, 0);
        UINT64 = u1Var4;
        v1 v1Var2 = v1.INT;
        u1 u1Var5 = new u1("INT32", 4, v1Var2, 0);
        INT32 = u1Var5;
        u1 u1Var6 = new u1("FIXED64", 5, v1Var, 1);
        FIXED64 = u1Var6;
        u1 u1Var7 = new u1("FIXED32", 6, v1Var2, 5);
        FIXED32 = u1Var7;
        u1 u1Var8 = new u1("BOOL", 7, v1.BOOLEAN, 0);
        BOOL = u1Var8;
        q1 q1Var = new q1("STRING", 8, v1.STRING, 2);
        STRING = q1Var;
        v1 v1Var3 = v1.MESSAGE;
        r1 r1Var = new r1("GROUP", 9, v1Var3, 3);
        GROUP = r1Var;
        s1 s1Var = new s1(IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE, 10, v1Var3, 2);
        MESSAGE = s1Var;
        t1 t1Var = new t1("BYTES", 11, v1.BYTE_STRING, 2);
        BYTES = t1Var;
        u1 u1Var9 = new u1("UINT32", 12, v1Var2, 0);
        UINT32 = u1Var9;
        u1 u1Var10 = new u1("ENUM", 13, v1.ENUM, 0);
        ENUM = u1Var10;
        u1 u1Var11 = new u1("SFIXED32", 14, v1Var2, 5);
        SFIXED32 = u1Var11;
        u1 u1Var12 = new u1("SFIXED64", 15, v1Var, 1);
        SFIXED64 = u1Var12;
        u1 u1Var13 = new u1("SINT32", 16, v1Var2, 0);
        SINT32 = u1Var13;
        u1 u1Var14 = new u1("SINT64", 17, v1Var, 0);
        SINT64 = u1Var14;
        $VALUES = new u1[]{u1Var, u1Var2, u1Var3, u1Var4, u1Var5, u1Var6, u1Var7, u1Var8, q1Var, r1Var, s1Var, t1Var, u1Var9, u1Var10, u1Var11, u1Var12, u1Var13, u1Var14};
    }

    public u1(String str, int i, v1 v1Var, int i2) {
        this.javaType = v1Var;
        this.wireType = i2;
    }

    public static u1 valueOf(String str) {
        return (u1) Enum.valueOf(u1.class, str);
    }

    public static u1[] values() {
        return (u1[]) $VALUES.clone();
    }

    public final v1 a() {
        return this.javaType;
    }

    public final int b() {
        return this.wireType;
    }
}
