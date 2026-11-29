package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.startup.StartupException;
import com.oplus.systemui.plugins.R;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.h2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0222h2 {
    public static volatile C0222h2 d;
    public static final Object e = new Object();
    public static final Object f = new Object();
    public static C0222h2 g;
    public final Object a;
    public final Object b;
    public Object c;

    public C0222h2() {
        MathContext DECIMAL64 = MathContext.DECIMAL64;
        Intrinsics.checkNotNullExpressionValue(DECIMAL64, "DECIMAL64");
        this.b = DECIMAL64;
        this.c = new LinkedHashMap();
        this.a = new LinkedHashMap();
    }

    public static C0222h2 j(Context context) {
        if (d == null) {
            synchronized (e) {
                try {
                    if (d == null) {
                        d = new C0222h2(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public static C0222h2 l(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new C0222h2(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static BigDecimal p(boolean z) {
        BigDecimal bigDecimal;
        String str;
        if (z) {
            bigDecimal = BigDecimal.ONE;
            str = "ONE";
        } else {
            bigDecimal = BigDecimal.ZERO;
            str = "ZERO";
        }
        Intrinsics.checkNotNullExpressionValue(bigDecimal, str);
        return bigDecimal;
    }

    public void a(String name, AbstractC0705yb function) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(function, "function");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        String lowerCase = name.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        Pair pair = new Pair(lowerCase, function);
        linkedHashMap.put(pair.c(), pair.d());
    }

    public void b(Bundle bundle) {
        HashSet hashSet;
        String string = ((Context) this.a).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = (HashSet) this.c;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (Gc.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    c((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new StartupException(e2);
            }
        }
    }

    public Object c(Class cls, HashSet hashSet) {
        boolean zBooleanValue;
        Object objB;
        try {
            if (Hc.g == null) {
                zBooleanValue = Trace.isEnabled();
            } else {
                try {
                    if (Hc.g == null) {
                        Hc.f = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                        Hc.g = Trace.class.getMethod("isTagEnabled", Long.TYPE);
                    }
                    zBooleanValue = ((Boolean) Hc.g.invoke(null, Long.valueOf(Hc.f))).booleanValue();
                } catch (Exception e2) {
                    if (e2 instanceof InvocationTargetException) {
                        Throwable cause = e2.getCause();
                        if (cause instanceof RuntimeException) {
                            throw ((RuntimeException) cause);
                        }
                        throw new RuntimeException(cause);
                    }
                    Log.v("Trace", "Unable to call isTagEnabled via reflection", e2);
                    zBooleanValue = false;
                }
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        if (zBooleanValue) {
            try {
                Trace.beginSection(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        HashMap map = (HashMap) this.b;
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                Gc gc = (Gc) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = gc.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            c(cls2, hashSet);
                        }
                    }
                }
                objB = gc.b((Context) this.a);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        Trace.endSection();
        return objB;
    }

    public BigDecimal d(AbstractC0397na expr) {
        Intrinsics.checkNotNullParameter(expr, "expr");
        return expr.a(this);
    }

    public int e(C0574tk c0574tk) {
        HashMap map = (HashMap) this.b;
        C0093cc c0093ccA = (C0093cc) map.get(c0574tk);
        if (c0093ccA == null) {
            double dDoubleValue = ((Double) ((Function) this.a).apply(c0574tk)).doubleValue();
            Kn kn = (Kn) ((Function) this.c).apply(c0574tk);
            c0093ccA = C0093cc.a(kn.a, kn.b, dDoubleValue);
            if (map.size() > 4) {
                map.clear();
            }
            map.put(c0574tk, c0093ccA);
        }
        return c0093ccA.d;
    }

    public ColorStateList f(int i) {
        int resourceId;
        ColorStateList colorStateListT;
        TypedArray typedArray = (TypedArray) this.b;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListT = fr.t((Context) this.a, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListT;
    }

    public Drawable g(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.b;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : fr.u((Context) this.a, resourceId);
    }

    public Drawable h(int i) {
        int resourceId;
        Drawable drawableD;
        if (!((TypedArray) this.b).hasValue(i) || (resourceId = ((TypedArray) this.b).getResourceId(i, 0)) == 0) {
            return null;
        }
        C0416o1 c0416o1A = C0416o1.a();
        Context context = (Context) this.a;
        synchronized (c0416o1A) {
            drawableD = c0416o1A.a.d(context, resourceId, true);
        }
        return drawableD;
    }

    public Typeface i(int i, int i2, Q1 q1) {
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int i3 = 11;
        int resourceId = ((TypedArray) this.b).getResourceId(i, 0);
        if (resourceId != 0) {
            if (((TypedValue) this.c) == null) {
                this.c = new TypedValue();
            }
            TypedValue typedValue = (TypedValue) this.c;
            ThreadLocal threadLocal = Tj.a;
            Context context = (Context) this.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String string = charSequence.toString();
                if (!string.startsWith("res/")) {
                    q1.a();
                    return null;
                }
                Typeface typeface = (Typeface) Ho.b.a(Ho.d(resources, resourceId, string, typedValue.assetCookie, i2));
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new com.oplus.systemui.livealert.classic.source.d(i3, q1, typeface));
                    return typeface;
                }
                try {
                    try {
                        if (!string.toLowerCase().endsWith(".xml")) {
                            Typeface typefaceC = Ho.c(resources, resourceId, string, typedValue.assetCookie, i2);
                            if (typefaceC != null) {
                                new Handler(Looper.getMainLooper()).post(new com.oplus.systemui.livealert.classic.source.d(i3, q1, typefaceC));
                            } else {
                                q1.a();
                            }
                            return typefaceC;
                        }
                        InterfaceC0231hb interfaceC0231hbG = AbstractC0423o8.G(resources.getXml(resourceId), resources);
                        if (interfaceC0231hbG != null) {
                            return Ho.b(context, interfaceC0231hbG, resources, resourceId, string, typedValue.assetCookie, i2, q1);
                        }
                        try {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            q1.a();
                            return null;
                        } catch (IOException e2) {
                            iOException = e2;
                        } catch (XmlPullParserException e3) {
                            xmlPullParserException = e3;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                            q1.a();
                            return null;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        iOException = e;
                    } catch (XmlPullParserException e5) {
                        e = e5;
                        xmlPullParserException = e;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                        q1.a();
                        return null;
                    }
                } catch (IOException e6) {
                    e = e6;
                } catch (XmlPullParserException e7) {
                    e = e7;
                }
                iOException = e;
                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), iOException);
                q1.a();
                return null;
            }
        }
        return null;
    }

    public boolean k(C0617v7 c0617v7, E7 e7, boolean z) {
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = e7.I;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
        C0167f3 c0167f3 = (C0167f3) this.c;
        c0167f3.a = constraintWidget$DimensionBehaviour;
        c0167f3.b = constraintWidget$DimensionBehaviourArr[1];
        c0167f3.c = e7.j();
        c0167f3.d = e7.g();
        c0167f3.i = false;
        c0167f3.j = z;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = c0167f3.a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.d;
        boolean z2 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3;
        boolean z3 = c0167f3.b == constraintWidget$DimensionBehaviour3;
        boolean z4 = z2 && e7.M > 0.0f;
        boolean z5 = z3 && e7.M > 0.0f;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.b;
        int[] iArr = e7.l;
        if (z4 && iArr[0] == 4) {
            c0167f3.a = constraintWidget$DimensionBehaviour4;
        }
        if (z5 && iArr[1] == 4) {
            c0167f3.b = constraintWidget$DimensionBehaviour4;
        }
        c0617v7.a(e7, c0167f3);
        e7.v(c0167f3.e);
        e7.s(c0167f3.f);
        e7.w = c0167f3.h;
        int i = c0167f3.g;
        e7.Q = i;
        e7.w = i > 0;
        c0167f3.j = false;
        return c0167f3.i;
    }

    public BigDecimal m(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        int iSignum = bigDecimal2.signum();
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(iSignum);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(this.toLong())");
        BigDecimal bigDecimalMultiply = bigDecimal2.multiply(bigDecimalValueOf);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "multiply(...)");
        BigDecimal bigDecimal3 = BigDecimal.ONE;
        BigDecimal bigDecimalRemainder = bigDecimalMultiply.remainder(bigDecimal3);
        int iIntValueExact = bigDecimalMultiply.subtract(bigDecimalRemainder).intValueExact();
        MathContext mathContext = (MathContext) this.b;
        BigDecimal bigDecimalMultiply2 = bigDecimal.pow(iIntValueExact, mathContext).multiply(new BigDecimal(Math.pow(bigDecimal.doubleValue(), bigDecimalRemainder.doubleValue())), mathContext);
        if (iSignum == -1) {
            bigDecimalMultiply2 = bigDecimal3.divide(bigDecimalMultiply2, mathContext.getPrecision(), RoundingMode.HALF_UP);
        }
        Intrinsics.checkNotNull(bigDecimalMultiply2);
        return bigDecimalMultiply2;
    }

    public void n() {
        ((TypedArray) this.b).recycle();
    }

    public void o(F7 f7, int i, int i2) {
        int i3 = f7.R;
        int i4 = f7.S;
        f7.R = 0;
        f7.S = 0;
        f7.v(i);
        f7.s(i2);
        if (i3 < 0) {
            f7.R = 0;
        } else {
            f7.R = i3;
        }
        if (i4 < 0) {
            f7.S = 0;
        } else {
            f7.S = i4;
        }
        ((F7) this.a).B();
    }

    public C0222h2(List list) {
        this.a = list;
        this.b = new ArrayList(list.size());
        this.c = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            ((ArrayList) this.b).add(new Jl((List) ((Wf) list.get(i)).b.b));
            ((ArrayList) this.c).add(((Wf) list.get(i)).c.a());
        }
    }

    public C0222h2(Drawable.Callback callback, String str, Map map) {
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.b = str.concat("/");
        } else {
            this.b = str;
        }
        this.c = map;
        if (!(callback instanceof View)) {
            this.a = null;
        } else {
            this.a = ((View) callback).getContext().getApplicationContext();
        }
    }

    public C0222h2(Context context, TypedArray typedArray) {
        this.a = context;
        this.b = typedArray;
    }

    public C0222h2(Context context, LocationManager locationManager) {
        this.c = new C0718yo();
        this.a = context;
        this.b = locationManager;
    }

    public C0222h2(Context context) {
        this.a = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public C0222h2(F7 f7) {
        this.b = new ArrayList();
        this.c = new C0167f3();
        this.a = f7;
    }

    public C0222h2(String str, Function function, Function function2) {
        this.b = new HashMap();
        this.c = function;
        this.a = function2;
    }

    public C0222h2(Wg wg) {
        this.b = wg;
        this.c = Choreographer.getInstance();
        this.a = new A0(3, this);
    }
}
