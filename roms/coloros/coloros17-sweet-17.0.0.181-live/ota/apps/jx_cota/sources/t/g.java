package t;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f9202b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f9203a = new HashMap();

    static {
        HashMap map = new HashMap();
        f9202b = map;
        try {
            map.put("KeyAttribute", e.class.getConstructor(null));
            map.put("KeyPosition", i.class.getConstructor(null));
            map.put("KeyCycle", f.class.getConstructor(null));
            map.put("KeyTimeCycle", j.class.getConstructor(null));
            map.put("KeyTrigger", k.class.getConstructor(null));
        } catch (NoSuchMethodException e10) {
            Log.e("KeyFrames", "unable to load", e10);
        }
    }

    public g(Context context, XmlResourceParser xmlResourceParser) {
        Exception e10;
        c cVar;
        HashMap map;
        HashMap map2;
        try {
            int eventType = xmlResourceParser.getEventType();
            c cVar2 = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    HashMap map3 = f9202b;
                    if (map3.containsKey(name)) {
                        try {
                            Constructor constructor = (Constructor) map3.get(name);
                            if (constructor == null) {
                                throw new NullPointerException("Keymaker for " + name + " not found");
                            }
                            cVar = (c) constructor.newInstance(null);
                            try {
                                cVar.d(context, Xml.asAttributeSet(xmlResourceParser));
                                b(cVar);
                            } catch (Exception e11) {
                                e10 = e11;
                                Log.e("KeyFrames", "unable to create ", e10);
                            }
                            cVar2 = cVar;
                        } catch (Exception e12) {
                            c cVar3 = cVar2;
                            e10 = e12;
                            cVar = cVar3;
                        }
                        Log.e("KeyFrames", "unable to create ", e10);
                        cVar2 = cVar;
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (cVar2 != null && (map2 = cVar2.d) != null) {
                            androidx.constraintlayout.widget.a.d(context, xmlResourceParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && cVar2 != null && (map = cVar2.d) != null) {
                        androidx.constraintlayout.widget.a.d(context, xmlResourceParser, map);
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e13) {
            e13.printStackTrace();
        } catch (XmlPullParserException e14) {
            e14.printStackTrace();
        }
    }

    public final void a(n nVar) {
        Integer numValueOf = Integer.valueOf(nVar.f9232c);
        HashMap map = this.f9203a;
        ArrayList arrayList = (ArrayList) map.get(numValueOf);
        if (arrayList != null) {
            nVar.f9250w.addAll(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) map.get(-1);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList2.get(i7);
                i7++;
                c cVar = (c) obj;
                String str = ((androidx.constraintlayout.widget.c) nVar.f9231b.getLayoutParams()).constraintTag;
                String str2 = cVar.f9156c;
                if ((str2 == null || str == null) ? false : str.matches(str2)) {
                    nVar.a(cVar);
                }
            }
        }
    }

    public final void b(c cVar) {
        Integer numValueOf = Integer.valueOf(cVar.f9155b);
        HashMap map = this.f9203a;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(cVar.f9155b), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) map.get(Integer.valueOf(cVar.f9155b));
        if (arrayList != null) {
            arrayList.add(cVar);
        }
    }
}
