package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final SparseIntArray f1255k0;
    public int A;
    public int B;
    public int C;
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
    public float P;
    public float Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1256a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f1257a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1258b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f1259b0;
    public int c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1260c0;
    public int d;
    public int d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1261e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int[] f1262e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1263f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public String f1264f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1265g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public String f1266g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1267h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f1268h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1269i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f1270i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1271j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f1272j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1273k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1274l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1275m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1276n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1277o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1278p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1279q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1280r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1281s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1282t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f1283u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f1284v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f1285w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1286y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f1287z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1255k0 = sparseIntArray;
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
        sparseIntArray.append(R$styleable.Layout_layout_constraintLeft_creator, 76);
        sparseIntArray.append(R$styleable.Layout_layout_constraintTop_creator, 76);
        sparseIntArray.append(R$styleable.Layout_layout_constraintRight_creator, 76);
        sparseIntArray.append(R$styleable.Layout_layout_constraintBottom_creator, 76);
        sparseIntArray.append(R$styleable.Layout_layout_constraintBaseline_creator, 76);
        sparseIntArray.append(R$styleable.Layout_android_layout_marginLeft, 23);
        sparseIntArray.append(R$styleable.Layout_android_layout_marginRight, 27);
        sparseIntArray.append(R$styleable.Layout_android_layout_marginStart, 30);
        sparseIntArray.append(R$styleable.Layout_android_layout_marginEnd, 8);
        sparseIntArray.append(R$styleable.Layout_android_layout_marginTop, 33);
        sparseIntArray.append(R$styleable.Layout_android_layout_marginBottom, 2);
        sparseIntArray.append(R$styleable.Layout_android_layout_width, 22);
        sparseIntArray.append(R$styleable.Layout_android_layout_height, 21);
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

    public final void a(k kVar) {
        this.f1256a = kVar.f1256a;
        this.c = kVar.c;
        this.f1258b = kVar.f1258b;
        this.d = kVar.d;
        this.f1261e = kVar.f1261e;
        this.f1263f = kVar.f1263f;
        this.f1265g = kVar.f1265g;
        this.f1267h = kVar.f1267h;
        this.f1269i = kVar.f1269i;
        this.f1271j = kVar.f1271j;
        this.f1273k = kVar.f1273k;
        this.f1274l = kVar.f1274l;
        this.f1275m = kVar.f1275m;
        this.f1276n = kVar.f1276n;
        this.f1277o = kVar.f1277o;
        this.f1278p = kVar.f1278p;
        this.f1279q = kVar.f1279q;
        this.f1280r = kVar.f1280r;
        this.f1281s = kVar.f1281s;
        this.f1282t = kVar.f1282t;
        this.f1283u = kVar.f1283u;
        this.f1284v = kVar.f1284v;
        this.f1285w = kVar.f1285w;
        this.x = kVar.x;
        this.f1286y = kVar.f1286y;
        this.f1287z = kVar.f1287z;
        this.A = kVar.A;
        this.B = kVar.B;
        this.C = kVar.C;
        this.D = kVar.D;
        this.E = kVar.E;
        this.F = kVar.F;
        this.G = kVar.G;
        this.H = kVar.H;
        this.I = kVar.I;
        this.J = kVar.J;
        this.K = kVar.K;
        this.L = kVar.L;
        this.M = kVar.M;
        this.N = kVar.N;
        this.O = kVar.O;
        this.P = kVar.P;
        this.Q = kVar.Q;
        this.R = kVar.R;
        this.S = kVar.S;
        this.T = kVar.T;
        this.U = kVar.U;
        this.V = kVar.V;
        this.W = kVar.W;
        this.X = kVar.X;
        this.Y = kVar.Y;
        this.Z = kVar.Z;
        this.f1257a0 = kVar.f1257a0;
        this.f1259b0 = kVar.f1259b0;
        this.f1260c0 = kVar.f1260c0;
        this.d0 = kVar.d0;
        this.f1266g0 = kVar.f1266g0;
        int[] iArr = kVar.f1262e0;
        if (iArr != null) {
            this.f1262e0 = Arrays.copyOf(iArr, iArr.length);
        } else {
            this.f1262e0 = null;
        }
        this.f1264f0 = kVar.f1264f0;
        this.f1268h0 = kVar.f1268h0;
        this.f1270i0 = kVar.f1270i0;
        this.f1272j0 = kVar.f1272j0;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Layout);
        this.f1258b = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            SparseIntArray sparseIntArray = f1255k0;
            int i10 = sparseIntArray.get(index);
            if (i10 == 80) {
                this.f1268h0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1268h0);
            } else if (i10 != 81) {
                switch (i10) {
                    case 1:
                        this.f1278p = o.k(typedArrayObtainStyledAttributes, index, this.f1278p);
                        break;
                    case 2:
                        this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.G);
                        break;
                    case 3:
                        this.f1277o = o.k(typedArrayObtainStyledAttributes, index, this.f1277o);
                        break;
                    case 4:
                        this.f1276n = o.k(typedArrayObtainStyledAttributes, index, this.f1276n);
                        break;
                    case 5:
                        this.f1285w = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.A);
                        break;
                    case 7:
                        this.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.B);
                        break;
                    case 8:
                        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 9:
                        this.f1282t = o.k(typedArrayObtainStyledAttributes, index, this.f1282t);
                        break;
                    case 10:
                        this.f1281s = o.k(typedArrayObtainStyledAttributes, index, this.f1281s);
                        break;
                    case 11:
                        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 12:
                        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                        break;
                    case 13:
                        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 14:
                        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        break;
                    case 15:
                        this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 16:
                        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 17:
                        this.f1261e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1261e);
                        break;
                    case 18:
                        this.f1263f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1263f);
                        break;
                    case 19:
                        this.f1265g = typedArrayObtainStyledAttributes.getFloat(index, this.f1265g);
                        break;
                    case 20:
                        this.f1283u = typedArrayObtainStyledAttributes.getFloat(index, this.f1283u);
                        break;
                    case 21:
                        this.d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.d);
                        break;
                    case 22:
                        this.c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.c);
                        break;
                    case 23:
                        this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                        break;
                    case 24:
                        this.f1267h = o.k(typedArrayObtainStyledAttributes, index, this.f1267h);
                        break;
                    case 25:
                        this.f1269i = o.k(typedArrayObtainStyledAttributes, index, this.f1269i);
                        break;
                    case 26:
                        this.C = typedArrayObtainStyledAttributes.getInt(index, this.C);
                        break;
                    case 27:
                        this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.E);
                        break;
                    case 28:
                        this.f1271j = o.k(typedArrayObtainStyledAttributes, index, this.f1271j);
                        break;
                    case 29:
                        this.f1273k = o.k(typedArrayObtainStyledAttributes, index, this.f1273k);
                        break;
                    case 30:
                        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 31:
                        this.f1279q = o.k(typedArrayObtainStyledAttributes, index, this.f1279q);
                        break;
                    case 32:
                        this.f1280r = o.k(typedArrayObtainStyledAttributes, index, this.f1280r);
                        break;
                    case 33:
                        this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.F);
                        break;
                    case 34:
                        this.f1275m = o.k(typedArrayObtainStyledAttributes, index, this.f1275m);
                        break;
                    case 35:
                        this.f1274l = o.k(typedArrayObtainStyledAttributes, index, this.f1274l);
                        break;
                    case 36:
                        this.f1284v = typedArrayObtainStyledAttributes.getFloat(index, this.f1284v);
                        break;
                    case 37:
                        this.Q = typedArrayObtainStyledAttributes.getFloat(index, this.Q);
                        break;
                    case 38:
                        this.P = typedArrayObtainStyledAttributes.getFloat(index, this.P);
                        break;
                    case 39:
                        this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                        break;
                    case 40:
                        this.S = typedArrayObtainStyledAttributes.getInt(index, this.S);
                        break;
                    default:
                        switch (i10) {
                            case 54:
                                this.T = typedArrayObtainStyledAttributes.getInt(index, this.T);
                                break;
                            case 55:
                                this.U = typedArrayObtainStyledAttributes.getInt(index, this.U);
                                break;
                            case 56:
                                this.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.V);
                                break;
                            case 57:
                                this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.W);
                                break;
                            case 58:
                                this.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.X);
                                break;
                            case 59:
                                this.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Y);
                                break;
                            default:
                                switch (i10) {
                                    case 61:
                                        this.x = o.k(typedArrayObtainStyledAttributes, index, this.x);
                                        break;
                                    case 62:
                                        this.f1286y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1286y);
                                        break;
                                    case 63:
                                        this.f1287z = typedArrayObtainStyledAttributes.getFloat(index, this.f1287z);
                                        break;
                                    default:
                                        switch (i10) {
                                            case 69:
                                                this.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                break;
                                            case 70:
                                                this.f1257a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                break;
                                            case 71:
                                                Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                break;
                                            case 72:
                                                this.f1259b0 = typedArrayObtainStyledAttributes.getInt(index, this.f1259b0);
                                                break;
                                            case 73:
                                                this.f1260c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1260c0);
                                                break;
                                            case 74:
                                                this.f1264f0 = typedArrayObtainStyledAttributes.getString(index);
                                                break;
                                            case 75:
                                                this.f1272j0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1272j0);
                                                break;
                                            case 76:
                                                Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                                break;
                                            case 77:
                                                this.f1266g0 = typedArrayObtainStyledAttributes.getString(index);
                                                break;
                                            default:
                                                Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                this.f1270i0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1270i0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
