package org.prebid.mobile.rendering.sdk;

import android.content.Context;
import android.os.AsyncTask;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.SortedSet;
import java.util.TreeSet;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.loading.FileDownloadListener;
import org.prebid.mobile.rendering.loading.FileDownloadTask;
import org.prebid.mobile.rendering.networking.BaseNetworkTask;
import org.prebid.mobile.rendering.sdk.scripts.JsScriptData;
import org.prebid.mobile.rendering.sdk.scripts.JsScriptRequesterImpl;
import org.prebid.mobile.rendering.sdk.scripts.JsScriptStorageImpl;
import org.prebid.mobile.rendering.utils.helpers.AppInfoManager;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class JsScriptsDownloader {
    public static final SortedSet b = Collections.synchronizedSortedSet(new TreeSet());
    public final JsScriptStorageImpl a;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class ScriptDownloadListener implements FileDownloadListener {
        public String a;
        public JsScriptStorageImpl b;

        @Override // org.prebid.mobile.rendering.loading.FileDownloadListener
        public final void a(String str) {
            StringBuilder sb = new StringBuilder("JS scripts saved: ");
            String str2 = this.a;
            sb.append(str2);
            LogUtil.e(4, "JsScriptsDownloader", sb.toString());
            this.b.a.edit().putBoolean(str2, true).apply();
            Context contextA = PrebidContextHolder.a();
            if (contextA != null) {
                JSLibraryManager.b(contextA).c();
            }
            JsScriptsDownloader.b.remove(str2);
        }

        @Override // org.prebid.mobile.rendering.loading.FileDownloadListener
        public final void d(String str) {
            StringBuilder sb = new StringBuilder("Can't download script ");
            String str2 = this.a;
            LogUtil.c("JsScriptsDownloader", androidx.compose.material.c.l(sb, str2, "(", str, ")"));
            JsScriptStorageImpl jsScriptStorageImpl = this.b;
            jsScriptStorageImpl.a.edit().remove(str2).apply();
            try {
                if (new File(jsScriptStorageImpl.b, str2).delete()) {
                    LogUtil.e(4, "JsScriptsStorage", "Not fully downloaded file removed.");
                }
            } catch (Throwable unused) {
            }
            JsScriptsDownloader.b.remove(str2);
        }
    }

    public JsScriptsDownloader(JsScriptStorageImpl jsScriptStorageImpl, JsScriptRequesterImpl jsScriptRequesterImpl) {
        this.a = jsScriptStorageImpl;
    }

    public final void a(JsScriptData jsScriptData, c cVar) {
        String str = jsScriptData.a;
        SortedSet sortedSet = b;
        if (sortedSet.add(str)) {
            if (b(jsScriptData)) {
                sortedSet.remove(str);
                return;
            }
            File file = new File(this.a.b, str);
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && parentFile.mkdirs()) {
                LogUtil.e(4, "JsScriptsStorage", "Subfolders created");
            }
            BaseNetworkTask.GetUrlParams getUrlParams = new BaseNetworkTask.GetUrlParams();
            getUrlParams.a = jsScriptData.b;
            getUrlParams.d = AppInfoManager.a;
            getUrlParams.e = "GET";
            getUrlParams.c = "DownloadTask";
            JsScriptStorageImpl jsScriptStorageImpl = ((JSLibraryManager) cVar.a).c.a;
            ScriptDownloadListener scriptDownloadListener = new ScriptDownloadListener();
            scriptDownloadListener.a = str;
            scriptDownloadListener.b = jsScriptStorageImpl;
            FileDownloadTask fileDownloadTask = new FileDownloadTask(scriptDownloadListener, file);
            fileDownloadTask.g = true;
            fileDownloadTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, getUrlParams);
        }
    }

    public final boolean b(JsScriptData jsScriptData) {
        String str = jsScriptData.a;
        JsScriptStorageImpl jsScriptStorageImpl = this.a;
        return new File(jsScriptStorageImpl.b, str).exists() && jsScriptStorageImpl.a.contains(str);
    }

    public final String c(JsScriptData jsScriptData) {
        String str = jsScriptData.a;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(this.a.b, str))));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return sb.toString();
                }
                sb.append(line);
                sb.append("\n");
            }
        } catch (Throwable unused) {
            LogUtil.c("JsScriptsDownloader", "Can't read file: ".concat(str));
            return null;
        }
    }
}
