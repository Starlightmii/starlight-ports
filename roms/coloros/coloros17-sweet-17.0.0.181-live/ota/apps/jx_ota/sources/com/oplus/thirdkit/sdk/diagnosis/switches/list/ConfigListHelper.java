package com.oplus.thirdkit.sdk.diagnosis.switches.list;

import android.content.Context;
import android.util.Xml;
import com.oplus.thirdkit.sdk.util.LogUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigListHelper {
    private static final String ASSERT_FILTER_NAME = "switchList/diagnosis_config_list.xml";
    private static final String ATTR_DB_TYPE = "dbType";
    private static final String ATTR_DEFAULT_VALUE = "defaultValue";
    private static final String ATTR_DETECT_ID = "detectId";
    private static final String ATTR_EXPECT_VALUE = "exceptValue";
    private static final String ATTR_KEY = "key";
    private static final String ATTR_REPAIR_ID = "repairId";
    private static final String ATTR_SUGGEST = "suggest";
    private static final String TAG = "ConfigListHelper";
    private static final String TAG_ITEM = "configItem";
    private List<SwitchBean> mConfigList = new ArrayList();

    private void parseAssertFile(Context context) throws Throwable {
        StringBuilder sb2;
        InputStream inputStream = null;
        try {
            try {
                InputStream inputStreamOpen = context.getApplicationContext().getAssets().open(ASSERT_FILTER_NAME);
                if (inputStreamOpen != null) {
                    try {
                        this.mConfigList.clear();
                        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                        xmlPullParserNewPullParser.setInput(inputStreamOpen, null);
                        for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                            if (eventType == 2 && TAG_ITEM.equals(xmlPullParserNewPullParser.getName())) {
                                parseTag(xmlPullParserNewPullParser);
                            }
                        }
                    } catch (IOException | XmlPullParserException e3) {
                        e = e3;
                        inputStream = inputStreamOpen;
                        LogUtil.e(TAG, "parseAssertFile: " + e.getMessage());
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                                return;
                            } catch (IOException e10) {
                                e = e10;
                                sb2 = new StringBuilder("parseAssertFile: ");
                                sb2.append(e.getMessage());
                                LogUtil.e(TAG, sb2.toString());
                            }
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStreamOpen;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e11) {
                                LogUtil.e(TAG, "parseAssertFile: " + e11.getMessage());
                            }
                        }
                        throw th;
                    }
                }
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e12) {
                        e = e12;
                        sb2 = new StringBuilder("parseAssertFile: ");
                        sb2.append(e.getMessage());
                        LogUtil.e(TAG, sb2.toString());
                    }
                }
            } catch (IOException | XmlPullParserException e13) {
                e = e13;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void parseTag(XmlPullParser xmlPullParser) {
        if (xmlPullParser == null) {
            return;
        }
        String attributeValue = xmlPullParser.getAttributeValue(null, ATTR_DETECT_ID);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, ATTR_REPAIR_ID);
        this.mConfigList.add(new SwitchBean(Integer.parseInt(xmlPullParser.getAttributeValue(null, ATTR_DB_TYPE)), Integer.parseInt(xmlPullParser.getAttributeValue(null, ATTR_EXPECT_VALUE)), xmlPullParser.getAttributeValue(null, ATTR_KEY), xmlPullParser.getAttributeValue(null, ATTR_SUGGEST), attributeValue, attributeValue2, xmlPullParser.getAttributeValue(null, ATTR_DEFAULT_VALUE)));
    }

    public List<SwitchBean> getConfigList() {
        return this.mConfigList;
    }

    public void init(Context context) throws Throwable {
        if (context == null) {
            return;
        }
        parseAssertFile(context);
    }
}
