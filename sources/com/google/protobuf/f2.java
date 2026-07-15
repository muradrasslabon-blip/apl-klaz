package com.google.protobuf;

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
/* JADX INFO: loaded from: classes4.dex */
public class f2 {
    private static final /* synthetic */ f2[] $VALUES;
    public static final f2 BOOL;
    public static final f2 BYTES;
    public static final f2 DOUBLE;
    public static final f2 ENUM;
    public static final f2 FIXED32;
    public static final f2 FIXED64;
    public static final f2 FLOAT;
    public static final f2 GROUP;
    public static final f2 INT32;
    public static final f2 INT64;
    public static final f2 MESSAGE;
    public static final f2 SFIXED32;
    public static final f2 SFIXED64;
    public static final f2 SINT32;
    public static final f2 SINT64;
    public static final f2 STRING;
    public static final f2 UINT32;
    public static final f2 UINT64;
    private final g2 javaType;
    private final int wireType;

    static {
        f2 f2Var = new f2("DOUBLE", 0, g2.DOUBLE, 1);
        DOUBLE = f2Var;
        f2 f2Var2 = new f2("FLOAT", 1, g2.FLOAT, 5);
        FLOAT = f2Var2;
        g2 g2Var = g2.LONG;
        f2 f2Var3 = new f2("INT64", 2, g2Var, 0);
        INT64 = f2Var3;
        f2 f2Var4 = new f2("UINT64", 3, g2Var, 0);
        UINT64 = f2Var4;
        g2 g2Var2 = g2.INT;
        f2 f2Var5 = new f2("INT32", 4, g2Var2, 0);
        INT32 = f2Var5;
        f2 f2Var6 = new f2("FIXED64", 5, g2Var, 1);
        FIXED64 = f2Var6;
        f2 f2Var7 = new f2("FIXED32", 6, g2Var2, 5);
        FIXED32 = f2Var7;
        f2 f2Var8 = new f2("BOOL", 7, g2.BOOLEAN, 0);
        BOOL = f2Var8;
        b2 b2Var = new b2("STRING", 8, g2.STRING, 2);
        STRING = b2Var;
        g2 g2Var3 = g2.MESSAGE;
        c2 c2Var = new c2("GROUP", 9, g2Var3, 3);
        GROUP = c2Var;
        d2 d2Var = new d2(IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE, 10, g2Var3, 2);
        MESSAGE = d2Var;
        e2 e2Var = new e2("BYTES", 11, g2.BYTE_STRING, 2);
        BYTES = e2Var;
        f2 f2Var9 = new f2("UINT32", 12, g2Var2, 0);
        UINT32 = f2Var9;
        f2 f2Var10 = new f2("ENUM", 13, g2.ENUM, 0);
        ENUM = f2Var10;
        f2 f2Var11 = new f2("SFIXED32", 14, g2Var2, 5);
        SFIXED32 = f2Var11;
        f2 f2Var12 = new f2("SFIXED64", 15, g2Var, 1);
        SFIXED64 = f2Var12;
        f2 f2Var13 = new f2("SINT32", 16, g2Var2, 0);
        SINT32 = f2Var13;
        f2 f2Var14 = new f2("SINT64", 17, g2Var, 0);
        SINT64 = f2Var14;
        $VALUES = new f2[]{f2Var, f2Var2, f2Var3, f2Var4, f2Var5, f2Var6, f2Var7, f2Var8, b2Var, c2Var, d2Var, e2Var, f2Var9, f2Var10, f2Var11, f2Var12, f2Var13, f2Var14};
    }

    public f2(String str, int i, g2 g2Var, int i2) {
        this.javaType = g2Var;
        this.wireType = i2;
    }

    public static f2 valueOf(String str) {
        return (f2) Enum.valueOf(f2.class, str);
    }

    public static f2[] values() {
        return (f2[]) $VALUES.clone();
    }

    public final g2 a() {
        return this.javaType;
    }

    public final int b() {
        return this.wireType;
    }
}
