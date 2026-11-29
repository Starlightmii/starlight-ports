package defpackage;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Base64;
import android.util.Xml;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class h7 {
    public static d7 a(XmlResourceParser xmlResourceParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        List list;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        d7 d7Var = null;
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            b(xmlResourceParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), zb.a);
        String string = typedArrayObtainAttributes.getString(0);
        String string2 = typedArrayObtainAttributes.getString(4);
        String string3 = typedArrayObtainAttributes.getString(5);
        int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
        int integer = typedArrayObtainAttributes.getInteger(2, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(3, 500);
        typedArrayObtainAttributes.recycle();
        if (string == null || string2 == null || string3 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), zb.b);
                        int i = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                        boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i2 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                        String string4 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                        int i3 = typedArrayObtainAttributes2.getInt(i2, 0);
                        int i4 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = typedArrayObtainAttributes2.getResourceId(i4, 0);
                        typedArrayObtainAttributes2.getString(i4);
                        typedArrayObtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            b(xmlResourceParser);
                        }
                        f7 f7Var = new f7();
                        f7Var.a = i;
                        f7Var.b = z;
                        f7Var.c = string4;
                        f7Var.d = i3;
                        f7Var.e = resourceId2;
                        arrayList.add(f7Var);
                    } else {
                        b(xmlResourceParser);
                    }
                    d7Var = d7Var;
                }
            }
            d7 d7Var2 = d7Var;
            if (arrayList.isEmpty()) {
                return d7Var2;
            }
            f7[] f7VarArr = (f7[]) arrayList.toArray(new f7[arrayList.size()]);
            e7 e7Var = new e7();
            e7Var.a = f7VarArr;
            VarHandle.storeStoreFence();
            return e7Var;
        }
        while (xmlResourceParser.next() != 3) {
            b(xmlResourceParser);
        }
        if (resourceId == 0) {
            list = Collections.EMPTY_LIST;
        } else {
            TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(resourceId);
            try {
                if (typedArrayObtainTypedArray.length() == 0) {
                    list = Collections.EMPTY_LIST;
                    typedArrayObtainTypedArray.recycle();
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    if (typedArrayObtainTypedArray.getType(0) == 1) {
                        for (int i5 = 0; i5 < typedArrayObtainTypedArray.length(); i5++) {
                            int resourceId3 = typedArrayObtainTypedArray.getResourceId(i5, 0);
                            if (resourceId3 != 0) {
                                String[] stringArray = resources.getStringArray(resourceId3);
                                ArrayList arrayList3 = new ArrayList();
                                for (String str : stringArray) {
                                    arrayList3.add(Base64.decode(str, 0));
                                }
                                arrayList2.add(arrayList3);
                            }
                        }
                    } else {
                        String[] stringArray2 = resources.getStringArray(resourceId);
                        ArrayList arrayList4 = new ArrayList();
                        for (String str2 : stringArray2) {
                            arrayList4.add(Base64.decode(str2, 0));
                        }
                        arrayList2.add(arrayList4);
                    }
                    typedArrayObtainTypedArray.recycle();
                    list = arrayList2;
                }
            } catch (Throwable th) {
                typedArrayObtainTypedArray.recycle();
                throw th;
            }
        }
        c7 c7Var = new c7();
        c7Var.a = string;
        c7Var.b = string2;
        c7Var.c = string3;
        list.getClass();
        c7Var.d = list;
        c7Var.e = string + "-" + string2 + "-" + string3;
        VarHandle.storeStoreFence();
        g7 g7Var = new g7();
        g7Var.a = c7Var;
        g7Var.c = integer;
        g7Var.b = integer2;
        VarHandle.storeStoreFence();
        return g7Var;
    }

    public static void b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }
}
