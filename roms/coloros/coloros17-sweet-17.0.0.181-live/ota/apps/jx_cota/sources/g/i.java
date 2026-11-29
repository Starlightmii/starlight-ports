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
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.l1;
import androidx.appcompat.widget.l3;
import java.io.IOException;
import okhttp3.internal.http2.Settings;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class i extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f5829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f5830f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f5831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f5832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f5833c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        f5829e = clsArr;
        f5830f = clsArr;
    }

    public i(Context context) {
        super(context);
        this.f5833c = context;
        Object[] objArr = {context};
        this.f5831a = objArr;
        this.f5832b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        boolean z10;
        int i7;
        XmlResourceParser xmlResourceParser2;
        h hVar = new h(this, menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            z10 = true;
            i7 = 2;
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
            if (eventType != i7) {
                if (eventType != 3) {
                    xmlResourceParser2 = xmlResourceParser;
                } else {
                    String name2 = xmlResourceParser.getName();
                    if (z12 && name2.equals(str)) {
                        xmlResourceParser2 = xmlResourceParser;
                        z12 = false;
                        str = null;
                    } else {
                        if (name2.equals("group")) {
                            hVar.f5806b = 0;
                            hVar.f5807c = 0;
                            hVar.d = 0;
                            hVar.f5808e = 0;
                            hVar.f5809f = z10;
                            hVar.f5810g = z10;
                        } else if (name2.equals("item")) {
                            if (!hVar.f5811h) {
                                i0.e eVar = hVar.f5828z;
                                if (eVar == null || !eVar.hasSubMenu()) {
                                    hVar.f5811h = z10;
                                    hVar.b(hVar.f5805a.add(hVar.f5806b, hVar.f5812i, hVar.j, hVar.f5813k));
                                } else {
                                    hVar.f5811h = z10;
                                    hVar.b(hVar.f5805a.addSubMenu(hVar.f5806b, hVar.f5812i, hVar.j, hVar.f5813k).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            xmlResourceParser2 = xmlResourceParser;
                            z11 = z10;
                        }
                        xmlResourceParser2 = xmlResourceParser;
                    }
                }
            } else if (z12) {
                xmlResourceParser2 = xmlResourceParser;
            } else {
                String name3 = xmlResourceParser.getName();
                boolean zEquals = name3.equals("group");
                i iVar = hVar.E;
                if (zEquals) {
                    TypedArray typedArrayObtainStyledAttributes = iVar.f5833c.obtainStyledAttributes(attributeSet, R$styleable.MenuGroup);
                    hVar.f5806b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MenuGroup_android_id, 0);
                    hVar.f5807c = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_menuCategory, 0);
                    hVar.d = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_orderInCategory, 0);
                    hVar.f5808e = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_checkableBehavior, 0);
                    hVar.f5809f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MenuGroup_android_visible, z10);
                    hVar.f5810g = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MenuGroup_android_enabled, z10);
                    typedArrayObtainStyledAttributes.recycle();
                    xmlResourceParser2 = xmlResourceParser;
                } else if (name3.equals("item")) {
                    l3 l3VarE = l3.e(iVar.f5833c, attributeSet, R$styleable.MenuItem);
                    int i10 = R$styleable.MenuItem_android_id;
                    TypedArray typedArray = l3VarE.f796b;
                    hVar.f5812i = typedArray.getResourceId(i10, 0);
                    hVar.j = (typedArray.getInt(R$styleable.MenuItem_android_orderInCategory, hVar.d) & Settings.DEFAULT_INITIAL_WINDOW_SIZE) | (typedArray.getInt(R$styleable.MenuItem_android_menuCategory, hVar.f5807c) & (-65536));
                    hVar.f5813k = typedArray.getText(R$styleable.MenuItem_android_title);
                    hVar.f5814l = typedArray.getText(R$styleable.MenuItem_android_titleCondensed);
                    hVar.f5815m = typedArray.getResourceId(R$styleable.MenuItem_android_icon, 0);
                    String string = typedArray.getString(R$styleable.MenuItem_android_alphabeticShortcut);
                    hVar.f5816n = string == null ? (char) 0 : string.charAt(0);
                    hVar.f5817o = typedArray.getInt(R$styleable.MenuItem_alphabeticModifiers, 4096);
                    String string2 = typedArray.getString(R$styleable.MenuItem_android_numericShortcut);
                    hVar.f5818p = string2 == null ? (char) 0 : string2.charAt(0);
                    hVar.f5819q = typedArray.getInt(R$styleable.MenuItem_numericModifiers, 4096);
                    int i11 = R$styleable.MenuItem_android_checkable;
                    if (typedArray.hasValue(i11)) {
                        hVar.f5820r = typedArray.getBoolean(i11, false) ? 1 : 0;
                    } else {
                        hVar.f5820r = hVar.f5808e;
                    }
                    hVar.f5821s = typedArray.getBoolean(R$styleable.MenuItem_android_checked, false);
                    hVar.f5822t = typedArray.getBoolean(R$styleable.MenuItem_android_visible, hVar.f5809f);
                    hVar.f5823u = typedArray.getBoolean(R$styleable.MenuItem_android_enabled, hVar.f5810g);
                    hVar.f5824v = typedArray.getInt(R$styleable.MenuItem_showAsAction, -1);
                    hVar.f5827y = typedArray.getString(R$styleable.MenuItem_android_onClick);
                    hVar.f5825w = typedArray.getResourceId(R$styleable.MenuItem_actionLayout, 0);
                    hVar.f5826x = typedArray.getString(R$styleable.MenuItem_actionViewClass);
                    String string3 = typedArray.getString(R$styleable.MenuItem_actionProviderClass);
                    boolean z13 = string3 != null ? z10 : false;
                    if (z13 && hVar.f5825w == 0 && hVar.f5826x == null) {
                        hVar.f5828z = (i0.e) hVar.a(string3, f5830f, iVar.f5832b);
                    } else {
                        if (z13) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        hVar.f5828z = null;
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
                        hVar.C = l3VarE.a(i13);
                    } else {
                        hVar.C = null;
                    }
                    l3VarE.g();
                    hVar.f5811h = false;
                    xmlResourceParser2 = xmlResourceParser;
                    z10 = true;
                } else if (name3.equals("menu")) {
                    z10 = true;
                    hVar.f5811h = true;
                    SubMenu subMenuAddSubMenu = hVar.f5805a.addSubMenu(hVar.f5806b, hVar.f5812i, hVar.j, hVar.f5813k);
                    hVar.b(subMenuAddSubMenu.getItem());
                    xmlResourceParser2 = xmlResourceParser;
                    b(xmlResourceParser2, attributeSet, subMenuAddSubMenu);
                } else {
                    xmlResourceParser2 = xmlResourceParser;
                    z10 = true;
                    str = name3;
                    z12 = true;
                }
            }
            eventType = xmlResourceParser2.next();
            i7 = 2;
            z12 = z12;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i7, Menu menu) {
        if (!(menu instanceof c0.a)) {
            super.inflate(i7, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z10 = false;
        try {
            try {
                layout = this.f5833c.getResources().getLayout(i7);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof MenuBuilder) {
                    MenuBuilder menuBuilder = (MenuBuilder) menu;
                    if (menuBuilder.isDispatchingItemsChanged()) {
                        menuBuilder.stopDispatchingItemsChanged();
                        z10 = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z10) {
                    ((MenuBuilder) menu).startDispatchingItemsChanged();
                }
                layout.close();
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th) {
            if (z10) {
                ((MenuBuilder) menu).startDispatchingItemsChanged();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
