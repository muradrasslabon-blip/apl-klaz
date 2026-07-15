package tSRLqt;

import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 implements Observer {
    public static final Locale i = Locale.US;
    public int b;
    public int c;
    public Future f;
    public final DecimalFormat h;
    public long a = 0;
    public long d = 0;
    public final ArrayList e = new ArrayList();
    public final AtomicBoolean g = new AtomicBoolean(false);

    public n0() {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(i);
        this.h = decimalFormat;
        decimalFormat.applyPattern("#");
    }

    public final Pair a() throws Throwable {
        AtomicBoolean atomicBoolean;
        String str;
        AtomicBoolean atomicBoolean2;
        StringBuilder sb;
        float f;
        float f2;
        long j;
        long j2;
        double d;
        double d2;
        ArrayList arrayList;
        long j3;
        long j4;
        String str2 = "urml]O@MKNMU";
        DecimalFormat decimalFormat = this.h;
        ArrayList<c1> arrayList2 = this.e;
        if (arrayList2.isEmpty()) {
            return new Pair("", 0L);
        }
        AtomicBoolean atomicBoolean3 = this.g;
        if (!atomicBoolean3.compareAndSet(false, true)) {
            return null;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j5 = 0;
            for (c1 c1Var : arrayList2) {
                try {
                    try {
                        sb = new StringBuilder();
                        int i2 = c1Var.a;
                        try {
                            f = c1Var.c;
                            str = str2;
                            try {
                                f2 = c1Var.d;
                                j = jUptimeMillis;
                                j2 = c1Var.f;
                                sb.append(i2);
                            } catch (Exception e) {
                                e = e;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str = str2;
                        }
                        try {
                            sb.append(",");
                            sb.append(j2);
                            sb.append(",");
                            d = f2;
                            sb.append(decimalFormat.format(d));
                            sb.append(",");
                            d2 = f;
                            sb.append(decimalFormat.format(d2));
                            sb.append(",");
                            sb.append(c1Var.b);
                            sb.append(j1.a("\r,4"));
                            sb.append(c1Var.e);
                            sb.append(j1.a("\r0)#"));
                            arrayList = arrayList2;
                            atomicBoolean2 = atomicBoolean3;
                        } catch (Exception e3) {
                            e = e3;
                            atomicBoolean2 = atomicBoolean3;
                            atomicBoolean = atomicBoolean2;
                            try {
                                IeltIF.a.e(j1.a(str), j1.a("de{jEvHLD\tAI\u000eJI_wY@o D]FYQ\u0018RHXROA"), e);
                                s0.a(e);
                                atomicBoolean.set(false);
                                return new Pair("", 0L);
                            } catch (Throwable th) {
                                th = th;
                                atomicBoolean.set(false);
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        atomicBoolean2 = atomicBoolean3;
                        atomicBoolean = atomicBoolean2;
                        atomicBoolean.set(false);
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    str = str2;
                }
                try {
                    sb.append(c1Var.g);
                    sb.append(",");
                    sb.append(c1Var.h);
                    sb.append(",");
                    sb.append(c1Var.i);
                    sb.append(";");
                    sb2.append(sb.toString());
                    long j6 = j2 + ((long) c1Var.a);
                    String str3 = decimalFormat.format(d);
                    String str4 = f.a;
                    try {
                        j3 = Long.parseLong(str3);
                    } catch (NumberFormatException unused) {
                        j3 = 0;
                    }
                    long j7 = j6 + j3;
                    try {
                        j4 = Long.parseLong(decimalFormat.format(d2));
                    } catch (NumberFormatException unused2) {
                        j4 = 0;
                    }
                    j5 = j7 + j4 + j5;
                    arrayList2 = arrayList;
                    str2 = str;
                    jUptimeMillis = j;
                    atomicBoolean3 = atomicBoolean2;
                } catch (Exception e5) {
                    e = e5;
                    atomicBoolean = atomicBoolean2;
                    IeltIF.a.e(j1.a(str), j1.a("de{jEvHLD\tAI\u000eJI_wY@o D]FYQ\u0018RHXROA"), e);
                    s0.a(e);
                    atomicBoolean.set(false);
                    return new Pair("", 0L);
                } catch (Throwable th3) {
                    th = th3;
                    atomicBoolean = atomicBoolean2;
                    atomicBoolean.set(false);
                    throw th;
                }
            }
            str = str2;
            ArrayList arrayList3 = arrayList2;
            atomicBoolean2 = atomicBoolean3;
            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            IeltIF.a.d(j1.a(str), j1.a("urml]\"dUOG\\\u0007mBYEw\n\u000e") + arrayList3.size() + j1.a("\u00015u`Cg\u001b\u0003") + this.b + j1.a("\r=m\u007fQmVM\u0010\t") + this.c + ")", new Throwable[0]);
            String strA = j1.a(str);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(j1.a("urml]\"rgiHDD\u0003yEFf\n\u000e"));
            sb3.append(jUptimeMillis2);
            sb3.append(j1.a("Ln"));
            IeltIF.a.d(strA, sb3.toString(), new Throwable[0]);
            Pair pair = new Pair(sb2.toString(), Long.valueOf(j5));
            atomicBoolean2.set(false);
            return pair;
        } catch (Exception e6) {
            e = e6;
            str = str2;
            atomicBoolean = atomicBoolean3;
        } catch (Throwable th4) {
            th = th4;
            atomicBoolean = atomicBoolean3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf A[Catch: all -> 0x000d, DONT_GENERATE, PHI: r0
      0x00bf: PHI (r0v11 android.util.Pair) = 
      (r0v10 android.util.Pair)
      (r0v12 android.util.Pair)
      (r0v12 android.util.Pair)
      (r0v12 android.util.Pair)
      (r0v12 android.util.Pair)
      (r0v13 android.util.Pair)
     binds: [B:17:0x005e, B:19:0x0064, B:21:0x0068, B:28:0x0076, B:29:0x009b, B:23:0x0070] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0006, B:18:0x0060, B:20:0x0066, B:22:0x006a, B:28:0x0076, B:29:0x009b, B:30:0x00bf, B:14:0x0014, B:15:0x0039), top: B:34:0x0001, inners: #5, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair b() {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.concurrent.Future r0 = r6.f     // Catch: java.lang.Throwable -> Ld
            r1 = 0
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> Ld java.util.concurrent.ExecutionException -> L10 java.lang.InterruptedException -> L12
            android.util.Pair r0 = (android.util.Pair) r0     // Catch: java.lang.Throwable -> Ld java.util.concurrent.ExecutionException -> L10 java.lang.InterruptedException -> L12
            goto L5e
        Ld:
            r0 = move-exception
            goto Lc1
        L10:
            r0 = move-exception
            goto L14
        L12:
            r0 = move-exception
            goto L39
        L14:
            java.lang.String r2 = "urml]O@MKNMU"
            java.lang.String r2 = tSRLqt.j1.a(r2)     // Catch: java.lang.Throwable -> Ld
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld
            r3.<init>()     // Catch: java.lang.Throwable -> Ld
            java.lang.String r4 = "g|qcPf\u0001WE\tOBZ\rXDvSF(dQFR\u0000\u0019"
            java.lang.String r4 = tSRLqt.j1.a(r4)     // Catch: java.lang.Throwable -> Ld
            r3.append(r4)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> Ld
            r3.append(r0)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> Ld
            java.lang.Throwable[] r3 = new java.lang.Throwable[r1]     // Catch: java.lang.Throwable -> Ld
            IeltIF.a.e(r2, r0, r3)     // Catch: java.lang.Throwable -> Ld
            goto L5d
        L39:
            java.lang.String r2 = "urml]O@MKNMU"
            java.lang.String r2 = tSRLqt.j1.a(r2)     // Catch: java.lang.Throwable -> Ld
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld
            r3.<init>()     // Catch: java.lang.Throwable -> Ld
            java.lang.String r4 = "g|qcPf\u0001WE\tOBZ\rXDvSF(dQFR\u0000\u0019"
            java.lang.String r4 = tSRLqt.j1.a(r4)     // Catch: java.lang.Throwable -> Ld
            r3.append(r4)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> Ld
            r3.append(r0)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> Ld
            java.lang.Throwable[] r3 = new java.lang.Throwable[r1]     // Catch: java.lang.Throwable -> Ld
            IeltIF.a.e(r2, r0, r3)     // Catch: java.lang.Throwable -> Ld
        L5d:
            r0 = 0
        L5e:
            if (r0 != 0) goto Lbf
            android.util.Pair r0 = r6.a()     // Catch: java.lang.Throwable -> Ld
            if (r0 != 0) goto Lbf
            java.util.concurrent.Future r2 = r6.f     // Catch: java.lang.Throwable -> Ld
            if (r2 == 0) goto Lbf
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> Ld java.util.concurrent.ExecutionException -> L72 java.lang.InterruptedException -> L74
            android.util.Pair r2 = (android.util.Pair) r2     // Catch: java.lang.Throwable -> Ld java.util.concurrent.ExecutionException -> L72 java.lang.InterruptedException -> L74
            r0 = r2
            goto Lbf
        L72:
            r2 = move-exception
            goto L76
        L74:
            r2 = move-exception
            goto L9b
        L76:
            java.lang.String r3 = "urml]O@MKNMU"
            java.lang.String r3 = tSRLqt.j1.a(r3)     // Catch: java.lang.Throwable -> Ld
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld
            r4.<init>()     // Catch: java.lang.Throwable -> Ld
            java.lang.String r5 = "g|qcPf\u0001WE\tOBZ\rXDvSF(dQFR\u0000\u0019"
            java.lang.String r5 = tSRLqt.j1.a(r5)     // Catch: java.lang.Throwable -> Ld
            r4.append(r5)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> Ld
            r4.append(r2)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> Ld
            java.lang.Throwable[] r1 = new java.lang.Throwable[r1]     // Catch: java.lang.Throwable -> Ld
            IeltIF.a.e(r3, r2, r1)     // Catch: java.lang.Throwable -> Ld
            goto Lbf
        L9b:
            java.lang.String r3 = "urml]O@MKNMU"
            java.lang.String r3 = tSRLqt.j1.a(r3)     // Catch: java.lang.Throwable -> Ld
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld
            r4.<init>()     // Catch: java.lang.Throwable -> Ld
            java.lang.String r5 = "g|qcPf\u0001WE\tOBZ\rXDvSF(dQFR\u0000\u0019"
            java.lang.String r5 = tSRLqt.j1.a(r5)     // Catch: java.lang.Throwable -> Ld
            r4.append(r5)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> Ld
            r4.append(r2)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> Ld
            java.lang.Throwable[] r1 = new java.lang.Throwable[r1]     // Catch: java.lang.Throwable -> Ld
            IeltIF.a.e(r3, r2, r1)     // Catch: java.lang.Throwable -> Ld
        Lbf:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Ld
            return r0
        Lc1:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Ld
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tSRLqt.n0.b():android.util.Pair");
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        char c;
        MotionEvent motionEvent;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        int i5;
        if (obj != null) {
            int i6 = 1;
            try {
            } catch (Exception e) {
                e = e;
            }
            if (!this.g.get() && (obj instanceof t0)) {
                this.d++;
                t0 t0Var = (t0) obj;
                int i7 = t0Var.c;
                MotionEvent motionEvent2 = t0Var.a;
                int pointerCount = motionEvent2.getPointerCount();
                int i8 = 50;
                if (i7 != 1 || this.b >= 50) {
                    if (i7 == 1) {
                        return;
                    }
                    if (this.c >= 50) {
                        return;
                    }
                    c = 0;
                    String strA = j1.a("urml]O@MKNMU");
                    String strA2 = j1.a("de{jEvHLD\tAI\u000e]^D`U]{i^U\u0013NVMTV\u001dYMWOt");
                    Throwable[] thArr = new Throwable[1];
                    thArr[c] = e;
                    IeltIF.a.e(strA, strA2, thArr);
                    s0.a(e);
                    return;
                }
                ArrayList arrayList2 = this.e;
                if (i7 == 1) {
                    int i9 = 0;
                    while (i9 < pointerCount) {
                        try {
                            if (this.b < i8) {
                                c = 0;
                                try {
                                    i2 = i6;
                                    i3 = i7;
                                    try {
                                        i5 = i9;
                                        pointerCount = pointerCount;
                                        arrayList = arrayList2;
                                        i4 = 50;
                                        arrayList.add(new c1(t0Var.b, motionEvent2.getEventTime() - this.a, pointerCount, motionEvent2.getY(i9), motionEvent2.getX(i9), motionEvent2.getToolType(i9), motionEvent2.getDeviceId(), motionEvent2.getSource(), motionEvent2.getSize()));
                                        this.b++;
                                    } catch (Exception e2) {
                                        e = e2;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                }
                            } else {
                                i2 = i6;
                                i3 = i7;
                                i4 = i8;
                                arrayList = arrayList2;
                                i5 = i9;
                            }
                            i9 = i5 + 1;
                            arrayList2 = arrayList;
                            i8 = i4;
                            i6 = i2;
                            i7 = i3;
                        } catch (Exception e4) {
                            e = e4;
                            c = 0;
                        }
                    }
                }
                int i10 = i6;
                ArrayList arrayList3 = arrayList2;
                c = 0;
                if (i7 != i10) {
                    motionEvent = motionEvent2;
                    arrayList3.add(new c1(t0Var.b, motionEvent2.getEventTime() - this.a, pointerCount, motionEvent2.getY(), motionEvent2.getX(), motionEvent2.getToolType(motionEvent2.getActionIndex()), motionEvent2.getDeviceId(), motionEvent2.getSource(), motionEvent.getSize()));
                    this.c++;
                } else {
                    motionEvent = motionEvent2;
                }
                if (this.b >= 50 && this.c >= 50) {
                    try {
                        Future future = this.f;
                        if (future == null || future.isCancelled() || this.f.isDone()) {
                            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
                            this.f = executorServiceNewFixedThreadPool.submit(new androidx.camera.core.impl.utils.executor.b(this, 7));
                            executorServiceNewFixedThreadPool.shutdown();
                        }
                    } catch (Exception e5) {
                        s0.a(e5);
                    }
                }
                this.a = motionEvent.getEventTime();
            }
        }
    }
}
