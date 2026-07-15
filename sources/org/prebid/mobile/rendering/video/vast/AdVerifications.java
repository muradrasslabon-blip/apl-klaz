package org.prebid.mobile.rendering.video.vast;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class AdVerifications extends VASTParserBase {
    public final ArrayList a = new ArrayList();

    public AdVerifications(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name == null || !name.equals("Verification")) {
                    VASTParserBase.b(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, "Verification");
                    Verification verification = new Verification();
                    verification.a = xmlPullParser.getAttributeValue(null, "vendor");
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            String name2 = xmlPullParser.getName();
                            if (name2 != null && name2.equals("JavaScriptResource")) {
                                xmlPullParser.require(2, null, "JavaScriptResource");
                                xmlPullParser.getAttributeValue(null, "apiFramework");
                                verification.b = VASTParserBase.a(xmlPullParser);
                                xmlPullParser.require(3, null, "JavaScriptResource");
                            } else if (name2 == null || !name2.equals("VerificationParameters")) {
                                VASTParserBase.b(xmlPullParser);
                            } else {
                                xmlPullParser.require(2, null, "VerificationParameters");
                                verification.c = VASTParserBase.a(xmlPullParser);
                                xmlPullParser.require(3, null, "VerificationParameters");
                            }
                        }
                    }
                    this.a.add(verification);
                    xmlPullParser.require(3, null, "Verification");
                }
            }
        }
    }
}
