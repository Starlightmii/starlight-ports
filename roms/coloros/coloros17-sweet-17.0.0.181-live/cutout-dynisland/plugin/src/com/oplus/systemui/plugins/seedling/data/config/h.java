package com.oplus.systemui.plugins.seedling.data.config;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.common.util.o;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final Uri a = Uri.parse("content://com.oplus.secondaryhome.systemui.SubSysUiProvider");
    public static final Uri b = Uri.parse("content://com.oplus.romupdate.provider.db/update_list");
    public static final Object c = new Object();

    public static final Pair a(Context context, String filterName) {
        Uri uri;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        String[] strArr = {StatisticsTrackUtil.KEY_VERSION, "xml"};
        String[] strArr2 = {filterName};
        Cursor cursor = null;
        try {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                Cursor cursorQuery = (contentResolver == null || (contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient((uri = b))) == null) ? null : contentProviderClientAcquireUnstableContentProviderClient.query(uri, strArr, "filtername=?", strArr2, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            int columnIndex = cursorQuery.getColumnIndex("xml");
                            cursorQuery.moveToNext();
                            String string = cursorQuery.getString(columnIndex);
                            long jB = b(string);
                            o.d("EntryData", "RusUtils", " configVersion:" + jB, null, 8);
                            Pair pair = new Pair(string, Long.valueOf(jB));
                            cursorQuery.close();
                            return pair;
                        }
                    } catch (RemoteException e) {
                        e = e;
                        cursor = cursorQuery;
                        o.j("EntryData", "RusUtils", "We can not get Filtrate app data from provider,because of " + e.getMessage(), 8);
                        Pair pair2 = new Pair("", 0L);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return pair2;
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                o.d("EntryData", "RusUtils", "The Filtrate app cursor is null !", null, 8);
                Pair pair3 = new Pair("", 0L);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return pair3;
            } catch (RemoteException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final long b(String str) throws Throwable {
        int next;
        if (str == null || str.length() == 0) {
            return 0L;
        }
        StringReader stringReader = null;
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                StringReader stringReader2 = new StringReader(str);
                try {
                    xmlPullParserNewPullParser.setInput(stringReader2);
                    do {
                        next = xmlPullParserNewPullParser.next();
                        if (next == 2 && Intrinsics.areEqual(StatisticsTrackUtil.KEY_VERSION, xmlPullParserNewPullParser.getName())) {
                            String strNextText = xmlPullParserNewPullParser.nextText();
                            Intrinsics.checkNotNullExpressionValue(strNextText, "nextText(...)");
                            long j = Long.parseLong(strNextText);
                            stringReader2.close();
                            return j;
                        }
                    } while (next != 1);
                    stringReader2.close();
                    return 0L;
                } catch (Exception e) {
                    e = e;
                    stringReader = stringReader2;
                    o.j("EntryData", "RusUtils", "parseXML exception: " + e.getMessage(), 8);
                    if (stringReader == null) {
                        return 0L;
                    }
                    stringReader.close();
                    return 0L;
                } catch (Throwable th) {
                    th = th;
                    stringReader = stringReader2;
                    if (stringReader != null) {
                        stringReader.close();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final void c(XmlPullParser xmlPullParser, LinkedHashMap linkedHashMap) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "capsule_duration");
        long j = attributeValue != null ? Long.parseLong(attributeValue) : 600000L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "hint_duration");
        long j2 = attributeValue2 != null ? Long.parseLong(attributeValue2) : 180000L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "thermal_rule");
        if (attributeValue3 == null) {
            attributeValue3 = "";
        }
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "mode_rule");
        linkedHashMap.put("bubbleConfig", new a(j, j2, attributeValue3, attributeValue4 == null ? "" : attributeValue4));
    }

    public static final void d(XmlPullParser xmlPullParser, LinkedHashMap linkedHashMap) {
        String str;
        String str2;
        String attributeValue = xmlPullParser.getAttributeValue(null, "default_style");
        if (attributeValue == null) {
            attributeValue = "";
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "default_score");
        if (attributeValue2 == null) {
            attributeValue2 = "";
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "default_tlevel");
        if (attributeValue3 == null) {
            attributeValue3 = "";
        }
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "disableSeedling");
        if (attributeValue4 == null) {
            attributeValue4 = "";
        }
        String attributeValue5 = xmlPullParser.getAttributeValue(null, "ignorePromotedPermission");
        if (attributeValue5 == null) {
            String str3 = attributeValue3;
            str2 = "";
            str = str3;
        } else {
            str = attributeValue3;
            str2 = attributeValue5;
        }
        linkedHashMap.put("liveAlertConfig", new d(attributeValue, attributeValue2, str, attributeValue4, str2));
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0115  */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x004a: MOVE (r0 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:18:0x004a */
    public static final HashSet e(String str, Function1 function1) {
        StringReader stringReader;
        StringReader stringReader2;
        int next;
        StringReader stringReader3 = null;
        if (str != null && str.length() > 0) {
            try {
                try {
                    XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                    stringReader = new StringReader(str);
                    try {
                        xmlPullParserNewPullParser.setInput(stringReader);
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        do {
                            next = xmlPullParserNewPullParser.next();
                            if (next == 2) {
                                String name = xmlPullParserNewPullParser.getName();
                                if (Intrinsics.areEqual(StatisticsTrackUtil.KEY_VERSION, name)) {
                                    String strNextText = xmlPullParserNewPullParser.nextText();
                                    Intrinsics.checkNotNullExpressionValue(strNextText, "nextText(...)");
                                    Long.parseLong(strNextText);
                                } else if (Intrinsics.areEqual("service", name)) {
                                    Intrinsics.checkNotNull(xmlPullParserNewPullParser);
                                    f(xmlPullParserNewPullParser, arrayList);
                                } else if (Intrinsics.areEqual("bubbleConfig", name)) {
                                    Intrinsics.checkNotNull(xmlPullParserNewPullParser);
                                    c(xmlPullParserNewPullParser, linkedHashMap);
                                } else if (Intrinsics.areEqual("liveAlertConfig", name)) {
                                    Intrinsics.checkNotNull(xmlPullParserNewPullParser);
                                    d(xmlPullParserNewPullParser, linkedHashMap);
                                }
                            } else if (next == 3 && Intrinsics.areEqual("service", xmlPullParserNewPullParser.getName())) {
                                hashSet.add(arrayList.toString());
                            }
                        } while (next != 1);
                        if (!linkedHashMap.isEmpty()) {
                            function1.invoke(linkedHashMap);
                        }
                        if (hashSet.size() <= 0 && linkedHashMap.isEmpty()) {
                            stringReader.close();
                            return null;
                        }
                        synchronized (c) {
                            try {
                                HashSet hashSet2 = new HashSet();
                                hashSet2.addAll(hashSet);
                                Iterator it = linkedHashMap.entrySet().iterator();
                                while (it.hasNext()) {
                                    hashSet2.add(((Map.Entry) it.next()).toString());
                                }
                                Unit unit = Unit.a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        o.d("EntryData", "RusUtils", "parseSaveXmlValue success ", null, 8);
                        stringReader.close();
                        return hashSet;
                    } catch (Exception e) {
                        e = e;
                        o.j("EntryData", "RusUtils", "parseXML exception: " + e.getMessage(), 8);
                        if (stringReader != null) {
                            stringReader.close();
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    stringReader3 = stringReader2;
                    if (stringReader3 != null) {
                        stringReader3.close();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                stringReader = null;
            } catch (Throwable th3) {
                th = th3;
                if (stringReader3 != null) {
                    stringReader3.close();
                }
                throw th;
            }
        }
        return null;
    }

    public static final void f(XmlPullParser xmlPullParser, ArrayList arrayList) {
        arrayList.clear();
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        Intrinsics.checkNotNullExpressionValue(attributeValue, "getAttributeValue(...)");
        arrayList.add(attributeValue);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "update_state_enable");
        if (attributeValue2 == null) {
            attributeValue2 = "";
        }
        arrayList.add(attributeValue2);
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "canDelete");
        if (attributeValue3 == null) {
            attributeValue3 = "";
        }
        arrayList.add(attributeValue3);
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "remind_always");
        if (attributeValue4 == null) {
            attributeValue4 = "";
        }
        arrayList.add(attributeValue4);
        String attributeValue5 = xmlPullParser.getAttributeValue(null, "action_authority");
        if (attributeValue5 == null) {
            attributeValue5 = "";
        }
        arrayList.add(attributeValue5);
        String attributeValue6 = xmlPullParser.getAttributeValue(null, "card_importance");
        if (attributeValue6 == null) {
            attributeValue6 = "";
        }
        arrayList.add(attributeValue6);
        String attributeValue7 = xmlPullParser.getAttributeValue(null, "clickCustomAction");
        if (attributeValue7 == null) {
            attributeValue7 = "";
        }
        arrayList.add(attributeValue7);
        String attributeValue8 = xmlPullParser.getAttributeValue(null, "maxStateDuration");
        if (attributeValue8 == null) {
            attributeValue8 = "";
        }
        arrayList.add(attributeValue8);
        String attributeValue9 = xmlPullParser.getAttributeValue(null, "enableInSuperPower");
        if (attributeValue9 == null) {
            attributeValue9 = "";
        }
        arrayList.add(attributeValue9);
        String attributeValue10 = xmlPullParser.getAttributeValue(null, "autoPriority");
        if (attributeValue10 == null) {
            attributeValue10 = "";
        }
        arrayList.add(attributeValue10);
        String attributeValue11 = xmlPullParser.getAttributeValue(null, "custom_capsule_duration");
        if (attributeValue11 == null) {
            attributeValue11 = "";
        }
        arrayList.add(attributeValue11);
        String attributeValue12 = xmlPullParser.getAttributeValue(null, "clickWhenAnim");
        if (attributeValue12 == null) {
            attributeValue12 = "";
        }
        arrayList.add(attributeValue12);
        String attributeValue13 = xmlPullParser.getAttributeValue(null, "panoramic_aod_enable");
        if (attributeValue13 == null) {
            attributeValue13 = "";
        }
        arrayList.add(attributeValue13);
        String attributeValue14 = xmlPullParser.getAttributeValue(null, "nt_style_list");
        if (attributeValue14 == null) {
            attributeValue14 = "";
        }
        arrayList.add(attributeValue14);
        String attributeValue15 = xmlPullParser.getAttributeValue(null, "black_call_style");
        if (attributeValue15 == null) {
            attributeValue15 = "";
        }
        arrayList.add(attributeValue15);
        String attributeValue16 = xmlPullParser.getAttributeValue(null, "la_score");
        if (attributeValue16 == null) {
            attributeValue16 = "";
        }
        arrayList.add(attributeValue16);
        String attributeValue17 = xmlPullParser.getAttributeValue(null, "la_tlevel");
        if (attributeValue17 == null) {
            attributeValue17 = "";
        }
        arrayList.add(attributeValue17);
        String attributeValue18 = xmlPullParser.getAttributeValue(null, "maxStateDurationEnable");
        if (attributeValue18 == null) {
            attributeValue18 = "";
        }
        arrayList.add(attributeValue18);
        String attributeValue19 = xmlPullParser.getAttributeValue(null, "enableQuitShrink");
        if (attributeValue19 == null) {
            attributeValue19 = "";
        }
        arrayList.add(attributeValue19);
        String attributeValue20 = xmlPullParser.getAttributeValue(null, "showSettings");
        if (attributeValue20 == null) {
            attributeValue20 = "";
        }
        arrayList.add(attributeValue20);
        String attributeValue21 = xmlPullParser.getAttributeValue(null, "lock_remind_always");
        if (attributeValue21 == null) {
            attributeValue21 = "";
        }
        arrayList.add(attributeValue21);
        String attributeValue22 = xmlPullParser.getAttributeValue(null, "lockImmersiveEnable");
        if (attributeValue22 == null) {
            attributeValue22 = "";
        }
        arrayList.add(attributeValue22);
        String attributeValue23 = xmlPullParser.getAttributeValue(null, "lockImmersiveDefault");
        if (attributeValue23 == null) {
            attributeValue23 = "";
        }
        arrayList.add(attributeValue23);
        String attributeValue24 = xmlPullParser.getAttributeValue(null, "lu_settings");
        if (attributeValue24 == null) {
            attributeValue24 = "";
        }
        arrayList.add(attributeValue24);
        String attributeValue25 = xmlPullParser.getAttributeValue(null, "lite_anim");
        if (attributeValue25 == null) {
            attributeValue25 = "";
        }
        arrayList.add(attributeValue25);
        String attributeValue26 = xmlPullParser.getAttributeValue(null, "service_type");
        if (attributeValue26 == null) {
            attributeValue26 = "";
        }
        arrayList.add(attributeValue26);
        String attributeValue27 = xmlPullParser.getAttributeValue(null, "custom_capsule_min_duration");
        arrayList.add(attributeValue27 != null ? attributeValue27 : "");
    }
}
