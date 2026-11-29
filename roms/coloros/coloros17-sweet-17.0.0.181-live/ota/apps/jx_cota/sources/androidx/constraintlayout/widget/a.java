package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1092a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1094c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f1096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1098h;

    public a(a aVar, Object obj) {
        this.f1093b = aVar.f1093b;
        this.f1094c = aVar.f1094c;
        f(obj);
    }

    public static void d(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.CustomAttribute);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        int i7 = 0;
        boolean z10 = false;
        Object objValueOf = null;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == R$styleable.CustomAttribute_attributeName) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == R$styleable.CustomAttribute_methodName) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z10 = true;
            } else if (index == R$styleable.CustomAttribute_customBoolean) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                i7 = 6;
            } else if (index == R$styleable.CustomAttribute_customColorValue) {
                objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                i7 = 3;
            } else if (index == R$styleable.CustomAttribute_customColorDrawableValue) {
                objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                i7 = 4;
            } else {
                if (index == R$styleable.CustomAttribute_customPixelDimension) {
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == R$styleable.CustomAttribute_customDimension) {
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == R$styleable.CustomAttribute_customFloatValue) {
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                    i7 = 2;
                } else if (index == R$styleable.CustomAttribute_customIntegerValue) {
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                    i7 = 1;
                } else if (index == R$styleable.CustomAttribute_customStringValue) {
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                    i7 = 5;
                } else if (index == R$styleable.CustomAttribute_customReference) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                    i7 = 8;
                }
                i7 = 7;
            }
        }
        if (string != null && objValueOf != null) {
            a aVar = new a();
            aVar.f1093b = string;
            aVar.f1094c = i7;
            aVar.f1092a = z10;
            aVar.f(objValueOf);
            map.put(string, aVar);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void e(View view, HashMap map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            a aVar = (a) map.get(str);
            String strK = !aVar.f1092a ? okio.a.k("set", str) : str;
            try {
                int iC = n.f.c(aVar.f1094c);
                Class cls2 = Float.TYPE;
                Class cls3 = Integer.TYPE;
                switch (iC) {
                    case 0:
                        cls.getMethod(strK, cls3).invoke(view, Integer.valueOf(aVar.d));
                        break;
                    case 1:
                        cls.getMethod(strK, cls2).invoke(view, Float.valueOf(aVar.f1095e));
                        break;
                    case 2:
                        cls.getMethod(strK, cls3).invoke(view, Integer.valueOf(aVar.f1098h));
                        break;
                    case 3:
                        Method method = cls.getMethod(strK, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(aVar.f1098h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 4:
                        cls.getMethod(strK, CharSequence.class).invoke(view, aVar.f1096f);
                        break;
                    case 5:
                        cls.getMethod(strK, Boolean.TYPE).invoke(view, Boolean.valueOf(aVar.f1097g));
                        break;
                    case 6:
                        cls.getMethod(strK, cls2).invoke(view, Float.valueOf(aVar.f1095e));
                        break;
                    case 7:
                        cls.getMethod(strK, cls3).invoke(view, Integer.valueOf(aVar.d));
                        break;
                }
            } catch (IllegalAccessException e10) {
                StringBuilder sbT = a0.c.t(" Custom Attribute \"", str, "\" not found on ");
                sbT.append(cls.getName());
                Log.e("TransitionLayout", sbT.toString());
                e10.printStackTrace();
            } catch (NoSuchMethodException e11) {
                Log.e("TransitionLayout", e11.getMessage());
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                Log.e("TransitionLayout", cls.getName() + " must have a method " + strK);
            } catch (InvocationTargetException e12) {
                StringBuilder sbT2 = a0.c.t(" Custom Attribute \"", str, "\" not found on ");
                sbT2.append(cls.getName());
                Log.e("TransitionLayout", sbT2.toString());
                e12.printStackTrace();
            }
        }
    }

    public final float a() {
        switch (n.f.c(this.f1094c)) {
            case 0:
                return this.d;
            case 1:
                return this.f1095e;
            case 2:
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
                throw new RuntimeException("Cannot interpolate String");
            case 5:
                return this.f1097g ? 1.0f : 0.0f;
            case 6:
                return this.f1095e;
            default:
                return Float.NaN;
        }
    }

    public final void b(float[] fArr) {
        switch (n.f.c(this.f1094c)) {
            case 0:
                fArr[0] = this.d;
                return;
            case 1:
                fArr[0] = this.f1095e;
                return;
            case 2:
            case 3:
                int i7 = this.f1098h;
                int i10 = (i7 >> 24) & 255;
                float fPow = (float) Math.pow(((i7 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i7 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i7 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i10 / 255.0f;
                return;
            case 4:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 5:
                fArr[0] = this.f1097g ? 1.0f : 0.0f;
                return;
            case 6:
                fArr[0] = this.f1095e;
                return;
            default:
                return;
        }
    }

    public final int c() {
        int iC = n.f.c(this.f1094c);
        return (iC == 2 || iC == 3) ? 4 : 1;
    }

    public final void f(Object obj) {
        switch (n.f.c(this.f1094c)) {
            case 0:
            case 7:
                this.d = ((Integer) obj).intValue();
                break;
            case 1:
                this.f1095e = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.f1098h = ((Integer) obj).intValue();
                break;
            case 4:
                this.f1096f = (String) obj;
                break;
            case 5:
                this.f1097g = ((Boolean) obj).booleanValue();
                break;
            case 6:
                this.f1095e = ((Float) obj).floatValue();
                break;
        }
    }
}
