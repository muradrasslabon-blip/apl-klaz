package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a1 {
    public static final z0 a;
    public static final z0 b;

    static {
        z0 z0Var = null;
        try {
            z0Var = (z0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = z0Var;
        b = new z0();
    }
}
