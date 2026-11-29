package g;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.l1;
import androidx.appcompat.widget.n3;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class i extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f9008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f9009f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f9010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f9011b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        f9008e = clsArr;
        f9009f = clsArr;
    }

    public i(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.f9010a = objArr;
        this.f9011b = objArr;
    }

    public static Object a(Context context) {
        return (!(context instanceof Activity) && (context instanceof ContextWrapper)) ? a(((ContextWrapper) context).getBaseContext()) : context;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        boolean z10;
        int i9;
        h hVar = new h(this, menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            z10 = true;
            i9 = 2;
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
        boolean z11 = false;
        boolean z12 = false;
        String str = null;
        while (!z11) {
            if (eventType == z10) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i9) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z12 && name2.equals(str)) {
                        z12 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        hVar.f8986b = 0;
                        hVar.c = 0;
                        hVar.d = 0;
                        hVar.f8987e = 0;
                        hVar.f8988f = z10;
                        hVar.f8989g = z10;
                    } else if (name2.equals("item")) {
                        if (!hVar.f8990h) {
                            androidx.core.view.f fVar = hVar.f9007z;
                            if (fVar == null || !fVar.hasSubMenu()) {
                                hVar.f8990h = z10;
                                hVar.b(hVar.f8985a.add(hVar.f8986b, hVar.f8991i, hVar.f8992j, hVar.f8993k));
                            } else {
                                hVar.f8990h = z10;
                                hVar.b(hVar.f8985a.addSubMenu(hVar.f8986b, hVar.f8991i, hVar.f8992j, hVar.f8993k).getItem());
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z11 = z10;
                    }
                }
            } else if (!z12) {
                String name3 = xmlResourceParser.getName();
                boolean zEquals = name3.equals("group");
                i iVar = hVar.E;
                if (zEquals) {
                    TypedArray typedArrayObtainStyledAttributes = iVar.c.obtainStyledAttributes(attributeSet, R$styleable.MenuGroup);
                    hVar.f8986b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MenuGroup_android_id, 0);
                    hVar.c = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_menuCategory, 0);
                    hVar.d = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_orderInCategory, 0);
                    hVar.f8987e = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_checkableBehavior, 0);
                    hVar.f8988f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MenuGroup_android_visible, z10);
                    hVar.f8989g = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MenuGroup_android_enabled, z10);
                    typedArrayObtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    n3 n3VarE = n3.e(iVar.c, attributeSet, R$styleable.MenuItem);
                    int i10 = R$styleable.MenuItem_android_id;
                    TypedArray typedArray = n3VarE.f820b;
                    hVar.f8991i = typedArray.getResourceId(i10, 0);
                    hVar.f8992j = (typedArray.getInt(R$styleable.MenuItem_android_orderInCategory, hVar.d) & 65535) | (typedArray.getInt(R$styleable.MenuItem_android_menuCategory, hVar.c) & (-65536));
                    hVar.f8993k = typedArray.getText(R$styleable.MenuItem_android_title);
                    hVar.f8994l = typedArray.getText(R$styleable.MenuItem_android_titleCondensed);
                    hVar.f8995m = typedArray.getResourceId(R$styleable.MenuItem_android_icon, 0);
                    String string = typedArray.getString(R$styleable.MenuItem_android_alphabeticShortcut);
                    hVar.f8996n = string == null ? (char) 0 : string.charAt(0);
                    hVar.f8997o = typedArray.getInt(R$styleable.MenuItem_alphabeticModifiers, 4096);
                    String string2 = typedArray.getString(R$styleable.MenuItem_android_numericShortcut);
                    hVar.f8998p = string2 == null ? (char) 0 : string2.charAt(0);
                    hVar.f8999q = typedArray.getInt(R$styleable.MenuItem_numericModifiers, 4096);
                    int i11 = R$styleable.MenuItem_android_checkable;
                    if (typedArray.hasValue(i11)) {
                        hVar.f9000r = typedArray.getBoolean(i11, false) ? 1 : 0;
                    } else {
                        hVar.f9000r = hVar.f8987e;
                    }
                    hVar.f9001s = typedArray.getBoolean(R$styleable.MenuItem_android_checked, false);
                    hVar.f9002t = typedArray.getBoolean(R$styleable.MenuItem_android_visible, hVar.f8988f);
                    hVar.f9003u = typedArray.getBoolean(R$styleable.MenuItem_android_enabled, hVar.f8989g);
                    hVar.f9004v = typedArray.getInt(R$styleable.MenuItem_showAsAction, -1);
                    hVar.f9006y = typedArray.getString(R$styleable.MenuItem_android_onClick);
                    hVar.f9005w = typedArray.getResourceId(R$styleable.MenuItem_actionLayout, 0);
                    hVar.x = typedArray.getString(R$styleable.MenuItem_actionViewClass);
                    String string3 = typedArray.getString(R$styleable.MenuItem_actionProviderClass);
                    boolean z13 = string3 != null ? z10 : false;
                    if (z13 && hVar.f9005w == 0 && hVar.x == null) {
                        hVar.f9007z = (androidx.core.view.f) hVar.a(string3, f9009f, iVar.f9011b);
                    } else {
                        if (z13) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        hVar.f9007z = null;
                    }
                    hVar.A = typedArray.getText(R$styleable.MenuItem_contentDescription);
                    hVar.B = typedArray.getText(R$styleable.MenuItem_tooltipText);
                    int i12 = R$styleable.MenuItem_iconTintMode;
                    if (typedArray.hasValue(i12)) {
                        hVar.D = l1.b(typedArray.getInt(i12, -1), hVar.D);
                    } else {
                        hVar.D = null;
                    }
                    int i13 = R$styleable.MenuItem_iconTint;
                    if (typedArray.hasValue(i13)) {
                        hVar.C = n3VarE.a(i13);
                    } else {
                        hVar.C = null;
                    }
                    n3VarE.g();
                    hVar.f8990h = false;
                    z10 = true;
                } else if (name3.equals("menu")) {
                    z10 = true;
                    hVar.f8990h = true;
                    SubMenu subMenuAddSubMenu = hVar.f8985a.addSubMenu(hVar.f8986b, hVar.f8991i, hVar.f8992j, hVar.f8993k);
                    hVar.b(subMenuAddSubMenu.getItem());
                    b(xmlResourceParser, attributeSet, subMenuAddSubMenu);
                } else {
                    z10 = true;
                    str = name3;
                    z12 = true;
                }
            }
            eventType = xmlResourceParser.next();
            i9 = 2;
            z12 = z12;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i9, Menu menu) {
        if (!(menu instanceof w.a)) {
            super.inflate(i9, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.c.getResources().getLayout(i9);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (IOException e3) {
                    throw new InflateException("Error inflating menu XML", e3);
                }
            } catch (XmlPullParserException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
