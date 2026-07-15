package com.cyberfend.cyfsecurity;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import tSRLqt.j1;

/* JADX INFO: loaded from: classes3.dex */
public class CYFWebViewInitProvider extends ContentProvider {
    public static String a = j1.a("bD^XP`wJO^aIGY|YlFGleB");
    public static String b = j1.a("g|qcPf\u0001WE\tDHOI\fEbDG~e\u0010^ZXKYEG\u0007\u001c");
    public static String c = j1.a("@vybTkCBZ");
    public static String d = j1.a("de{jEvHLD\tAI\u000eZIIuYK\u007f Y\\ZN\u0019");

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return "";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|(4:24|2|28|3)|12|26|13|(2:17|(1:19))|23|(2:(0)|(1:25))) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        IeltIF.a.c(com.cyberfend.cyfsecurity.CYFWebViewInitProvider.a, com.cyberfend.cyfsecurity.CYFWebViewInitProvider.d + r4.getLocalizedMessage(), new java.lang.Throwable[0]);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041 A[Catch: Exception -> 0x0059, TryCatch #1 {Exception -> 0x0059, blocks: (B:13:0x003b, B:15:0x0041, B:17:0x0047, B:19:0x0055), top: B:26:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055 A[Catch: Exception -> 0x0059, TRY_LEAVE, TryCatch #1 {Exception -> 0x0059, blocks: (B:13:0x003b, B:15:0x0041, B:17:0x0047, B:19:0x0055), top: B:26:0x003b }] */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onCreate() {
        /*
            r4 = this;
            java.lang.String r0 = com.cyberfend.cyfsecurity.CYFWebViewInitProvider.c     // Catch: java.lang.Exception -> L1a java.lang.UnsatisfiedLinkError -> L1c
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Exception -> L1a java.lang.UnsatisfiedLinkError -> L1c
            com.cyberfend.cyfsecurity.SensorDataBuilder r0 = com.cyberfend.cyfsecurity.SensorDataBuilder.a     // Catch: java.lang.Exception -> L1a java.lang.UnsatisfiedLinkError -> L1c
            java.lang.Thread r1 = new java.lang.Thread     // Catch: java.lang.Exception -> L15 java.lang.UnsatisfiedLinkError -> L1c
            com.cyberfend.cyfsecurity.u r2 = new com.cyberfend.cyfsecurity.u     // Catch: java.lang.Exception -> L15 java.lang.UnsatisfiedLinkError -> L1c
            r2.<init>(r0)     // Catch: java.lang.Exception -> L15 java.lang.UnsatisfiedLinkError -> L1c
            r1.<init>(r2)     // Catch: java.lang.Exception -> L15 java.lang.UnsatisfiedLinkError -> L1c
            r1.start()     // Catch: java.lang.Exception -> L15 java.lang.UnsatisfiedLinkError -> L1c
            goto L3a
        L15:
            r0 = move-exception
            tSRLqt.s0.a(r0)     // Catch: java.lang.Exception -> L1a java.lang.UnsatisfiedLinkError -> L1c
            goto L3a
        L1a:
            r0 = move-exception
            goto L1d
        L1c:
            r0 = move-exception
        L1d:
            r1 = 1
            com.cyberfend.cyfsecurity.SensorDataBuilder.b = r1
            java.lang.String r1 = com.cyberfend.cyfsecurity.CYFWebViewInitProvider.a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = com.cyberfend.cyfsecurity.CYFWebViewInitProvider.b
            r2.append(r3)
            java.lang.String r3 = r0.getMessage()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.e(r1, r2, r0)
        L3a:
            r0 = 0
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L59
            r2 = 28
            if (r1 < r2) goto L76
            android.content.Context r4 = r4.getContext()     // Catch: java.lang.Exception -> L59
            if (r4 == 0) goto L76
            java.lang.String r1 = android.app.Application.getProcessName()     // Catch: java.lang.Exception -> L59
            java.lang.String r4 = r4.getPackageName()     // Catch: java.lang.Exception -> L59
            boolean r4 = r4.equals(r1)     // Catch: java.lang.Exception -> L59
            if (r4 != 0) goto L76
            android.webkit.WebView.setDataDirectorySuffix(r1)     // Catch: java.lang.Exception -> L59
            goto L76
        L59:
            r4 = move-exception
            java.lang.String r1 = com.cyberfend.cyfsecurity.CYFWebViewInitProvider.a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = com.cyberfend.cyfsecurity.CYFWebViewInitProvider.d
            r2.append(r3)
            java.lang.String r4 = r4.getLocalizedMessage()
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            java.lang.Throwable[] r2 = new java.lang.Throwable[r0]
            IeltIF.a.c(r1, r4, r2)
        L76:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cyberfend.cyfsecurity.CYFWebViewInitProvider.onCreate():boolean");
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
