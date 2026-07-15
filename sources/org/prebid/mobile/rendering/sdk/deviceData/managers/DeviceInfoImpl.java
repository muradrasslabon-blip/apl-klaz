package org.prebid.mobile.rendering.sdk.deviceData.managers;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.WindowManager;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.sdk.BaseManager;
import org.prebid.mobile.rendering.utils.helpers.Utils;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class DeviceInfoImpl extends BaseManager {
    public String b;
    public TelephonyManager c;
    public WindowManager d;
    public PackageManager e;

    public final int b() {
        Configuration configuration;
        if (a() == null || (configuration = a().getResources().getConfiguration()) == null) {
            return 0;
        }
        return configuration.orientation;
    }

    public final boolean c(String str) {
        return a() != null && a().checkCallingOrSelfPermission(str) == 0;
    }

    public final void d(String str) throws IOException {
        boolean z;
        String string;
        OutputStream fileOutputStream;
        String lastPathSegment;
        int iLastIndexOf;
        String str2 = this.b;
        String externalStorageState = Environment.getExternalStorageState();
        boolean z2 = true;
        if ("mounted".equals(externalStorageState)) {
            z = true;
        } else if ("mounted_ro".equals(externalStorageState)) {
            z = false;
        } else {
            z = false;
            z2 = false;
        }
        if (!z2 || !z) {
            LogUtil.c(str2, "storePicture: Failed. External storage is not available");
            return;
        }
        String strSubstring = "";
        if (Utils.f(str)) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(str.getBytes());
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(String.format("%02x", Byte.valueOf(b)));
                }
                string = sb.toString();
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
                string = "";
            }
        } else {
            string = "";
        }
        if (str != null && (lastPathSegment = Uri.parse(str).getLastPathSegment()) != null && (iLastIndexOf = lastPathSegment.lastIndexOf(".")) != -1) {
            strSubstring = lastPathSegment.substring(iLastIndexOf);
        }
        if (!TextUtils.isEmpty(strSubstring)) {
            string = string.concat(strSubstring);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Context contextA = a();
            fileOutputStream = null;
            if (contextA == null) {
                LogUtil.e(3, str2, "getOutPutStreamForQ: Failed. Context is null");
            } else {
                ContentResolver contentResolver = contextA.getContentResolver();
                ContentValues contentValues = new ContentValues();
                contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
                contentValues.put("_display_name", string);
                Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.getContentUri("external"), contentValues);
                if (uriInsert == null) {
                    LogUtil.e(3, str2, "Could not save content uri");
                } else {
                    fileOutputStream = contentResolver.openOutputStream(uriInsert);
                }
            }
        } else {
            File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
            externalStoragePublicDirectory.mkdirs();
            fileOutputStream = new FileOutputStream(new File(externalStoragePublicDirectory, string));
        }
        if (fileOutputStream == null) {
            LogUtil.c(str2, "Could not get Outputstream to write file to");
            return;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection())).getInputStream());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[UserVerificationMethods.USER_VERIFY_ALL];
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
        while (true) {
            try {
                int i = bufferedInputStream.read(bArr, 0, UserVerificationMethods.USER_VERIFY_ALL);
                if (i == -1) {
                    bufferedOutputStream.write(byteArrayOutputStream.toByteArray());
                    byteArrayOutputStream.close();
                    bufferedInputStream.close();
                    bufferedOutputStream.close();
                    return;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } finally {
                byteArrayOutputStream.close();
                bufferedInputStream.close();
                bufferedOutputStream.close();
            }
        }
    }
}
