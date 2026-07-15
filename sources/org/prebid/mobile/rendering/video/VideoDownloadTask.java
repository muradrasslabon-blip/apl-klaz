package org.prebid.mobile.rendering.video;

import android.content.Context;
import android.util.LruCache;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URLConnection;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.loading.FileDownloadTask;
import org.prebid.mobile.rendering.networking.BaseNetworkTask;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class VideoDownloadTask extends FileDownloadTask {
    public Context h;

    /* JADX WARN: Removed duplicated region for block: B:15:0x007f  */
    @Override // org.prebid.mobile.rendering.networking.BaseNetworkTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.prebid.mobile.rendering.networking.BaseNetworkTask.GetUrlResult f(org.prebid.mobile.rendering.networking.BaseNetworkTask.GetUrlParams r10) {
        /*
            r9 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Sending request to the URL: : "
            r0.<init>(r1)
            java.lang.String r1 = r10.a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 3
            java.lang.String r2 = "VideoDownloadTask"
            org.prebid.mobile.LogUtil.e(r1, r2, r0)
            org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult r0 = new org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult
            r0.<init>()
            r9.a = r0
            java.io.File r0 = r9.f
            java.lang.String r3 = r0.getPath()
            java.lang.String r4 = "/"
            int r4 = r3.lastIndexOf(r4)
            r5 = -1
            if (r4 == r5) goto L30
            java.lang.String r3 = r3.substring(r4)
        L30:
            boolean r4 = r0.exists()
            if (r4 == 0) goto Laf
            java.lang.String r4 = "File exists: "
            java.lang.String r4 = r4.concat(r3)
            org.prebid.mobile.LogUtil.e(r1, r2, r4)
            java.util.Date r4 = new java.util.Date
            long r5 = r0.lastModified()
            r4.<init>(r5)
            java.util.Calendar r5 = java.util.Calendar.getInstance()
            java.util.Date r5 = r5.getTime()
            long r5 = r5.getTime()
            long r7 = r4.getTime()
            long r5 = r5 - r7
            r7 = 3600000(0x36ee80, double:1.7786363E-317)
            int r4 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r4 <= 0) goto L61
            goto L7f
        L61:
            android.content.Context r4 = r9.h
            android.media.MediaMetadataRetriever r5 = new android.media.MediaMetadataRetriever     // Catch: java.lang.Exception -> L7c
            r5.<init>()     // Catch: java.lang.Exception -> L7c
            android.net.Uri r6 = android.net.Uri.fromFile(r0)     // Catch: java.lang.Exception -> L7c
            r5.setDataSource(r4, r6)     // Catch: java.lang.Exception -> L7c
            r4 = 17
            java.lang.String r4 = r5.extractMetadata(r4)     // Catch: java.lang.Exception -> L7c
            java.lang.String r5 = "yes"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Exception -> L7c
            goto L7d
        L7c:
            r4 = 0
        L7d:
            if (r4 != 0) goto L9f
        L7f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "File "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = " is expired or broken. Downloading a new one"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            org.prebid.mobile.LogUtil.e(r1, r2, r3)
            r0.delete()
            org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult r10 = super.f(r10)
            r9.a = r10
            goto Lb5
        L9f:
            android.util.LruCache r0 = org.prebid.mobile.rendering.video.LruController.a
            java.lang.Object r0 = r0.get(r3)
            if (r0 == 0) goto La8
            goto Lb5
        La8:
            org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult r10 = super.f(r10)
            r9.a = r10
            goto Lb5
        Laf:
            org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult r10 = super.f(r10)
            r9.a = r10
        Lb5:
            org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult r9 = r9.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.prebid.mobile.rendering.video.VideoDownloadTask.f(org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlParams):org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult");
    }

    @Override // org.prebid.mobile.rendering.loading.FileDownloadTask
    public final void g(URLConnection uRLConnection, BaseNetworkTask.GetUrlResult getUrlResult) throws IOException {
        File file = this.f;
        String path = file.getPath();
        int iLastIndexOf = path.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            path = path.substring(iLastIndexOf);
        }
        if (file.exists()) {
            LruCache lruCache = LruController.a;
            if (lruCache.get(path) == null) {
                LogUtil.e(3, "VideoDownloadTask", "Video saved to cache");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                h(uRLConnection, getUrlResult, byteArrayOutputStream, false);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (((byte[]) lruCache.get(path)) == null) {
                    lruCache.put(path, byteArray);
                    return;
                }
                return;
            }
        }
        LogUtil.e(3, "VideoDownloadTask", "Video saved to file: ".concat(path));
        h(uRLConnection, getUrlResult, new FileOutputStream(file), true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        r0.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        r12.a = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
    
        if (r14 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r0.exists() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(java.net.URLConnection r11, org.prebid.mobile.rendering.networking.BaseNetworkTask.GetUrlResult r12, java.io.OutputStream r13, boolean r14) throws java.io.IOException {
        /*
            r10 = this;
            java.io.File r0 = r10.f
            int r1 = r11.getContentLength()
            java.io.InputStream r11 = r11.getInputStream()
            r2 = 16384(0x4000, float:2.2959E-41)
            byte[] r2 = new byte[r2]
            r3 = 0
        L10:
            int r5 = r11.read(r2)     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b
            r6 = -1
            if (r5 == r6) goto L4b
            boolean r6 = r10.isCancelled()     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b
            if (r6 == 0) goto L31
            if (r14 == 0) goto L2d
            boolean r10 = r0.exists()     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b
            if (r10 == 0) goto L2d
            r0.delete()     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b
            goto L2d
        L29:
            r10 = move-exception
            goto L53
        L2b:
            r10 = move-exception
            goto L52
        L2d:
            r10 = 0
            r12.a = r10     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b
            goto L4b
        L31:
            long r6 = (long) r5     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b
            long r3 = r3 + r6
            if (r1 <= 0) goto L46
            r6 = 100
            long r6 = r6 * r3
            long r8 = (long) r1     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b
            long r6 = r6 / r8
            int r6 = (int) r6     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b
            java.lang.Integer[] r6 = new java.lang.Integer[]{r6}     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b
            r10.publishProgress(r6)     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b
        L46:
            r6 = 0
            r13.write(r2, r6, r5)     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L2b
            goto L10
        L4b:
            r11.close()     // Catch: java.lang.Exception -> L51
            r13.close()     // Catch: java.lang.Exception -> L51
        L51:
            return
        L52:
            throw r10     // Catch: java.lang.Throwable -> L29
        L53:
            if (r11 == 0) goto L58
            r11.close()     // Catch: java.lang.Exception -> L5b
        L58:
            r13.close()     // Catch: java.lang.Exception -> L5b
        L5b:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.prebid.mobile.rendering.video.VideoDownloadTask.h(java.net.URLConnection, org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult, java.io.OutputStream, boolean):void");
    }
}
