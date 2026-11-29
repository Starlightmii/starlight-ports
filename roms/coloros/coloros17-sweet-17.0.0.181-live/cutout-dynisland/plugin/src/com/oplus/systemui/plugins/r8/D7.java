package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
public final class D7 {
    public static final int[] d = {0, 4, 8};
    public static final SparseIntArray e;
    public final HashMap a = new HashMap();
    public final boolean b = true;
    public final HashMap c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        e = sparseIntArray;
        sparseIntArray.append(76, 25);
        sparseIntArray.append(77, 26);
        sparseIntArray.append(79, 29);
        sparseIntArray.append(80, 30);
        sparseIntArray.append(86, 36);
        sparseIntArray.append(85, 35);
        sparseIntArray.append(58, 4);
        sparseIntArray.append(57, 3);
        sparseIntArray.append(55, 1);
        sparseIntArray.append(94, 6);
        sparseIntArray.append(95, 7);
        sparseIntArray.append(65, 17);
        sparseIntArray.append(66, 18);
        sparseIntArray.append(67, 19);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(81, 32);
        sparseIntArray.append(82, 33);
        sparseIntArray.append(64, 10);
        sparseIntArray.append(63, 9);
        sparseIntArray.append(98, 13);
        sparseIntArray.append(101, 16);
        sparseIntArray.append(99, 14);
        sparseIntArray.append(96, 11);
        sparseIntArray.append(100, 15);
        sparseIntArray.append(97, 12);
        sparseIntArray.append(89, 40);
        sparseIntArray.append(74, 39);
        sparseIntArray.append(73, 41);
        sparseIntArray.append(88, 42);
        sparseIntArray.append(72, 20);
        sparseIntArray.append(87, 37);
        sparseIntArray.append(62, 5);
        sparseIntArray.append(75, 82);
        sparseIntArray.append(84, 82);
        sparseIntArray.append(78, 82);
        sparseIntArray.append(56, 82);
        sparseIntArray.append(54, 82);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(90, 54);
        sparseIntArray.append(68, 55);
        sparseIntArray.append(91, 56);
        sparseIntArray.append(69, 57);
        sparseIntArray.append(92, 58);
        sparseIntArray.append(70, 59);
        sparseIntArray.append(59, 61);
        sparseIntArray.append(61, 62);
        sparseIntArray.append(60, 63);
        sparseIntArray.append(27, 64);
        sparseIntArray.append(106, 65);
        sparseIntArray.append(33, 66);
        sparseIntArray.append(107, 67);
        sparseIntArray.append(103, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(102, 68);
        sparseIntArray.append(93, 69);
        sparseIntArray.append(71, 70);
        sparseIntArray.append(31, 71);
        sparseIntArray.append(29, 72);
        sparseIntArray.append(30, 73);
        sparseIntArray.append(32, 74);
        sparseIntArray.append(28, 75);
        sparseIntArray.append(104, 76);
        sparseIntArray.append(83, 77);
        sparseIntArray.append(108, 78);
        sparseIntArray.append(53, 80);
        sparseIntArray.append(52, 81);
    }

