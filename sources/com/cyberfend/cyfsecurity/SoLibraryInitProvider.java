package com.cyberfend.cyfsecurity;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import tSRLqt.j1;
import tSRLqt.s0;

/* JADX INFO: loaded from: classes3.dex */
public class SoLibraryInitProvider extends ContentProvider {
    public static String a = j1.a("g|qcPf\u0001WE\tDHOI\fEbDG~e\u0010^ZXKYEG\u0007\u001c");
    public static String b = j1.a("@vybTkCBZ");
    public static String c = j1.a("rrTfWp@QS`FNZ}^DuYJmr");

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

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        try {
            try {
                System.loadLibrary(b);
                try {
                    new Thread(new u(SensorDataBuilder.a)).start();
                } catch (Exception e) {
                    s0.a(e);
                }
            } catch (Exception e2) {
                e = e2;
                SensorDataBuilder.b = true;
                Log.e(c, a + e.getMessage(), e);
                return true;
            }
        } catch (UnsatisfiedLinkError e3) {
            e = e3;
            SensorDataBuilder.b = true;
            Log.e(c, a + e.getMessage(), e);
            return true;
        }
        return true;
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
