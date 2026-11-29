package androidx.preference;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import com.heytap.backup.sdk.common.utils.Constants;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.Collections;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f1965e = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f1966f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1967a;
    public final z c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f1968b = new Object[2];
    public final String[] d = {Preference.class.getPackage().getName() + ".", SwitchPreference.class.getPackage().getName() + "."};

    public v(Context context, z zVar) {
        this.f1967a = context;
        this.c = zVar;
    }

    public final Preference a(String str, String[] strArr, AttributeSet attributeSet) throws ClassNotFoundException {
        Class<?> cls;
        HashMap map = f1966f;
        Constructor<?> constructor = (Constructor) map.get(str);
        if (constructor == null) {
            try {
                try {
                    ClassLoader classLoader = this.f1967a.getClassLoader();
                    if (strArr == null || strArr.length == 0) {
                        cls = Class.forName(str, false, classLoader);
                    } else {
                        cls = null;
                        ClassNotFoundException e3 = null;
                        for (String str2 : strArr) {
                            try {
                                cls = Class.forName(str2 + str, false, classLoader);
                                break;
                            } catch (ClassNotFoundException e10) {
                                e3 = e10;
                            }
                        }
                        if (cls == null) {
                            if (e3 != null) {
                                throw e3;
                            }
                            throw new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
                        }
                    }
                    constructor = cls.getConstructor(f1965e);
                    constructor.setAccessible(true);
                    map.put(str, constructor);
                } catch (Exception e11) {
                    InflateException inflateException = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
                    inflateException.initCause(e11);
                    throw inflateException;
                }
            } catch (ClassNotFoundException e12) {
                throw e12;
            }
        }
        Object[] objArr = this.f1968b;
        objArr[1] = attributeSet;
        return (Preference) constructor.newInstance(objArr);
    }

    public final Preference b(String str, AttributeSet attributeSet) {
        try {
            return -1 == str.indexOf(46) ? a(str, this.d, attributeSet) : a(str, null, attributeSet);
        } catch (InflateException e3) {
            throw e3;
        } catch (ClassNotFoundException e10) {
            InflateException inflateException = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class (not found)" + str);
            inflateException.initCause(e10);
            throw inflateException;
        } catch (Exception e11) {
            InflateException inflateException2 = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
            inflateException2.initCause(e11);
            throw inflateException2;
        }
    }

    public final PreferenceGroup c(XmlResourceParser xmlResourceParser, PreferenceScreen preferenceScreen) {
        int next;
        PreferenceGroup preferenceGroup;
        synchronized (this.f1968b) {
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
            this.f1968b[0] = this.f1967a;
            do {
                try {
                    try {
                        try {
                            next = xmlResourceParser.next();
                            if (next == 2) {
                                break;
                            }
                        } catch (IOException e3) {
                            InflateException inflateException = new InflateException(xmlResourceParser.getPositionDescription() + ": " + e3.getMessage());
                            inflateException.initCause(e3);
                            throw inflateException;
                        }
                    } catch (InflateException e10) {
                        throw e10;
                    }
                } catch (XmlPullParserException e11) {
                    InflateException inflateException2 = new InflateException(e11.getMessage());
                    inflateException2.initCause(e11);
                    throw inflateException2;
                }
            } while (next != 1);
            if (next != 2) {
                throw new InflateException(xmlResourceParser.getPositionDescription() + ": No start tag found!");
            }
            PreferenceGroup preferenceGroup2 = (PreferenceGroup) b(xmlResourceParser.getName(), attributeSetAsAttributeSet);
            if (preferenceScreen == null) {
                preferenceGroup = preferenceScreen;
                preferenceGroup2.q(this.c);
                preferenceGroup = preferenceGroup2;
            }
            preferenceGroup = preferenceScreen;
            d(xmlResourceParser, preferenceGroup, attributeSetAsAttributeSet);
        }
        return preferenceGroup;
    }

    public final void d(XmlResourceParser xmlResourceParser, Preference preference, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        long jLongValue;
        int depth = xmlResourceParser.getDepth();
        while (true) {
            int next = xmlResourceParser.next();
            if ((next == 3 && xmlResourceParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                String name = xmlResourceParser.getName();
                if (Constants.MessagerConstants.INTENT_KEY.equals(name)) {
                    try {
                        preference.f1896s = Intent.parseIntent(this.f1967a.getResources(), xmlResourceParser, attributeSet);
                    } catch (IOException e3) {
                        XmlPullParserException xmlPullParserException = new XmlPullParserException("Error parsing preference");
                        xmlPullParserException.initCause(e3);
                        throw xmlPullParserException;
                    }
                } else if ("extra".equals(name)) {
                    Resources resources = this.f1967a.getResources();
                    if (preference.f1898u == null) {
                        preference.f1898u = new Bundle();
                    }
                    resources.parseBundleExtra("extra", attributeSet, preference.f1898u);
                    try {
                        int depth2 = xmlResourceParser.getDepth();
                        while (true) {
                            int next2 = xmlResourceParser.next();
                            if (next2 == 1 || (next2 == 3 && xmlResourceParser.getDepth() <= depth2)) {
                                break;
                            }
                        }
                    } catch (IOException e10) {
                        XmlPullParserException xmlPullParserException2 = new XmlPullParserException("Error parsing preference");
                        xmlPullParserException2.initCause(e10);
                        throw xmlPullParserException2;
                    }
                } else {
                    Preference preferenceB = b(name, attributeSet);
                    PreferenceGroup preferenceGroup = (PreferenceGroup) preference;
                    if (!preferenceGroup.V.contains(preferenceB)) {
                        if (preferenceB.f1895r != null) {
                            PreferenceGroup preferenceGroup2 = preferenceGroup;
                            while (true) {
                                PreferenceGroup preferenceGroup3 = preferenceGroup2.O;
                                if (preferenceGroup3 == null) {
                                    break;
                                } else {
                                    preferenceGroup2 = preferenceGroup3;
                                }
                            }
                            String str = preferenceB.f1895r;
                            if (preferenceGroup2.G(str) != null) {
                                Log.e("PreferenceGroup", "Found duplicated key: \"" + str + "\". This can cause unintended behaviour, please use unique keys for every preference.");
                            }
                        }
                        int i9 = preferenceB.f1890g;
                        if (i9 == Integer.MAX_VALUE) {
                            if (preferenceGroup.W) {
                                int i10 = preferenceGroup.X;
                                preferenceGroup.X = i10 + 1;
                                if (i10 != i9) {
                                    preferenceB.f1890g = i10;
                                    u uVar = preferenceB.M;
                                    if (uVar != null) {
                                        Handler handler = uVar.f1963e;
                                        a2.k kVar = uVar.f1964f;
                                        handler.removeCallbacks(kVar);
                                        handler.post(kVar);
                                    }
                                }
                            }
                            if (preferenceB instanceof PreferenceGroup) {
                                ((PreferenceGroup) preferenceB).W = preferenceGroup.W;
                            }
                        }
                        int iBinarySearch = Collections.binarySearch(preferenceGroup.V, preferenceB);
                        if (iBinarySearch < 0) {
                            iBinarySearch = (iBinarySearch * (-1)) - 1;
                        }
                        boolean zD = preferenceGroup.D();
                        if (preferenceB.B == zD) {
                            preferenceB.B = !zD;
                            preferenceB.o(preferenceB.D());
                            preferenceB.n();
                        }
                        synchronized (preferenceGroup) {
                            preferenceGroup.V.add(iBinarySearch, preferenceB);
                        }
                        z zVar = preferenceGroup.f1887b;
                        String str2 = preferenceB.f1895r;
                        if (str2 == null || !preferenceGroup.T.containsKey(str2)) {
                            synchronized (zVar) {
                                jLongValue = zVar.f1970b;
                                zVar.f1970b = 1 + jLongValue;
                            }
                        } else {
                            jLongValue = ((Long) preferenceGroup.T.getOrDefault(str2, null)).longValue();
                            preferenceGroup.T.remove(str2);
                        }
                        preferenceB.c = jLongValue;
                        preferenceB.d = true;
                        try {
                            preferenceB.q(zVar);
                            preferenceB.d = false;
                            if (preferenceB.O != null) {
                                throw new IllegalStateException("This preference already has a parent. You must remove the existing parent before assigning a new one.");
                            }
                            preferenceB.O = preferenceGroup;
                            if (preferenceGroup.Y) {
                                preferenceB.p();
                            }
                            u uVar2 = preferenceGroup.M;
                            if (uVar2 != null) {
                                Handler handler2 = uVar2.f1963e;
                                a2.k kVar2 = uVar2.f1964f;
                                handler2.removeCallbacks(kVar2);
                                handler2.post(kVar2);
                            }
                        } catch (Throwable th) {
                            preferenceB.d = false;
                            throw th;
                        }
                    }
                    d(xmlResourceParser, preferenceB, attributeSet);
                }
            }
        }
    }
}