    public static int[] j(Barrier barrier, String str) {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            Object obj = null;
            try {
                iIntValue = Vi.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                if (strTrim != null) {
                    HashMap map = constraintLayout.n;
                    if (map != null && map.containsKey(strTrim)) {
                        obj = constraintLayout.n.get(strTrim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    public static C0701y7 k(Context context, AttributeSet attributeSet) {
        C0701y7 c0701y7 = new C0701y7();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Yi.a);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            B7 b7 = c0701y7.b;
            A7 a7 = c0701y7.c;
            C7 c7 = c0701y7.e;
            C0729z7 c0729z7 = c0701y7.d;
            if (index != 1 && 23 != index && 24 != index) {
                a7.getClass();
                c0729z7.getClass();
                c7.getClass();
            }
            SparseIntArray sparseIntArray = e;
            switch (sparseIntArray.get(index)) {
                case 1:
                    c0729z7.o = n(typedArrayObtainStyledAttributes, index, c0729z7.o);
                    break;
                case 2:
                    c0729z7.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.F);
                    break;
                case 3:
                    c0729z7.n = n(typedArrayObtainStyledAttributes, index, c0729z7.n);
                    break;
                case 4:
                    c0729z7.m = n(typedArrayObtainStyledAttributes, index, c0729z7.m);
                    break;
                case 5:
                    c0729z7.v = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 6:
                    c0729z7.z = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0729z7.z);
                    break;
                case 7:
                    c0729z7.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0729z7.A);
                    break;
                case 8:
                    c0729z7.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.G);
                    break;
                case 9:
                    c0729z7.s = n(typedArrayObtainStyledAttributes, index, c0729z7.s);
                    break;
                case 10:
                    c0729z7.r = n(typedArrayObtainStyledAttributes, index, c0729z7.r);
                    break;
                case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                    c0729z7.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.L);
                    break;
                case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                    c0729z7.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.M);
                    break;
                case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                    c0729z7.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.I);
                    break;
                case 14:
                    c0729z7.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.K);
                    break;
                case 15:
                    c0729z7.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.N);
                    break;
                case 16:
                    c0729z7.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.J);
                    break;
                case 17:
                    c0729z7.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0729z7.d);
                    break;
                case 18:
                    c0729z7.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0729z7.e);
                    break;
                case 19:
                    c0729z7.f = typedArrayObtainStyledAttributes.getFloat(index, c0729z7.f);
                    break;
                case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                    c0729z7.t = typedArrayObtainStyledAttributes.getFloat(index, c0729z7.t);
                    break;
                case 21:
                    c0729z7.c = typedArrayObtainStyledAttributes.getLayoutDimension(index, c0729z7.c);
                    break;
                case 22:
                    int i2 = typedArrayObtainStyledAttributes.getInt(index, b7.a);
                    b7.a = i2;
                    b7.a = d[i2];
                    break;
                case 23:
                    c0729z7.b = typedArrayObtainStyledAttributes.getLayoutDimension(index, c0729z7.b);
                    break;
                case 24:
                    c0729z7.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.C);
                    break;
                case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                    c0729z7.g = n(typedArrayObtainStyledAttributes, index, c0729z7.g);
                    break;
                case 26:
                    c0729z7.h = n(typedArrayObtainStyledAttributes, index, c0729z7.h);
                    break;
                case 27:
                    c0729z7.B = typedArrayObtainStyledAttributes.getInt(index, c0729z7.B);
                    break;
                case 28:
                    c0729z7.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.D);
                    break;
                case 29:
                    c0729z7.i = n(typedArrayObtainStyledAttributes, index, c0729z7.i);
                    break;
                case EntranceTypeKt.ENTRANCE_HOST_ID_NOTIFICATION /* 30 */:
                    c0729z7.j = n(typedArrayObtainStyledAttributes, index, c0729z7.j);
                    break;
                case 31:
                    c0729z7.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.H);
                    break;
                case 32:
                    c0729z7.p = n(typedArrayObtainStyledAttributes, index, c0729z7.p);
                    break;
                case 33:
                    c0729z7.q = n(typedArrayObtainStyledAttributes, index, c0729z7.q);
                    break;
                case 34:
                    c0729z7.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.E);
                    break;
                case 35:
                    c0729z7.l = n(typedArrayObtainStyledAttributes, index, c0729z7.l);
                    break;
                case 36:
                    c0729z7.k = n(typedArrayObtainStyledAttributes, index, c0729z7.k);
                    break;
                case 37:
                    c0729z7.u = typedArrayObtainStyledAttributes.getFloat(index, c0729z7.u);
                    break;
                case 38:
                    c0701y7.a = typedArrayObtainStyledAttributes.getResourceId(index, c0701y7.a);
                    break;
                case 39:
                    c0729z7.P = typedArrayObtainStyledAttributes.getFloat(index, c0729z7.P);
                    break;
                case EntranceTypeKt.ENTRANCE_HOST_ID_AOD /* 40 */:
                    c0729z7.O = typedArrayObtainStyledAttributes.getFloat(index, c0729z7.O);
                    break;
                case 41:
                    c0729z7.Q = typedArrayObtainStyledAttributes.getInt(index, c0729z7.Q);
                    break;
                case 42:
                    c0729z7.R = typedArrayObtainStyledAttributes.getInt(index, c0729z7.R);
                    break;
                case 43:
                    b7.c = typedArrayObtainStyledAttributes.getFloat(index, b7.c);
                    break;
                case 44:
                    c7.k = true;
                    c7.l = typedArrayObtainStyledAttributes.getDimension(index, c7.l);
                    break;
                case 45:
                    c7.b = typedArrayObtainStyledAttributes.getFloat(index, c7.b);
                    break;
                case 46:
                    c7.c = typedArrayObtainStyledAttributes.getFloat(index, c7.c);
                    break;
                case 47:
                    c7.d = typedArrayObtainStyledAttributes.getFloat(index, c7.d);
                    break;
                case VibrateUtils.VIBRATE_SOFT_MIN_FREQUENCY /* 48 */:
                    c7.e = typedArrayObtainStyledAttributes.getFloat(index, c7.e);
                    break;
                case 49:
                    c7.f = typedArrayObtainStyledAttributes.getDimension(index, c7.f);
                    break;
                case 50:
                    c7.g = typedArrayObtainStyledAttributes.getDimension(index, c7.g);
                    break;
                case 51:
                    c7.h = typedArrayObtainStyledAttributes.getDimension(index, c7.h);
                    break;
                case VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY /* 52 */:
                    c7.i = typedArrayObtainStyledAttributes.getDimension(index, c7.i);
                    break;
                case 53:
                    c7.j = typedArrayObtainStyledAttributes.getDimension(index, c7.j);
                    break;
                case 54:
                    c0729z7.S = typedArrayObtainStyledAttributes.getInt(index, c0729z7.S);
                    break;
                case VibrateUtils.VIBRATE_SOFT_MAX_FREQUENCY /* 55 */:
                    c0729z7.T = typedArrayObtainStyledAttributes.getInt(index, c0729z7.T);
                    break;
                case 56:
                    c0729z7.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.U);
                    break;
                case 57:
                    c0729z7.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.V);
                    break;
                case 58:
                    c0729z7.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.W);
                    break;
                case 59:
                    c0729z7.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.X);
                    break;
                case EntranceTypeKt.ENTRANCE_HOST_ID_SECONDARY_LOCKSCREEN /* 60 */:
                    c7.a = typedArrayObtainStyledAttributes.getFloat(index, c7.a);
                    break;
                case 61:
                    c0729z7.w = n(typedArrayObtainStyledAttributes, index, c0729z7.w);
                    break;
                case 62:
                    c0729z7.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.x);
                    break;
                case 63:
                    c0729z7.y = typedArrayObtainStyledAttributes.getFloat(index, c0729z7.y);
                    break;
                case 64:
                    a7.a = n(typedArrayObtainStyledAttributes, index, a7.a);
                    break;
                case 65:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        typedArrayObtainStyledAttributes.getString(index);
                        a7.getClass();
                    } else {
                        String str = AbstractC0423o8.H0[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        a7.getClass();
                    }
                    break;
                case 66:
                    typedArrayObtainStyledAttributes.getInt(index, 0);
                    a7.getClass();
                    break;
                case 67:
                    a7.d = typedArrayObtainStyledAttributes.getFloat(index, a7.d);
                    break;
                case VibrateUtils.VIBRATE_SOFT_MAX_INTENSITY /* 68 */:
                    b7.d = typedArrayObtainStyledAttributes.getFloat(index, b7.d);
                    break;
                case 69:
                    c0729z7.Y = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case EntranceTypeKt.ENTRANCE_HOST_ID_SECONDARY_NOTIFICATION /* 70 */:
                    c0729z7.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c0729z7.a0 = typedArrayObtainStyledAttributes.getInt(index, c0729z7.a0);
                    break;
                case 73:
                    c0729z7.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0729z7.b0);
                    break;
                case 74:
                    c0729z7.e0 = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case VibrateUtils.VIBRATE_CRISP_MIN_FREQUENCY /* 75 */:
                    c0729z7.i0 = typedArrayObtainStyledAttributes.getBoolean(index, c0729z7.i0);
                    break;
                case 76:
                    a7.b = typedArrayObtainStyledAttributes.getInt(index, a7.b);
                    break;
                case 77:
                    c0729z7.f0 = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 78:
                    b7.b = typedArrayObtainStyledAttributes.getInt(index, b7.b);
                    break;
                case 79:
                    a7.c = typedArrayObtainStyledAttributes.getFloat(index, a7.c);
                    break;
                case EntranceTypeKt.ENTRANCE_HOST_ID_CAR_LAUNCHER /* 80 */:
                    c0729z7.g0 = typedArrayObtainStyledAttributes.getBoolean(index, c0729z7.g0);
                    break;
                case 81:
                    c0729z7.h0 = typedArrayObtainStyledAttributes.getBoolean(index, c0729z7.h0);
                    break;
                case 82:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return c0701y7;
    }

    public static int n(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    public static String r(int i) {
        switch (i) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public final void a(ConstraintLayout constraintLayout) {
        b(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void b(ConstraintLayout constraintLayout) {
        int i;
        int i2;
        HashSet hashSet;
        HashSet hashSet2;
        String resourceEntryName;
        D7 d7 = this;
        int i3 = 1;
        int childCount = constraintLayout.getChildCount();
        HashMap map = d7.c;
        HashSet<Integer> hashSet3 = new HashSet(map.keySet());
        int i4 = 0;
        while (i4 < childCount) {
            View childAt = constraintLayout.getChildAt(i4);
            int id = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id))) {
                StringBuilder sb = new StringBuilder("id unknown ");
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = "UNKNOWN";
                }
                sb.append(resourceEntryName);
                Log.w("ConstraintSet", sb.toString());
            } else {
                if (d7.b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (map.containsKey(Integer.valueOf(id))) {
                        hashSet3.remove(Integer.valueOf(id));
                        C0701y7 c0701y7 = (C0701y7) map.get(Integer.valueOf(id));
                        if (childAt instanceof Barrier) {
                            c0701y7.d.c0 = i3;
                        }
                        int i5 = c0701y7.d.c0;
                        if (i5 != -1 && i5 == i3) {
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            C0729z7 c0729z7 = c0701y7.d;
                            barrier.setType(c0729z7.a0);
                            barrier.setMargin(c0729z7.b0);
                            barrier.setAllowsGoneWidget(c0729z7.i0);
                            int[] iArr = c0729z7.d0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = c0729z7.e0;
                                if (str != null) {
                                    int[] iArrJ = j(barrier, str);
                                    c0729z7.d0 = iArrJ;
                                    barrier.setReferencedIds(iArrJ);
                                }
                            }
                        }
                        C0589u7 c0589u7 = (C0589u7) childAt.getLayoutParams();
                        c0589u7.a();
                        c0701y7.a(c0589u7);
                        HashMap map2 = c0701y7.f;
                        Class<?> cls = childAt.getClass();
                        for (String str2 : map2.keySet()) {
                            int i6 = i3;
                            C0505r7 c0505r7 = (C0505r7) map2.get(str2);
                            String strB = com.heytap.log.a.B("set", str2);
                            int i7 = childCount;
                            try {
                                int iOrdinal = c0505r7.a.ordinal();
                                Class cls2 = Integer.TYPE;
                                Class cls3 = Float.TYPE;
                                switch (iOrdinal) {
                                    case 0:
                                        hashSet2 = hashSet3;
                                        cls.getMethod(strB, cls2).invoke(childAt, Integer.valueOf(c0505r7.b));
                                        break;
                                    case 1:
                                        hashSet2 = hashSet3;
                                        cls.getMethod(strB, cls3).invoke(childAt, Float.valueOf(c0505r7.c));
                                        break;
                                    case 2:
                                        hashSet2 = hashSet3;
                                        cls.getMethod(strB, cls2).invoke(childAt, Integer.valueOf(c0505r7.f));
                                        break;
                                    case 3:
                                        Method method = cls.getMethod(strB, Drawable.class);
                                        hashSet2 = hashSet3;
                                        try {
                                            ColorDrawable colorDrawable = new ColorDrawable();
                                            colorDrawable.setColor(c0505r7.f);
                                            method.invoke(childAt, colorDrawable);
                                        } catch (IllegalAccessException e2) {
                                            e = e2;
                                            StringBuilder sbO = com.heytap.log.a.o(" Custom Attribute \"", str2, "\" not found on ");
                                            sbO.append(cls.getName());
                                            Log.e("TransitionLayout", sbO.toString());
                                            e.printStackTrace();
                                        } catch (NoSuchMethodException e3) {
                                            e = e3;
                                            Log.e("TransitionLayout", e.getMessage());
                                            Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
                                            Log.e("TransitionLayout", cls.getName() + " must have a method " + strB);
                                        } catch (InvocationTargetException e4) {
                                            e = e4;
                                            StringBuilder sbO2 = com.heytap.log.a.o(" Custom Attribute \"", str2, "\" not found on ");
                                            sbO2.append(cls.getName());
                                            Log.e("TransitionLayout", sbO2.toString());
                                            e.printStackTrace();
                                        }
                                        break;
                                    case 4:
                                        cls.getMethod(strB, CharSequence.class).invoke(childAt, c0505r7.d);
                                        hashSet2 = hashSet3;
                                        break;
                                    case 5:
                                        cls.getMethod(strB, Boolean.TYPE).invoke(childAt, Boolean.valueOf(c0505r7.e));
                                        hashSet2 = hashSet3;
                                        break;
                                    case 6:
                                        cls.getMethod(strB, cls3).invoke(childAt, Float.valueOf(c0505r7.c));
                                        hashSet2 = hashSet3;
                                        break;
                                    default:
                                        hashSet2 = hashSet3;
                                        break;
                                }
                            } catch (IllegalAccessException e5) {
                                e = e5;
                                hashSet2 = hashSet3;
                            } catch (NoSuchMethodException e6) {
                                e = e6;
                                hashSet2 = hashSet3;
                            } catch (InvocationTargetException e7) {
                                e = e7;
                                hashSet2 = hashSet3;
                            }
                            i3 = i6;
                            childCount = i7;
                            hashSet3 = hashSet2;
                        }
                        i = i3;
                        i2 = childCount;
                        hashSet = hashSet3;
                        childAt.setLayoutParams(c0589u7);
                        B7 b7 = c0701y7.b;
                        if (b7.b == 0) {
                            childAt.setVisibility(b7.a);
                        }
                        childAt.setAlpha(b7.c);
                        C7 c7 = c0701y7.e;
                        childAt.setRotation(c7.a);
                        childAt.setRotationX(c7.b);
                        childAt.setRotationY(c7.c);
                        childAt.setScaleX(c7.d);
                        childAt.setScaleY(c7.e);
                        if (!Float.isNaN(c7.f)) {
                            childAt.setPivotX(c7.f);
                        }
                        if (!Float.isNaN(c7.g)) {
                            childAt.setPivotY(c7.g);
                        }
                        childAt.setTranslationX(c7.h);
                        childAt.setTranslationY(c7.i);
                        childAt.setTranslationZ(c7.j);
                        if (c7.k) {
                            childAt.setElevation(c7.l);
                        }
                    } else {
                        i = i3;
                        i2 = childCount;
                        hashSet = hashSet3;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
                i4++;
                d7 = this;
                i3 = i;
                childCount = i2;
                hashSet3 = hashSet;
            }
            i = i3;
            i2 = childCount;
            hashSet = hashSet3;
            i4++;
            d7 = this;
            i3 = i;
            childCount = i2;
            hashSet3 = hashSet;
        }
        int i8 = i3;
        for (Integer num : hashSet3) {
            C0701y7 c0701y8 = (C0701y7) map.get(num);
            C0729z7 c0729z8 = c0701y8.d;
            int i9 = c0729z8.c0;
            int i10 = i8;
            if (i9 != -1 && i9 == i10) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                int[] iArr2 = c0729z8.d0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str3 = c0729z8.e0;
                    if (str3 != null) {
                        int[] iArrJ2 = j(barrier2, str3);
                        c0729z8.d0 = iArrJ2;
                        barrier2.setReferencedIds(iArrJ2);
                    }
                }
                barrier2.setType(c0729z8.a0);
                barrier2.setMargin(c0729z8.b0);
                int i11 = ConstraintLayout.q;
                C0589u7 c0589u8 = new C0589u7(-2, -2);
                barrier2.d();
                c0701y8.a(c0589u8);
                constraintLayout.addView(barrier2, c0589u8);
            }
            if (c0729z8.a) {
                View ub = new Ub(constraintLayout.getContext());
                ub.setId(num.intValue());
                int i12 = ConstraintLayout.q;
                C0589u7 c0589u9 = new C0589u7(-2, -2);
                c0701y8.a(c0589u9);
                constraintLayout.addView(ub, c0589u9);
            }
            i8 = i10;
        }
    }

    public final void c(int i) {
        HashMap map = this.c;
        g(i, 1, 0, 1, 0);
        g(i, 2, 0, 2, 0);
        ((C0701y7) map.get(Integer.valueOf(i))).d.t = 0.5f;
    }

    public final void d(int i, int i2) {
        HashMap map = this.c;
        if (map.containsKey(Integer.valueOf(i))) {
            C0701y7 c0701y7 = (C0701y7) map.get(Integer.valueOf(i));
            switch (i2) {
                case 1:
                    C0729z7 c0729z7 = c0701y7.d;
                    c0729z7.h = -1;
                    c0729z7.g = -1;
                    c0729z7.C = -1;
                    c0729z7.I = -1;
                    return;
                case 2:
                    C0729z7 c0729z8 = c0701y7.d;
                    c0729z8.j = -1;
                    c0729z8.i = -1;
                    c0729z8.D = -1;
                    c0729z8.K = -1;
                    return;
                case 3:
                    C0729z7 c0729z9 = c0701y7.d;
                    c0729z9.l = -1;
                    c0729z9.k = -1;
                    c0729z9.E = -1;
                    c0729z9.J = -1;
                    return;
                case 4:
                    C0729z7 c0729z10 = c0701y7.d;
                    c0729z10.m = -1;
                    c0729z10.n = -1;
                    c0729z10.F = -1;
                    c0729z10.L = -1;
                    return;
                case 5:
                    c0701y7.d.o = -1;
                    return;
                case 6:
                    C0729z7 c0729z11 = c0701y7.d;
                    c0729z11.p = -1;
                    c0729z11.q = -1;
                    c0729z11.H = -1;
                    c0729z11.N = -1;
                    return;
                case 7:
                    C0729z7 c0729z12 = c0701y7.d;
                    c0729z12.r = -1;
                    c0729z12.s = -1;
                    c0729z12.G = -1;
                    c0729z12.M = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    public final void e(ConstraintLayout constraintLayout) {
        D7 d7 = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map = d7.c;
        map.clear();
        int i = 0;
        while (i < childCount) {
            View childAt = constraintLayout.getChildAt(i);
            C0589u7 c0589u7 = (C0589u7) childAt.getLayoutParams();
            int id = childAt.getId();
            if (d7.b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new C0701y7());
            }
            C0701y7 c0701y7 = (C0701y7) map.get(Integer.valueOf(id));
            HashMap map2 = d7.a;
            HashMap map3 = new HashMap();
            Class<?> cls = childAt.getClass();
            for (String str : map2.keySet()) {
                C0505r7 c0505r7 = (C0505r7) map2.get(str);
                try {
                    if (str.equals("BackgroundColor")) {
                        map3.put(str, new C0505r7(c0505r7, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                    } else {
                        map3.put(str, new C0505r7(c0505r7, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                    }
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                } catch (NoSuchMethodException e3) {
                    e3.printStackTrace();
                } catch (InvocationTargetException e4) {
                    e4.printStackTrace();
                }
            }
            c0701y7.f = map3;
            c0701y7.a = id;
            int i2 = c0589u7.d;
            C0729z7 c0729z7 = c0701y7.d;
            c0729z7.g = i2;
            c0729z7.h = c0589u7.e;
            c0729z7.i = c0589u7.f;
            c0729z7.j = c0589u7.g;
            c0729z7.k = c0589u7.h;
            c0729z7.l = c0589u7.i;
            c0729z7.m = c0589u7.j;
            c0729z7.n = c0589u7.k;
            c0729z7.o = c0589u7.l;
            c0729z7.p = c0589u7.p;
            c0729z7.q = c0589u7.q;
            c0729z7.r = c0589u7.r;
            c0729z7.s = c0589u7.s;
            c0729z7.t = c0589u7.z;
            c0729z7.u = c0589u7.A;
            c0729z7.v = c0589u7.B;
            c0729z7.w = c0589u7.m;
            c0729z7.x = c0589u7.n;
            c0729z7.y = c0589u7.o;
            c0729z7.z = c0589u7.P;
            c0729z7.A = c0589u7.Q;
            c0729z7.B = c0589u7.R;
            c0729z7.f = c0589u7.c;
            c0729z7.d = c0589u7.a;
            c0729z7.e = c0589u7.b;
            c0729z7.b = ((ViewGroup.MarginLayoutParams) c0589u7).width;
            c0729z7.c = ((ViewGroup.MarginLayoutParams) c0589u7).height;
            c0729z7.C = ((ViewGroup.MarginLayoutParams) c0589u7).leftMargin;
            c0729z7.D = ((ViewGroup.MarginLayoutParams) c0589u7).rightMargin;
            c0729z7.E = ((ViewGroup.MarginLayoutParams) c0589u7).topMargin;
            c0729z7.F = ((ViewGroup.MarginLayoutParams) c0589u7).bottomMargin;
            c0729z7.O = c0589u7.E;
            c0729z7.P = c0589u7.D;
            c0729z7.R = c0589u7.G;
            c0729z7.Q = c0589u7.F;
            c0729z7.g0 = c0589u7.S;
            c0729z7.h0 = c0589u7.T;
            c0729z7.S = c0589u7.H;
            c0729z7.T = c0589u7.I;
            c0729z7.U = c0589u7.L;
            c0729z7.V = c0589u7.M;
            c0729z7.W = c0589u7.J;
            c0729z7.X = c0589u7.K;
            c0729z7.Y = c0589u7.N;
            c0729z7.Z = c0589u7.O;
            c0729z7.f0 = c0589u7.U;
            c0729z7.J = c0589u7.u;
            c0729z7.L = c0589u7.w;
            c0729z7.I = c0589u7.t;
            c0729z7.K = c0589u7.v;
            c0729z7.N = c0589u7.x;
            c0729z7.M = c0589u7.y;
            c0729z7.G = c0589u7.getMarginEnd();
            c0729z7.H = c0589u7.getMarginStart();
            int visibility = childAt.getVisibility();
            B7 b7 = c0701y7.b;
            b7.a = visibility;
            b7.c = childAt.getAlpha();
            float rotation = childAt.getRotation();
            C7 c7 = c0701y7.e;
            c7.a = rotation;
            c7.b = childAt.getRotationX();
            c7.c = childAt.getRotationY();
            c7.d = childAt.getScaleX();
            c7.e = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                c7.f = pivotX;
                c7.g = pivotY;
            }
            c7.h = childAt.getTranslationX();
            c7.i = childAt.getTranslationY();
            c7.j = childAt.getTranslationZ();
            if (c7.k) {
                c7.l = childAt.getElevation();
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                c0729z7.i0 = barrier.j.g0;
                c0729z7.d0 = barrier.getReferencedIds();
                c0729z7.a0 = barrier.getType();
                c0729z7.b0 = barrier.getMargin();
            }
            i++;
            d7 = this;
        }
    }

    public final void f(int i, int i2, int i3, int i4) {
        HashMap map = this.c;
        if (!map.containsKey(Integer.valueOf(i))) {
            map.put(Integer.valueOf(i), new C0701y7());
        }
        C0701y7 c0701y7 = (C0701y7) map.get(Integer.valueOf(i));
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    C0729z7 c0729z7 = c0701y7.d;
                    c0729z7.g = i3;
                    c0729z7.h = -1;
                    return;
                } else if (i4 == 2) {
                    C0729z7 c0729z8 = c0701y7.d;
                    c0729z8.h = i3;
                    c0729z8.g = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + r(i4) + " undefined");
                }
            case 2:
                if (i4 == 1) {
                    C0729z7 c0729z9 = c0701y7.d;
                    c0729z9.i = i3;
                    c0729z9.j = -1;
                    return;
                } else if (i4 == 2) {
                    C0729z7 c0729z10 = c0701y7.d;
                    c0729z10.j = i3;
                    c0729z10.i = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + r(i4) + " undefined");
                }
            case 3:
                if (i4 == 3) {
                    C0729z7 c0729z11 = c0701y7.d;
                    c0729z11.k = i3;
                    c0729z11.l = -1;
                    c0729z11.o = -1;
                    return;
                }
                if (i4 != 4) {
                    throw new IllegalArgumentException("right to " + r(i4) + " undefined");
                }
                C0729z7 c0729z12 = c0701y7.d;
                c0729z12.l = i3;
                c0729z12.k = -1;
                c0729z12.o = -1;
                return;
            case 4:
                if (i4 == 4) {
                    C0729z7 c0729z13 = c0701y7.d;
                    c0729z13.n = i3;
                    c0729z13.m = -1;
                    c0729z13.o = -1;
                    return;
                }
                if (i4 != 3) {
                    throw new IllegalArgumentException("right to " + r(i4) + " undefined");
                }
                C0729z7 c0729z14 = c0701y7.d;
                c0729z14.m = i3;
                c0729z14.n = -1;
                c0729z14.o = -1;
                return;
            case 5:
                if (i4 != 5) {
                    throw new IllegalArgumentException("right to " + r(i4) + " undefined");
                }
                C0729z7 c0729z15 = c0701y7.d;
                c0729z15.o = i3;
                c0729z15.n = -1;
                c0729z15.m = -1;
                c0729z15.k = -1;
                c0729z15.l = -1;
                return;
            case 6:
                if (i4 == 6) {
                    C0729z7 c0729z16 = c0701y7.d;
                    c0729z16.q = i3;
                    c0729z16.p = -1;
                    return;
                } else if (i4 == 7) {
                    C0729z7 c0729z17 = c0701y7.d;
                    c0729z17.p = i3;
                    c0729z17.q = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + r(i4) + " undefined");
                }
            case 7:
                if (i4 == 7) {
                    C0729z7 c0729z18 = c0701y7.d;
                    c0729z18.s = i3;
                    c0729z18.r = -1;
                    return;
                } else if (i4 == 6) {
                    C0729z7 c0729z19 = c0701y7.d;
                    c0729z19.r = i3;
                    c0729z19.s = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + r(i4) + " undefined");
                }
            default:
                throw new IllegalArgumentException(r(i2) + " to " + r(i4) + " unknown");
        }
    }

    public final void g(int i, int i2, int i3, int i4, int i5) {
        HashMap map = this.c;
        if (!map.containsKey(Integer.valueOf(i))) {
            map.put(Integer.valueOf(i), new C0701y7());
        }
        C0701y7 c0701y7 = (C0701y7) map.get(Integer.valueOf(i));
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    C0729z7 c0729z7 = c0701y7.d;
                    c0729z7.g = i3;
                    c0729z7.h = -1;
                } else {
                    if (i4 != 2) {
                        throw new IllegalArgumentException("Left to " + r(i4) + " undefined");
                    }
                    C0729z7 c0729z8 = c0701y7.d;
                    c0729z8.h = i3;
                    c0729z8.g = -1;
                }
                c0701y7.d.C = i5;
                return;
            case 2:
                if (i4 == 1) {
                    C0729z7 c0729z9 = c0701y7.d;
                    c0729z9.i = i3;
                    c0729z9.j = -1;
                } else {
                    if (i4 != 2) {
                        throw new IllegalArgumentException("right to " + r(i4) + " undefined");
                    }
                    C0729z7 c0729z10 = c0701y7.d;
                    c0729z10.j = i3;
                    c0729z10.i = -1;
                }
                c0701y7.d.D = i5;
                return;
            case 3:
                if (i4 == 3) {
                    C0729z7 c0729z11 = c0701y7.d;
                    c0729z11.k = i3;
                    c0729z11.l = -1;
                    c0729z11.o = -1;
                } else {
                    if (i4 != 4) {
                        throw new IllegalArgumentException("right to " + r(i4) + " undefined");
                    }
                    C0729z7 c0729z12 = c0701y7.d;
                    c0729z12.l = i3;
                    c0729z12.k = -1;
                    c0729z12.o = -1;
                }
                c0701y7.d.E = i5;
                return;
            case 4:
                if (i4 == 4) {
                    C0729z7 c0729z13 = c0701y7.d;
                    c0729z13.n = i3;
                    c0729z13.m = -1;
                    c0729z13.o = -1;
                } else {
                    if (i4 != 3) {
                        throw new IllegalArgumentException("right to " + r(i4) + " undefined");
                    }
                    C0729z7 c0729z14 = c0701y7.d;
                    c0729z14.m = i3;
                    c0729z14.n = -1;
                    c0729z14.o = -1;
                }
                c0701y7.d.F = i5;
                return;
            case 5:
                if (i4 != 5) {
                    throw new IllegalArgumentException("right to " + r(i4) + " undefined");
                }
                C0729z7 c0729z15 = c0701y7.d;
                c0729z15.o = i3;
                c0729z15.n = -1;
                c0729z15.m = -1;
                c0729z15.k = -1;
                c0729z15.l = -1;
                return;
            case 6:
                if (i4 == 6) {
                    C0729z7 c0729z16 = c0701y7.d;
                    c0729z16.q = i3;
                    c0729z16.p = -1;
                } else {
                    if (i4 != 7) {
                        throw new IllegalArgumentException("right to " + r(i4) + " undefined");
                    }
                    C0729z7 c0729z17 = c0701y7.d;
                    c0729z17.p = i3;
                    c0729z17.q = -1;
                }
                c0701y7.d.H = i5;
                return;
            case 7:
                if (i4 == 7) {
                    C0729z7 c0729z18 = c0701y7.d;
                    c0729z18.s = i3;
                    c0729z18.r = -1;
                } else {
                    if (i4 != 6) {
                        throw new IllegalArgumentException("right to " + r(i4) + " undefined");
                    }
                    C0729z7 c0729z19 = c0701y7.d;
                    c0729z19.r = i3;
                    c0729z19.s = -1;
                }
                c0701y7.d.G = i5;
                return;
            default:
                throw new IllegalArgumentException(r(i2) + " to " + r(i4) + " unknown");
        }
    }

    public final void h(int i, int i2) {
        l(i).d.c = i2;
    }

    public final void i(int i, int i2) {
        l(i).d.b = i2;
    }

    public final C0701y7 l(int i) {
        HashMap map = this.c;
        if (!map.containsKey(Integer.valueOf(i))) {
            map.put(Integer.valueOf(i), new C0701y7());
        }
        return (C0701y7) map.get(Integer.valueOf(i));
    }

    public final void m(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    C0701y7 c0701y7K = k(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        c0701y7K.d.a = true;
                    }
                    this.c.put(Integer.valueOf(c0701y7K.a), c0701y7K);
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }

    public final void o(float f, int i) {
        l(i).d.t = f;
    }

    public final void p(int i, int i2, int i3) {
        C0701y7 c0701y7L = l(i);
        switch (i2) {
            case 1:
                c0701y7L.d.C = i3;
                return;
            case 2:
                c0701y7L.d.D = i3;
                return;
            case 3:
                c0701y7L.d.E = i3;
                return;
            case 4:
                c0701y7L.d.F = i3;
                return;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                c0701y7L.d.H = i3;
                return;
            case 7:
                c0701y7L.d.G = i3;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public final void q(float f, int i) {
        l(i).d.u = f;
    }
}
