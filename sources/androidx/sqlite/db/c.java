package androidx.sqlite.db;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface c extends Closeable {
    String getDatabaseName();

    androidx.sqlite.db.framework.b m0();

    void setWriteAheadLoggingEnabled(boolean z);
}
