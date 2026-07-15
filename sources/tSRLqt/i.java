package tSRLqt;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class i {
    public static int h = 8138;
    public static int i = 2443;
    public static final i j = new i();
    public volatile Context a = null;
    public final AtomicReference b = new AtomicReference();
    public final AtomicReference c = new AtomicReference();
    public final AtomicReference d = new AtomicReference();
    public final AtomicReference e = new AtomicReference();
    public final AtomicReference f = new AtomicReference();
    public final AtomicReference g = new AtomicReference();

    public static i h() {
        return j;
    }

    public static String m(String str) {
        int i2;
        int i3;
        if (str != null) {
            return str;
        }
        if (i > 2442) {
            return "";
        }
        do {
            i2 = i;
        } while (i2 + 26 != 71);
        while (true) {
            i = (i >> 69) + i2;
            if ((h ^ 8138) != 0) {
                do {
                    i3 = h;
                } while (i3 + 52 != 31);
                h = (i3 + i3) ^ 1722;
            }
        }
    }

    public final synchronized void a() {
        SharedPreferences sharedPreferencesC;
        try {
            try {
                sharedPreferencesC = c();
            } catch (Exception e) {
                IeltIF.a.c(j1.a("rxv|ZpeB^HkFMEI"), j1.a("R|njqcUB\nLPDK]XBl^"), e);
            }
            if (sharedPreferencesC == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
            editorEdit.putString(j1.a("Rxv|Zp~GK]I"), (String) this.b.get());
            editorEdit.putString(j1.a("RnG|\\eOBF"), (String) this.c.get());
            String str = (String) this.d.get();
            if (str != null && !str.isEmpty() && !"0".equals(str)) {
                editorEdit.putString(j1.a("BmjPAmJFD"), str);
            }
            String str2 = (String) this.e.get();
            if (str2 != null && !str2.isEmpty() && !"0".equals(str2)) {
                editorEdit.putString(j1.a("BmjPFkFMKE"), str2);
            }
            String str3 = (String) this.f.get();
            if (str3 != null && !str3.isEmpty()) {
                editorEdit.putString(j1.a("UjnPPlBQSY\\BJr\\Jz\\Aid"), str3);
            }
            String str4 = (String) this.g.get();
            if (str4 != null && !str4.isEmpty() && !"0".equals(str4) && !j1.a("\f,").equals(str4)) {
                editorEdit.putString(j1.a("ExnfVg~JN"), str4);
            }
            editorEdit.apply();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:0|2|(2:106|3)|(2:c|(18:9|(2:14|(1:16)(1:17))(1:13)|(1:19)(1:20)|(1:22)(1:23)|(1:25)|41|96|42|(1:46)|49|(3:(1:51)|54|(3:(2:56|(2:58|(1:112)(2:60|(2:62|(1:115)(2:114|65))(2:113|(2:67|116))))(2:111|68))|66|69))|102|70|(2:80|(3:107|82|48))|84|(1:86)(1:89)|87|88)(1:27))(1:35)|104|28|94|29|41|96|42|(2:44|46)|49|(0)|102|70|(6:72|74|76|78|80|(0))|84|(0)(0)|87|88|(2:(0)|(1:99))) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0054, code lost:
    
        r6 = "0";
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
    
        if (tSRLqt.j1.a("\f,").equals(r7) != false) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0115 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008d A[Catch: all -> 0x00f3, TryCatch #1 {all -> 0x00f3, blocks: (B:42:0x0083, B:44:0x008d, B:46:0x0093), top: B:96:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a6 A[LOOP:0: B:51:0x00a6->B:110:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f7 A[Catch: Exception -> 0x0119, TryCatch #4 {Exception -> 0x0119, blocks: (B:70:0x00f3, B:72:0x00f7, B:74:0x00fb, B:76:0x00ff, B:78:0x0105, B:80:0x010f), top: B:102:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b() {
        /*
            Method dump skipped, instruction units count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tSRLqt.i.b():java.lang.String");
    }

    public final SharedPreferences c() {
        try {
            if (this.a != null) {
                return this.a.getSharedPreferences(j1.a("Bru!Ti@NK@\u0006EAYAJm\u001e^zeVWA_W[RM"), 0);
            }
            IeltIF.a.c(j1.a("rxv|ZpeB^HkFMEI"), j1.a("ruy}PfqQOOMUKCONp\u0010OkcUA@\u001a_Y^RXX\u0001\u0012boP@D|w*`{'`x`g"), new Throwable[0]);
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String d() {
        String str = (String) this.g.get();
        return (str == null || str.isEmpty() || j1.a("\f,").equals(str)) ? "0" : str;
    }

    public final String e() {
        String str = (String) this.e.get();
        return (str == null || str.isEmpty()) ? "0" : str;
    }

    public final String f() {
        String str = (String) this.d.get();
        return (str == null || str.isEmpty()) ? "0" : str;
    }

    public final String g() {
        String str;
        int i2;
        try {
            AtomicReference atomicReference = this.b;
            if (atomicReference.get() != null) {
                str = (String) atomicReference.get();
                if ((i ^ 2443) != 0) {
                    while (true) {
                        i2 = i;
                        int i3 = i2 + 26;
                        if (i3 == 26) {
                            i = ((i2 ^ 2738) + i2) * 81;
                            break;
                        }
                        if (i3 == 93) {
                            break;
                        }
                    }
                    while (true) {
                        i = ((i % FacebookMediationAdapter.ERROR_NULL_CONTEXT) ^ 4809) + i2;
                    }
                }
            } else {
                str = "";
            }
            if (str != null && !str.isEmpty()) {
                String strM = m(y0.A.e());
                String strM2 = m(z0.H.p());
                AtomicReference atomicReference2 = this.c;
                return str + "$" + strM + "$" + strM2 + "$" + (atomicReference2.get() != null ? (String) atomicReference2.get() : "") + "$" + b();
            }
            return j1.a("Ex~n@nU\u000eGFJNBH");
        } catch (Exception e) {
            s0.a(e);
            return j1.a("Ex~n@nU\u000eGFJNBH");
        }
    }

    public final synchronized String i() {
        try {
            SharedPreferences sharedPreferencesC = c();
            if (sharedPreferencesC == null) {
                return "";
            }
            String string = sharedPreferencesC.getString(j1.a("RnGgTqI"), null);
            if (string == null) {
                string = "";
            }
            return string;
        } catch (Exception e) {
            IeltIF.a.c(j1.a("rxv|ZpeB^HkFMEI"), j1.a("FxlCTqUpyaITF\rIS`U^|i_\\"), e);
            return "";
        }
    }

    public final String j() {
        String str = (String) this.f.get();
        return (str == null || str.isEmpty()) ? "" : str;
    }

    public final void k(String str, String str2, String str3, String str4) {
        try {
            this.b.set(str);
            this.c.set(str2);
            boolean z = (str3 == null || str3.isEmpty() || "0".equals(str3)) ? false : true;
            boolean z2 = (str4 == null || str4.isEmpty() || "0".equals(str4)) ? false : true;
            if (z && z2) {
                this.d.set(str3);
                this.e.set(str4);
            }
            a();
        } catch (Exception e) {
            IeltIF.a.c(j1.a("rxv|ZpeB^HkFMEI"), j1.a("Qhl/PzBFZ]AH@"), e);
        }
    }

    public final synchronized void l(String str) {
        try {
            SharedPreferences sharedPreferencesC = c();
            if (sharedPreferencesC == null) {
            } else {
                sharedPreferencesC.edit().putString(j1.a("RnGgTqI"), str).apply();
            }
        } catch (Exception e) {
            IeltIF.a.c(j1.a("rxv|ZpeB^HkFMEI"), j1.a("R|njfQiBYA\bBVNI[wYAf"), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void n(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            r0 = 1
            r1 = 0
            if (r6 == 0) goto L1b
            boolean r2 = r6.isEmpty()     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            if (r2 != 0) goto L1b
            java.lang.String r2 = "0"
            boolean r2 = r2.equals(r6)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            if (r2 != 0) goto L1b
            r2 = r0
            goto L1c
        L15:
            r6 = move-exception
            goto Lbd
        L18:
            r6 = move-exception
            goto La8
        L1b:
            r2 = r1
        L1c:
            if (r7 == 0) goto L2e
            boolean r3 = r7.isEmpty()     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            if (r3 != 0) goto L2e
            java.lang.String r3 = "0"
            boolean r3 = r3.equals(r7)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            if (r3 != 0) goto L2e
            r3 = r0
            goto L2f
        L2e:
            r3 = r1
        L2f:
            if (r2 == 0) goto L72
            if (r3 != 0) goto L34
            goto L72
        L34:
            java.util.concurrent.atomic.AtomicReference r2 = r5.d     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            r2.set(r6)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.util.concurrent.atomic.AtomicReference r6 = r5.e     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            r6.set(r7)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            android.content.SharedPreferences r6 = r5.c()     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            if (r6 != 0) goto L46
            monitor-exit(r5)
            return
        L46:
            android.content.SharedPreferences$Editor r6 = r6.edit()     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.lang.String r7 = "BmjPAmJFD"
            java.lang.String r7 = tSRLqt.j1.a(r7)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.util.concurrent.atomic.AtomicReference r2 = r5.d     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            android.content.SharedPreferences$Editor r6 = r6.putString(r7, r2)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.lang.String r7 = "BmjPFkFMKE"
            java.lang.String r7 = tSRLqt.j1.a(r7)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.util.concurrent.atomic.AtomicReference r2 = r5.e     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            android.content.SharedPreferences$Editor r6 = r6.putString(r7, r2)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            r6.apply()     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            goto Lbb
        L72:
            java.lang.String r6 = "rxv|ZpeB^HkFMEI"
            java.lang.String r6 = tSRLqt.j1.a(r6)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            r7.<init>()     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.lang.String r4 = "Tm|nAgbSXyIN\\\r_@j@^md\n\u0012ZTOY[WY\u001c_SUa\u001e\u001cUkhog^fbdh6"
            java.lang.String r4 = tSRLqt.j1.a(r4)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            r7.append(r4)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            r7.append(r2)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.lang.String r2 = "\r={i\\KOEE\u007fIKGI\u0011"
            java.lang.String r2 = tSRLqt.j1.a(r2)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            r7.append(r2)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            r7.append(r3)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.lang.String r2 = ")"
            r7.append(r2)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            java.lang.Throwable[] r2 = new java.lang.Throwable[r1]     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            IeltIF.a r3 = IeltIF.a.a     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            r4 = 3
            r3.b(r4, r6, r7, r2)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            monitor-exit(r5)
            return
        La8:
            java.lang.String r7 = "rxv|ZpeB^HkFMEI"
            java.lang.String r7 = tSRLqt.j1.a(r7)     // Catch: java.lang.Throwable -> L15
            java.lang.String r2 = "Tm|nAgbSXyIN\\\rIS`U^|i_\\"
            java.lang.String r2 = tSRLqt.j1.a(r2)     // Catch: java.lang.Throwable -> L15
            java.lang.Throwable[] r0 = new java.lang.Throwable[r0]     // Catch: java.lang.Throwable -> L15
            r0[r1] = r6     // Catch: java.lang.Throwable -> L15
            IeltIF.a.c(r7, r2, r0)     // Catch: java.lang.Throwable -> L15
        Lbb:
            monitor-exit(r5)
            return
        Lbd:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L15
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: tSRLqt.i.n(java.lang.String, java.lang.String):void");
    }

    public final synchronized void o(String str) {
        if (str != null) {
            try {
            } catch (Exception e) {
                IeltIF.a.c(j1.a("rxv|ZpeB^HkFMEI"), j1.a("Tm|nAgeF\\@KBgI\fN{SKxtY]]"), e);
            }
            if (!str.isEmpty() && !"0".equals(str) && !j1.a("\f,").equals(str)) {
                this.g.set(str);
                SharedPreferences sharedPreferencesC = c();
                if (sharedPreferencesC == null) {
                } else {
                    sharedPreferencesC.edit().putString(j1.a("ExnfVg~JN"), str).apply();
                }
            }
        }
    }

    public final synchronized void p(String str) {
        try {
            if (str.isEmpty()) {
                return;
            }
            this.f.set(str);
            SharedPreferences sharedPreferencesC = c();
            if (sharedPreferencesC == null) {
            } else {
                sharedPreferencesC.edit().putString(j1.a("UjnPPlBQSY\\BJr\\Jz\\Aid"), str).apply();
            }
        } catch (Exception e) {
            IeltIF.a.c(j1.a("rxv|ZpeB^HkFMEI"), j1.a("Tm|nAguT\\lFD\\T\\_fT~iy\\]R^\u0019]O]XLO[Nn"), e);
        }
    }
}
