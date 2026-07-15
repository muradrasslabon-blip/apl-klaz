package tSRLqt;

import com.google.android.gms.common.ConnectionResult;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class l {
    public static int h = 2258;
    public static int i = 9300;
    public static final l j = new l();
    public static ExecutorService k = Executors.newFixedThreadPool(2);
    public volatile boolean a = false;
    public volatile boolean b = false;
    public volatile boolean c = false;
    public volatile boolean d = false;
    public final int e;
    public final int f;
    public final int g;

    public l() {
        Random random = new Random();
        int iK = androidx.camera.camera2.adapter.b0.k(random.nextInt(50) + 1, 20, (random.nextInt(100) + 1) * 30, 5000);
        this.e = (6790 - iK) + iK;
        Random random2 = new Random();
        int iK2 = androidx.camera.camera2.adapter.b0.k(random2.nextInt(50) + 1, 25, (random2.nextInt(100) + 1) * 40, 5500);
        this.f = (7810 - iK2) + iK2;
        Random random3 = new Random();
        int iK3 = androidx.camera.camera2.adapter.b0.k(random3.nextInt(50) + 1, 20, (random3.nextInt(100) + 1) * 35, 5700);
        this.g = (8200 - iK3) + iK3;
        j1.a("\u0010//!\u0005,\u0011\r\u001b");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(tSRLqt.l r5, java.lang.String r6) {
        /*
            r5.getClass()
            r5 = 4
            r0 = 0
            r1 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            java.lang.Process r1 = r2.exec(r6)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            java.util.concurrent.ExecutorService r6 = java.util.concurrent.Executors.newSingleThreadExecutor()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            androidx.camera.core.impl.utils.executor.b r2 = new androidx.camera.core.impl.utils.executor.b     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            r2.<init>(r1, r5)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            java.util.concurrent.Future r6 = r6.submit(r2)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            r3 = 2
            java.lang.Object r6 = r6.get(r3, r2)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            int r6 = r6.intValue()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            if (r6 != 0) goto L62
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            java.io.InputStream r3 = r1.getInputStream()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            java.lang.String r2 = r6.readLine()     // Catch: java.lang.Throwable -> L4d
            if (r2 == 0) goto L4f
            java.lang.String r3 = "@yz"
            java.lang.String r3 = tSRLqt.j1.a(r3)     // Catch: java.lang.Throwable -> L4d
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Throwable -> L4d
            if (r2 == 0) goto L4f
            r2 = 1
            goto L50
        L4d:
            r2 = move-exception
            goto L59
        L4f:
            r2 = r0
        L50:
            r6.close()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            r1.destroy()
            return r2
        L57:
            r5 = move-exception
            goto L69
        L59:
            r6.close()     // Catch: java.lang.Throwable -> L5d
            goto L61
        L5d:
            r6 = move-exception
            r2.addSuppressed(r6)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
        L61:
            throw r2     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
        L62:
            r1.destroy()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L6f
            r1.destroy()
            return r0
        L69:
            if (r1 == 0) goto L6e
            r1.destroy()
        L6e:
            throw r5
        L6f:
            if (r1 == 0) goto L95
            r1.destroy()
            int r6 = tSRLqt.l.h
            r1 = 2257(0x8d1, float:3.163E-42)
            if (r6 > r1) goto L95
        L7a:
            int r6 = tSRLqt.l.h
            int r1 = r6 + 117
            r2 = 26
            if (r1 == r2) goto L8c
            r2 = 92
            if (r1 == r2) goto L87
            goto L7a
        L87:
            int r6 = r6 + r6
            int r6 = r6 % r5
            tSRLqt.l.h = r6
            goto L95
        L8c:
            int r5 = tSRLqt.l.h
            r5 = r5 ^ 1296(0x510, float:1.816E-42)
            int r5 = r5 % 19
            tSRLqt.l.h = r5
            goto L8c
        L95:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tSRLqt.l.a(tSRLqt.l, java.lang.String):boolean");
    }

    public static void b(l lVar) {
        lVar.getClass();
        try {
            k.shutdown();
            try {
                if (!k.awaitTermination(5L, TimeUnit.SECONDS)) {
                    k.shutdownNow();
                }
            } catch (InterruptedException unused) {
                k.shutdownNow();
            }
        } catch (Exception unused2) {
        }
    }

    public static boolean d(int i2, String str) throws Throwable {
        Socket socket;
        OutputStream outputStream;
        BufferedReader bufferedReader = null;
        try {
            socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(str, i2), ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
                socket.setSoTimeout(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
                outputStream = socket.getOutputStream();
                try {
                    outputStream.write(("GET /status HTTP/1.1\r\nHost: " + str + ":" + i2 + "\r\nConnection: close\r\n\r\n").getBytes());
                    outputStream.flush();
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    boolean z = false;
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                try {
                                    break;
                                } catch (IOException unused) {
                                }
                            } else if (!line.isEmpty()) {
                                z = true;
                            }
                        } catch (Exception unused2) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException unused4) {
                                }
                            }
                            if (socket != null) {
                                try {
                                    if (!socket.isClosed()) {
                                        socket.close();
                                    }
                                } catch (IOException unused5) {
                                }
                            }
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused6) {
                                }
                            }
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException unused7) {
                                }
                            }
                            if (socket == null) {
                                throw th;
                            }
                            try {
                                if (socket.isClosed()) {
                                    throw th;
                                }
                                socket.close();
                                throw th;
                            } catch (IOException unused8) {
                                throw th;
                            }
                        }
                    }
                    bufferedReader2.close();
                    try {
                        outputStream.close();
                    } catch (IOException unused9) {
                    }
                    try {
                        if (!socket.isClosed()) {
                            socket.close();
                        }
                    } catch (IOException unused10) {
                    }
                    return z;
                } catch (Exception unused11) {
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception unused12) {
                outputStream = null;
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
            }
        } catch (Exception unused13) {
            socket = null;
            outputStream = null;
        } catch (Throwable th4) {
            th = th4;
            socket = null;
            outputStream = null;
        }
    }

    public final String c() {
        int i2;
        Random random = new Random();
        int iNextInt = random.nextInt(1000) + 1;
        int iNextInt2 = random.nextInt(6) + 1;
        int iNextInt3 = random.nextInt(7) + 1;
        int iNextInt4 = random.nextInt(8) + 1;
        int iNextInt5 = random.nextInt(4) + 1;
        int i3 = iNextInt * 7;
        if (!this.a) {
            iNextInt2 = 0;
        } else if ((i ^ 9300) != 0) {
            do {
                i2 = i;
            } while (i2 + 26 != 98);
            while (true) {
                i = (i + i2) % 72;
            }
        }
        int i4 = i3 + iNextInt2;
        int i5 = iNextInt * 8;
        if (!this.b) {
            iNextInt3 = 0;
        }
        int i6 = i5 + iNextInt3;
        int i7 = iNextInt * 9;
        if (!this.c) {
            iNextInt4 = 0;
        }
        int i8 = i7 + iNextInt4;
        int i9 = iNextInt * 5;
        if (!this.d) {
            iNextInt5 = 0;
        }
        int i10 = i9 + iNextInt5;
        int i11 = i6 ^ i4;
        int i12 = i8 ^ i11;
        StringBuilder sb = new StringBuilder();
        sb.append(i4);
        sb.append(",");
        sb.append(i11);
        sb.append(",");
        sb.append(i12);
        return com.adyen.checkout.components.core.internal.data.model.i.c(i10 ^ i12, ",", sb);
    }
}
