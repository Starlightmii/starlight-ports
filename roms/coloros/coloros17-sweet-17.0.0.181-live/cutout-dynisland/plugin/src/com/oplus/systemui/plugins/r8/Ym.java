package com.oplus.systemui.plugins.r8;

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
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public final class Ym extends MenuInflater {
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

    public Ym(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.oplus.systemui.plugins.r8.Ym] */
    /* JADX WARN: Type inference failed for: r3v15, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        ?? r4;
        int i;
        ?? r8;
        ColorStateList colorStateList;
        int resourceId;
        Xm xm = new Xm(this, menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            r4 = 1;
            i = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
                break;
            }
            eventType = xmlResourceParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == r4) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType == i) {
                if (!z2) {
                    String name2 = xmlResourceParser.getName();
                    boolean zEquals = name2.equals("group");
                    Ym ym = xm.E;
                    if (zEquals) {
                        ?? ObtainStyledAttributes = ym.c.obtainStyledAttributes(attributeSet, AbstractC0239hj.p);
                        xm.b = ObtainStyledAttributes.getResourceId(r4, 0);
                        xm.c = ObtainStyledAttributes.getInt(3, 0);
                        xm.d = ObtainStyledAttributes.getInt(4, 0);
                        xm.e = ObtainStyledAttributes.getInt(5, 0);
                        xm.f = ObtainStyledAttributes.getBoolean(2, r4);
                        xm.g = ObtainStyledAttributes.getBoolean(0, r4);
                        ObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        Context context = ym.c;
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0239hj.q);
                        xm.i = typedArrayObtainStyledAttributes.getResourceId(2, 0);
                        xm.j = (typedArrayObtainStyledAttributes.getInt(5, xm.c) & (-65536)) | (typedArrayObtainStyledAttributes.getInt(6, xm.d) & 65535);
                        xm.k = typedArrayObtainStyledAttributes.getText(7);
                        xm.l = typedArrayObtainStyledAttributes.getText(8);
                        xm.m = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes.getString(9);
                        xm.n = string == null ? (char) 0 : string.charAt(0);
                        xm.o = typedArrayObtainStyledAttributes.getInt(16, 4096);
                        String string2 = typedArrayObtainStyledAttributes.getString(10);
                        xm.p = string2 == null ? (char) 0 : string2.charAt(0);
                        xm.q = typedArrayObtainStyledAttributes.getInt(20, 4096);
                        if (typedArrayObtainStyledAttributes.hasValue(11)) {
                            xm.r = typedArrayObtainStyledAttributes.getBoolean(11, false) ? 1 : 0;
                        } else {
                            xm.r = xm.e;
                        }
                        xm.s = typedArrayObtainStyledAttributes.getBoolean(3, false);
                        xm.t = typedArrayObtainStyledAttributes.getBoolean(4, xm.f);
                        xm.u = typedArrayObtainStyledAttributes.getBoolean(1, xm.g);
                        xm.v = typedArrayObtainStyledAttributes.getInt(21, -1);
                        xm.y = typedArrayObtainStyledAttributes.getString(12);
                        xm.w = typedArrayObtainStyledAttributes.getResourceId(13, 0);
                        xm.x = typedArrayObtainStyledAttributes.getString(15);
                        String string3 = typedArrayObtainStyledAttributes.getString(14);
                        boolean z3 = string3 != null;
                        if (z3 && xm.w == 0 && xm.x == null) {
                            xm.z = (ActionProviderVisibilityListenerC0208gg) xm.a(string3, f, ym.b);
                        } else {
                            if (z3) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            xm.z = null;
                        }
                        xm.A = typedArrayObtainStyledAttributes.getText(17);
                        xm.B = typedArrayObtainStyledAttributes.getText(22);
                        if (typedArrayObtainStyledAttributes.hasValue(19)) {
                            xm.D = AbstractC0173f9.b(typedArrayObtainStyledAttributes.getInt(19, -1), xm.D);
                        } else {
                            xm.D = null;
                        }
                        if (typedArrayObtainStyledAttributes.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(18, 0)) == 0 || (colorStateList = fr.t(context, resourceId)) == null) {
                                colorStateList = typedArrayObtainStyledAttributes.getColorStateList(18);
                            }
                            xm.C = colorStateList;
                        } else {
                            xm.C = null;
                        }
                        typedArrayObtainStyledAttributes.recycle();
                        xm.h = false;
                        xmlResourceParser = xmlResourceParser;
                        r8 = 1;
                    } else if (name2.equals("menu")) {
                        r8 = 1;
                        xm.h = true;
                        SubMenu subMenuAddSubMenu = xm.a.addSubMenu(xm.b, xm.i, xm.j, xm.k);
                        xm.b(subMenuAddSubMenu.getItem());
                        xmlResourceParser = xmlResourceParser;
                        b(xmlResourceParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlResourceParser = xmlResourceParser;
                        r8 = 1;
                        str = name2;
                        z2 = true;
                    }
                }
                r8 = r4;
                z = z;
            } else if (eventType != 3) {
                r8 = r4;
                z = z;
            } else {
                String name3 = xmlResourceParser.getName();
                if (z2 && name3.equals(str)) {
                    xmlResourceParser = xmlResourceParser;
                    r8 = r4;
                    z2 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        xm.b = 0;
                        xm.c = 0;
                        xm.d = 0;
                        xm.e = 0;
                        xm.f = r4;
                        xm.g = r4;
                    } else if (name3.equals("item")) {
                        if (!xm.h) {
                            ActionProviderVisibilityListenerC0208gg actionProviderVisibilityListenerC0208gg = xm.z;
                            if (actionProviderVisibilityListenerC0208gg == null || !actionProviderVisibilityListenerC0208gg.a.hasSubMenu()) {
                                xm.h = r4;
                                xm.b(xm.a.add(xm.b, xm.i, xm.j, xm.k));
                            } else {
                                xm.h = r4;
                                xm.b(xm.a.addSubMenu(xm.b, xm.i, xm.j, xm.k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        ?? r9 = r4;
                        z = r9 == true ? 1 : 0;
                        r8 = r9;
                    }
                    r8 = r4;
                    z = z;
                }
            }
            eventType = xmlResourceParser.next();
            r4 = r8;
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof MenuC0069bg)) {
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
