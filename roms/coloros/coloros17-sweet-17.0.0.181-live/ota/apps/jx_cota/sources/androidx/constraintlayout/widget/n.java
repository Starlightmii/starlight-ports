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
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f1205g = {0, 4, 8};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SparseIntArray f1206h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SparseIntArray f1207i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1209b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1210c = 0;
    public final HashMap d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1211e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f1212f = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1206h = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f1207i = sparseIntArray2;
        sparseIntArray.append(R$styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintRight_toRightOf, 30);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintTop_toTopOf, 36);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintBaseline_toTopOf, 91);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintBaseline_toBottomOf, 92);
        sparseIntArray.append(R$styleable.Constraint_layout_editor_absoluteX, 6);
        sparseIntArray.append(R$styleable.Constraint_layout_editor_absoluteY, 7);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintGuide_begin, 17);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintGuide_end, 18);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintGuide_percent, 19);
        sparseIntArray.append(R$styleable.Constraint_guidelineUseRtl, 99);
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
        sparseIntArray.append(R$styleable.Constraint_layout_constraintLeft_creator, 87);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintTop_creator, 87);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintRight_creator, 87);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintBottom_creator, 87);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintBaseline_creator, 87);
        sparseIntArray.append(R$styleable.Constraint_android_layout_marginLeft, 24);
        sparseIntArray.append(R$styleable.Constraint_android_layout_marginRight, 28);
        sparseIntArray.append(R$styleable.Constraint_android_layout_marginStart, 31);
        sparseIntArray.append(R$styleable.Constraint_android_layout_marginEnd, 8);
        sparseIntArray.append(R$styleable.Constraint_android_layout_marginTop, 34);
        sparseIntArray.append(R$styleable.Constraint_android_layout_marginBottom, 2);
        sparseIntArray.append(R$styleable.Constraint_android_layout_width, 23);
        sparseIntArray.append(R$styleable.Constraint_android_layout_height, 21);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintWidth, 95);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintHeight, 96);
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
        sparseIntArray.append(R$styleable.Constraint_animateRelativeTo, 64);
        sparseIntArray.append(R$styleable.Constraint_transitionEasing, 65);
        sparseIntArray.append(R$styleable.Constraint_drawPath, 66);
        sparseIntArray.append(R$styleable.Constraint_transitionPathRotate, 67);
        sparseIntArray.append(R$styleable.Constraint_motionStagger, 79);
        sparseIntArray.append(R$styleable.Constraint_android_id, 38);
        sparseIntArray.append(R$styleable.Constraint_motionProgress, 68);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintWidth_percent, 69);
        sparseIntArray.append(R$styleable.Constraint_layout_constraintHeight_percent, 70);
        sparseIntArray.append(R$styleable.Constraint_layout_wrapBehaviorInParent, 97);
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
        sparseIntArray.append(R$styleable.Constraint_polarRelativeTo, 82);
        sparseIntArray.append(R$styleable.Constraint_transformPivotTarget, 83);
        sparseIntArray.append(R$styleable.Constraint_quantizeMotionSteps, 84);
        sparseIntArray.append(R$styleable.Constraint_quantizeMotionPhase, 85);
        sparseIntArray.append(R$styleable.Constraint_quantizeMotionInterpolator, 86);
        int i7 = R$styleable.ConstraintOverride_layout_editor_absoluteY;
        sparseIntArray2.append(i7, 6);
        sparseIntArray2.append(i7, 7);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_orientation, 27);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_goneMarginLeft, 13);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_goneMarginTop, 16);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_goneMarginRight, 14);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_goneMarginBottom, 11);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_goneMarginStart, 15);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_goneMarginEnd, 12);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintVertical_weight, 40);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintVertical_bias, 37);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintDimensionRatio, 5);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintLeft_creator, 87);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintTop_creator, 87);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintRight_creator, 87);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintBottom_creator, 87);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintBaseline_creator, 87);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_layout_marginLeft, 24);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_layout_marginRight, 28);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_layout_marginStart, 31);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_layout_marginEnd, 8);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_layout_marginTop, 34);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_layout_marginBottom, 2);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_layout_width, 23);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_layout_height, 21);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintWidth, 95);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintHeight, 96);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_visibility, 22);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_alpha, 43);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_elevation, 44);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_rotationX, 45);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_rotationY, 46);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_rotation, 60);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_scaleX, 47);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_scaleY, 48);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_transformPivotX, 49);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_transformPivotY, 50);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_translationX, 51);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_translationY, 52);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_translationZ, 53);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintWidth_default, 54);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintHeight_default, 55);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintWidth_max, 56);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintHeight_max, 57);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintWidth_min, 58);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintHeight_min, 59);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintCircleRadius, 62);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintCircleAngle, 63);
        sparseIntArray2.append(R$styleable.ConstraintOverride_animateRelativeTo, 64);
        sparseIntArray2.append(R$styleable.ConstraintOverride_transitionEasing, 65);
        sparseIntArray2.append(R$styleable.ConstraintOverride_drawPath, 66);
        sparseIntArray2.append(R$styleable.ConstraintOverride_transitionPathRotate, 67);
        sparseIntArray2.append(R$styleable.ConstraintOverride_motionStagger, 79);
        sparseIntArray2.append(R$styleable.ConstraintOverride_android_id, 38);
        sparseIntArray2.append(R$styleable.ConstraintOverride_motionTarget, 98);
        sparseIntArray2.append(R$styleable.ConstraintOverride_motionProgress, 68);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintWidth_percent, 69);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintHeight_percent, 70);
        sparseIntArray2.append(R$styleable.ConstraintOverride_chainUseRtl, 71);
        sparseIntArray2.append(R$styleable.ConstraintOverride_barrierDirection, 72);
        sparseIntArray2.append(R$styleable.ConstraintOverride_barrierMargin, 73);
        sparseIntArray2.append(R$styleable.ConstraintOverride_constraint_referenced_ids, 74);
        sparseIntArray2.append(R$styleable.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        sparseIntArray2.append(R$styleable.ConstraintOverride_pathMotionArc, 76);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constraintTag, 77);
        sparseIntArray2.append(R$styleable.ConstraintOverride_visibilityMode, 78);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constrainedWidth, 80);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_constrainedHeight, 81);
        sparseIntArray2.append(R$styleable.ConstraintOverride_polarRelativeTo, 82);
        sparseIntArray2.append(R$styleable.ConstraintOverride_transformPivotTarget, 83);
        sparseIntArray2.append(R$styleable.ConstraintOverride_quantizeMotionSteps, 84);
        sparseIntArray2.append(R$styleable.ConstraintOverride_quantizeMotionPhase, 85);
        sparseIntArray2.append(R$styleable.ConstraintOverride_quantizeMotionInterpolator, 86);
        sparseIntArray2.append(R$styleable.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    public static i d(Context context, XmlResourceParser xmlResourceParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        i iVar = new i();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, R$styleable.ConstraintOverride);
        o(iVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return iVar;
    }

    public static int[] f(Barrier barrier, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i7 = 0;
        int i10 = 0;
        while (i7 < strArrSplit.length) {
            String strTrim = strArrSplit[i7].trim();
            try {
                iIntValue = R$id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) barrier.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i10] = iIntValue;
            i7++;
            i10++;
        }
        return i10 != strArrSplit.length ? Arrays.copyOf(iArr, i10) : iArr;
    }

    public static i g(Context context, AttributeSet attributeSet, boolean z10) {
        i iVar = new i();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? R$styleable.ConstraintOverride : R$styleable.Constraint);
        if (z10) {
            o(iVar, typedArrayObtainStyledAttributes);
        } else {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            int i7 = 0;
            while (true) {
                j jVar = iVar.f1132e;
                if (i7 < indexCount) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i7);
                    int i10 = R$styleable.Constraint_android_id;
                    l lVar = iVar.f1131c;
                    m mVar = iVar.f1133f;
                    k kVar = iVar.d;
                    if (index != i10 && R$styleable.Constraint_android_layout_marginStart != index && R$styleable.Constraint_android_layout_marginEnd != index) {
                        kVar.f1177a = true;
                        jVar.f1139b = true;
                        lVar.f1188a = true;
                        mVar.f1193a = true;
                    }
                    SparseIntArray sparseIntArray = f1206h;
                    switch (sparseIntArray.get(index)) {
                        case 1:
                            jVar.f1166q = l(typedArrayObtainStyledAttributes, index, jVar.f1166q);
                            break;
                        case 2:
                            jVar.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.J);
                            break;
                        case 3:
                            jVar.f1164p = l(typedArrayObtainStyledAttributes, index, jVar.f1164p);
                            break;
                        case 4:
                            jVar.f1162o = l(typedArrayObtainStyledAttributes, index, jVar.f1162o);
                            break;
                        case 5:
                            jVar.f1175z = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            jVar.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, jVar.D);
                            break;
                        case 7:
                            jVar.E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, jVar.E);
                            break;
                        case 8:
                            jVar.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.K);
                            break;
                        case 9:
                            jVar.f1172w = l(typedArrayObtainStyledAttributes, index, jVar.f1172w);
                            break;
                        case 10:
                            jVar.f1171v = l(typedArrayObtainStyledAttributes, index, jVar.f1171v);
                            break;
                        case 11:
                            jVar.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.Q);
                            break;
                        case 12:
                            jVar.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.R);
                            break;
                        case 13:
                            jVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.N);
                            break;
                        case 14:
                            jVar.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.P);
                            break;
                        case 15:
                            jVar.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.S);
                            break;
                        case 16:
                            jVar.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.O);
                            break;
                        case 17:
                            jVar.f1143e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, jVar.f1143e);
                            break;
                        case 18:
                            jVar.f1145f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, jVar.f1145f);
                            break;
                        case 19:
                            jVar.f1147g = typedArrayObtainStyledAttributes.getFloat(index, jVar.f1147g);
                            break;
                        case 20:
                            jVar.f1173x = typedArrayObtainStyledAttributes.getFloat(index, jVar.f1173x);
                            break;
                        case 21:
                            jVar.d = typedArrayObtainStyledAttributes.getLayoutDimension(index, jVar.d);
                            break;
                        case 22:
                            int i11 = typedArrayObtainStyledAttributes.getInt(index, lVar.f1189b);
                            lVar.f1189b = i11;
                            lVar.f1189b = f1205g[i11];
                            break;
                        case 23:
                            jVar.f1141c = typedArrayObtainStyledAttributes.getLayoutDimension(index, jVar.f1141c);
                            break;
                        case 24:
                            jVar.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.G);
                            break;
                        case 25:
                            jVar.f1151i = l(typedArrayObtainStyledAttributes, index, jVar.f1151i);
                            break;
                        case 26:
                            jVar.j = l(typedArrayObtainStyledAttributes, index, jVar.j);
                            break;
                        case 27:
                            jVar.F = typedArrayObtainStyledAttributes.getInt(index, jVar.F);
                            break;
                        case 28:
                            jVar.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.H);
                            break;
                        case 29:
                            jVar.f1154k = l(typedArrayObtainStyledAttributes, index, jVar.f1154k);
                            break;
                        case 30:
                            jVar.f1156l = l(typedArrayObtainStyledAttributes, index, jVar.f1156l);
                            break;
                        case 31:
                            jVar.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.L);
                            break;
                        case 32:
                            jVar.f1169t = l(typedArrayObtainStyledAttributes, index, jVar.f1169t);
                            break;
                        case 33:
                            jVar.f1170u = l(typedArrayObtainStyledAttributes, index, jVar.f1170u);
                            break;
                        case 34:
                            jVar.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.I);
                            break;
                        case 35:
                            jVar.f1160n = l(typedArrayObtainStyledAttributes, index, jVar.f1160n);
                            break;
                        case 36:
                            jVar.f1158m = l(typedArrayObtainStyledAttributes, index, jVar.f1158m);
                            break;
                        case 37:
                            jVar.f1174y = typedArrayObtainStyledAttributes.getFloat(index, jVar.f1174y);
                            break;
                        case 38:
                            iVar.f1129a = typedArrayObtainStyledAttributes.getResourceId(index, iVar.f1129a);
                            break;
                        case 39:
                            jVar.V = typedArrayObtainStyledAttributes.getFloat(index, jVar.V);
                            break;
                        case 40:
                            jVar.U = typedArrayObtainStyledAttributes.getFloat(index, jVar.U);
                            break;
                        case 41:
                            jVar.W = typedArrayObtainStyledAttributes.getInt(index, jVar.W);
                            break;
                        case 42:
                            jVar.X = typedArrayObtainStyledAttributes.getInt(index, jVar.X);
                            break;
                        case 43:
                            lVar.d = typedArrayObtainStyledAttributes.getFloat(index, lVar.d);
                            break;
                        case 44:
                            mVar.f1203m = true;
                            mVar.f1204n = typedArrayObtainStyledAttributes.getDimension(index, mVar.f1204n);
                            break;
                        case 45:
                            mVar.f1195c = typedArrayObtainStyledAttributes.getFloat(index, mVar.f1195c);
                            break;
                        case 46:
                            mVar.d = typedArrayObtainStyledAttributes.getFloat(index, mVar.d);
                            break;
                        case 47:
                            mVar.f1196e = typedArrayObtainStyledAttributes.getFloat(index, mVar.f1196e);
                            break;
                        case 48:
                            mVar.f1197f = typedArrayObtainStyledAttributes.getFloat(index, mVar.f1197f);
                            break;
                        case 49:
                            mVar.f1198g = typedArrayObtainStyledAttributes.getDimension(index, mVar.f1198g);
                            break;
                        case 50:
                            mVar.f1199h = typedArrayObtainStyledAttributes.getDimension(index, mVar.f1199h);
                            break;
                        case 51:
                            mVar.j = typedArrayObtainStyledAttributes.getDimension(index, mVar.j);
                            break;
                        case 52:
                            mVar.f1201k = typedArrayObtainStyledAttributes.getDimension(index, mVar.f1201k);
                            break;
                        case 53:
                            mVar.f1202l = typedArrayObtainStyledAttributes.getDimension(index, mVar.f1202l);
                            break;
                        case 54:
                            jVar.Y = typedArrayObtainStyledAttributes.getInt(index, jVar.Y);
                            break;
                        case 55:
                            jVar.Z = typedArrayObtainStyledAttributes.getInt(index, jVar.Z);
                            break;
                        case 56:
                            jVar.f1138a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f1138a0);
                            break;
                        case 57:
                            jVar.f1140b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f1140b0);
                            break;
                        case 58:
                            jVar.f1142c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f1142c0);
                            break;
                        case 59:
                            jVar.d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.d0);
                            break;
                        case 60:
                            mVar.f1194b = typedArrayObtainStyledAttributes.getFloat(index, mVar.f1194b);
                            break;
                        case 61:
                            jVar.A = l(typedArrayObtainStyledAttributes, index, jVar.A);
                            break;
                        case 62:
                            jVar.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.B);
                            break;
                        case 63:
                            jVar.C = typedArrayObtainStyledAttributes.getFloat(index, jVar.C);
                            break;
                        case 64:
                            kVar.f1178b = l(typedArrayObtainStyledAttributes, index, kVar.f1178b);
                            break;
                        case 65:
                            if (typedArrayObtainStyledAttributes.peekValue(index).type != 3) {
                                kVar.d = o.e.d[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                            } else {
                                kVar.d = typedArrayObtainStyledAttributes.getString(index);
                            }
                            break;
                        case 66:
                            kVar.f1181f = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 67:
                            kVar.f1183h = typedArrayObtainStyledAttributes.getFloat(index, kVar.f1183h);
                            break;
                        case 68:
                            lVar.f1191e = typedArrayObtainStyledAttributes.getFloat(index, lVar.f1191e);
                            break;
                        case 69:
                            jVar.f1144e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 70:
                            jVar.f1146f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 71:
                            Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                            break;
                        case 72:
                            jVar.f1148g0 = typedArrayObtainStyledAttributes.getInt(index, jVar.f1148g0);
                            break;
                        case 73:
                            jVar.f1150h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.f1150h0);
                            break;
                        case 74:
                            jVar.f1155k0 = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 75:
                            jVar.f1163o0 = typedArrayObtainStyledAttributes.getBoolean(index, jVar.f1163o0);
                            break;
                        case 76:
                            kVar.f1180e = typedArrayObtainStyledAttributes.getInt(index, kVar.f1180e);
                            break;
                        case 77:
                            jVar.f1157l0 = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 78:
                            lVar.f1190c = typedArrayObtainStyledAttributes.getInt(index, lVar.f1190c);
                            break;
                        case 79:
                            kVar.f1182g = typedArrayObtainStyledAttributes.getFloat(index, kVar.f1182g);
                            break;
                        case 80:
                            jVar.f1159m0 = typedArrayObtainStyledAttributes.getBoolean(index, jVar.f1159m0);
                            break;
                        case 81:
                            jVar.f1161n0 = typedArrayObtainStyledAttributes.getBoolean(index, jVar.f1161n0);
                            break;
                        case 82:
                            kVar.f1179c = typedArrayObtainStyledAttributes.getInteger(index, kVar.f1179c);
                            break;
                        case 83:
                            mVar.f1200i = l(typedArrayObtainStyledAttributes, index, mVar.f1200i);
                            break;
                        case 84:
                            kVar.j = typedArrayObtainStyledAttributes.getInteger(index, kVar.j);
                            break;
                        case 85:
                            kVar.f1184i = typedArrayObtainStyledAttributes.getFloat(index, kVar.f1184i);
                            break;
                        case 86:
                            int i12 = typedArrayObtainStyledAttributes.peekValue(index).type;
                            if (i12 == 1) {
                                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                kVar.f1187m = resourceId;
                                if (resourceId != -1) {
                                    kVar.f1186l = -2;
                                }
                            } else if (i12 != 3) {
                                kVar.f1186l = typedArrayObtainStyledAttributes.getInteger(index, kVar.f1187m);
                            } else {
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                kVar.f1185k = string;
                                if (string.indexOf("/") <= 0) {
                                    kVar.f1186l = -1;
                                } else {
                                    kVar.f1187m = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                    kVar.f1186l = -2;
                                }
                            }
                            break;
                        case 87:
                            Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                            break;
                        case 88:
                        case 89:
                        case 90:
                        default:
                            Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                            break;
                        case 91:
                            jVar.f1167r = l(typedArrayObtainStyledAttributes, index, jVar.f1167r);
                            break;
                        case 92:
                            jVar.f1168s = l(typedArrayObtainStyledAttributes, index, jVar.f1168s);
                            break;
                        case 93:
                            jVar.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.M);
                            break;
                        case 94:
                            jVar.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, jVar.T);
                            break;
                        case 95:
                            m(jVar, typedArrayObtainStyledAttributes, index, 0);
                            break;
                        case 96:
                            m(jVar, typedArrayObtainStyledAttributes, index, 1);
                            break;
                        case 97:
                            jVar.f1165p0 = typedArrayObtainStyledAttributes.getInt(index, jVar.f1165p0);
                            break;
                    }
                    i7++;
                } else if (jVar.f1155k0 != null) {
                    jVar.f1153j0 = null;
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return iVar;
    }

    public static int l(TypedArray typedArray, int i7, int i10) {
        int resourceId = typedArray.getResourceId(i7, i10);
        return resourceId == -1 ? typedArray.getInt(i7, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005a  */
    /* JADX WARN: Code duplicated, block: B:38:0x005e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    public static void m(Object obj, TypedArray typedArray, int i7, int i10) {
        int dimensionPixelSize;
        h hVar;
        j jVar;
        c cVar;
        if (obj == null) {
            return;
        }
        int i11 = typedArray.peekValue(i7).type;
        boolean z10 = true;
        int i12 = 0;
        if (i11 != 3) {
            if (i11 != 5) {
                dimensionPixelSize = typedArray.getInt(i7, 0);
                if (dimensionPixelSize == -4) {
                    i12 = -2;
                } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                    z10 = false;
                }
                if (obj instanceof c) {
                    cVar = (c) obj;
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) cVar).width = i12;
                        cVar.constrainedWidth = z10;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) cVar).height = i12;
                        cVar.constrainedHeight = z10;
                        return;
                    }
                }
                if (obj instanceof j) {
                    jVar = (j) obj;
                    if (i10 == 0) {
                        jVar.f1141c = i12;
                        jVar.f1159m0 = z10;
                        return;
                    } else {
                        jVar.d = i12;
                        jVar.f1161n0 = z10;
                        return;
                    }
                }
                if (obj instanceof h) {
                    hVar = (h) obj;
                    if (i10 == 0) {
                        hVar.b(23, i12);
                        hVar.d(80, z10);
                        return;
                    } else {
                        hVar.b(21, i12);
                        hVar.d(81, z10);
                        return;
                    }
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i7, 0);
            z10 = false;
            i12 = dimensionPixelSize;
            if (obj instanceof c) {
                cVar = (c) obj;
                if (i10 == 0) {
                    ((ViewGroup.MarginLayoutParams) cVar).width = i12;
                    cVar.constrainedWidth = z10;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) cVar).height = i12;
                    cVar.constrainedHeight = z10;
                    return;
                }
            }
            if (obj instanceof j) {
                jVar = (j) obj;
                if (i10 == 0) {
                    jVar.f1141c = i12;
                    jVar.f1159m0 = z10;
                    return;
                } else {
                    jVar.d = i12;
                    jVar.f1161n0 = z10;
                    return;
                }
            }
            if (obj instanceof h) {
                hVar = (h) obj;
                if (i10 == 0) {
                    hVar.b(23, i12);
                    hVar.d(80, z10);
                    return;
                } else {
                    hVar.b(21, i12);
                    hVar.d(81, z10);
                    return;
                }
            }
            return;
        }
        String string = typedArray.getString(i7);
        if (string == null) {
            return;
        }
        int iIndexOf = string.indexOf(61);
        int length = string.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = string.substring(0, iIndexOf);
        String strSubstring2 = string.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof c) {
                    c cVar2 = (c) obj;
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) cVar2).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) cVar2).height = 0;
                    }
                    n(cVar2, strTrim2);
                    return;
                }
                if (obj instanceof j) {
                    ((j) obj).f1175z = strTrim2;
                    return;
                } else {
                    if (obj instanceof h) {
                        ((h) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f2 = Float.parseFloat(strTrim2);
                    if (obj instanceof c) {
                        c cVar3 = (c) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) cVar3).width = 0;
                            cVar3.horizontalWeight = f2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) cVar3).height = 0;
                            cVar3.verticalWeight = f2;
                            return;
                        }
                    }
                    if (obj instanceof j) {
                        j jVar2 = (j) obj;
                        if (i10 == 0) {
                            jVar2.f1141c = 0;
                            jVar2.V = f2;
                            return;
                        } else {
                            jVar2.d = 0;
                            jVar2.U = f2;
                            return;
                        }
                    }
                    if (obj instanceof h) {
                        h hVar2 = (h) obj;
                        if (i10 == 0) {
                            hVar2.b(23, 0);
                            hVar2.a(f2, 39);
                            return;
                        } else {
                            hVar2.b(21, 0);
                            hVar2.a(f2, 40);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof c) {
                        c cVar4 = (c) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) cVar4).width = 0;
                            cVar4.matchConstraintPercentWidth = fMax;
                            cVar4.matchConstraintDefaultWidth = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) cVar4).height = 0;
                            cVar4.matchConstraintPercentHeight = fMax;
                            cVar4.matchConstraintDefaultHeight = 2;
                            return;
                        }
                    }
                    if (obj instanceof j) {
                        j jVar3 = (j) obj;
                        if (i10 == 0) {
                            jVar3.f1141c = 0;
                            jVar3.f1144e0 = fMax;
                            jVar3.Y = 2;
                            return;
                        } else {
                            jVar3.d = 0;
                            jVar3.f1146f0 = fMax;
                            jVar3.Z = 2;
                            return;
                        }
                    }
                    if (obj instanceof h) {
                        h hVar3 = (h) obj;
                        if (i10 == 0) {
                            hVar3.b(23, 0);
                            hVar3.b(54, 2);
                        } else {
                            hVar3.b(21, 0);
                            hVar3.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void n(c cVar, String str) {
        float fAbs = Float.NaN;
        int i7 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i10 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i7 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i7 = 1;
                }
                i10 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i10);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i10, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f2 = Float.parseFloat(strSubstring3);
                        float f10 = Float.parseFloat(strSubstring4);
                        if (f2 > 0.0f && f10 > 0.0f) {
                            fAbs = i7 == 1 ? Math.abs(f10 / f2) : Math.abs(f2 / f10);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        cVar.dimensionRatio = str;
        cVar.dimensionRatioValue = fAbs;
        cVar.dimensionRatioSide = i7;
    }

    public static void o(i iVar, TypedArray typedArray) {
        char c5;
        int indexCount = typedArray.getIndexCount();
        h hVar = new h();
        hVar.f1119a = new int[10];
        hVar.f1120b = new int[10];
        hVar.f1121c = 0;
        hVar.d = new int[10];
        hVar.f1122e = new float[10];
        hVar.f1123f = 0;
        hVar.f1124g = new int[5];
        hVar.f1125h = new String[5];
        hVar.f1126i = 0;
        hVar.j = new int[4];
        hVar.f1127k = new boolean[4];
        hVar.f1128l = 0;
        iVar.f1135h = hVar;
        k kVar = iVar.d;
        kVar.f1177a = false;
        j jVar = iVar.f1132e;
        jVar.f1139b = false;
        l lVar = iVar.f1131c;
        lVar.f1188a = false;
        m mVar = iVar.f1133f;
        mVar.f1193a = false;
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArray.getIndex(i7);
            int i10 = f1207i.get(index);
            SparseIntArray sparseIntArray = f1206h;
            switch (i10) {
                case 2:
                    c5 = 5;
                    hVar.b(2, typedArray.getDimensionPixelSize(index, jVar.J));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    c5 = 5;
                    break;
                case 5:
                    c5 = 5;
                    hVar.c(5, typedArray.getString(index));
                    break;
                case 6:
                    hVar.b(6, typedArray.getDimensionPixelOffset(index, jVar.D));
                    c5 = 5;
                    break;
                case 7:
                    hVar.b(7, typedArray.getDimensionPixelOffset(index, jVar.E));
                    c5 = 5;
                    break;
                case 8:
                    hVar.b(8, typedArray.getDimensionPixelSize(index, jVar.K));
                    c5 = 5;
                    break;
                case 11:
                    hVar.b(11, typedArray.getDimensionPixelSize(index, jVar.Q));
                    c5 = 5;
                    break;
                case 12:
                    hVar.b(12, typedArray.getDimensionPixelSize(index, jVar.R));
                    c5 = 5;
                    break;
                case 13:
                    hVar.b(13, typedArray.getDimensionPixelSize(index, jVar.N));
                    c5 = 5;
                    break;
                case 14:
                    hVar.b(14, typedArray.getDimensionPixelSize(index, jVar.P));
                    c5 = 5;
                    break;
                case 15:
                    hVar.b(15, typedArray.getDimensionPixelSize(index, jVar.S));
                    c5 = 5;
                    break;
                case 16:
                    hVar.b(16, typedArray.getDimensionPixelSize(index, jVar.O));
                    c5 = 5;
                    break;
                case 17:
                    hVar.b(17, typedArray.getDimensionPixelOffset(index, jVar.f1143e));
                    c5 = 5;
                    break;
                case 18:
                    hVar.b(18, typedArray.getDimensionPixelOffset(index, jVar.f1145f));
                    c5 = 5;
                    break;
                case 19:
                    hVar.a(typedArray.getFloat(index, jVar.f1147g), 19);
                    c5 = 5;
                    break;
                case 20:
                    hVar.a(typedArray.getFloat(index, jVar.f1173x), 20);
                    c5 = 5;
                    break;
                case 21:
                    hVar.b(21, typedArray.getLayoutDimension(index, jVar.d));
                    c5 = 5;
                    break;
                case 22:
                    hVar.b(22, f1205g[typedArray.getInt(index, lVar.f1189b)]);
                    c5 = 5;
                    break;
                case 23:
                    hVar.b(23, typedArray.getLayoutDimension(index, jVar.f1141c));
                    c5 = 5;
                    break;
                case 24:
                    hVar.b(24, typedArray.getDimensionPixelSize(index, jVar.G));
                    c5 = 5;
                    break;
                case 27:
                    hVar.b(27, typedArray.getInt(index, jVar.F));
                    c5 = 5;
                    break;
                case 28:
                    hVar.b(28, typedArray.getDimensionPixelSize(index, jVar.H));
                    c5 = 5;
                    break;
                case 31:
                    hVar.b(31, typedArray.getDimensionPixelSize(index, jVar.L));
                    c5 = 5;
                    break;
                case 34:
                    hVar.b(34, typedArray.getDimensionPixelSize(index, jVar.I));
                    c5 = 5;
                    break;
                case 37:
                    hVar.a(typedArray.getFloat(index, jVar.f1174y), 37);
                    c5 = 5;
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, iVar.f1129a);
                    iVar.f1129a = resourceId;
                    hVar.b(38, resourceId);
                    c5 = 5;
                    break;
                case 39:
                    hVar.a(typedArray.getFloat(index, jVar.V), 39);
                    c5 = 5;
                    break;
                case 40:
                    hVar.a(typedArray.getFloat(index, jVar.U), 40);
                    c5 = 5;
                    break;
                case 41:
                    hVar.b(41, typedArray.getInt(index, jVar.W));
                    c5 = 5;
                    break;
                case 42:
                    hVar.b(42, typedArray.getInt(index, jVar.X));
                    c5 = 5;
                    break;
                case 43:
                    hVar.a(typedArray.getFloat(index, lVar.d), 43);
                    c5 = 5;
                    break;
                case 44:
                    hVar.d(44, true);
                    hVar.a(typedArray.getDimension(index, mVar.f1204n), 44);
                    c5 = 5;
                    break;
                case 45:
                    hVar.a(typedArray.getFloat(index, mVar.f1195c), 45);
                    c5 = 5;
                    break;
                case 46:
                    hVar.a(typedArray.getFloat(index, mVar.d), 46);
                    c5 = 5;
                    break;
                case 47:
                    hVar.a(typedArray.getFloat(index, mVar.f1196e), 47);
                    c5 = 5;
                    break;
                case 48:
                    hVar.a(typedArray.getFloat(index, mVar.f1197f), 48);
                    c5 = 5;
                    break;
                case 49:
                    hVar.a(typedArray.getDimension(index, mVar.f1198g), 49);
                    c5 = 5;
                    break;
                case 50:
                    hVar.a(typedArray.getDimension(index, mVar.f1199h), 50);
                    c5 = 5;
                    break;
                case 51:
                    hVar.a(typedArray.getDimension(index, mVar.j), 51);
                    c5 = 5;
                    break;
                case 52:
                    hVar.a(typedArray.getDimension(index, mVar.f1201k), 52);
                    c5 = 5;
                    break;
                case 53:
                    hVar.a(typedArray.getDimension(index, mVar.f1202l), 53);
                    c5 = 5;
                    break;
                case 54:
                    hVar.b(54, typedArray.getInt(index, jVar.Y));
                    c5 = 5;
                    break;
                case 55:
                    hVar.b(55, typedArray.getInt(index, jVar.Z));
                    c5 = 5;
                    break;
                case 56:
                    hVar.b(56, typedArray.getDimensionPixelSize(index, jVar.f1138a0));
                    c5 = 5;
                    break;
                case 57:
                    hVar.b(57, typedArray.getDimensionPixelSize(index, jVar.f1140b0));
                    c5 = 5;
                    break;
                case 58:
                    hVar.b(58, typedArray.getDimensionPixelSize(index, jVar.f1142c0));
                    c5 = 5;
                    break;
                case 59:
                    hVar.b(59, typedArray.getDimensionPixelSize(index, jVar.d0));
                    c5 = 5;
                    break;
                case 60:
                    hVar.a(typedArray.getFloat(index, mVar.f1194b), 60);
                    c5 = 5;
                    break;
                case 62:
                    hVar.b(62, typedArray.getDimensionPixelSize(index, jVar.B));
                    c5 = 5;
                    break;
                case 63:
                    hVar.a(typedArray.getFloat(index, jVar.C), 63);
                    c5 = 5;
                    break;
                case 64:
                    hVar.b(64, l(typedArray, index, kVar.f1178b));
                    c5 = 5;
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        hVar.c(65, typedArray.getString(index));
                    } else {
                        hVar.c(65, o.e.d[typedArray.getInteger(index, 0)]);
                    }
                    c5 = 5;
                    break;
                case 66:
                    hVar.b(66, typedArray.getInt(index, 0));
                    c5 = 5;
                    break;
                case 67:
                    hVar.a(typedArray.getFloat(index, kVar.f1183h), 67);
                    c5 = 5;
                    break;
                case 68:
                    hVar.a(typedArray.getFloat(index, lVar.f1191e), 68);
                    c5 = 5;
                    break;
                case 69:
                    hVar.a(typedArray.getFloat(index, 1.0f), 69);
                    c5 = 5;
                    break;
                case 70:
                    hVar.a(typedArray.getFloat(index, 1.0f), 70);
                    c5 = 5;
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    c5 = 5;
                    break;
                case 72:
                    hVar.b(72, typedArray.getInt(index, jVar.f1148g0));
                    c5 = 5;
                    break;
                case 73:
                    hVar.b(73, typedArray.getDimensionPixelSize(index, jVar.f1150h0));
                    c5 = 5;
                    break;
                case 74:
                    hVar.c(74, typedArray.getString(index));
                    c5 = 5;
                    break;
                case 75:
                    hVar.d(75, typedArray.getBoolean(index, jVar.f1163o0));
                    c5 = 5;
                    break;
                case 76:
                    hVar.b(76, typedArray.getInt(index, kVar.f1180e));
                    c5 = 5;
                    break;
                case 77:
                    hVar.c(77, typedArray.getString(index));
                    c5 = 5;
                    break;
                case 78:
                    hVar.b(78, typedArray.getInt(index, lVar.f1190c));
                    c5 = 5;
                    break;
                case 79:
                    hVar.a(typedArray.getFloat(index, kVar.f1182g), 79);
                    c5 = 5;
                    break;
                case 80:
                    hVar.d(80, typedArray.getBoolean(index, jVar.f1159m0));
                    c5 = 5;
                    break;
                case 81:
                    hVar.d(81, typedArray.getBoolean(index, jVar.f1161n0));
                    c5 = 5;
                    break;
                case 82:
                    hVar.b(82, typedArray.getInteger(index, kVar.f1179c));
                    c5 = 5;
                    break;
                case 83:
                    hVar.b(83, l(typedArray, index, mVar.f1200i));
                    c5 = 5;
                    break;
                case 84:
                    hVar.b(84, typedArray.getInteger(index, kVar.j));
                    c5 = 5;
                    break;
                case 85:
                    hVar.a(typedArray.getFloat(index, kVar.f1184i), 85);
                    c5 = 5;
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        int resourceId2 = typedArray.getResourceId(index, -1);
                        kVar.f1187m = resourceId2;
                        hVar.b(89, resourceId2);
                        if (kVar.f1187m != -1) {
                            kVar.f1186l = -2;
                            hVar.b(88, -2);
                        }
                    } else if (i11 == 3) {
                        String string = typedArray.getString(index);
                        kVar.f1185k = string;
                        hVar.c(90, string);
                        if (kVar.f1185k.indexOf("/") > 0) {
                            int resourceId3 = typedArray.getResourceId(index, -1);
                            kVar.f1187m = resourceId3;
                            hVar.b(89, resourceId3);
                            kVar.f1186l = -2;
                            hVar.b(88, -2);
                        } else {
                            kVar.f1186l = -1;
                            hVar.b(88, -1);
                        }
                    } else {
                        int integer = typedArray.getInteger(index, kVar.f1187m);
                        kVar.f1186l = integer;
                        hVar.b(88, integer);
                    }
                    c5 = 5;
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    c5 = 5;
                    break;
                case 93:
                    hVar.b(93, typedArray.getDimensionPixelSize(index, jVar.M));
                    c5 = 5;
                    break;
                case 94:
                    hVar.b(94, typedArray.getDimensionPixelSize(index, jVar.T));
                    c5 = 5;
                    break;
                case 95:
                    m(hVar, typedArray, index, 0);
                    c5 = 5;
                    break;
                case 96:
                    m(hVar, typedArray, index, 1);
                    c5 = 5;
                    break;
                case 97:
                    hVar.b(97, typedArray.getInt(index, jVar.f1165p0));
                    c5 = 5;
                    break;
                case 98:
                    if (MotionLayout.f963p0) {
                        int resourceId4 = typedArray.getResourceId(index, iVar.f1129a);
                        iVar.f1129a = resourceId4;
                        if (resourceId4 == -1) {
                            iVar.f1130b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        iVar.f1130b = typedArray.getString(index);
                    } else {
                        iVar.f1129a = typedArray.getResourceId(index, iVar.f1129a);
                    }
                    c5 = 5;
                    break;
                case 99:
                    hVar.d(99, typedArray.getBoolean(index, jVar.f1149h));
                    c5 = 5;
                    break;
            }
        }
    }

    public final void a(MotionLayout motionLayout) {
        i iVar;
        int childCount = motionLayout.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = motionLayout.getChildAt(i7);
            int id = childAt.getId();
            HashMap map = this.f1212f;
            if (!map.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + pa.d.k(childAt));
            } else {
                if (this.f1211e && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (map.containsKey(Integer.valueOf(id)) && (iVar = (i) map.get(Integer.valueOf(id))) != null) {
                    a.e(childAt, iVar.f1134g);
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
        HashMap map = this.f1212f;
        HashSet<Integer> hashSet = new HashSet(map.keySet());
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = constraintLayout.getChildAt(i7);
            int id = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + pa.d.k(childAt));
            } else {
                if (this.f1211e && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (map.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        i iVar = (i) map.get(Integer.valueOf(id));
                        if (iVar != null) {
                            if (childAt instanceof Barrier) {
                                j jVar = iVar.f1132e;
                                jVar.f1152i0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(jVar.f1148g0);
                                barrier.setMargin(jVar.f1150h0);
                                barrier.setAllowsGoneWidget(jVar.f1163o0);
                                int[] iArr = jVar.f1153j0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = jVar.f1155k0;
                                    if (str != null) {
                                        int[] iArrF = f(barrier, str);
                                        jVar.f1153j0 = iArrF;
                                        barrier.setReferencedIds(iArrF);
                                    }
                                }
                            }
                            c cVar = (c) childAt.getLayoutParams();
                            cVar.validate();
                            iVar.a(cVar);
                            a.e(childAt, iVar.f1134g);
                            childAt.setLayoutParams(cVar);
                            l lVar = iVar.f1131c;
                            if (lVar.f1190c == 0) {
                                childAt.setVisibility(lVar.f1189b);
                            }
                            childAt.setAlpha(lVar.d);
                            m mVar = iVar.f1133f;
                            childAt.setRotation(mVar.f1194b);
                            childAt.setRotationX(mVar.f1195c);
                            childAt.setRotationY(mVar.d);
                            childAt.setScaleX(mVar.f1196e);
                            childAt.setScaleY(mVar.f1197f);
                            if (mVar.f1200i != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(mVar.f1200i);
                                if (viewFindViewById != null) {
                                    float bottom = (viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f;
                                    float right = (viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left = right - childAt.getLeft();
                                        float top = bottom - childAt.getTop();
                                        childAt.setPivotX(left);
                                        childAt.setPivotY(top);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(mVar.f1198g)) {
                                    childAt.setPivotX(mVar.f1198g);
                                }
                                if (!Float.isNaN(mVar.f1199h)) {
                                    childAt.setPivotY(mVar.f1199h);
                                }
                            }
                            childAt.setTranslationX(mVar.j);
                            childAt.setTranslationY(mVar.f1201k);
                            childAt.setTranslationZ(mVar.f1202l);
                            if (mVar.f1203m) {
                                childAt.setElevation(mVar.f1204n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            i iVar2 = (i) map.get(num);
            if (iVar2 != null) {
                j jVar2 = iVar2.f1132e;
                if (jVar2.f1152i0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = jVar2.f1153j0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = jVar2.f1155k0;
                        if (str2 != null) {
                            int[] iArrF2 = f(barrier2, str2);
                            jVar2.f1153j0 = iArrF2;
                            barrier2.setReferencedIds(iArrF2);
                        }
                    }
                    barrier2.setType(jVar2.f1148g0);
                    barrier2.setMargin(jVar2.f1150h0);
                    c cVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.q();
                    iVar2.a(cVarGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, cVarGenerateDefaultLayoutParams);
                }
                if (jVar2.f1137a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    c cVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    iVar2.a(cVarGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, cVarGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt2 = constraintLayout.getChildAt(i10);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).g(constraintLayout);
            }
        }
    }

    public final void e(ConstraintLayout constraintLayout) {
        n nVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map = nVar.f1212f;
        map.clear();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = constraintLayout.getChildAt(i7);
            c cVar = (c) childAt.getLayoutParams();
            int id = childAt.getId();
            if (nVar.f1211e && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new i());
            }
            i iVar = (i) map.get(Integer.valueOf(id));
            if (iVar != null) {
                HashMap map2 = nVar.d;
                HashMap map3 = new HashMap();
                Class<?> cls = childAt.getClass();
                for (String str : map2.keySet()) {
                    a aVar = (a) map2.get(str);
                    try {
                        if (str.equals("BackgroundColor")) {
                            map3.put(str, new a(aVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        } else {
                            map3.put(str, new a(aVar, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e10) {
                        e10.printStackTrace();
                    } catch (NoSuchMethodException e11) {
                        e11.printStackTrace();
                    } catch (InvocationTargetException e12) {
                        e12.printStackTrace();
                    }
                }
                iVar.f1134g = map3;
                iVar.c(id, cVar);
                int visibility = childAt.getVisibility();
                l lVar = iVar.f1131c;
                lVar.f1189b = visibility;
                lVar.d = childAt.getAlpha();
                float rotation = childAt.getRotation();
                m mVar = iVar.f1133f;
                mVar.f1194b = rotation;
                mVar.f1195c = childAt.getRotationX();
                mVar.d = childAt.getRotationY();
                mVar.f1196e = childAt.getScaleX();
                mVar.f1197f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    mVar.f1198g = pivotX;
                    mVar.f1199h = pivotY;
                }
                mVar.j = childAt.getTranslationX();
                mVar.f1201k = childAt.getTranslationY();
                mVar.f1202l = childAt.getTranslationZ();
                if (mVar.f1203m) {
                    mVar.f1204n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    boolean allowsGoneWidget = barrier.getAllowsGoneWidget();
                    j jVar = iVar.f1132e;
                    jVar.f1163o0 = allowsGoneWidget;
                    jVar.f1153j0 = barrier.getReferencedIds();
                    jVar.f1148g0 = barrier.getType();
                    jVar.f1150h0 = barrier.getMargin();
                }
            }
            i7++;
            nVar = this;
        }
    }

    public final i h(int i7) {
        HashMap map = this.f1212f;
        if (!map.containsKey(Integer.valueOf(i7))) {
            map.put(Integer.valueOf(i7), new i());
        }
        return (i) map.get(Integer.valueOf(i7));
    }

    public final i i(int i7) {
        HashMap map = this.f1212f;
        if (map.containsKey(Integer.valueOf(i7))) {
            return (i) map.get(Integer.valueOf(i7));
        }
        return null;
    }

    public final void j(Context context, int i7) {
        XmlResourceParser xml = context.getResources().getXml(i7);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    i iVarG = g(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        iVarG.f1132e.f1137a = true;
                    }
                    this.f1212f.put(Integer.valueOf(iVarG.f1129a), iVarG);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void k(Context context, XmlResourceParser xmlResourceParser) {
        try {
            int eventType = xmlResourceParser.getEventType();
            i iVarG = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType == 2) {
                    switch (xmlResourceParser.getName()) {
                        case "Constraint":
                            iVarG = g(context, Xml.asAttributeSet(xmlResourceParser), false);
                            break;
                        case "ConstraintOverride":
                            iVarG = g(context, Xml.asAttributeSet(xmlResourceParser), true);
                            break;
                        case "Guideline":
                            iVarG = g(context, Xml.asAttributeSet(xmlResourceParser), false);
                            j jVar = iVarG.f1132e;
                            jVar.f1137a = true;
                            jVar.f1139b = true;
                            break;
                        case "Barrier":
                            iVarG = g(context, Xml.asAttributeSet(xmlResourceParser), false);
                            iVarG.f1132e.f1152i0 = 1;
                            break;
                        case "PropertySet":
                            if (iVarG == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            iVarG.f1131c.a(context, Xml.asAttributeSet(xmlResourceParser));
                            break;
                            break;
                        case "Transform":
                            if (iVarG == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            iVarG.f1133f.b(context, Xml.asAttributeSet(xmlResourceParser));
                            break;
                            break;
                        case "Layout":
                            if (iVarG == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            iVarG.f1132e.b(context, Xml.asAttributeSet(xmlResourceParser));
                            break;
                            break;
                        case "Motion":
                            if (iVarG == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            iVarG.d.b(context, Xml.asAttributeSet(xmlResourceParser));
                            break;
                            break;
                        case "CustomAttribute":
                        case "CustomMethod":
                            if (iVarG == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                            }
                            a.d(context, xmlResourceParser, iVarG.f1134g);
                            break;
                            break;
                    }
                } else if (eventType == 3) {
                    String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (lowerCase.equals("guideline")) {
                            }
                            break;
                        case -190376483:
                            if (lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (lowerCase.equals("constraintset")) {
                            }
                            break;
                    }
                    if (r4 == 0) {
                        return;
                    }
                    if (r4 == 1 || r4 == 2 || r4 == 3) {
                        this.f1212f.put(Integer.valueOf(iVarG.f1129a), iVarG);
                        iVarG = null;
                    }
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
