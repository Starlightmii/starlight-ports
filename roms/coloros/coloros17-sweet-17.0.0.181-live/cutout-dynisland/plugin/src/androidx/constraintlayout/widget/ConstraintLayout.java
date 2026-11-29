package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.r8.AbstractC0533s7;
import com.oplus.systemui.plugins.r8.AbstractC0561t7;
import com.oplus.systemui.plugins.r8.C0167f3;
import com.oplus.systemui.plugins.r8.C0222h2;
import com.oplus.systemui.plugins.r8.C0589u7;
import com.oplus.systemui.plugins.r8.C0617v7;
import com.oplus.systemui.plugins.r8.C0645w7;
import com.oplus.systemui.plugins.r8.C0667x1;
import com.oplus.systemui.plugins.r8.C0673x7;
import com.oplus.systemui.plugins.r8.C0680xe;
import com.oplus.systemui.plugins.r8.D7;
import com.oplus.systemui.plugins.r8.E7;
import com.oplus.systemui.plugins.r8.F7;
import com.oplus.systemui.plugins.r8.G7;
import com.oplus.systemui.plugins.r8.J8;
import com.oplus.systemui.plugins.r8.U5;
import com.oplus.systemui.plugins.r8.Ub;
import com.oplus.systemui.plugins.r8.Vb;
import com.oplus.systemui.plugins.r8.Yi;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.IntCompanionObject;
import org.xmlpull.v1.XmlPullParserException;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static final /* synthetic */ int q = 0;
    public final SparseArray b;
    public final ArrayList c;
    public final F7 d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public D7 k;
    public C0667x1 l;
    public final int m;
    public HashMap n;
    public final SparseArray o;
    public final C0617v7 p;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        SparseArray sparseArray = new SparseArray();
        this.b = sparseArray;
        this.c = new ArrayList(4);
        F7 f7 = new F7();
        f7.d0 = new ArrayList();
        f7.e0 = new C0222h2(f7);
        J8 j8 = new J8();
        j8.b = true;
        j8.c = true;
        j8.e = new ArrayList();
        new ArrayList();
        j8.f = null;
        j8.g = new C0167f3();
        j8.h = new ArrayList();
        j8.a = f7;
        j8.d = f7;
        f7.f0 = j8;
        f7.g0 = null;
        f7.h0 = false;
        f7.i0 = new C0680xe();
        f7.l0 = 0;
        f7.m0 = 0;
        f7.n0 = new U5[4];
        f7.o0 = new U5[4];
        f7.p0 = 263;
        f7.q0 = false;
        f7.r0 = false;
        this.d = f7;
        this.e = 0;
        this.f = 0;
        this.g = IntCompanionObject.MAX_VALUE;
        this.h = IntCompanionObject.MAX_VALUE;
        this.i = true;
        this.j = 263;
        this.k = null;
        this.l = null;
        this.m = -1;
        this.n = new HashMap();
        this.o = new SparseArray();
        C0617v7 c0617v7 = new C0617v7();
        c0617v7.a = this;
        this.p = c0617v7;
        f7.V = this;
        f7.g0 = c0617v7;
        j8.f = c0617v7;
        sparseArray.put(getId(), this);
        this.k = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, Yi.b, 0, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 9) {
                    this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.e);
                } else if (index == 10) {
                    this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                } else if (index == 7) {
                    this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.g);
                } else if (index == 8) {
                    this.h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.h);
                } else if (index == 89) {
                    this.j = typedArrayObtainStyledAttributes.getInt(index, this.j);
                } else if (index == 38) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            b(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.l = null;
                        }
                    }
                } else if (index == 18) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        D7 d7 = new D7();
                        this.k = d7;
                        d7.m(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.k = null;
                    }
                    this.m = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        int i2 = this.j;
        f7.p0 = i2;
        C0680xe.p = (i2 & 256) == 256;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public final E7 a(View view) {
        if (view == this) {
            return this.d;
        }
        if (view == null) {
            return null;
        }
        return ((C0589u7) view.getLayoutParams()).k0;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0077  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void b(int i) {
        byte b;
        Context context = getContext();
        C0667x1 c0667x1 = new C0667x1(8, false);
        c0667x1.c = new SparseArray();
        c0667x1.d = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            C0645w7 c0645w7 = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                b = 4;
                            } else {
                                b = -1;
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                b = 2;
                            } else {
                                b = -1;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                b = 1;
                            } else {
                                b = -1;
                            }
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                b = 0;
                            } else {
                                b = -1;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b = 3;
                            } else {
                                b = -1;
                            }
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    if (b != 0 && b != 1) {
                        if (b == 2) {
                            c0645w7 = new C0645w7(context, xml);
                            ((SparseArray) c0667x1.c).put(c0645w7.a, c0645w7);
                        } else if (b == 3) {
                            C0673x7 c0673x7 = new C0673x7(context, xml);
                            if (c0645w7 != null) {
                                ((ArrayList) c0645w7.c).add(c0673x7);
                            }
                        } else if (b != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            c0667x1.z(context, xml);
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
        this.l = c0667x1;
    }

    public final void c(boolean z, int i, int i2, int i3, boolean z2, int i4) {
        C0617v7 c0617v7 = this.p;
        int i5 = c0617v7.e;
        int iResolveSizeAndState = View.resolveSizeAndState(i3 + c0617v7.d, i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i4 + i5, i2, 0) & 16777215;
        int iMin = Math.min(this.g, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.h, iResolveSizeAndState2);
        if (z) {
            iMin |= 16777216;
        }
        if (z2) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0589u7;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.c;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((AbstractC0533s7) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        int i8 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + i8;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.i = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0589u7(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        int i;
        Context context = getContext();
        C0589u7 c0589u7 = new C0589u7(context, attributeSet);
        c0589u7.a = -1;
        c0589u7.b = -1;
        c0589u7.c = -1.0f;
        c0589u7.d = -1;
        c0589u7.e = -1;
        c0589u7.f = -1;
        c0589u7.g = -1;
        c0589u7.h = -1;
        c0589u7.i = -1;
        c0589u7.j = -1;
        c0589u7.k = -1;
        c0589u7.l = -1;
        c0589u7.m = -1;
        c0589u7.n = 0;
        c0589u7.o = 0.0f;
        c0589u7.p = -1;
        c0589u7.q = -1;
        c0589u7.r = -1;
        c0589u7.s = -1;
        c0589u7.t = -1;
        c0589u7.u = -1;
        c0589u7.v = -1;
        c0589u7.w = -1;
        c0589u7.x = -1;
        c0589u7.y = -1;
        c0589u7.z = 0.5f;
        c0589u7.A = 0.5f;
        c0589u7.B = null;
        c0589u7.C = 1;
        c0589u7.D = -1.0f;
        c0589u7.E = -1.0f;
        c0589u7.F = 0;
        c0589u7.G = 0;
        c0589u7.H = 0;
        c0589u7.I = 0;
        c0589u7.J = 0;
        c0589u7.K = 0;
        c0589u7.L = 0;
        c0589u7.M = 0;
        c0589u7.N = 1.0f;
        c0589u7.O = 1.0f;
        c0589u7.P = -1;
        c0589u7.Q = -1;
        c0589u7.R = -1;
        c0589u7.S = false;
        c0589u7.T = false;
        c0589u7.U = null;
        c0589u7.V = true;
        c0589u7.W = true;
        c0589u7.X = false;
        c0589u7.Y = false;
        c0589u7.Z = false;
        c0589u7.a0 = -1;
        c0589u7.b0 = -1;
        c0589u7.c0 = -1;
        c0589u7.d0 = -1;
        c0589u7.e0 = -1;
        c0589u7.f0 = -1;
        c0589u7.g0 = 0.5f;
        c0589u7.k0 = new E7();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Yi.b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            int i3 = AbstractC0561t7.a.get(index);
            switch (i3) {
                case 1:
                    c0589u7.R = typedArrayObtainStyledAttributes.getInt(index, c0589u7.R);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, c0589u7.m);
                    c0589u7.m = resourceId;
                    if (resourceId == -1) {
                        c0589u7.m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    c0589u7.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0589u7.n);
                    break;
                case 4:
                    float f = typedArrayObtainStyledAttributes.getFloat(index, c0589u7.o) % 360.0f;
                    c0589u7.o = f;
                    if (f < 0.0f) {
                        c0589u7.o = (360.0f - f) % 360.0f;
                    }
                    break;
                case 5:
                    c0589u7.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0589u7.a);
                    break;
                case 6:
                    c0589u7.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0589u7.b);
                    break;
                case 7:
                    c0589u7.c = typedArrayObtainStyledAttributes.getFloat(index, c0589u7.c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, c0589u7.d);
                    c0589u7.d = resourceId2;
                    if (resourceId2 == -1) {
                        c0589u7.d = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, c0589u7.e);
                    c0589u7.e = resourceId3;
                    if (resourceId3 == -1) {
                        c0589u7.e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, c0589u7.f);
                    c0589u7.f = resourceId4;
                    if (resourceId4 == -1) {
                        c0589u7.f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, c0589u7.g);
                    c0589u7.g = resourceId5;
                    if (resourceId5 == -1) {
                        c0589u7.g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, c0589u7.h);
                    c0589u7.h = resourceId6;
                    if (resourceId6 == -1) {
                        c0589u7.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, c0589u7.i);
                    c0589u7.i = resourceId7;
                    if (resourceId7 == -1) {
                        c0589u7.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, c0589u7.j);
                    c0589u7.j = resourceId8;
                    if (resourceId8 == -1) {
                        c0589u7.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, c0589u7.k);
                    c0589u7.k = resourceId9;
                    if (resourceId9 == -1) {
                        c0589u7.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, c0589u7.l);
                    c0589u7.l = resourceId10;
                    if (resourceId10 == -1) {
                        c0589u7.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, c0589u7.p);
                    c0589u7.p = resourceId11;
                    if (resourceId11 == -1) {
                        c0589u7.p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, c0589u7.q);
                    c0589u7.q = resourceId12;
                    if (resourceId12 == -1) {
                        c0589u7.q = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, c0589u7.r);
                    c0589u7.r = resourceId13;
                    if (resourceId13 == -1) {
                        c0589u7.r = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, c0589u7.s);
                    c0589u7.s = resourceId14;
                    if (resourceId14 == -1) {
                        c0589u7.s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    c0589u7.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0589u7.t);
                    break;
                case 22:
                    c0589u7.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0589u7.u);
                    break;
                case 23:
                    c0589u7.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0589u7.v);
                    break;
                case 24:
                    c0589u7.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0589u7.w);
                    break;
                case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                    c0589u7.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0589u7.x);
                    break;
                case 26:
                    c0589u7.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0589u7.y);
                    break;
                case 27:
                    c0589u7.S = typedArrayObtainStyledAttributes.getBoolean(index, c0589u7.S);
                    break;
                case 28:
                    c0589u7.T = typedArrayObtainStyledAttributes.getBoolean(index, c0589u7.T);
                    break;
                case 29:
                    c0589u7.z = typedArrayObtainStyledAttributes.getFloat(index, c0589u7.z);
                    break;
                case EntranceTypeKt.ENTRANCE_HOST_ID_NOTIFICATION /* 30 */:
                    c0589u7.A = typedArrayObtainStyledAttributes.getFloat(index, c0589u7.A);
                    break;
                case 31:
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    c0589u7.H = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case 32:
                    int i5 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    c0589u7.I = i5;
                    if (i5 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        c0589u7.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0589u7.J);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c0589u7.J) == -2) {
                            c0589u7.J = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        c0589u7.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0589u7.L);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c0589u7.L) == -2) {
                            c0589u7.L = -2;
                        }
                    }
                    break;
                case 35:
                    c0589u7.N = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, c0589u7.N));
                    c0589u7.H = 2;
                    break;
                case 36:
                    try {
                        c0589u7.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0589u7.K);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c0589u7.K) == -2) {
                            c0589u7.K = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        c0589u7.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0589u7.M);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c0589u7.M) == -2) {
                            c0589u7.M = -2;
                        }
                    }
                    break;
                case 38:
                    c0589u7.O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, c0589u7.O));
                    c0589u7.I = 2;
                    break;
                default:
                    switch (i3) {
                        case 44:
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            c0589u7.B = string;
                            c0589u7.C = -1;
                            if (string != null) {
                                int length = string.length();
                                int iIndexOf = c0589u7.B.indexOf(44);
                                if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                    i = 0;
                                } else {
                                    String strSubstring = c0589u7.B.substring(0, iIndexOf);
                                    if (strSubstring.equalsIgnoreCase("W")) {
                                        c0589u7.C = 0;
                                    } else if (strSubstring.equalsIgnoreCase("H")) {
                                        c0589u7.C = 1;
                                    }
                                    i = iIndexOf + 1;
                                }
                                int iIndexOf2 = c0589u7.B.indexOf(58);
                                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                    String strSubstring2 = c0589u7.B.substring(i);
                                    if (strSubstring2.length() > 0) {
                                        Float.parseFloat(strSubstring2);
                                    }
                                } else {
                                    String strSubstring3 = c0589u7.B.substring(i, iIndexOf2);
                                    String strSubstring4 = c0589u7.B.substring(iIndexOf2 + 1);
                                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                        try {
                                            float f2 = Float.parseFloat(strSubstring3);
                                            float f3 = Float.parseFloat(strSubstring4);
                                            if (f2 > 0.0f && f3 > 0.0f) {
                                                if (c0589u7.C == 1) {
                                                    Math.abs(f3 / f2);
                                                } else {
                                                    Math.abs(f2 / f3);
                                                }
                                            }
                                        } catch (NumberFormatException unused5) {
                                        }
                                    }
                                }
                            }
                            break;
                        case 45:
                            c0589u7.D = typedArrayObtainStyledAttributes.getFloat(index, c0589u7.D);
                            break;
                        case 46:
                            c0589u7.E = typedArrayObtainStyledAttributes.getFloat(index, c0589u7.E);
                            break;
                        case 47:
                            c0589u7.F = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case VibrateUtils.VIBRATE_SOFT_MIN_FREQUENCY /* 48 */:
                            c0589u7.G = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            c0589u7.P = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0589u7.P);
                            break;
                        case 50:
                            c0589u7.Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0589u7.Q);
                            break;
                        case 51:
                            c0589u7.U = typedArrayObtainStyledAttributes.getString(index);
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        c0589u7.a();
        return c0589u7;
    }

    public int getMaxHeight() {
        return this.h;
    }

    public int getMaxWidth() {
        return this.g;
    }

    public int getMinHeight() {
        return this.f;
    }

    public int getMinWidth() {
        return this.e;
    }

    public int getOptimizationLevel() {
        return this.d.p0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            C0589u7 c0589u7 = (C0589u7) childAt.getLayoutParams();
            E7 e7 = c0589u7.k0;
            if (childAt.getVisibility() != 8 || c0589u7.Y || c0589u7.Z || zIsInEditMode) {
                int iK = e7.k();
                int iL = e7.l();
                childAt.layout(iK, iL, e7.j() + iK, e7.g() + iL);
            }
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((AbstractC0533s7) arrayList.get(i6)).getClass();
            }
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because the return value of "jadx.core.dex.instructions.PhiInsn.getResult()" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:117)
        	at jadx.core.dex.visitors.InitCodeVariables.lambda$collectConnectedVars$1(InitCodeVariables.java:124)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:121)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    @Override // android.view.View
    public final void onMeasure(int r41, int r42) {
        /*
            Method dump skipped, instruction units count: 3404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        E7 e7A = a(view);
        if ((view instanceof Ub) && !(e7A instanceof Vb)) {
            C0589u7 c0589u7 = (C0589u7) view.getLayoutParams();
            Vb vb = new Vb();
            c0589u7.k0 = vb;
            c0589u7.Y = true;
            vb.y(c0589u7.R);
        }
        if (view instanceof AbstractC0533s7) {
            AbstractC0533s7 abstractC0533s7 = (AbstractC0533s7) view;
            abstractC0533s7.d();
            ((C0589u7) view.getLayoutParams()).Z = true;
            ArrayList arrayList = this.c;
            if (!arrayList.contains(abstractC0533s7)) {
                arrayList.add(abstractC0533s7);
            }
        }
        this.b.put(view.getId(), view);
        this.i = true;
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.b.remove(view.getId());
        E7 e7A = a(view);
        this.d.d0.remove(e7A);
        e7A.J = null;
        this.c.remove(view);
        this.i = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.i = true;
        super.requestLayout();
    }

    public void setConstraintSet(D7 d7) {
        this.k = d7;
    }

    @Override // android.view.View
    public void setId(int i) {
        SparseArray sparseArray = this.b;
        sparseArray.remove(getId());
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.h) {
            return;
        }
        this.h = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.g) {
            return;
        }
        this.g = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.f) {
            return;
        }
        this.f = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.e) {
            return;
        }
        this.e = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(G7 g7) {
        C0667x1 c0667x1 = this.l;
        if (c0667x1 != null) {
            c0667x1.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.j = i;
        this.d.p0 = i;
        C0680xe.p = (i & 256) == 256;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C0589u7 c0589u7 = new C0589u7(layoutParams);
        c0589u7.a = -1;
        c0589u7.b = -1;
        c0589u7.c = -1.0f;
        c0589u7.d = -1;
        c0589u7.e = -1;
        c0589u7.f = -1;
        c0589u7.g = -1;
        c0589u7.h = -1;
        c0589u7.i = -1;
        c0589u7.j = -1;
        c0589u7.k = -1;
        c0589u7.l = -1;
        c0589u7.m = -1;
        c0589u7.n = 0;
        c0589u7.o = 0.0f;
        c0589u7.p = -1;
        c0589u7.q = -1;
        c0589u7.r = -1;
        c0589u7.s = -1;
        c0589u7.t = -1;
        c0589u7.u = -1;
        c0589u7.v = -1;
        c0589u7.w = -1;
        c0589u7.x = -1;
        c0589u7.y = -1;
        c0589u7.z = 0.5f;
        c0589u7.A = 0.5f;
        c0589u7.B = null;
        c0589u7.C = 1;
        c0589u7.D = -1.0f;
        c0589u7.E = -1.0f;
        c0589u7.F = 0;
        c0589u7.G = 0;
        c0589u7.H = 0;
        c0589u7.I = 0;
        c0589u7.J = 0;
        c0589u7.K = 0;
        c0589u7.L = 0;
        c0589u7.M = 0;
        c0589u7.N = 1.0f;
        c0589u7.O = 1.0f;
        c0589u7.P = -1;
        c0589u7.Q = -1;
        c0589u7.R = -1;
        c0589u7.S = false;
        c0589u7.T = false;
        c0589u7.U = null;
        c0589u7.V = true;
        c0589u7.W = true;
        c0589u7.X = false;
        c0589u7.Y = false;
        c0589u7.Z = false;
        c0589u7.a0 = -1;
        c0589u7.b0 = -1;
        c0589u7.c0 = -1;
        c0589u7.d0 = -1;
        c0589u7.e0 = -1;
        c0589u7.f0 = -1;
        c0589u7.g0 = 0.5f;
        c0589u7.k0 = new E7();
        return c0589u7;
    }
}
