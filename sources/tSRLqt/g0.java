package tSRLqt;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g0 {
    public static volatile String a = "";
    public static volatile String b = j1.a("Ex~n@nU|ZLZAA_AJmSK");

    public static synchronized String a() {
        return b;
    }

    public static synchronized String b() {
        return a;
    }

    public static synchronized void c() {
        IeltIF.a.d(j1.a("bD^JCgOWxL[RBY"), j1.a("sxkjAvHMM\t^FBXIX"), new Throwable[0]);
        b = j1.a("Ex~n@nU|ZLZAA_AJmSK");
        a = "";
    }
}
