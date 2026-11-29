package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final SparseIntArray f1136q0;
    public int A;
    public int B;
    public float C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public float U;
    public float V;
    public int W;
    public int X;
    public int Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1137a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f1138a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1139b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f1140b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1141c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1142c0;
    public int d;
    public int d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1143e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f1144e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1145f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f1146f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1147g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f1148g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1149h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f1150h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1151i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f1152i0;
    public int j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int[] f1153j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1154k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public String f1155k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1156l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public String f1157l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1158m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f1159m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1160n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f1161n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1162o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f1163o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1164p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f1165p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1166q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1167r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1168s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1169t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1170u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1171v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1172w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f1173x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f1174y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f1175z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1136q0 = sparseIntArray;
        sparseIntArray.append(R$styleable.Layout_layout_constraintLeft_toLeftOf, 24);
        sparseIntArray.append(R$styleable.Layout_layout_constraintLeft_toRightOf, 25);
        sparseIntArray.append(R$styleable.Layout_layout_constraintRight_toLeftOf, 28);
        sparseIntArray.append(R$styleable.Layout_layout_constraintRight_toRightOf, 29);
        sparseIntArray.append(R$styleable.Layout_layout_constraintTop_toTopOf, 35);
        sparseIntArray.append(R$styleable.Layout_layout_constraintTop_toBottomOf, 34);
        sparseIntArray.append(R$styleable.Layout_layout_constraintBottom_toTopOf, 4);
        sparseIntArray.append(R$styleable.Layout_layout_constraintBottom_toBottomOf, 3);
        sparseIntArray.append(R$styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
        sparseIntArray.append(R$styleable.Layout_layout_editor_absoluteX, 6);
        sparseIntArray.append(R$styleable.Layout_layout_editor_absoluteY, 7);
        sparseIntArray.append(R$styleable.Layout_layout_constraintGuide_begin, 17);
        sparseIntArray.append(R$styleable.Layout_layout_constraintGuide_end, 18);
        sparseIntArray.append(R$styleable.Layout_layout_constraintGuide_percent, 19);
        sparseIntArray.append(R$styleable.Layout_guidelineUseRtl, 90);
        sparseIntArray.append(R$styleable.Layout_android_orientation, 26);
        sparseIntArray.append(R$styleable.Layout_layout_constraintStart_toEndOf, 31);
        sparseIntArray.append(R$styleable.Layout_layout_constraintStart_toStartOf, 32);
        sparseIntArray.append(R$styleable.Layout_layout_constraintEnd_toStartOf, 10);
        sparseIntArray.append(R$styleable.Layout_layout_constraintEnd_toEndOf, 9);
        sparseIntArray.append(R$styleable.Layout_layout_goneMarginLeft, 13);
        sparseIntArray.append(R$styleable.Layout_layout_goneMarginTop, 16);
        sparseIntArray.append(R$styleable.Layout_layout_goneMarginRight, 14);
        sparseIntArray.append(R$styleable.Layout_layout_goneMarginBottom, 11);
        sparseIntArray.append(R$styleable.Layout_layout_goneMarginStart, 15);
        sparseIntArray.append(R$styleable.Layout_layout_goneMarginEnd, 12);
        sparseIntArray.append(R$styleable.Layout_layout_constraintVertical_weight, 38);
        sparseIntArray.append(R$styleable.Layout_layout_constraintHorizontal_weight, 37);
        sparseIntArray.append(R$styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
        sparseIntArray.append(R$styleable.Layout_layout_constraintVertical_chainStyle, 40);
        sparseIntArray.append(R$styleable.Layout_layout_constraintHorizontal_bias, 20);
        sparseIntArray.append(R$styleable.Layout_layout_constraintVertical_bias, 36);
        sparseIntArray.append(R$styleable.Layout_layout_constraintDimensionRatio, 5);
        sparseIntArray.append(R$styleable.Layout_layout_constraintLeft_creator, 91);
        sparseIntArray.append(R$styleable.Layout_layout_constraintTop_creator, 91);
        sparseIntArray.append(R$styleable.Layout_layout_constraintRight_creator, 91);
        sparseIntArray.append(R$styleable.Layout_layout_constraintBottom_creator, 91);
        sparseIntArray.append(R$styleable.Layout_layout_constraintBaseline_creator, 91);
        sparseIntArray.append(R$styleable.Layout_android_layout_marginLeft, 23);
        sparseIntArray.append(R$styleable.Layout_android_layout_marginRight, 27);
        sparseIntArray.append(R$styleable.Layout_android_layout_marginStart, 30);
        sparseIntArray.append(R$styleable.Layout_android_layout_marginEnd, 8);
        sparseIntArray.append(R$styleable.Layout_android_layout_marginTop, 33);
        sparseIntArray.append(R$styleable.Layout_android_layout_marginBottom, 2);
        sparseIntArray.append(R$styleable.Layout_android_layout_width, 22);
        sparseIntArray.append(R$styleable.Layout_android_layout_height, 21);
        sparseIntArray.append(R$styleable.Layout_layout_constraintWidth, 41);
        sparseIntArray.append(R$styleable.Layout_layout_constraintHeight, 42);
        sparseIntArray.append(R$styleable.Layout_layout_constrainedWidth, 41);
        sparseIntArray.append(R$styleable.Layout_layout_constrainedHeight, 42);
        sparseIntArray.append(R$styleable.Layout_layout_wrapBehaviorInParent, 76);
        sparseIntArray.append(R$styleable.Layout_layout_constraintCircle, 61);
        sparseIntArray.append(R$styleable.Layout_layout_constraintCircleRadius, 62);
        sparseIntArray.append(R$styleable.Layout_layout_constraintCircleAngle, 63);
        sparseIntArray.append(R$styleable.Layout_layout_constraintWidth_percent, 69);
        sparseIntArray.append(R$styleable.Layout_layout_constraintHeight_percent, 70);
        sparseIntArray.append(R$styleable.Layout_chainUseRtl, 71);
        sparseIntArray.append(R$styleable.Layout_barrierDirection, 72);
        sparseIntArray.append(R$styleable.Layout_barrierMargin, 73);
        sparseIntArray.append(R$styleable.Layout_constraint_referenced_ids, 74);
        sparseIntArray.append(R$styleable.Layout_barrierAllowsGoneWidgets, 75);
    }

    public final void a(j jVar) {
        this.f1137a = jVar.f1137a;
        this.f1141c = jVar.f1141c;
        this.f1139b = jVar.f1139b;
        this.d = jVar.d;
        this.f1143e = jVar.f1143e;
        this.f1145f = jVar.f1145f;
        this.f1147g = jVar.f1147g;
        this.f1149h = jVar.f1149h;
        this.f1151i = jVar.f1151i;
        this.j = jVar.j;
        this.f1154k = jVar.f1154k;
        this.f1156l = jVar.f1156l;
        this.f1158m = jVar.f1158m;
        this.f1160n = jVar.f1160n;
        this.f1162o = jVar.f1162o;
        this.f1164p = jVar.f1164p;
        this.f1166q = jVar.f1166q;
        this.f1167r = jVar.f1167r;
        this.f1168s = jVar.f1168s;
        this.f1169t = jVar.f1169t;
        this.f1170u = jVar.f1170u;
        this.f1171v = jVar.f1171v;
        this.f1172w = jVar.f1172w;
        this.f1173x = jVar.f1173x;
        this.f1174y = jVar.f1174y;
        this.f1175z = jVar.f1175z;
        this.A = jVar.A;
        this.B = jVar.B;
        this.C = jVar.C;
        this.D = jVar.D;
        this.E = jVar.E;
        this.F = jVar.F;
        this.G = jVar.G;
        this.H = jVar.H;
        this.I = jVar.I;
        this.J = jVar.J;
        this.K = jVar.K;
        this.L = jVar.L;
        this.M = jVar.M;
        this.N = jVar.N;
        this.O = jVar.O;
        this.P = jVar.P;
        this.Q = jVar.Q;
        this.R = jVar.R;
        this.S = jVar.S;
        this.T = jVar.T;
        this.U = jVar.U;
        this.V = jVar.V;
        this.W = jVar.W;
        this.X = jVar.X;
        this.Y = jVar.Y;
        this.Z = jVar.Z;
        this.f1138a0 = jVar.f1138a0;
        this.f1140b0 = jVar.f1140b0;
        this.f1142c0 = jVar.f1142c0;
        this.d0 = jVar.d0;
        this.f1144e0 = jVar.f1144e0;
        this.f1146f0 = jVar.f1146f0;
        this.f1148g0 = jVar.f1148g0;
        this.f1150h0 = jVar.f1150h0;
        this.f1152i0 = jVar.f1152i0;
        this.f1157l0 = jVar.f1157l0;
        int[] iArr = jVar.f1153j0;
        if (iArr == null || jVar.f1155k0 != null) {
            this.f1153j0 = null;
        } else {
            this.f1153j0 = Arrays.copyOf(iArr, iArr.length);
        }
        this.f1155k0 = jVar.f1155k0;
        this.f1159m0 = jVar.f1159m0;
        this.f1161n0 = jVar.f1161n0;
        this.f1163o0 = jVar.f1163o0;
        this.f1165p0 = jVar.f1165p0;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Layout);
        this.f1139b = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            SparseIntArray sparseIntArray = f1136q0;
            int i10 = sparseIntArray.get(index);
            switch (i10) {
                case 1:
                    this.f1166q = n.l(typedArrayObtainStyledAttributes, index, this.f1166q);
                    break;
                case 2:
                    this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                    break;
                case 3:
                    this.f1164p = n.l(typedArrayObtainStyledAttributes, index, this.f1164p);
                    break;
                case 4:
                    this.f1162o = n.l(typedArrayObtainStyledAttributes, index, this.f1162o);
                    break;
                case 5:
                    this.f1175z = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 6:
                    this.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.D);
                    break;
                case 7:
                    this.E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                    break;
                case 8:
                    this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                    break;
                case 9:
                    this.f1172w = n.l(typedArrayObtainStyledAttributes, index, this.f1172w);
                    break;
                case 10:
                    this.f1171v = n.l(typedArrayObtainStyledAttributes, index, this.f1171v);
                    break;
                case 11:
                    this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                    break;
                case 12:
                    this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                    break;
                case 13:
                    this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                    break;
                case 14:
                    this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.P);
                    break;
                case 15:
                    this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                    break;
                case 16:
                    this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                    break;
                case 17:
                    this.f1143e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1143e);
                    break;
                case 18:
                    this.f1145f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1145f);
                    break;
                case 19:
                    this.f1147g = typedArrayObtainStyledAttributes.getFloat(index, this.f1147g);
                    break;
                case 20:
                    this.f1173x = typedArrayObtainStyledAttributes.getFloat(index, this.f1173x);
                    break;
                case 21:
                    this.d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.d);
                    break;
                case 22:
                    this.f1141c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1141c);
                    break;
                case 23:
                    this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.G);
                    break;
                case 24:
                    this.f1151i = n.l(typedArrayObtainStyledAttributes, index, this.f1151i);
                    break;
                case 25:
                    this.j = n.l(typedArrayObtainStyledAttributes, index, this.j);
                    break;
                case 26:
                    this.F = typedArrayObtainStyledAttributes.getInt(index, this.F);
                    break;
                case 27:
                    this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                    break;
                case 28:
                    this.f1154k = n.l(typedArrayObtainStyledAttributes, index, this.f1154k);
                    break;
                case 29:
                    this.f1156l = n.l(typedArrayObtainStyledAttributes, index, this.f1156l);
                    break;
                case 30:
                    this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                    break;
                case 31:
                    this.f1169t = n.l(typedArrayObtainStyledAttributes, index, this.f1169t);
                    break;
                case 32:
                    this.f1170u = n.l(typedArrayObtainStyledAttributes, index, this.f1170u);
                    break;
                case 33:
                    this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                    break;
                case 34:
                    this.f1160n = n.l(typedArrayObtainStyledAttributes, index, this.f1160n);
                    break;
                case 35:
                    this.f1158m = n.l(typedArrayObtainStyledAttributes, index, this.f1158m);
                    break;
                case 36:
                    this.f1174y = typedArrayObtainStyledAttributes.getFloat(index, this.f1174y);
                    break;
                case 37:
                    this.V = typedArrayObtainStyledAttributes.getFloat(index, this.V);
                    break;
                case 38:
                    this.U = typedArrayObtainStyledAttributes.getFloat(index, this.U);
                    break;
                case 39:
                    this.W = typedArrayObtainStyledAttributes.getInt(index, this.W);
                    break;
                case 40:
                    this.X = typedArrayObtainStyledAttributes.getInt(index, this.X);
                    break;
                case 41:
                    n.m(this, typedArrayObtainStyledAttributes, index, 0);
                    break;
                case 42:
                    n.m(this, typedArrayObtainStyledAttributes, index, 1);
                    break;
                default:
                    switch (i10) {
                        case 61:
                            this.A = n.l(typedArrayObtainStyledAttributes, index, this.A);
                            break;
                        case 62:
                            this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.B);
                            break;
                        case 63:
                            this.C = typedArrayObtainStyledAttributes.getFloat(index, this.C);
                            break;
                        default:
                            switch (i10) {
                                case 69:
                                    this.f1144e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                    break;
                                case 70:
                                    this.f1146f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                    break;
                                case 71:
                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                    break;
                                case 72:
                                    this.f1148g0 = typedArrayObtainStyledAttributes.getInt(index, this.f1148g0);
                                    break;
                                case 73:
                                    this.f1150h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1150h0);
                                    break;
                                case 74:
                                    this.f1155k0 = typedArrayObtainStyledAttributes.getString(index);
                                    break;
                                case 75:
                                    this.f1163o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1163o0);
                                    break;
                                case 76:
                                    this.f1165p0 = typedArrayObtainStyledAttributes.getInt(index, this.f1165p0);
                                    break;
                                case 77:
                                    this.f1167r = n.l(typedArrayObtainStyledAttributes, index, this.f1167r);
                                    break;
                                case 78:
                                    this.f1168s = n.l(typedArrayObtainStyledAttributes, index, this.f1168s);
                                    break;
                                case 79:
                                    this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                                    break;
                                case 80:
                                    this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                                    break;
                                case 81:
                                    this.Y = typedArrayObtainStyledAttributes.getInt(index, this.Y);
                                    break;
                                case 82:
                                    this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                                    break;
                                case 83:
                                    this.f1140b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1140b0);
                                    break;
                                case 84:
                                    this.f1138a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1138a0);
                                    break;
                                case 85:
                                    this.d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.d0);
                                    break;
                                case 86:
                                    this.f1142c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1142c0);
                                    break;
                                case 87:
                                    this.f1159m0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1159m0);
                                    break;
                                case 88:
                                    this.f1161n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1161n0);
                                    break;
                                case 89:
                                    this.f1157l0 = typedArrayObtainStyledAttributes.getString(index);
                                    break;
                                case 90:
                                    this.f1149h = typedArrayObtainStyledAttributes.getBoolean(index, this.f1149h);
                                    break;
                                case 91:
                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                    break;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
