package okio;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface g extends f0, ReadableByteChannel {
    long A0(long j, h hVar);

    boolean B(long j, h hVar);

    long J0(d0 d0Var);

    String M();

    InputStream T0();

    int U0(u uVar);

    h V(long j);

    e c();

    byte[] d0();

    void h(long j);

    String p0(Charset charset);

    z peek();

    void q(e eVar, long j);

    byte readByte();

    int readInt();

    short readShort();

    boolean request(long j);

    long s(h hVar);

    void skip(long j);

    String u(long j);
}
