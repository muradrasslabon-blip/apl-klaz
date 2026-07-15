package ebk.data.entities.payloads.xml.post_ad;

import android.util.Xml;
import java.io.IOException;
import java.io.StringWriter;
import kotlinx.serialization.SerializationException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final XmlSerializer a;
    public final StringWriter b;

    public b() {
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        xmlSerializerNewSerializer.getClass();
        this.a = xmlSerializerNewSerializer;
        StringWriter stringWriter = new StringWriter();
        this.b = stringWriter;
        try {
            xmlSerializerNewSerializer.setOutput(stringWriter);
        } catch (IOException e) {
            throw new SerializationException(e);
        }
    }
}
