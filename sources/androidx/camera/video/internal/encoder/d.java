package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import androidx.camera.camera2.adapter.b0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements AutoCloseable {
    public final MediaCodec a;
    public final MediaCodec.BufferInfo b;
    public final int c;
    public final androidx.concurrent.futures.l d;
    public final androidx.concurrent.futures.i e;
    public final AtomicBoolean f = new AtomicBoolean(false);

    public d(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        mediaCodec.getClass();
        this.a = mediaCodec;
        this.c = i;
        mediaCodec.getOutputBuffer(i);
        this.b = bufferInfo;
        AtomicReference atomicReference = new AtomicReference();
        androidx.concurrent.futures.i iVar = new androidx.concurrent.futures.i();
        iVar.c = new androidx.concurrent.futures.n();
        androidx.concurrent.futures.l lVar = new androidx.concurrent.futures.l(iVar);
        iVar.b = lVar;
        iVar.a = b0.class;
        try {
            atomicReference.set(iVar);
            iVar.a = "Data closed";
        } catch (Exception e) {
            lVar.a(e);
        }
        this.d = lVar;
        androidx.concurrent.futures.i iVar2 = (androidx.concurrent.futures.i) atomicReference.get();
        iVar2.getClass();
        this.e = iVar2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        androidx.concurrent.futures.i iVar = this.e;
        if (this.f.getAndSet(true)) {
            return;
        }
        try {
            this.a.releaseOutputBuffer(this.c, false);
            iVar.b(null);
        } catch (IllegalStateException e) {
            iVar.d(e);
        }
    }

    public final long size() {
        return this.b.size;
    }
}
