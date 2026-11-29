package com.oplus.systemui.plugins.r8;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import java.lang.reflect.Constructor;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.e2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0138e2 {
    private static final String LOG_TAG = "AppCompatViewInflater";
    private final Object[] mConstructorArgs = new Object[2];
    private static final Class<?>[] sConstructorSignature = {Context.class, AttributeSet.class};
    private static final int[] sOnClickAttrs = {R.attr.onClick};
    private static final int[] sAccessibilityHeading = {R.attr.accessibilityHeading};
    private static final int[] sAccessibilityPaneTitle = {R.attr.accessibilityPaneTitle};
    private static final int[] sScreenReaderFocusable = {R.attr.screenReaderFocusable};
    private static final String[] sClassPrefixList = {"android.widget.", "android.view.", "android.webkit."};
    private static final Xl sConstructorMap = new Xl(0);

    public final View a(Context context, String str, String str2) {
        String strConcat;
        Xl xl = sConstructorMap;
        Constructor constructor = (Constructor) xl.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(sConstructorSignature);
            xl.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.mConstructorArgs);
    }

    public final void b(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    public T0 createAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        return new T0(context, attributeSet);
    }

    public V0 createButton(Context context, AttributeSet attributeSet) {
        return new V0(context, attributeSet);
    }

    public W0 createCheckBox(Context context, AttributeSet attributeSet) {
        return new W0(context, attributeSet);
    }

    public X0 createCheckedTextView(Context context, AttributeSet attributeSet) {
        return new X0(context, attributeSet);
    }

    public C0472q1 createEditText(Context context, AttributeSet attributeSet) {
        return new C0472q1(context, attributeSet);
    }

    public C0527s1 createImageButton(Context context, AttributeSet attributeSet) {
        return new C0527s1(context, attributeSet, com.oplus.systemui.plugins.R.attr.imageButtonStyle);
    }

    public C0583u1 createImageView(Context context, AttributeSet attributeSet) {
        return new C0583u1(context, attributeSet, 0);
    }

    public C0611v1 createMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        return new C0611v1(context, attributeSet);
    }

    public C0695y1 createRadioButton(Context context, AttributeSet attributeSet) {
        return new C0695y1(context, attributeSet);
    }

    public C0723z1 createRatingBar(Context context, AttributeSet attributeSet) {
        return new C0723z1(context, attributeSet);
    }

    public A1 createSeekBar(Context context, AttributeSet attributeSet) {
        return new A1(context, attributeSet);
    }

    public P1 createSpinner(Context context, AttributeSet attributeSet) {
        return new P1(context, attributeSet);
    }

    public AppCompatTextView createTextView(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    public C0083c2 createToggleButton(Context context, AttributeSet attributeSet) {
        return new C0083c2(context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View createView(View view, String str, Context context, AttributeSet attributeSet, boolean z, boolean z2, boolean z3, boolean z4) {
        View viewCreateRatingBar;
        Context context2 = (!z || view == null) ? context : view.getContext();
        if (z2 || z3) {
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC0239hj.z, 0, 0);
            int resourceId = z2 ? typedArrayObtainStyledAttributes.getResourceId(0, 0) : 0;
            if (z3 && resourceId == 0 && (resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0)) != 0) {
                Log.i(LOG_TAG, "app:theme is now deprecated. Please move to using android:theme instead.");
            }
            typedArrayObtainStyledAttributes.recycle();
            if (resourceId != 0 && (!(context2 instanceof X7) || ((X7) context2).a != resourceId)) {
                context2 = new X7(context2, resourceId);
            }
        }
        if (z4) {
            Fn.a(context2);
        }
        str.getClass();
        switch (str) {
            case "RatingBar":
                viewCreateRatingBar = createRatingBar(context2, attributeSet);
                b(viewCreateRatingBar, str);
                break;
            case "CheckedTextView":
                viewCreateRatingBar = createCheckedTextView(context2, attributeSet);
                b(viewCreateRatingBar, str);
                break;
            case "MultiAutoCompleteTextView":
                viewCreateRatingBar = createMultiAutoCompleteTextView(context2, attributeSet);
                b(viewCreateRatingBar, str);
                break;
            case "TextView":
                viewCreateRatingBar = createTextView(context2, attributeSet);
                b(viewCreateRatingBar, str);
                break;
            case "ImageButton":
                viewCreateRatingBar = createImageButton(context2, attributeSet);
                b(viewCreateRatingBar, str);
                break;
            case "SeekBar":
                viewCreateRatingBar = createSeekBar(context2, attributeSet);
                b(viewCreateRatingBar, str);
                break;
            case "Spinner":
                viewCreateRatingBar = createSpinner(context2, attributeSet);
                b(viewCreateRatingBar, str);
                break;
            case "RadioButton":
                viewCreateRatingBar = createRadioButton(context2, attributeSet);
                b(viewCreateRatingBar, str);
                break;
            case "ToggleButton":
                viewCreateRatingBar = createToggleButton(context2, attributeSet);
                b(viewCreateRatingBar, str);
                break;
            case "ImageView":
                viewCreateRatingBar = createImageView(context2, attributeSet);
                b(viewCreateRatingBar, str);
                break;
            case "AutoCompleteTextView":
                viewCreateRatingBar = createAutoCompleteTextView(context2, attributeSet);
                b(viewCreateRatingBar, str);
                break;
            case "CheckBox":
                viewCreateRatingBar = createCheckBox(context2, attributeSet);
                b(viewCreateRatingBar, str);
                break;
            case "EditText":
                viewCreateRatingBar = createEditText(context2, attributeSet);
                b(viewCreateRatingBar, str);
                break;
            case "Button":
                viewCreateRatingBar = createButton(context2, attributeSet);
                b(viewCreateRatingBar, str);
                break;
            default:
                viewCreateRatingBar = createView(context2, str, attributeSet);
                break;
        }
        if (viewCreateRatingBar == null && context != context2) {
            viewCreateRatingBar = null;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                Object[] objArr = this.mConstructorArgs;
                objArr[0] = context2;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i = 0;
                    while (true) {
                        String[] strArr = sClassPrefixList;
                        if (i < strArr.length) {
                            View viewA = a(context2, str, strArr[i]);
                            if (viewA != null) {
                                Object[] objArr2 = this.mConstructorArgs;
                                objArr2[0] = null;
                                objArr2[1] = null;
                                viewCreateRatingBar = viewA;
                                this = objArr2;
                            } else {
                                i++;
                            }
                        } else {
                            Object[] objArr3 = this.mConstructorArgs;
                            objArr3[0] = null;
                            objArr3[1] = null;
                            this = objArr3;
                        }
                    }
                } else {
                    View viewA2 = a(context2, str, null);
                    Object[] objArr4 = this.mConstructorArgs;
                    objArr4[0] = null;
                    objArr4[1] = null;
                    viewCreateRatingBar = viewA2;
                    this = objArr4;
                }
            } catch (Exception unused) {
                Object[] objArr5 = this.mConstructorArgs;
                objArr5[0] = viewCreateRatingBar;
                objArr5[1] = viewCreateRatingBar;
            } catch (Throwable th) {
                Object[] objArr6 = this.mConstructorArgs;
                objArr6[0] = viewCreateRatingBar;
                objArr6[1] = viewCreateRatingBar;
                throw th;
            }
        }
        if (viewCreateRatingBar != null) {
            Context context3 = viewCreateRatingBar.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = Yp.a;
                if (viewCreateRatingBar.hasOnClickListeners()) {
                    TypedArray typedArrayObtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, sOnClickAttrs);
                    String string = typedArrayObtainStyledAttributes2.getString(0);
                    if (string != null) {
                        viewCreateRatingBar.setOnClickListener(new ViewOnClickListenerC0111d2(viewCreateRatingBar, string));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                }
            }
        }
        return viewCreateRatingBar;
    }

    public View createView(Context context, String str, AttributeSet attributeSet) {
        return null;
    }
}
