package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Messenger;
import android.os.Process;
import android.support.v4.media.session.MediaSessionCompat$Token;
import androidx.compose.foundation.text.input.internal.e0;
import com.caverock.androidsvg.s2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public final Context a;
    public final MediaBrowser b;
    public final Bundle c;
    public final a d = new a(this);
    public final androidx.collection.f e = new androidx.collection.f(0);
    public e0 f;
    public Messenger g;
    public MediaSessionCompat$Token h;

    public c(Context context, ComponentName componentName, s2 s2Var) {
        this.a = context;
        Bundle bundle = new Bundle();
        this.c = bundle;
        bundle.putInt("extra_client_version", 1);
        bundle.putInt("extra_calling_pid", Process.myPid());
        s2Var.b = this;
        this.b = new MediaBrowser(context, componentName, (b) s2Var.a, bundle);
    }
}
