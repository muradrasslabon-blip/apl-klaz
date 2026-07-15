package kotlinx.serialization;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface b {
    Object deserialize(kotlinx.serialization.encoding.c cVar);

    kotlinx.serialization.descriptors.e getDescriptor();

    void serialize(kotlinx.serialization.encoding.d dVar, Object obj);
}
