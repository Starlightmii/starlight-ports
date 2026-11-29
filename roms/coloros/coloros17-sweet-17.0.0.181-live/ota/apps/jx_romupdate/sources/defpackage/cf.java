package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class cf {
    public final Context a;
    public final TypedArray b;
    public TypedValue c;

    public cf(Context context, TypedArray typedArray) {
        this.a = context;
        this.b = typedArray;
    }

    public static cf e(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new cf(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public final ColorStateList a(int i) {
        int resourceId;
        TypedArray typedArray = this.b;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            int i2 = o2.a;
            ColorStateList colorStateList = this.a.getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return typedArray.getColorStateList(i);
    }

    public final Drawable b(int i) {
        int resourceId;
        TypedArray typedArray = this.b;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : o2.a(this.a, resourceId);
    }

    public final Drawable c(int i) {
        int resourceId;
        Drawable drawableD;
        if (!this.b.hasValue(i) || (resourceId = this.b.getResourceId(i, 0)) == 0) {
            return null;
        }
        l2 l2VarA = l2.a();
        Context context = this.a;
        synchronized (l2VarA) {
            drawableD = l2VarA.a.d(context, resourceId, true);
        }
        return drawableD;
    }

    public final Typeface d(int i, int i2, x2 x2Var) {
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = this.b.getResourceId(i, 0);
        if (resourceId != 0) {
            if (this.c == null) {
                this.c = new TypedValue();
            }
            TypedValue typedValue = this.c;
            Context context = this.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String string = charSequence.toString();
                if (!string.startsWith("res/")) {
                    x2Var.a(-3);
                    return null;
                }
                Typeface typeface = (Typeface) qf.b.a(qf.c(resources, resourceId, i2));
                if (typeface != null) {
                    x2Var.b(typeface);
                    return typeface;
                }
                try {
                    try {
                        if (!string.toLowerCase().endsWith(".xml")) {
                            Typeface typefaceB = qf.b(resources, resourceId, i2);
                            if (typefaceB != null) {
                                x2Var.b(typefaceB);
                            } else {
                                x2Var.a(-3);
                            }
                            return typefaceB;
                        }
                        d7 d7VarA = h7.a(resources.getXml(resourceId), resources);
                        if (d7VarA != null) {
                            return qf.a(context, d7VarA, resources, resourceId, i2, x2Var);
                        }
                        try {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            x2Var.a(-3);
                            return null;
                        } catch (IOException e) {
                            iOException = e;
                        } catch (XmlPullParserException e2) {
                            xmlPullParserException = e2;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                            x2Var.a(-3);
                            return null;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        iOException = e;
                    } catch (XmlPullParserException e4) {
                        e = e4;
                        xmlPullParserException = e;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                        x2Var.a(-3);
                        return null;
                    }
                } catch (IOException e5) {
                    e = e5;
                } catch (XmlPullParserException e6) {
                    e = e6;
                }
                iOException = e;
                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), iOException);
                x2Var.a(-3);
                return null;
            }
        }
        return null;
    }

    public final void f() {
        this.b.recycle();
    }
}
