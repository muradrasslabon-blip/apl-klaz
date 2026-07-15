package org.prebid.mobile.rendering.loading;

import com.braze.l1;
import java.io.File;
import java.io.IOException;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.networking.BaseNetworkTask;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class FileDownloadTask extends BaseNetworkTask {
    public final FileDownloadListener e;
    public final File f;
    public boolean g;

    public FileDownloadTask(FileDownloadListener fileDownloadListener, File file) {
        super(fileDownloadListener);
        this.g = false;
        this.f = file;
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException unused) {
                fileDownloadListener.d("Error creating file");
                l1.a("Error creating file");
                throw null;
            }
        }
        this.e = fileDownloadListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006c A[Catch: all -> 0x0044, IOException -> 0x0046, TRY_ENTER, TRY_LEAVE, TryCatch #1 {IOException -> 0x0046, blocks: (B:6:0x0021, B:8:0x0025, B:10:0x0031, B:20:0x004a, B:25:0x006c), top: B:43:0x0021, outer: #0 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a7 -> B:39:0x00ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a9 -> B:39:0x00ae). Please report as a decompilation issue!!! */
    @Override // org.prebid.mobile.rendering.networking.BaseNetworkTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.prebid.mobile.rendering.networking.BaseNetworkTask.GetUrlResult a(int r9, java.net.URLConnection r10) {
        /*
            r8 = this;
            java.lang.String r0 = "download of media failed "
            java.lang.String r1 = "download of media failed: "
            java.lang.String r2 = "FileDownloader encountered file with "
            org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult r3 = new org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult
            r3.<init>()
            r4 = 200(0xc8, float:2.8E-43)
            if (r9 == r4) goto L21
            org.prebid.mobile.rendering.errors.ServerWrongStatusCode r8 = new org.prebid.mobile.rendering.errors.ServerWrongStatusCode
            java.lang.String r10 = "Server returned "
            java.lang.String r0 = " status code"
            java.lang.String r9 = androidx.appcompat.app.s.m(r9, r10, r0)
            java.lang.String r10 = "Server error"
            r8.<init>(r10, r9)
            r3.a = r8
            return r3
        L21:
            boolean r9 = r8.g     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            if (r9 != 0) goto L6c
            int r9 = r10.getContentLength()     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            long r4 = (long) r9     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            r6 = 26214400(0x1900000, double:1.29516345E-316)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L48
            java.lang.Exception r8 = new java.lang.Exception     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.lang.String r9 = "FileDownloader encountered a file larger than SDK cap of 26214400"
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            r3.a = r8     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            boolean r8 = r10 instanceof java.net.HttpURLConnection
            if (r8 == 0) goto Lae
            java.net.HttpURLConnection r10 = (java.net.HttpURLConnection) r10
            r10.disconnect()
            return r3
        L44:
            r8 = move-exception
            goto Laf
        L46:
            r8 = move-exception
            goto L79
        L48:
            if (r9 > 0) goto L6c
            java.lang.Exception r8 = new java.lang.Exception     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            r4.append(r9)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.lang.String r9 = " content length"
            r4.append(r9)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.lang.String r9 = r4.toString()     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            r3.a = r8     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            boolean r8 = r10 instanceof java.net.HttpURLConnection
            if (r8 == 0) goto Lae
            java.net.HttpURLConnection r10 = (java.net.HttpURLConnection) r10
            r10.disconnect()
            return r3
        L6c:
            r8.g(r10, r3)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            boolean r8 = r10 instanceof java.net.HttpURLConnection
            if (r8 == 0) goto Lae
            java.net.HttpURLConnection r10 = (java.net.HttpURLConnection) r10
            r10.disconnect()
            return r3
        L79:
            java.lang.String r9 = "LibraryDownloadTask"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L44
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L44
            java.lang.String r1 = android.util.Log.getStackTraceString(r8)     // Catch: java.lang.Throwable -> L44
            r2.append(r1)     // Catch: java.lang.Throwable -> L44
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> L44
            org.prebid.mobile.LogUtil.c(r9, r1)     // Catch: java.lang.Throwable -> L44
            java.lang.Exception r9 = new java.lang.Exception     // Catch: java.lang.Throwable -> L44
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L44
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L44
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L44
            r1.append(r8)     // Catch: java.lang.Throwable -> L44
            java.lang.String r8 = r1.toString()     // Catch: java.lang.Throwable -> L44
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L44
            r3.a = r9     // Catch: java.lang.Throwable -> L44
            boolean r8 = r10 instanceof java.net.HttpURLConnection
            if (r8 == 0) goto Lae
            java.net.HttpURLConnection r10 = (java.net.HttpURLConnection) r10
            r10.disconnect()
        Lae:
            return r3
        Laf:
            boolean r9 = r10 instanceof java.net.HttpURLConnection
            if (r9 == 0) goto Lb8
            java.net.HttpURLConnection r10 = (java.net.HttpURLConnection) r10
            r10.disconnect()
        Lb8:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.prebid.mobile.rendering.loading.FileDownloadTask.a(int, java.net.URLConnection):org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult");
    }

    @Override // org.prebid.mobile.rendering.networking.BaseNetworkTask, android.os.AsyncTask
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void onPostExecute(BaseNetworkTask.GetUrlResult getUrlResult) {
        Exception exc = getUrlResult.a;
        FileDownloadListener fileDownloadListener = this.e;
        if (exc != null) {
            LogUtil.e(3, "LibraryDownloadTask", "download of media failed" + getUrlResult.a);
            if (fileDownloadListener != null) {
                fileDownloadListener.d(getUrlResult.a.getMessage());
                return;
            }
            return;
        }
        if (fileDownloadListener != null) {
            String path = this.f.getPath();
            int iLastIndexOf = path.lastIndexOf("/");
            if (iLastIndexOf != -1) {
                path = path.substring(iLastIndexOf);
            }
            fileDownloadListener.a(path);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(java.net.URLConnection r3, org.prebid.mobile.rendering.networking.BaseNetworkTask.GetUrlResult r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r4 = 0
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2e
            java.io.File r2 = r2.f     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2e
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2e
            java.io.InputStream r4 = r3.getInputStream()     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L20
            r2 = 16384(0x4000, float:2.2959E-41)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L20
        L10:
            int r3 = r4.read(r2)     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L20
            r1 = -1
            if (r3 == r1) goto L24
            r1 = 0
            r0.write(r2, r1, r3)     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L20
            goto L10
        L1c:
            r2 = move-exception
            r3 = r4
            r4 = r0
            goto L32
        L20:
            r2 = move-exception
            r3 = r4
            r4 = r0
            goto L30
        L24:
            r0.close()
            r4.close()
            return
        L2b:
            r2 = move-exception
            r3 = r4
            goto L32
        L2e:
            r2 = move-exception
            r3 = r4
        L30:
            throw r2     // Catch: java.lang.Throwable -> L31
        L31:
            r2 = move-exception
        L32:
            if (r4 == 0) goto L37
            r4.close()
        L37:
            if (r3 == 0) goto L3c
            r3.close()
        L3c:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.prebid.mobile.rendering.loading.FileDownloadTask.g(java.net.URLConnection, org.prebid.mobile.rendering.networking.BaseNetworkTask$GetUrlResult):void");
    }
}
