package org.prebid.mobile.rendering.video.vast;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class Extensions extends VASTParserBase {
    public final ArrayList a = new ArrayList();

    public Extensions(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "Extensions");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name == null || !name.equals("Extension")) {
                    VASTParserBase.b(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, "Extension");
                    ArrayList arrayList = this.a;
                    Extension extension = new Extension();
                    xmlPullParser.getAttributeValue(null, "type");
                    xmlPullParser.require(2, null, "Extension");
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            String name2 = xmlPullParser.getName();
                            if (name2 == null || !name2.equals("AdVerifications")) {
                                VASTParserBase.b(xmlPullParser);
                            } else {
                                xmlPullParser.require(2, null, "AdVerifications");
                                extension.a = new AdVerifications(xmlPullParser);
                                xmlPullParser.require(3, null, "AdVerifications");
                            }
                        }
                    }
                    arrayList.add(extension);
                    xmlPullParser.require(3, null, "Extension");
                }
            }
        }
    }
}
