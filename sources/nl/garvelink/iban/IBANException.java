package nl.garvelink.iban;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class IBANException extends IllegalArgumentException {
    public IBANException(CharSequence charSequence, String str) {
        super(str);
        if (charSequence == null) {
            return;
        }
        charSequence.toString();
    }
}
