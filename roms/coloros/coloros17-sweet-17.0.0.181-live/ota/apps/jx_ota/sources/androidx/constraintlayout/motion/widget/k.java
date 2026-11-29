package androidx.constraintlayout.motion.widget;

import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f1021b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1022a = new HashMap();

    static {
        HashMap map = new HashMap();
        f1021b = map;
        try {
            map.put("KeyAttribute", b.class.getConstructor(null));
            map.put("KeyPosition", l.class.getConstructor(null));
            map.put("KeyCycle", c.class.getConstructor(null));
            map.put("KeyTimeCycle", m.class.getConstructor(null));
            map.put("KeyTrigger", n.class.getConstructor(null));
        } catch (NoSuchMethodException e3) {
            Log.e("KeyFrames", "unable to load", e3);
        }
    }

    public k(XmlResourceParser xmlResourceParser) {
        try {
            int eventType = xmlResourceParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    HashMap map = f1021b;
                    if (map.containsKey(name)) {
                        try {
                            if (((Constructor) map.get(name)).newInstance(null) != null) {
                                throw new ClassCastException();
                            }
                            Xml.asAttributeSet(xmlResourceParser);
                            throw null;
                        } catch (Exception e3) {
                            Log.e("KeyFrames", "unable to create ", e3);
                            eventType = xmlResourceParser.next();
                        }
                    } else {
                        name.equalsIgnoreCase("CustomAttribute");
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public final void a(p pVar) {
        HashMap map = this.f1022a;
        ArrayList arrayList = (ArrayList) map.get(Integer.valueOf(pVar.f1049b));
        if (arrayList != null) {
            pVar.f1066u.addAll(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) map.get(-1);
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                androidx.view.e.y(it.next());
                String str = ((androidx.constraintlayout.widget.e) pVar.f1048a.getLayoutParams()).constraintTag;
                throw null;
            }
        }
    }
}
