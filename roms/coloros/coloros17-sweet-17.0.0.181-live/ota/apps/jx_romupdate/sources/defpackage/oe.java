package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class oe extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public oe(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005f A[PHI: r3
      0x005f: PHI (r3v65 java.lang.String) = 
      (r3v1 java.lang.String)
      (r3v51 java.lang.String)
      (r3v1 java.lang.String)
      (r3v1 java.lang.String)
      (r3v1 java.lang.String)
      (r3v1 java.lang.String)
      (r3v1 java.lang.String)
      (r3v1 java.lang.String)
     binds: [B:40:0x00d7, B:88:0x0254, B:17:0x005d, B:38:0x00d0, B:30:0x0090, B:36:0x00b8, B:35:0x00a0, B:26:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x0249  */
    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        XmlPullParser xmlPullParser2;
        ColorStateList colorStateList;
        int resourceId;
        ne neVar = new ne();
        neVar.E = this;
        String str = null;
        neVar.C = null;
        neVar.D = null;
        neVar.a = menu;
        neVar.b = 0;
        neVar.c = 0;
        neVar.d = 0;
        neVar.e = 0;
        neVar.f = true;
        neVar.g = true;
        VarHandle.storeStoreFence();
        int eventType = xmlPullParser.getEventType();
        do {
            i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
                break;
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        String str2 = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i) {
                if (eventType != 3) {
                    xmlPullParser2 = xmlPullParser;
                } else {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str2)) {
                        xmlPullParser2 = xmlPullParser;
                        str2 = str;
                        z2 = false;
                    } else {
                        if (name2.equals("group")) {
                            neVar.b = 0;
                            neVar.c = 0;
                            neVar.d = 0;
                            neVar.e = 0;
                            neVar.f = true;
                            neVar.g = true;
                        } else if (name2.equals("item")) {
                            if (!neVar.h) {
                                c1 c1Var = neVar.z;
                                if (c1Var == null || !((ea) c1Var).a.hasSubMenu()) {
                                    neVar.h = true;
                                    neVar.b(neVar.a.add(neVar.b, neVar.i, neVar.j, neVar.k));
                                } else {
                                    neVar.h = true;
                                    neVar.b(neVar.a.addSubMenu(neVar.b, neVar.i, neVar.j, neVar.k).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            xmlPullParser2 = xmlPullParser;
                            z = true;
                        }
                        xmlPullParser2 = xmlPullParser;
                    }
                }
            } else if (z2) {
                xmlPullParser2 = xmlPullParser;
            } else {
                String name3 = xmlPullParser.getName();
                boolean zEquals = name3.equals("group");
                Context context = this.c;
                if (zEquals) {
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.q);
                    neVar.b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                    neVar.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                    neVar.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                    neVar.e = typedArrayObtainStyledAttributes.getInt(5, 0);
                    neVar.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                    neVar.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                    typedArrayObtainStyledAttributes.recycle();
                    xmlPullParser2 = xmlPullParser;
                    str = null;
                } else if (name3.equals("item")) {
                    TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ac.r);
                    neVar.i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                    neVar.j = (typedArrayObtainStyledAttributes2.getInt(5, neVar.c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, neVar.d) & 65535);
                    neVar.k = typedArrayObtainStyledAttributes2.getText(7);
                    neVar.l = typedArrayObtainStyledAttributes2.getText(8);
                    neVar.m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                    String string = typedArrayObtainStyledAttributes2.getString(9);
                    neVar.n = string == null ? (char) 0 : string.charAt(0);
                    neVar.o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                    String string2 = typedArrayObtainStyledAttributes2.getString(10);
                    neVar.p = string2 == null ? (char) 0 : string2.charAt(0);
                    neVar.q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                    if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                        neVar.r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                    } else {
                        neVar.r = neVar.e;
                    }
                    neVar.s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                    neVar.t = typedArrayObtainStyledAttributes2.getBoolean(4, neVar.f);
                    neVar.u = typedArrayObtainStyledAttributes2.getBoolean(1, neVar.g);
                    neVar.v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                    neVar.y = typedArrayObtainStyledAttributes2.getString(12);
                    neVar.w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                    neVar.x = typedArrayObtainStyledAttributes2.getString(15);
                    String string3 = typedArrayObtainStyledAttributes2.getString(14);
                    boolean z3 = string3 != null;
                    if (z3 && neVar.w == 0 && neVar.x == null) {
                        neVar.z = (c1) neVar.a(string3, f, this.b);
                    } else {
                        if (z3) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        neVar.z = null;
                    }
                    neVar.A = typedArrayObtainStyledAttributes2.getText(17);
                    neVar.B = typedArrayObtainStyledAttributes2.getText(22);
                    if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                        neVar.D = d6.c(typedArrayObtainStyledAttributes2.getInt(19, -1), neVar.D);
                    } else {
                        neVar.D = null;
                    }
                    if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                        if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0) {
                            colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                        } else {
                            int i2 = o2.a;
                            colorStateList = context.getColorStateList(resourceId);
                            if (colorStateList == null) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                            }
                        }
                        neVar.C = colorStateList;
                        str = null;
                    } else {
                        str = null;
                        neVar.C = null;
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                    neVar.h = false;
                    xmlPullParser2 = xmlPullParser;
                } else {
                    str = null;
                    if (name3.equals("menu")) {
                        neVar.h = true;
                        SubMenu subMenuAddSubMenu = neVar.a.addSubMenu(neVar.b, neVar.i, neVar.j, neVar.k);
                        neVar.b(subMenuAddSubMenu.getItem());
                        xmlPullParser2 = xmlPullParser;
                        b(xmlPullParser2, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser2 = xmlPullParser;
                        z2 = true;
                        str2 = name3;
                    }
                }
            }
            eventType = xmlPullParser2.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof le)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.c.getResources().getLayout(i);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (IOException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
