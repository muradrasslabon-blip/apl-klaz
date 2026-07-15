package com.google.gson;

import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d0 {
    private static final /* synthetic */ d0[] $VALUES;
    public static final d0 BIG_DECIMAL;
    public static final d0 DOUBLE;
    public static final d0 LAZILY_PARSED_NUMBER;
    public static final d0 LONG_OR_DOUBLE;

    static {
        d0 d0Var = new d0() { // from class: com.google.gson.z
            @Override // com.google.gson.d0
            public final Number a(com.google.gson.stream.a aVar) {
                return Double.valueOf(aVar.J());
            }
        };
        DOUBLE = d0Var;
        d0 d0Var2 = new d0() { // from class: com.google.gson.a0
            @Override // com.google.gson.d0
            public final Number a(com.google.gson.stream.a aVar) {
                return new com.google.gson.internal.i(aVar.X());
            }
        };
        LAZILY_PARSED_NUMBER = d0Var2;
        d0 d0Var3 = new d0() { // from class: com.google.gson.b0
            public static Double b(String str, com.google.gson.stream.a aVar) throws MalformedJsonException {
                try {
                    Double dValueOf = Double.valueOf(str);
                    if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                        if (!(aVar.b == y.LENIENT)) {
                            throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + aVar.y());
                        }
                    }
                    return dValueOf;
                } catch (NumberFormatException e) {
                    StringBuilder sbG = androidx.camera.camera2.adapter.b0.g("Cannot parse ", str, "; at path ");
                    sbG.append(aVar.y());
                    throw new JsonParseException(sbG.toString(), e);
                }
            }

            @Override // com.google.gson.d0
            public final Number a(com.google.gson.stream.a aVar) throws IOException {
                String strX = aVar.X();
                if (strX.indexOf(46) >= 0) {
                    return b(strX, aVar);
                }
                try {
                    return Long.valueOf(Long.parseLong(strX));
                } catch (NumberFormatException unused) {
                    return b(strX, aVar);
                }
            }
        };
        LONG_OR_DOUBLE = d0Var3;
        d0 d0Var4 = new d0() { // from class: com.google.gson.c0
            @Override // com.google.gson.d0
            public final Number a(com.google.gson.stream.a aVar) throws IOException {
                String strX = aVar.X();
                try {
                    return com.google.gson.internal.g.j(strX);
                } catch (NumberFormatException e) {
                    StringBuilder sbG = androidx.camera.camera2.adapter.b0.g("Cannot parse ", strX, "; at path ");
                    sbG.append(aVar.y());
                    throw new JsonParseException(sbG.toString(), e);
                }
            }
        };
        BIG_DECIMAL = d0Var4;
        $VALUES = new d0[]{d0Var, d0Var2, d0Var3, d0Var4};
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) $VALUES.clone();
    }

    public abstract Number a(com.google.gson.stream.a aVar);
}
