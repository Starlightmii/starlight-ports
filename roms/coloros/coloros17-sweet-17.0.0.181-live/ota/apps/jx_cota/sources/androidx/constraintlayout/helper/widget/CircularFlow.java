package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.c;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class CircularFlow extends VirtualLayout {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f922u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static float f923v;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ConstraintLayout f924k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f925l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float[] f926m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f927n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f928o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f929p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f930q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f931r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Float f932s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Integer f933t;

    public CircularFlow(Context context) {
        super(context);
    }

    private void setAngles(String str) {
        if (str == null) {
            return;
        }
        int i7 = 0;
        this.f929p = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i7);
            if (iIndexOf == -1) {
                s(str.substring(i7).trim());
                return;
            } else {
                s(str.substring(i7, iIndexOf).trim());
                i7 = iIndexOf + 1;
            }
        }
    }

    private void setRadius(String str) {
        if (str == null) {
            return;
        }
        int i7 = 0;
        this.f928o = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i7);
            if (iIndexOf == -1) {
                t(str.substring(i7).trim());
                return;
            } else {
                t(str.substring(i7, iIndexOf).trim());
                i7 = iIndexOf + 1;
            }
        }
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.f926m, this.f929p);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.f927n, this.f928o);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public final void k(AttributeSet attributeSet) {
        super.k(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.ConstraintLayout_Layout_circularflow_viewCenter) {
                    this.f925l = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_circularflow_angles) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f930q = string;
                    setAngles(string);
                } else if (index == R$styleable.ConstraintLayout_Layout_circularflow_radiusInDP) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f931r = string2;
                    setRadius(string2);
                } else if (index == R$styleable.ConstraintLayout_Layout_circularflow_defaultAngle) {
                    Float fValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, f923v));
                    this.f932s = fValueOf;
                    setDefaultAngle(fValueOf.floatValue());
                } else if (index == R$styleable.ConstraintLayout_Layout_circularflow_defaultRadius) {
                    Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, f922u));
                    this.f933t = numValueOf;
                    setDefaultRadius(numValueOf.intValue());
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f930q;
        if (str != null) {
            this.f926m = new float[1];
            setAngles(str);
        }
        String str2 = this.f931r;
        if (str2 != null) {
            this.f927n = new int[1];
            setRadius(str2);
        }
        Float f2 = this.f932s;
        if (f2 != null) {
            setDefaultAngle(f2.floatValue());
        }
        Integer num = this.f933t;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        this.f924k = (ConstraintLayout) getParent();
        for (int i7 = 0; i7 < this.f1077b; i7++) {
            View viewById = this.f924k.getViewById(this.f1076a[i7]);
            if (viewById != null) {
                int i10 = f922u;
                float f10 = f923v;
                int[] iArr = this.f927n;
                HashMap map = this.f1082h;
                if (iArr == null || i7 >= iArr.length) {
                    Integer num2 = this.f933t;
                    if (num2 == null || num2.intValue() == -1) {
                        Log.e("CircularFlow", "Added radius to view with id: " + ((String) map.get(Integer.valueOf(viewById.getId()))));
                    } else {
                        this.f928o++;
                        if (this.f927n == null) {
                            this.f927n = new int[1];
                        }
                        int[] radius = getRadius();
                        this.f927n = radius;
                        radius[this.f928o - 1] = i10;
                    }
                } else {
                    i10 = iArr[i7];
                }
                float[] fArr = this.f926m;
                if (fArr == null || i7 >= fArr.length) {
                    Float f11 = this.f932s;
                    if (f11 == null || f11.floatValue() == -1.0f) {
                        Log.e("CircularFlow", "Added angle to view with id: " + ((String) map.get(Integer.valueOf(viewById.getId()))));
                    } else {
                        this.f929p++;
                        if (this.f926m == null) {
                            this.f926m = new float[1];
                        }
                        float[] angles = getAngles();
                        this.f926m = angles;
                        angles[this.f929p - 1] = f10;
                    }
                } else {
                    f10 = fArr[i7];
                }
                c cVar = (c) viewById.getLayoutParams();
                cVar.circleAngle = f10;
                cVar.circleConstraint = this.f925l;
                cVar.circleRadius = i10;
                viewById.setLayoutParams(cVar);
            }
        }
        e();
    }

    public final void s(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.f1078c == null || (fArr = this.f926m) == null) {
            return;
        }
        if (this.f929p + 1 > fArr.length) {
            this.f926m = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.f926m[this.f929p] = Integer.parseInt(str);
        this.f929p++;
    }

    public void setDefaultAngle(float f2) {
        f923v = f2;
    }

    public void setDefaultRadius(int i7) {
        f922u = i7;
    }

    public final void t(String str) {
        Context context;
        int[] iArr;
        if (str == null || str.length() == 0 || (context = this.f1078c) == null || (iArr = this.f927n) == null) {
            return;
        }
        if (this.f928o + 1 > iArr.length) {
            this.f927n = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.f927n[this.f928o] = (int) (Integer.parseInt(str) * context.getResources().getDisplayMetrics().density);
        this.f928o++;
    }

    public CircularFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CircularFlow(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
