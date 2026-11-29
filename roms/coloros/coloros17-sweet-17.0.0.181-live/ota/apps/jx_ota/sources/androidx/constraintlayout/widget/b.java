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
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConstraintAttribute$AttributeType f1231b;
    public int c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1234g;

    public b(b bVar, Object obj) {
        this.f1230a = bVar.f1230a;
        this.f1231b = bVar.f1231b;
        h(obj);
    }

    public static int a(int i9) {
        int i10 = (i9 & (~(i9 >> 31))) - 255;
        return (i10 & (i10 >> 31)) + 255;
    }

    public static void e(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType;
        Object string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.CustomAttribute);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string2 = null;
        Object objValueOf = null;
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType2 = null;
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            if (index == R$styleable.CustomAttribute_attributeName) {
                string2 = typedArrayObtainStyledAttributes.getString(index);
                if (string2 != null && string2.length() > 0) {
                    string2 = Character.toUpperCase(string2.charAt(0)) + string2.substring(1);
                }
            } else if (index == R$styleable.CustomAttribute_customBoolean) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                constraintAttribute$AttributeType2 = ConstraintAttribute$AttributeType.BOOLEAN_TYPE;
            } else {
                if (index == R$styleable.CustomAttribute_customColorValue) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.COLOR_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == R$styleable.CustomAttribute_customColorDrawableValue) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.COLOR_DRAWABLE_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == R$styleable.CustomAttribute_customPixelDimension) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.DIMENSION_TYPE;
                    string = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == R$styleable.CustomAttribute_customDimension) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.DIMENSION_TYPE;
                    string = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == R$styleable.CustomAttribute_customFloatValue) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.FLOAT_TYPE;
                    string = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == R$styleable.CustomAttribute_customIntegerValue) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.INT_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == R$styleable.CustomAttribute_customStringValue) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.STRING_TYPE;
                    string = typedArrayObtainStyledAttributes.getString(index);
                }
                Object obj = string;
                constraintAttribute$AttributeType2 = constraintAttribute$AttributeType;
                objValueOf = obj;
            }
        }
        if (string2 != null && objValueOf != null) {
            b bVar = new b();
            bVar.f1230a = string2;
            bVar.f1231b = constraintAttribute$AttributeType2;
            bVar.h(objValueOf);
            map.put(string2, bVar);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void f(View view, HashMap map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            b bVar = (b) map.get(str);
            String strD = androidx.view.e.D("set", str);
            try {
                switch (a.f1229a[bVar.f1231b.ordinal()]) {
                    case 1:
                        cls.getMethod(strD, Integer.TYPE).invoke(view, Integer.valueOf(bVar.f1234g));
                        break;
                    case 2:
                        Method method = cls.getMethod(strD, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(bVar.f1234g);
                        method.invoke(view, colorDrawable);
                        break;
                    case 3:
                        cls.getMethod(strD, Integer.TYPE).invoke(view, Integer.valueOf(bVar.c));
                        break;
                    case 4:
                        cls.getMethod(strD, Float.TYPE).invoke(view, Float.valueOf(bVar.d));
                        break;
                    case 5:
                        cls.getMethod(strD, CharSequence.class).invoke(view, bVar.f1232e);
                        break;
                    case 6:
                        cls.getMethod(strD, Boolean.TYPE).invoke(view, Boolean.valueOf(bVar.f1233f));
                        break;
                    case 7:
                        cls.getMethod(strD, Float.TYPE).invoke(view, Float.valueOf(bVar.d));
                        break;
                }
            } catch (IllegalAccessException e3) {
                StringBuilder sbV = androidx.view.e.v(" Custom Attribute \"", str, "\" not found on ");
                sbV.append(cls.getName());
                Log.e("TransitionLayout", sbV.toString());
                e3.printStackTrace();
            } catch (NoSuchMethodException e10) {
                Log.e("TransitionLayout", e10.getMessage());
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                Log.e("TransitionLayout", cls.getName() + " must have a method " + strD);
            } catch (InvocationTargetException e11) {
                StringBuilder sbV2 = androidx.view.e.v(" Custom Attribute \"", str, "\" not found on ");
                sbV2.append(cls.getName());
                Log.e("TransitionLayout", sbV2.toString());
                e11.printStackTrace();
            }
        }
    }

    public final float b() {
        switch (a.f1229a[this.f1231b.ordinal()]) {
            case 1:
            case 2:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 3:
                return this.c;
            case 4:
                return this.d;
            case 5:
                throw new RuntimeException("Cannot interpolate String");
            case 6:
                return this.f1233f ? 0.0f : 1.0f;
            case 7:
                return this.d;
            default:
                return Float.NaN;
        }
    }

    public final void c(float[] fArr) {
        switch (a.f1229a[this.f1231b.ordinal()]) {
            case 1:
            case 2:
                int i9 = this.f1234g;
                int i10 = (i9 >> 24) & 255;
                float fPow = (float) Math.pow(((i9 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i9 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i9 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i10 / 255.0f;
                return;
            case 3:
                fArr[0] = this.c;
                return;
            case 4:
                fArr[0] = this.d;
                return;
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                fArr[0] = this.f1233f ? 0.0f : 1.0f;
                return;
            case 7:
                fArr[0] = this.d;
                return;
            default:
                return;
        }
    }

    public final int d() {
        int i9 = a.f1229a[this.f1231b.ordinal()];
        return (i9 == 1 || i9 == 2) ? 4 : 1;
    }

    public final void g(View view, float[] fArr) {
        Class<?> cls = view.getClass();
        StringBuilder sb2 = new StringBuilder("set");
        String str = this.f1230a;
        sb2.append(str);
        String string = sb2.toString();
        try {
            boolean z10 = true;
            switch (a.f1229a[this.f1231b.ordinal()]) {
                case 1:
                    cls.getMethod(string, Integer.TYPE).invoke(view, Integer.valueOf((a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (a((int) (fArr[3] * 255.0f)) << 24) | (a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 2:
                    Method method = cls.getMethod(string, Drawable.class);
                    int iA = (a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (a((int) (fArr[3] * 255.0f)) << 24) | (a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(iA);
                    method.invoke(view, colorDrawable);
                    return;
                case 3:
                    cls.getMethod(string, Integer.TYPE).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 4:
                    cls.getMethod(string, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 5:
                    throw new RuntimeException("unable to interpolate strings " + str);
                case 6:
                    Method method2 = cls.getMethod(string, Boolean.TYPE);
                    if (fArr[0] <= 0.5f) {
                        z10 = false;
                    }
                    method2.invoke(view, Boolean.valueOf(z10));
                    return;
                case 7:
                    cls.getMethod(string, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e3) {
            StringBuilder sbV = androidx.view.e.v("cannot access method ", string, "on View \"");
            sbV.append(s4.a.s(view));
            sbV.append("\"");
            Log.e("TransitionLayout", sbV.toString());
            e3.printStackTrace();
        } catch (NoSuchMethodException e10) {
            StringBuilder sbV2 = androidx.view.e.v("no method ", string, "on View \"");
            sbV2.append(s4.a.s(view));
            sbV2.append("\"");
            Log.e("TransitionLayout", sbV2.toString());
            e10.printStackTrace();
        } catch (InvocationTargetException e11) {
            e11.printStackTrace();
        }
    }

    public final void h(Object obj) {
        switch (a.f1229a[this.f1231b.ordinal()]) {
            case 1:
            case 2:
                this.f1234g = ((Integer) obj).intValue();
                break;
            case 3:
                this.c = ((Integer) obj).intValue();
                break;
            case 4:
                this.d = ((Float) obj).floatValue();
                break;
            case 5:
                this.f1232e = (String) obj;
                break;
            case 6:
                this.f1233f = ((Boolean) obj).booleanValue();
                break;
            case 7:
                this.d = ((Float) obj).floatValue();
                break;
        }
    }
}
