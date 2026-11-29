package androidx.constraintlayout.widget;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f1119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f1120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1121c;
    public int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f1122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f1124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f1125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1126i;
    public int[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f1127k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1128l;

    public final void a(float f2, int i7) {
        int i10 = this.f1123f;
        int[] iArr = this.d;
        if (i10 >= iArr.length) {
            this.d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f1122e;
            this.f1122e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.d;
        int i11 = this.f1123f;
        iArr2[i11] = i7;
        float[] fArr2 = this.f1122e;
        this.f1123f = i11 + 1;
        fArr2[i11] = f2;
    }

    public final void b(int i7, int i10) {
        int i11 = this.f1121c;
        int[] iArr = this.f1119a;
        if (i11 >= iArr.length) {
            this.f1119a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f1120b;
            this.f1120b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f1119a;
        int i12 = this.f1121c;
        iArr3[i12] = i7;
        int[] iArr4 = this.f1120b;
        this.f1121c = i12 + 1;
        iArr4[i12] = i10;
    }

    public final void c(int i7, String str) {
        int i10 = this.f1126i;
        int[] iArr = this.f1124g;
        if (i10 >= iArr.length) {
            this.f1124g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f1125h;
            this.f1125h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f1124g;
        int i11 = this.f1126i;
        iArr2[i11] = i7;
        String[] strArr2 = this.f1125h;
        this.f1126i = i11 + 1;
        strArr2[i11] = str;
    }

    public final void d(int i7, boolean z10) {
        int i10 = this.f1128l;
        int[] iArr = this.j;
        if (i10 >= iArr.length) {
            this.j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f1127k;
            this.f1127k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.j;
        int i11 = this.f1128l;
        iArr2[i11] = i7;
        boolean[] zArr2 = this.f1127k;
        this.f1128l = i11 + 1;
        zArr2[i11] = z10;
    }

    public final void e(i iVar) {
        for (int i7 = 0; i7 < this.f1121c; i7++) {
            int i10 = this.f1119a[i7];
            int i11 = this.f1120b[i7];
            if (i10 == 6) {
                iVar.f1132e.D = i11;
            } else if (i10 == 7) {
                iVar.f1132e.E = i11;
            } else if (i10 == 8) {
                iVar.f1132e.K = i11;
            } else if (i10 == 27) {
                iVar.f1132e.F = i11;
            } else if (i10 == 28) {
                iVar.f1132e.H = i11;
            } else if (i10 == 41) {
                iVar.f1132e.W = i11;
            } else if (i10 == 42) {
                iVar.f1132e.X = i11;
            } else if (i10 == 61) {
                iVar.f1132e.A = i11;
            } else if (i10 == 62) {
                iVar.f1132e.B = i11;
            } else if (i10 == 72) {
                iVar.f1132e.f1148g0 = i11;
            } else if (i10 == 73) {
                iVar.f1132e.f1150h0 = i11;
            } else if (i10 == 2) {
                iVar.f1132e.J = i11;
            } else if (i10 == 31) {
                iVar.f1132e.L = i11;
            } else if (i10 == 34) {
                iVar.f1132e.I = i11;
            } else if (i10 == 38) {
                iVar.f1129a = i11;
            } else if (i10 == 64) {
                iVar.d.f1178b = i11;
            } else if (i10 == 66) {
                iVar.d.f1181f = i11;
            } else if (i10 == 76) {
                iVar.d.f1180e = i11;
            } else if (i10 == 78) {
                iVar.f1131c.f1190c = i11;
            } else if (i10 == 97) {
                iVar.f1132e.f1165p0 = i11;
            } else if (i10 == 93) {
                iVar.f1132e.M = i11;
            } else if (i10 != 94) {
                switch (i10) {
                    case 11:
                        iVar.f1132e.Q = i11;
                        break;
                    case 12:
                        iVar.f1132e.R = i11;
                        break;
                    case 13:
                        iVar.f1132e.N = i11;
                        break;
                    case 14:
                        iVar.f1132e.P = i11;
                        break;
                    case 15:
                        iVar.f1132e.S = i11;
                        break;
                    case 16:
                        iVar.f1132e.O = i11;
                        break;
                    case 17:
                        iVar.f1132e.f1143e = i11;
                        break;
                    case 18:
                        iVar.f1132e.f1145f = i11;
                        break;
                    default:
                        switch (i10) {
                            case 21:
                                iVar.f1132e.d = i11;
                                break;
                            case 22:
                                iVar.f1131c.f1189b = i11;
                                break;
                            case 23:
                                iVar.f1132e.f1141c = i11;
                                break;
                            case 24:
                                iVar.f1132e.G = i11;
                                break;
                            default:
                                switch (i10) {
                                    case 54:
                                        iVar.f1132e.Y = i11;
                                        break;
                                    case 55:
                                        iVar.f1132e.Z = i11;
                                        break;
                                    case 56:
                                        iVar.f1132e.f1138a0 = i11;
                                        break;
                                    case 57:
                                        iVar.f1132e.f1140b0 = i11;
                                        break;
                                    case 58:
                                        iVar.f1132e.f1142c0 = i11;
                                        break;
                                    case 59:
                                        iVar.f1132e.d0 = i11;
                                        break;
                                    default:
                                        switch (i10) {
                                            case 82:
                                                iVar.d.f1179c = i11;
                                                break;
                                            case 83:
                                                iVar.f1133f.f1200i = i11;
                                                break;
                                            case 84:
                                                iVar.d.j = i11;
                                                break;
                                            default:
                                                switch (i10) {
                                                    case 87:
                                                        break;
                                                    case 88:
                                                        iVar.d.f1186l = i11;
                                                        break;
                                                    case 89:
                                                        iVar.d.f1187m = i11;
                                                        break;
                                                    default:
                                                        Log.w("ConstraintSet", "Unknown attribute 0x");
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                iVar.f1132e.T = i11;
            }
        }
        for (int i12 = 0; i12 < this.f1123f; i12++) {
            int i13 = this.d[i12];
            float f2 = this.f1122e[i12];
            if (i13 == 19) {
                iVar.f1132e.f1147g = f2;
            } else if (i13 == 20) {
                iVar.f1132e.f1173x = f2;
            } else if (i13 == 37) {
                iVar.f1132e.f1174y = f2;
            } else if (i13 == 60) {
                iVar.f1133f.f1194b = f2;
            } else if (i13 == 63) {
                iVar.f1132e.C = f2;
            } else if (i13 == 79) {
                iVar.d.f1182g = f2;
            } else if (i13 == 85) {
                iVar.d.f1184i = f2;
            } else if (i13 != 87) {
                if (i13 == 39) {
                    iVar.f1132e.V = f2;
                } else if (i13 != 40) {
                    switch (i13) {
                        case 43:
                            iVar.f1131c.d = f2;
                            break;
                        case 44:
                            m mVar = iVar.f1133f;
                            mVar.f1204n = f2;
                            mVar.f1203m = true;
                            break;
                        case 45:
                            iVar.f1133f.f1195c = f2;
                            break;
                        case 46:
                            iVar.f1133f.d = f2;
                            break;
                        case 47:
                            iVar.f1133f.f1196e = f2;
                            break;
                        case 48:
                            iVar.f1133f.f1197f = f2;
                            break;
                        case 49:
                            iVar.f1133f.f1198g = f2;
                            break;
                        case 50:
                            iVar.f1133f.f1199h = f2;
                            break;
                        case 51:
                            iVar.f1133f.j = f2;
                            break;
                        case 52:
                            iVar.f1133f.f1201k = f2;
                            break;
                        case 53:
                            iVar.f1133f.f1202l = f2;
                            break;
                        default:
                            switch (i13) {
                                case 67:
                                    iVar.d.f1183h = f2;
                                    break;
                                case 68:
                                    iVar.f1131c.f1191e = f2;
                                    break;
                                case 69:
                                    iVar.f1132e.f1144e0 = f2;
                                    break;
                                case 70:
                                    iVar.f1132e.f1146f0 = f2;
                                    break;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x");
                                    break;
                            }
                            break;
                    }
                } else {
                    iVar.f1132e.U = f2;
                }
            }
        }
        for (int i14 = 0; i14 < this.f1126i; i14++) {
            int i15 = this.f1124g[i14];
            String str = this.f1125h[i14];
            if (i15 == 5) {
                iVar.f1132e.f1175z = str;
            } else if (i15 == 65) {
                iVar.d.d = str;
            } else if (i15 == 74) {
                j jVar = iVar.f1132e;
                jVar.f1155k0 = str;
                jVar.f1153j0 = null;
            } else if (i15 == 77) {
                iVar.f1132e.f1157l0 = str;
            } else if (i15 != 87) {
                if (i15 != 90) {
                    Log.w("ConstraintSet", "Unknown attribute 0x");
                } else {
                    iVar.d.f1185k = str;
                }
            }
        }
        for (int i16 = 0; i16 < this.f1128l; i16++) {
            int i17 = this.j[i16];
            boolean z10 = this.f1127k[i16];
            if (i17 == 44) {
                iVar.f1133f.f1203m = z10;
            } else if (i17 == 75) {
                iVar.f1132e.f1163o0 = z10;
            } else if (i17 != 87) {
                if (i17 == 80) {
                    iVar.f1132e.f1159m0 = z10;
                } else if (i17 != 81) {
                    Log.w("ConstraintSet", "Unknown attribute 0x");
                } else {
                    iVar.f1132e.f1161n0 = z10;
                }
            }
        }
    }
}
