package com.surveymonkey.surveymonkeyandroidsdk.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import androidx.core.content.FileProvider;
import com.surveymonkey.surveymonkeyandroidsdk.R;
import java.io.File;
import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class ImageFetcher {
    private Uri imageUri;
    private String mImageFileName;
    private String mImageFilePath;

    public final Uri openCamera(Context context) {
        context.getClass();
        this.mImageFilePath = null;
        this.mImageFileName = null;
        String str = context.getApplicationInfo().packageName + context.getString(R.string.photo_path);
        if (new Intent("android.media.action.IMAGE_CAPTURE").resolveActivity(context.getPackageManager()) == null) {
            return null;
        }
        try {
            File fileCreateTempFile = File.createTempFile(String.valueOf(Calendar.getInstance().getTimeInMillis()), ".jpg", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
            this.mImageFileName = fileCreateTempFile.getName();
            this.mImageFilePath = fileCreateTempFile.getAbsolutePath();
            this.imageUri = FileProvider.d(context, str, fileCreateTempFile);
        } catch (IOException unused) {
            this.mImageFilePath = null;
            this.mImageFileName = null;
        }
        return this.imageUri;
    }
}
