package kotlinx.serialization.json;

import com.adyen.checkout.components.core.Address;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g(with = y.class)
public final class x extends f0 {
    public static final x INSTANCE = new x();

    @Override // kotlinx.serialization.json.f0
    public final String b() {
        return Address.ADDRESS_NULL_PLACEHOLDER;
    }

    @Override // kotlinx.serialization.json.f0
    public final boolean c() {
        return false;
    }

    public final kotlinx.serialization.b serializer() {
        return y.a;
    }
}
