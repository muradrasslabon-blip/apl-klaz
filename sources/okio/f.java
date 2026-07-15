package okio;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface f extends d0, WritableByteChannel {
    long E(f0 f0Var);

    f F0(h hVar);

    f R(long j);

    e c();

    @Override // okio.d0, java.io.Flushable
    void flush();

    f k0(int i, byte[] bArr);

    f write(byte[] bArr);

    f writeByte(int i);

    f writeInt(int i);

    f writeShort(int i);

    f z(String str);
}
