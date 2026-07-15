package androidx.sqlite;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface c extends AutoCloseable {
    boolean R0();

    byte[] getBlob(int i);

    int getColumnCount();

    String getColumnName(int i);

    long getLong(int i);

    void i(int i, long j);

    default boolean i0() {
        return getLong(0) != 0;
    }

    boolean isNull(int i);

    void j(int i, byte[] bArr);

    void k(int i);

    void n();

    void reset();

    String s0(int i);

    void t(int i, String str);
}
