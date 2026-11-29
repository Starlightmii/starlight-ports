package com.oplus.ota.shelf;

import android.util.Xml;
import com.heytap.backup.sdk.common.utils.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static ArrayList a() {
        File file = new File("/data/sota_package/.app/install_record.xml");
        ArrayList arrayList = null;
        if (!file.exists()) {
            n8.l.c("ParserSotaInstallRecordXml", "/data/sota_package/.app/install_record.xml is not exists");
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                xmlPullParserNewPullParser.setInput(fileInputStream, "UTF-8");
                c cVar = null;
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                    if (eventType == 0) {
                        arrayList = new ArrayList();
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if ("app-name".equalsIgnoreCase(name)) {
                            cVar = new c();
                            cVar.f8140a = xmlPullParserNewPullParser.getAttributeValue(0);
                        }
                        if (cVar != null) {
                            String str = "";
                            if ("installType".equalsIgnoreCase(name)) {
                                String strNextText = xmlPullParserNewPullParser.nextText();
                                if (strNextText != null) {
                                    str = strNextText;
                                }
                                cVar.f8141b = str;
                            } else if ("result".equalsIgnoreCase(name)) {
                                String strNextText2 = xmlPullParserNewPullParser.nextText();
                                if (strNextText2 == null) {
                                    strNextText2 = String.valueOf(-1000);
                                }
                                cVar.d = Integer.valueOf(strNextText2).intValue();
                            } else if ("errorMsg".equalsIgnoreCase(name)) {
                                String strNextText3 = xmlPullParserNewPullParser.nextText();
                                if (strNextText3 != null) {
                                    str = strNextText3;
                                }
                                cVar.f8142e = str;
                            } else if (Constants.MessagerConstants.PATH_KEY.equalsIgnoreCase(name)) {
                                String strNextText4 = xmlPullParserNewPullParser.nextText();
                                if (strNextText4 != null) {
                                    str = strNextText4;
                                }
                                cVar.c = str;
                            }
                        }
                    } else if (eventType == 3 && "app-name".equalsIgnoreCase(xmlPullParserNewPullParser.getName()) && arrayList != null && cVar != null) {
                        arrayList.add(cVar);
                        n8.l.c("ParserSotaInstallRecordXml", "getInstallRecordAppList --> " + cVar.toString());
                    }
                }
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            n8.l.c("ParserSotaInstallRecordXml", "list is empty");
            return;
        }
        try {
            File file = new File("/data/sota_package/.app/install_record.xml");
            if (file.exists() || file.createNewFile()) {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                xmlSerializerNewSerializer.setOutput(fileOutputStream, "UTF-8");
                xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                xmlSerializerNewSerializer.startTag(null, "sota");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c cVar = (c) it.next();
                    if (cVar != null) {
                        xmlSerializerNewSerializer.startTag(null, "app-name");
                        xmlSerializerNewSerializer.attribute(null, "name", cVar.f8140a);
                        xmlSerializerNewSerializer.startTag(null, "installType");
                        xmlSerializerNewSerializer.text(cVar.f8141b);
                        xmlSerializerNewSerializer.endTag(null, "installType");
                        xmlSerializerNewSerializer.startTag(null, "result");
                        xmlSerializerNewSerializer.text(String.valueOf(cVar.d));
                        xmlSerializerNewSerializer.endTag(null, "result");
                        xmlSerializerNewSerializer.startTag(null, "errorMsg");
                        if (cVar.f8142e == null) {
                            cVar.f8142e = "";
                        }
                        xmlSerializerNewSerializer.text(cVar.f8142e);
                        xmlSerializerNewSerializer.endTag(null, "errorMsg");
                        xmlSerializerNewSerializer.startTag(null, Constants.MessagerConstants.PATH_KEY);
                        if (cVar.c == null) {
                            cVar.c = "";
                        }
                        xmlSerializerNewSerializer.text(cVar.c);
                        xmlSerializerNewSerializer.endTag(null, Constants.MessagerConstants.PATH_KEY);
                        xmlSerializerNewSerializer.endTag(null, "app-name");
                        n8.l.c("ParserSotaInstallRecordXml", "saveInstallRecordAppList --> " + cVar.toString());
                    }
                }
                xmlSerializerNewSerializer.endTag(null, "sota");
                xmlSerializerNewSerializer.endDocument();
                fileOutputStream.flush();
                n8.l.c("ParserSotaInstallRecordXml", "saveInstallRecordAppList success");
                if (n8.g.p(file)) {
                    n8.g.k("/data/sota_package/.app/install_record.xml");
                }
            }
        } catch (Exception e3) {
            n8.l.c("ParserSotaInstallRecordXml", "saveInstallRecordAppList Exception," + e3);
        }
    }
}
