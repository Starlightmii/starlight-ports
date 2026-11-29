package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.heytap.msp.okipc.Constants;
import com.oplus.ota.R;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static final int[] d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f1309e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1310a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1311b = true;
    public final HashMap c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1309e = sparseIntArray;
        sparseIntArray.append(R$styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintRight_toRightOf, 30);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintTop_toTopOf, 36);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        sparseIntArray.append(R$styleable.Constraint_layout_editor_absoluteX, 6);
        sparseIntArray.append(R$styleable.Constraint_layout_editor_absoluteY, 7);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintGuide_begin, 17);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintGuide_end, 18);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintGuide_percent, 19);
        sparseIntArray.append(R$styleable.Constraint_android_orientation, 27);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintStart_toEndOf, 32);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintStart_toStartOf, 33);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        sparseIntArray.append(R$styleable.Constraint_layout_goneMarginLeft, 13);
        sparseIntArray.append(R$styleable.Constraint_layout_goneMarginTop, 16);
        sparseIntArray.append(R$styleable.Constraint_layout_goneMarginRight, 14);
        sparseIntArray.append(R$styleable.Constraint_layout_goneMarginBottom, 11);
        sparseIntArray.append(R$styleable.Constraint_layout_goneMarginStart, 15);
        sparseIntArray.append(R$styleable.Constraint_layout_goneMarginEnd, 12);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintVertical_weight, 40);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintHorizontal_weight, 39);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintHorizontal_bias, 20);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintVertical_bias, 37);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintDimensionRatio, 5);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintLeft_creator, 82);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintTop_creator, 82);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintRight_creator, 82);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintBottom_creator, 82);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintBaseline_creator, 82);
        sparseIntArray.append(R$styleable.Constraint_android_layout_marginLeft, 24);
        sparseIntArray.append(R$styleable.Constraint_android_layout_marginRight, 28);
        sparseIntArray.append(R$styleable.Constraint_android_layout_marginStart, 31);
        sparseIntArray.append(R$styleable.Constraint_android_layout_marginEnd, 8);
        sparseIntArray.append(R$styleable.Constraint_android_layout_marginTop, 34);
        sparseIntArray.append(R$styleable.Constraint_android_layout_marginBottom, 2);
        sparseIntArray.append(R$styleable.Constraint_android_layout_width, 23);
        sparseIntArray.append(R$styleable.Constraint_android_layout_height, 21);
        sparseIntArray.append(R$styleable.Constraint_android_visibility, 22);
        sparseIntArray.append(R$styleable.Constraint_android_alpha, 43);
        sparseIntArray.append(R$styleable.Constraint_android_elevation, 44);
        sparseIntArray.append(R$styleable.Constraint_android_rotationX, 45);
        sparseIntArray.append(R$styleable.Constraint_android_rotationY, 46);
        sparseIntArray.append(R$styleable.Constraint_android_rotation, 60);
        sparseIntArray.append(R$styleable.Constraint_android_scaleX, 47);
        sparseIntArray.append(R$styleable.Constraint_android_scaleY, 48);
        sparseIntArray.append(R$styleable.Constraint_android_transformPivotX, 49);
        sparseIntArray.append(R$styleable.Constraint_android_transformPivotY, 50);
        sparseIntArray.append(R$styleable.Constraint_android_translationX, 51);
        sparseIntArray.append(R$styleable.Constraint_android_translationY, 52);
        sparseIntArray.append(R$styleable.Constraint_android_translationZ, 53);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintWidth_default, 54);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintHeight_default, 55);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintWidth_max, 56);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintHeight_max, 57);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintWidth_min, 58);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintHeight_min, 59);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintCircle, 61);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintCircleRadius, 62);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintCircleAngle, 63);
        sparseIntArray.append(R$styleable.Constraint_animate_relativeTo, 64);
        sparseIntArray.append(R$styleable.Constraint_transitionEasing, 65);
        sparseIntArray.append(R$styleable.Constraint_drawPath, 66);
        sparseIntArray.append(R$styleable.Constraint_transitionPathRotate, 67);
        sparseIntArray.append(R$styleable.Constraint_motionStagger, 79);
        sparseIntArray.append(R$styleable.Constraint_android_id, 38);
        sparseIntArray.append(R$styleable.Constraint_motionProgress, 68);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintWidth_percent, 69);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintHeight_percent, 70);
        sparseIntArray.append(R$styleable.Constraint_chainUseRtl, 71);
        sparseIntArray.append(R$styleable.Constraint_barrierDirection, 72);
        sparseIntArray.append(R$styleable.Constraint_barrierMargin, 73);
        sparseIntArray.append(R$styleable.Constraint_constraint_referenced_ids, 74);
        sparseIntArray.append(R$styleable.Constraint_barrierAllowsGoneWidgets, 75);
        sparseIntArray.append(R$styleable.Constraint_pathMotionArc, 76);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintTag, 77);
        sparseIntArray.append(R$styleable.Constraint_visibilityMode, 78);
        sparseIntArray.append(R$styleable.Constraint_layout_constrainedWidth, 80);
        sparseIntArray.append(R$styleable.Constraint_layout_constrainedHeight, 81);
    }

    public static int[] f(Barrier barrier, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i9 = 0;
        int i10 = 0;
        while (i9 < strArrSplit.length) {
            String strTrim = strArrSplit[i9].trim();
            try {
                iIntValue = R$id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, Constants.ID, context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) barrier.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i10] = iIntValue;
            i9++;
            i10++;
        }
        return i10 != strArrSplit.length ? Arrays.copyOf(iArr, i10) : iArr;
    }

    public static j g(Context context, AttributeSet attributeSet) {
        j jVar = new j();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Constraint);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            int i10 = R$styleable.Constraint_android_id;
            m mVar = jVar.f1252b;
            l lVar = jVar.c;
            n nVar = jVar.f1253e;
            k kVar = jVar.d;
            if (index != i10 && R$styleable.Constraint_android_layout_marginStart != index && R$styleable.Constraint_android_layout_marginEnd != index) {
                lVar.f1289a = true;
                kVar.f1258b = true;
                mVar.f1294a = true;
                nVar.f1298a = true;
            }
            SparseIntArray sparseIntArray = f1309e;
            switch (sparseIntArray.get(index)) {
                case 1:
                    kVar.f1278p = k(typedArrayObtainStyledAttributes, index, kVar.f1278p);
                    break;
                case 2:
                    kVar.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.G);
                    break;
                case 3:
                    kVar.f1277o = k(typedArrayObtainStyledAttributes, index, kVar.f1277o);
                    break;
                case 4:
                    kVar.f1276n = k(typedArrayObtainStyledAttributes, index, kVar.f1276n);
                    break;
                case 5:
                    kVar.f1285w = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 6:
                    kVar.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, kVar.A);
                    break;
                case 7:
                    kVar.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, kVar.B);
                    break;
                case 8:
                    kVar.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.H);
                    break;
                case 9:
                    kVar.f1282t = k(typedArrayObtainStyledAttributes, index, kVar.f1282t);
                    break;
                case 10:
                    kVar.f1281s = k(typedArrayObtainStyledAttributes, index, kVar.f1281s);
                    break;
                case 11:
                    kVar.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.M);
                    break;
                case 12:
                    kVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.N);
                    break;
                case 13:
                    kVar.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.J);
                    break;
                case 14:
                    kVar.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.L);
                    break;
                case 15:
                    kVar.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.O);
                    break;
                case 16:
                    kVar.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.K);
                    break;
                case 17:
                    kVar.f1261e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, kVar.f1261e);
                    break;
                case 18:
                    kVar.f1263f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, kVar.f1263f);
                    break;
                case 19:
                    kVar.f1265g = typedArrayObtainStyledAttributes.getFloat(index, kVar.f1265g);
                    break;
                case 20:
                    kVar.f1283u = typedArrayObtainStyledAttributes.getFloat(index, kVar.f1283u);
                    break;
                case 21:
                    kVar.d = typedArrayObtainStyledAttributes.getLayoutDimension(index, kVar.d);
                    break;
                case 22:
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, mVar.f1295b);
                    mVar.f1295b = i11;
                    mVar.f1295b = d[i11];
                    break;
                case 23:
                    kVar.c = typedArrayObtainStyledAttributes.getLayoutDimension(index, kVar.c);
                    break;
                case 24:
                    kVar.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.D);
                    break;
                case 25:
                    kVar.f1267h = k(typedArrayObtainStyledAttributes, index, kVar.f1267h);
                    break;
                case 26:
                    kVar.f1269i = k(typedArrayObtainStyledAttributes, index, kVar.f1269i);
                    break;
                case 27:
                    kVar.C = typedArrayObtainStyledAttributes.getInt(index, kVar.C);
                    break;
                case 28:
                    kVar.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.E);
                    break;
                case 29:
                    kVar.f1271j = k(typedArrayObtainStyledAttributes, index, kVar.f1271j);
                    break;
                case 30:
                    kVar.f1273k = k(typedArrayObtainStyledAttributes, index, kVar.f1273k);
                    break;
                case 31:
                    kVar.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.I);
                    break;
                case 32:
                    kVar.f1279q = k(typedArrayObtainStyledAttributes, index, kVar.f1279q);
                    break;
                case 33:
                    kVar.f1280r = k(typedArrayObtainStyledAttributes, index, kVar.f1280r);
                    break;
                case 34:
                    kVar.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.F);
                    break;
                case 35:
                    kVar.f1275m = k(typedArrayObtainStyledAttributes, index, kVar.f1275m);
                    break;
                case 36:
                    kVar.f1274l = k(typedArrayObtainStyledAttributes, index, kVar.f1274l);
                    break;
                case 37:
                    kVar.f1284v = typedArrayObtainStyledAttributes.getFloat(index, kVar.f1284v);
                    break;
                case 38:
                    jVar.f1251a = typedArrayObtainStyledAttributes.getResourceId(index, jVar.f1251a);
                    break;
                case 39:
                    kVar.Q = typedArrayObtainStyledAttributes.getFloat(index, kVar.Q);
                    break;
                case 40:
                    kVar.P = typedArrayObtainStyledAttributes.getFloat(index, kVar.P);
                    break;
                case 41:
                    kVar.R = typedArrayObtainStyledAttributes.getInt(index, kVar.R);
                    break;
                case 42:
                    kVar.S = typedArrayObtainStyledAttributes.getInt(index, kVar.S);
                    break;
                case 43:
                    mVar.d = typedArrayObtainStyledAttributes.getFloat(index, mVar.d);
                    break;
                case 44:
                    nVar.f1307l = true;
                    nVar.f1308m = typedArrayObtainStyledAttributes.getDimension(index, nVar.f1308m);
                    break;
                case 45:
                    nVar.c = typedArrayObtainStyledAttributes.getFloat(index, nVar.c);
                    break;
                case 46:
                    nVar.d = typedArrayObtainStyledAttributes.getFloat(index, nVar.d);
                    break;
                case 47:
                    nVar.f1300e = typedArrayObtainStyledAttributes.getFloat(index, nVar.f1300e);
                    break;
                case 48:
                    nVar.f1301f = typedArrayObtainStyledAttributes.getFloat(index, nVar.f1301f);
                    break;
                case 49:
                    nVar.f1302g = typedArrayObtainStyledAttributes.getDimension(index, nVar.f1302g);
                    break;
                case 50:
                    nVar.f1303h = typedArrayObtainStyledAttributes.getDimension(index, nVar.f1303h);
                    break;
                case 51:
                    nVar.f1304i = typedArrayObtainStyledAttributes.getDimension(index, nVar.f1304i);
                    break;
                case 52:
                    nVar.f1305j = typedArrayObtainStyledAttributes.getDimension(index, nVar.f1305j);
                    break;
                case 53:
                    nVar.f1306k = typedArrayObtainStyledAttributes.getDimension(index, nVar.f1306k);
                    break;
                case 54:
                    kVar.T = typedArrayObtainStyledAttributes.getInt(index, kVar.T);
                    break;
                case 55:
                    kVar.U = typedArrayObtainStyledAttributes.getInt(index, kVar.U);
                    break;
                case 56:
                    kVar.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.V);
                    break;
                case 57:
                    kVar.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.W);
                    break;
                case 58:
                    kVar.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.X);
                    break;
                case 59:
                    kVar.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.Y);
                    break;
                case 60:
                    nVar.f1299b = typedArrayObtainStyledAttributes.getFloat(index, nVar.f1299b);
                    break;
                case 61:
                    kVar.x = k(typedArrayObtainStyledAttributes, index, kVar.x);
                    break;
                case 62:
                    kVar.f1286y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.f1286y);
                    break;
                case 63:
                    kVar.f1287z = typedArrayObtainStyledAttributes.getFloat(index, kVar.f1287z);
                    break;
                case 64:
                    lVar.f1290b = k(typedArrayObtainStyledAttributes, index, lVar.f1290b);
                    break;
                case 65:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        lVar.c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        lVar.c = l.e.c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    lVar.f1291e = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 67:
                    lVar.f1293g = typedArrayObtainStyledAttributes.getFloat(index, lVar.f1293g);
                    break;
                case 68:
                    mVar.f1296e = typedArrayObtainStyledAttributes.getFloat(index, mVar.f1296e);
                    break;
                case 69:
                    kVar.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 70:
                    kVar.f1257a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    kVar.f1259b0 = typedArrayObtainStyledAttributes.getInt(index, kVar.f1259b0);
                    break;
                case 73:
                    kVar.f1260c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, kVar.f1260c0);
                    break;
                case 74:
                    kVar.f1264f0 = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 75:
                    kVar.f1272j0 = typedArrayObtainStyledAttributes.getBoolean(index, kVar.f1272j0);
                    break;
                case 76:
                    lVar.d = typedArrayObtainStyledAttributes.getInt(index, lVar.d);
                    break;
                case 77:
                    kVar.f1266g0 = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 78:
                    mVar.c = typedArrayObtainStyledAttributes.getInt(index, mVar.c);
                    break;
                case 79:
                    lVar.f1292f = typedArrayObtainStyledAttributes.getFloat(index, lVar.f1292f);
                    break;
                case 80:
                    kVar.f1268h0 = typedArrayObtainStyledAttributes.getBoolean(index, kVar.f1268h0);
                    break;
                case 81:
                    kVar.f1270i0 = typedArrayObtainStyledAttributes.getBoolean(index, kVar.f1270i0);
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
        return jVar;
    }

    public static int k(TypedArray typedArray, int i9, int i10) {
        int resourceId = typedArray.getResourceId(i9, i10);
        return resourceId == -1 ? typedArray.getInt(i9, -1) : resourceId;
    }

    public final void a(MotionLayout motionLayout) {
        int childCount = motionLayout.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = motionLayout.getChildAt(i9);
            int id2 = childAt.getId();
            HashMap map = this.c;
            if (!map.containsKey(Integer.valueOf(id2))) {
                Log.v("ConstraintSet", "id unknown " + s4.a.s(childAt));
            } else {
                if (this.f1311b && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (map.containsKey(Integer.valueOf(id2))) {
                    b.f(childAt, ((j) map.get(Integer.valueOf(id2))).f1254f);
                }
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        c(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public final void c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap map = this.c;
        HashSet<Integer> hashSet = new HashSet(map.keySet());
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = constraintLayout.getChildAt(i9);
            int id2 = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + s4.a.s(childAt));
            } else {
                if (this.f1311b && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1) {
                    if (map.containsKey(Integer.valueOf(id2))) {
                        hashSet.remove(Integer.valueOf(id2));
                        j jVar = (j) map.get(Integer.valueOf(id2));
                        if (childAt instanceof Barrier) {
                            jVar.d.d0 = 1;
                        }
                        int i10 = jVar.d.d0;
                        if (i10 != -1 && i10 == 1) {
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id2);
                            k kVar = jVar.d;
                            barrier.setType(kVar.f1259b0);
                            barrier.setMargin(kVar.f1260c0);
                            barrier.setAllowsGoneWidget(kVar.f1272j0);
                            int[] iArr = kVar.f1262e0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = kVar.f1264f0;
                                if (str != null) {
                                    int[] iArrF = f(barrier, str);
                                    kVar.f1262e0 = iArrF;
                                    barrier.setReferencedIds(iArrF);
                                }
                            }
                        }
                        e eVar = (e) childAt.getLayoutParams();
                        eVar.validate();
                        jVar.a(eVar);
                        b.f(childAt, jVar.f1254f);
                        childAt.setLayoutParams(eVar);
                        m mVar = jVar.f1252b;
                        if (mVar.c == 0) {
                            childAt.setVisibility(mVar.f1295b);
                        }
                        childAt.setAlpha(mVar.d);
                        n nVar = jVar.f1253e;
                        childAt.setRotation(nVar.f1299b);
                        childAt.setRotationX(nVar.c);
                        childAt.setRotationY(nVar.d);
                        childAt.setScaleX(nVar.f1300e);
                        childAt.setScaleY(nVar.f1301f);
                        if (!Float.isNaN(nVar.f1302g)) {
                            childAt.setPivotX(nVar.f1302g);
                        }
                        if (!Float.isNaN(nVar.f1303h)) {
                            childAt.setPivotY(nVar.f1303h);
                        }
                        childAt.setTranslationX(nVar.f1304i);
                        childAt.setTranslationY(nVar.f1305j);
                        childAt.setTranslationZ(nVar.f1306k);
                        if (nVar.f1307l) {
                            childAt.setElevation(nVar.f1308m);
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            j jVar2 = (j) map.get(num);
            k kVar2 = jVar2.d;
            int i11 = kVar2.d0;
            if (i11 != -1 && i11 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                int[] iArr2 = kVar2.f1262e0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = kVar2.f1264f0;
                    if (str2 != null) {
                        int[] iArrF2 = f(barrier2, str2);
                        kVar2.f1262e0 = iArrF2;
                        barrier2.setReferencedIds(iArrF2);
                    }
                }
                barrier2.setType(kVar2.f1259b0);
                barrier2.setMargin(kVar2.f1260c0);
                e eVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                barrier2.l();
                jVar2.a(eVarGenerateDefaultLayoutParams);
                constraintLayout.addView(barrier2, eVarGenerateDefaultLayoutParams);
            }
            if (kVar2.f1256a) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                e eVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                jVar2.a(eVarGenerateDefaultLayoutParams2);
                constraintLayout.addView(guideline, eVarGenerateDefaultLayoutParams2);
            }
        }
    }

    public final void d(ConstraintLayout constraintLayout) {
        o oVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map = oVar.c;
        map.clear();
        int i9 = 0;
        while (i9 < childCount) {
            View childAt = constraintLayout.getChildAt(i9);
            e eVar = (e) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (oVar.f1311b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id2))) {
                map.put(Integer.valueOf(id2), new j());
            }
            j jVar = (j) map.get(Integer.valueOf(id2));
            HashMap map2 = oVar.f1310a;
            HashMap map3 = new HashMap();
            Class<?> cls = childAt.getClass();
            for (String str : map2.keySet()) {
                b bVar = (b) map2.get(str);
                try {
                    if (str.equals("BackgroundColor")) {
                        map3.put(str, new b(bVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                    } else {
                        map3.put(str, new b(bVar, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                    }
                } catch (IllegalAccessException e3) {
                    e3.printStackTrace();
                } catch (NoSuchMethodException e10) {
                    e10.printStackTrace();
                } catch (InvocationTargetException e11) {
                    e11.printStackTrace();
                }
            }
            jVar.f1254f = map3;
            jVar.b(id2, eVar);
            int visibility = childAt.getVisibility();
            m mVar = jVar.f1252b;
            mVar.f1295b = visibility;
            mVar.d = childAt.getAlpha();
            float rotation = childAt.getRotation();
            n nVar = jVar.f1253e;
            nVar.f1299b = rotation;
            nVar.c = childAt.getRotationX();
            nVar.d = childAt.getRotationY();
            nVar.f1300e = childAt.getScaleX();
            nVar.f1301f = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                nVar.f1302g = pivotX;
                nVar.f1303h = pivotY;
            }
            nVar.f1304i = childAt.getTranslationX();
            nVar.f1305j = childAt.getTranslationY();
            nVar.f1306k = childAt.getTranslationZ();
            if (nVar.f1307l) {
                nVar.f1308m = childAt.getElevation();
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                boolean z10 = barrier.f1217j.f11667j0;
                k kVar = jVar.d;
                kVar.f1272j0 = z10;
                kVar.f1262e0 = barrier.getReferencedIds();
                kVar.f1259b0 = barrier.getType();
                kVar.f1260c0 = barrier.getMargin();
            }
            i9++;
            oVar = this;
        }
    }

    public final void e(int i9, int i10) {
        String str;
        HashMap map = this.c;
        Integer numValueOf = Integer.valueOf(R.id.fragment_place);
        if (!map.containsKey(numValueOf)) {
            map.put(numValueOf, new j());
        }
        j jVar = (j) map.get(numValueOf);
        if (i10 == 3) {
            k kVar = jVar.d;
            kVar.f1274l = i9;
            kVar.f1275m = -1;
            kVar.f1278p = -1;
            return;
        }
        if (i10 == 4) {
            k kVar2 = jVar.d;
            kVar2.f1275m = i9;
            kVar2.f1274l = -1;
            kVar2.f1278p = -1;
            return;
        }
        StringBuilder sb2 = new StringBuilder("right to ");
        switch (i10) {
            case 1:
                str = "left";
                break;
            case 2:
                str = "right";
                break;
            case 3:
                str = "top";
                break;
            case 4:
                str = "bottom";
                break;
            case 5:
                str = "baseline";
                break;
            case 6:
                str = AcTraceConstant.EVENT_START;
                break;
            case 7:
                str = AcTraceConstant.EVENT_END;
                break;
            default:
                str = "undefined";
                break;
        }
        sb2.append(str);
        sb2.append(" undefined");
        throw new IllegalArgumentException(sb2.toString());
    }

    public final j h(int i9) {
        HashMap map = this.c;
        if (!map.containsKey(Integer.valueOf(i9))) {
            map.put(Integer.valueOf(i9), new j());
        }
        return (j) map.get(Integer.valueOf(i9));
    }

    public final void i(int i9, Context context) {
        XmlResourceParser xml = context.getResources().getXml(i9);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    j jVarG = g(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        jVarG.d.f1256a = true;
                    }
                    this.c.put(Integer.valueOf(jVarG.f1251a), jVarG);
                }
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    public final void j(Context context, XmlResourceParser xmlResourceParser) {
        try {
            int eventType = xmlResourceParser.getEventType();
            j jVarG = null;
            while (eventType != 1) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        switch (xmlResourceParser.getName()) {
                            case "Constraint":
                                jVarG = g(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                            case "Guideline":
                                jVarG = g(context, Xml.asAttributeSet(xmlResourceParser));
                                k kVar = jVarG.d;
                                kVar.f1256a = true;
                                kVar.f1258b = true;
                                break;
                            case "Barrier":
                                jVarG = g(context, Xml.asAttributeSet(xmlResourceParser));
                                jVarG.d.d0 = 1;
                                break;
                            case "PropertySet":
                                if (jVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                jVarG.f1252b.a(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                                break;
                            case "Transform":
                                if (jVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                jVarG.f1253e.b(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                                break;
                            case "Layout":
                                if (jVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                jVarG.d.b(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                                break;
                            case "Motion":
                                if (jVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                jVarG.c.b(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                                break;
                            case "CustomAttribute":
                                if (jVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                b.e(context, xmlResourceParser, jVarG.f1254f);
                                break;
                                break;
                        }
                    } else if (eventType != 3) {
                        continue;
                    } else {
                        String name = xmlResourceParser.getName();
                        if ("ConstraintSet".equals(name)) {
                            return;
                        }
                        if (name.equalsIgnoreCase("Constraint")) {
                            this.c.put(Integer.valueOf(jVarG.f1251a), jVarG);
                            jVarG = null;
                        }
                    }
                } else {
                    xmlResourceParser.getName();
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }
}
