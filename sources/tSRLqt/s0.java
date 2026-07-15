package tSRLqt;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public abstract class s0 {
    public static int a = 4835;

    static {
        j1.a("\f,4=\u0019/\u0018\u0017\u0006\u0004\u0019\u0015\u001f");
        j1.a("\f,4=\u0019/\u0018\u0017\u0006\u0004\u0019\u0015\u001e\u0001");
    }

    public static void a(Exception exc) {
        int i;
        try {
            if (g0.b().length() < 5000) {
                StringBuilder sb = new StringBuilder();
                sb.append(g0.b());
                sb.append(";");
                String stackTraceString = Log.getStackTraceString(exc);
                if (stackTraceString != null && stackTraceString.length() > 500) {
                    if ((a ^ 4835) != 0) {
                        while (true) {
                            i = a;
                            int i2 = i + 39;
                            if (i2 == 71) {
                                while (true) {
                                    a = ((a % 119) * 82) % 47;
                                }
                            } else if (i2 == 217) {
                                a = ((i ^ 4147) * 15) % 22;
                                break;
                            } else if (i2 == 318) {
                                break;
                            }
                        }
                        while (true) {
                            a = ((a + i) % 105) >> 16;
                        }
                    } else {
                        stackTraceString = stackTraceString.substring(0, 500);
                    }
                }
                sb.append(f.a(stackTraceString));
                String string = sb.toString();
                synchronized (g0.class) {
                    g0.a = string;
                }
            }
        } catch (Exception unused) {
        }
    }
}
