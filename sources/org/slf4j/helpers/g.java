package org.slf4j.helpers;

import java.io.PrintStream;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g {
    public static final f a;
    public static final e b;

    static {
        f fVar;
        String[] strArr = {"System.out", "stdout", "sysout"};
        String property = System.getProperty("slf4j.internal.report.stream");
        if (property != null && !property.isEmpty()) {
            int i = 0;
            while (true) {
                if (i >= 3) {
                    fVar = f.Stderr;
                    break;
                } else {
                    if (strArr[i].equalsIgnoreCase(property)) {
                        fVar = f.Stdout;
                        break;
                    }
                    i++;
                }
            }
        } else {
            fVar = f.Stderr;
        }
        a = fVar;
        String property2 = System.getProperty("slf4j.internal.verbosity");
        b = (property2 == null || property2.isEmpty()) ? e.INFO : property2.equalsIgnoreCase("DEBUG") ? e.DEBUG : property2.equalsIgnoreCase("ERROR") ? e.ERROR : property2.equalsIgnoreCase("WARN") ? e.WARN : e.INFO;
    }

    public static final void a(String str) {
        c().println("SLF4J(E): ".concat(str));
    }

    public static final void b(String str, Throwable th) {
        c().println("SLF4J(E): ".concat(str));
        c().println("SLF4J(E): Reported exception:");
        th.printStackTrace(c());
    }

    public static PrintStream c() {
        return a.ordinal() != 1 ? System.err : System.out;
    }

    public static void d(String str) {
        if (e(e.INFO)) {
            c().println("SLF4J(I): ".concat(str));
        }
    }

    public static boolean e(e eVar) {
        return eVar.levelInt >= b.levelInt;
    }

    public static final void f(String str) {
        if (e(e.WARN)) {
            c().println("SLF4J(W): ".concat(str));
        }
    }
}
