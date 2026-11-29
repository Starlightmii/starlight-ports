package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.solver.widgets.analyzer.b;
import androidx.constraintlayout.widget.R$styleable;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.j;
import androidx.constraintlayout.widget.p;
import java.util.ArrayList;
import java.util.Arrays;
import n.d;
import n.f;
import n.g;
import n.h;
import n.i;
import n.k;
import n.l;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i f921j;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public final void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f921j = new i();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == R$styleable.ConstraintLayout_Layout_android_orientation) {
                    this.f921j.L0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_padding) {
                    i iVar = this.f921j;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    iVar.f11747i0 = dimensionPixelSize;
                    iVar.f11748j0 = dimensionPixelSize;
                    iVar.f11749k0 = dimensionPixelSize;
                    iVar.f11750l0 = dimensionPixelSize;
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingStart) {
                    i iVar2 = this.f921j;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    iVar2.f11749k0 = dimensionPixelSize2;
                    iVar2.m0 = dimensionPixelSize2;
                    iVar2.f11751n0 = dimensionPixelSize2;
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingEnd) {
                    this.f921j.f11750l0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingLeft) {
                    this.f921j.m0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingTop) {
                    this.f921j.f11747i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingRight) {
                    this.f921j.f11751n0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingBottom) {
                    this.f921j.f11748j0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_wrapMode) {
                    this.f921j.J0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.f921j.t0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.f921j.f11755u0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.f921j.v0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.f921j.f11756x0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.f921j.w0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.f921j.y0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.f921j.f11757z0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.f921j.B0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.f921j.D0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.f921j.C0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.f921j.E0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalBias) {
                    this.f921j.A0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.f921j.H0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.f921j.I0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.f921j.F0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalGap) {
                    this.f921j.G0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.f921j.K0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
        }
        this.d = this.f921j;
        l();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void h(j jVar, l lVar, p pVar, SparseArray sparseArray) {
        super.h(jVar, lVar, pVar, sparseArray);
        if (lVar instanceof i) {
            i iVar = (i) lVar;
            int i9 = pVar.orientation;
            if (i9 != -1) {
                iVar.L0 = i9;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void i(f fVar, boolean z10) {
        i iVar = this.f921j;
        int i9 = iVar.f11749k0;
        if (i9 > 0 || iVar.f11750l0 > 0) {
            if (z10) {
                iVar.m0 = iVar.f11750l0;
                iVar.f11751n0 = i9;
            } else {
                iVar.m0 = i9;
                iVar.f11751n0 = iVar.f11750l0;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0164  */
    /* JADX WARN: Code duplicated, block: B:107:0x016c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0174  */
    /* JADX WARN: Code duplicated, block: B:116:0x0180  */
    /* JADX WARN: Code duplicated, block: B:125:0x0193 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0195  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:146:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:148:0x01de  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:159:0x0201  */
    /* JADX WARN: Code duplicated, block: B:164:0x0215  */
    /* JADX WARN: Code duplicated, block: B:169:0x0233  */
    /* JADX WARN: Code duplicated, block: B:171:0x0239 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x023b  */
    /* JADX WARN: Code duplicated, block: B:177:0x024b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0251 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x0253  */
    /* JADX WARN: Code duplicated, block: B:185:0x0267  */
    /* JADX WARN: Code duplicated, block: B:189:0x0270  */
    /* JADX WARN: Code duplicated, block: B:190:0x0272  */
    /* JADX WARN: Code duplicated, block: B:195:0x028d A[PHI: r16 r19 r27
      0x028d: PHI (r16v9 int) = (r16v3 int), (r16v11 int) binds: [B:197:0x02a7, B:194:0x0281] A[DONT_GENERATE, DONT_INLINE]
      0x028d: PHI (r19v6 int) = (r19v1 int), (r19v7 int) binds: [B:197:0x02a7, B:194:0x0281] A[DONT_GENERATE, DONT_INLINE]
      0x028d: PHI (r27v4 int) = (r27v3 int), (r27v5 int) binds: [B:197:0x02a7, B:194:0x0281] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:196:0x029f  */
    /* JADX WARN: Code duplicated, block: B:199:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:201:0x02db  */
    /* JADX WARN: Code duplicated, block: B:203:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:205:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:222:0x0314  */
    /* JADX WARN: Code duplicated, block: B:224:0x0347  */
    /* JADX WARN: Code duplicated, block: B:226:0x0351  */
    /* JADX WARN: Code duplicated, block: B:230:0x036c  */
    /* JADX WARN: Code duplicated, block: B:232:0x0375  */
    /* JADX WARN: Code duplicated, block: B:234:0x0386  */
    /* JADX WARN: Code duplicated, block: B:251:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:253:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:255:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:263:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:268:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:270:0x0405  */
    /* JADX WARN: Code duplicated, block: B:271:0x040f  */
    /* JADX WARN: Code duplicated, block: B:275:0x042b  */
    /* JADX WARN: Code duplicated, block: B:277:0x0437  */
    /* JADX WARN: Code duplicated, block: B:279:0x043b  */
    /* JADX WARN: Code duplicated, block: B:280:0x044c  */
    /* JADX WARN: Code duplicated, block: B:283:0x047e  */
    /* JADX WARN: Code duplicated, block: B:285:0x0486  */
    /* JADX WARN: Code duplicated, block: B:287:0x048c  */
    /* JADX WARN: Code duplicated, block: B:288:0x049c  */
    /* JADX WARN: Code duplicated, block: B:291:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:295:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:298:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:300:0x0504  */
    /* JADX WARN: Code duplicated, block: B:301:0x051b  */
    /* JADX WARN: Code duplicated, block: B:304:0x055e A[LOOP:14: B:303:0x055c->B:304:0x055e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:308:0x0588  */
    /* JADX WARN: Code duplicated, block: B:309:0x058d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:310:0x058f  */
    /* JADX WARN: Code duplicated, block: B:312:0x0598 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:313:0x059a  */
    /* JADX WARN: Code duplicated, block: B:314:0x059c  */
    /* JADX WARN: Code duplicated, block: B:316:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:317:0x05a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:318:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:319:0x05ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:320:0x05af  */
    /* JADX WARN: Code duplicated, block: B:321:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:324:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:325:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:335:0x00d7 A[EDGE_INSN: B:335:0x00d7->B:63:0x00d7 BREAK  A[LOOP:1: B:57:0x00c3->B:62:0x00d3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x0151 A[EDGE_INSN: B:341:0x0151->B:96:0x0151 BREAK  A[LOOP:3: B:84:0x0133->B:95:0x014c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x0151 A[EDGE_INSN: B:342:0x0151->B:96:0x0151 BREAK  A[LOOP:3: B:84:0x0133->B:95:0x014c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x017a A[EDGE_INSN: B:361:0x017a->B:112:0x017a BREAK  A[LOOP:9: B:101:0x0160->B:111:0x0177], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00af  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:73:0x010c  */
    /* JADX WARN: Code duplicated, block: B:75:0x010f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0112  */
    /* JADX WARN: Code duplicated, block: B:79:0x0128  */
    /* JADX WARN: Code duplicated, block: B:81:0x012c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0130  */
    /* JADX WARN: Code duplicated, block: B:86:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0139  */
    /* JADX WARN: Code duplicated, block: B:91:0x0141  */
    /* JADX WARN: Code duplicated, block: B:94:0x0149  */
    /* JADX WARN: Code duplicated, block: B:97:0x0153  */
    /* JADX WARN: Code duplicated, block: B:98:0x0157  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.constraintlayout.widget.VirtualLayout
    public final void m(i iVar, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        f[] fVarArr;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        f[] fVarArr2;
        int i23;
        ArrayList arrayList;
        int i24;
        int[] iArr2;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        h hVar;
        int i34;
        char c;
        char c4;
        int i35;
        int i36;
        int i37;
        int iMin;
        int iMin2;
        boolean z10;
        int i38;
        int i39;
        int i40;
        h hVar2;
        int i41;
        int i42;
        int i43;
        int i44;
        f fVar;
        int i45;
        int iE;
        boolean z11;
        int i46;
        int i47;
        int i48;
        int size;
        int i49;
        int i50;
        int i51;
        int i52;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        boolean z12;
        d dVar;
        d dVar2;
        d dVar3;
        d dVar4;
        d dVar5;
        d dVar6;
        int i53;
        int i54;
        int i55;
        d dVar7;
        h hVar3;
        int iD;
        int iC;
        int i56;
        h hVar4;
        int i57;
        int i58;
        f fVar2;
        int i59;
        int iF;
        boolean z13;
        int i60;
        int i61;
        f fVar3;
        int i62;
        int i63;
        int i64;
        int iCeil;
        int iCeil2;
        int i65;
        int i66;
        int i67;
        f fVar4;
        int iE2;
        boolean z14;
        f[] fVarArr3;
        f[] fVarArr4;
        int i68;
        int i69;
        int iF2;
        int i70;
        int iE3;
        f fVar5;
        f fVar6;
        int i71;
        int i72;
        int i73;
        f fVar7;
        int i74;
        f fVar8;
        f fVar9;
        int i75;
        int i76;
        int i77;
        f fVar10;
        int iF3;
        int i78;
        f fVar11;
        int mode = View.MeasureSpec.getMode(i9);
        int size2 = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size3 = View.MeasureSpec.getSize(i10);
        if (iVar == null) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (iVar.f11765h0 <= 0) {
            i11 = iVar.m0;
            i12 = iVar.f11751n0;
            i13 = iVar.f11747i0;
            i14 = iVar.f11748j0;
            iArr = new int[2];
            i15 = (size2 - i11) - i12;
            i16 = iVar.L0;
            if (i16 == 1) {
                i15 = (size3 - i13) - i14;
            }
            if (i16 == 0) {
                if (iVar.t0 == -1) {
                    iVar.t0 = 0;
                }
                if (iVar.f11755u0 == -1) {
                    iVar.f11755u0 = 0;
                }
            } else {
                if (iVar.t0 == -1) {
                    iVar.t0 = 0;
                }
                if (iVar.f11755u0 == -1) {
                    iVar.f11755u0 = 0;
                }
            }
            fVarArr = iVar.f11764g0;
            i17 = 0;
            i18 = 0;
            while (true) {
                i19 = iVar.f11765h0;
                if (i17 < i19) {
                    break;
                }
                if (iVar.f11764g0[i17].X == 8) {
                    i18++;
                }
                i17++;
            }
            if (i18 > 0) {
                fVarArr = new f[i19 - i18];
                i78 = 0;
                i19 = 0;
                while (i78 < iVar.f11765h0) {
                    fVar11 = iVar.f11764g0[i78];
                    int i79 = i14;
                    int i80 = i13;
                    if (fVar11.X != 8) {
                        fVarArr[i19] = fVar11;
                        i19++;
                    }
                    i78++;
                    i14 = i79;
                    i13 = i80;
                }
            }
            i20 = i14;
            i21 = i13;
            i22 = i19;
            fVarArr2 = fVarArr;
            iVar.Q0 = fVarArr2;
            iVar.R0 = i22;
            i23 = iVar.J0;
            arrayList = iVar.M0;
            if (i23 != 0) {
                i24 = i15;
                iArr2 = iArr;
                i25 = i12;
                i26 = i11;
                i27 = mode;
                i28 = size2;
                i29 = mode2;
                i30 = size3;
                i31 = i20;
                i32 = i21;
                i33 = iVar.L0;
                if (i22 == 0) {
                    if (arrayList.size() == 0) {
                        hVar = new h(iVar, i33, iVar.f11718y, iVar.f11719z, iVar.A, iVar.B, i24);
                        arrayList.add(hVar);
                    } else {
                        hVar = (h) arrayList.get(0);
                        hVar.c = 0;
                        hVar.f11732b = null;
                        hVar.f11740l = 0;
                        hVar.f11741m = 0;
                        hVar.f11742n = 0;
                        hVar.f11743o = 0;
                        hVar.f11744p = 0;
                        hVar.f(i33, iVar.f11718y, iVar.f11719z, iVar.A, iVar.B, iVar.m0, iVar.f11747i0, iVar.f11751n0, iVar.f11748j0, i24);
                    }
                    for (i34 = 0; i34 < i22; i34++) {
                        hVar.a(fVarArr2[i34]);
                    }
                    c = 0;
                    iArr2[0] = hVar.d();
                    c4 = 1;
                    iArr2[1] = hVar.c();
                }
                i35 = iArr2[c] + i26 + i25;
                i36 = iArr2[c4] + i32 + i31;
                i37 = i27;
                if (i37 == 1073741824) {
                    iMin = i28;
                } else if (i37 == Integer.MIN_VALUE) {
                    iMin = Math.min(i35, i28);
                } else if (i37 == 0) {
                    iMin = i35;
                } else {
                    iMin = 0;
                }
                if (i29 == 1073741824) {
                    iMin2 = i30;
                } else if (i29 == -2147483648) {
                    iMin2 = Math.min(i36, i30);
                } else if (i29 == 0) {
                    iMin2 = i36;
                } else {
                    iMin2 = 0;
                }
                iVar.f11753p0 = iMin;
                iVar.f11754q0 = iMin2;
                iVar.z(iMin);
                iVar.w(iMin2);
                if (iVar.f11765h0 > 0) {
                    z10 = c4;
                } else {
                    z10 = 0;
                }
                iVar.f11752o0 = z10;
            } else if (i23 != 1) {
                i38 = i12;
                i39 = i11;
                i30 = size3;
                i40 = iVar.L0;
                if (i22 == 0) {
                    iArr2 = iArr;
                    i27 = mode;
                    i28 = size2;
                    i29 = mode2;
                    i25 = i38;
                    i31 = i20;
                    i32 = i21;
                    i26 = i39;
                } else {
                    arrayList.clear();
                    i41 = i15;
                    iArr2 = iArr;
                    i31 = i20;
                    i29 = mode2;
                    i32 = i21;
                    i25 = i38;
                    i26 = i39;
                    hVar2 = new h(iVar, i40, iVar.f11718y, iVar.f11719z, iVar.A, iVar.B, i41);
                    arrayList.add(hVar2);
                    if (i40 == 0) {
                        i42 = 0;
                        i57 = 0;
                        i58 = 0;
                        while (i58 < i22) {
                            fVar2 = fVarArr2[i58];
                            i59 = i41;
                            iF = iVar.F(fVar2, i59);
                            if (fVar2.J[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                i42++;
                            }
                            int i81 = i42;
                            z13 = (i57 != i59 || (iVar.F0 + i57) + iF > i59) && hVar2.f11732b != null;
                            if (!z13 && i58 > 0 && (i63 = iVar.K0) > 0 && i58 % i63 == 0) {
                                z13 = true;
                            }
                            if (z13) {
                                i41 = i59;
                                i61 = size2;
                                fVar3 = fVar2;
                                i60 = mode;
                                i62 = i58;
                                hVar2 = new h(iVar, i40, iVar.f11718y, iVar.f11719z, iVar.A, iVar.B, i41);
                                hVar2.f11742n = i62;
                                arrayList.add(hVar2);
                            } else {
                                i41 = i59;
                                i60 = mode;
                                i61 = size2;
                                fVar3 = fVar2;
                                i62 = i58;
                                if (i62 > 0) {
                                    i57 = iVar.F0 + iF + i57;
                                }
                                hVar2.a(fVar3);
                                i58 = i62 + 1;
                                i42 = i81;
                                size2 = i61;
                                mode = i60;
                            }
                            i57 = iF;
                            hVar2.a(fVar3);
                            i58 = i62 + 1;
                            i42 = i81;
                            size2 = i61;
                            mode = i60;
                        }
                        i27 = mode;
                        i28 = size2;
                    } else {
                        i27 = mode;
                        i28 = size2;
                        i42 = 0;
                        i43 = 0;
                        i44 = 0;
                        while (i44 < i22) {
                            fVar = fVarArr2[i44];
                            i45 = i41;
                            iE = iVar.E(fVar, i45);
                            if (fVar.J[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                i42++;
                            }
                            int i82 = i42;
                            z11 = (i43 != i45 || (iVar.G0 + i43) + iE > i45) && hVar2.f11732b != null;
                            if (!z11 && i44 > 0 && (i47 = iVar.K0) > 0 && i44 % i47 == 0) {
                                z11 = true;
                            }
                            if (z11) {
                                i46 = i45;
                                hVar2 = new h(iVar, i40, iVar.f11718y, iVar.f11719z, iVar.A, iVar.B, i45);
                                hVar2.f11742n = i44;
                                arrayList.add(hVar2);
                            } else {
                                i46 = i45;
                                if (i44 > 0) {
                                    i43 = iVar.G0 + iE + i43;
                                }
                                hVar2.a(fVar);
                                i44++;
                                i42 = i82;
                                i41 = i46;
                            }
                            i43 = iE;
                            hVar2.a(fVar);
                            i44++;
                            i42 = i82;
                            i41 = i46;
                        }
                    }
                    i48 = i41;
                    size = arrayList.size();
                    i49 = iVar.m0;
                    i50 = iVar.f11747i0;
                    i51 = iVar.f11751n0;
                    i52 = iVar.f11748j0;
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = iVar.J;
                    constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                    constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (i42 > 0 && z12) {
                        for (i56 = 0; i56 < size; i56++) {
                            hVar4 = (h) arrayList.get(i56);
                            if (i40 == 0) {
                                hVar4.e(i48 - hVar4.d());
                            } else {
                                hVar4.e(i48 - hVar4.c());
                            }
                        }
                    }
                    dVar = iVar.B;
                    dVar2 = iVar.A;
                    dVar3 = iVar.f11718y;
                    dVar4 = iVar.f11719z;
                    dVar5 = dVar;
                    dVar6 = dVar2;
                    i53 = 0;
                    i54 = 0;
                    i55 = 0;
                    while (i53 < size) {
                        dVar7 = dVar;
                        hVar3 = (h) arrayList.get(i53);
                        if (i40 == 0) {
                            if (i53 < size - 1) {
                                dVar5 = ((h) arrayList.get(i53 + 1)).f11732b.f11719z;
                                i52 = 0;
                            } else {
                                i52 = iVar.f11748j0;
                                dVar5 = dVar7;
                            }
                            d dVar8 = hVar3.f11732b.B;
                            hVar3.f(i40, dVar3, dVar4, dVar6, dVar5, i49, i50, i51, i52, i48);
                            int iMax = Math.max(i54, hVar3.d());
                            iC = hVar3.c() + i55;
                            if (i53 > 0) {
                                iC += iVar.G0;
                            }
                            i55 = iC;
                            i54 = iMax;
                            dVar4 = dVar8;
                            i50 = 0;
                        } else {
                            dVar2 = dVar2;
                            if (i53 < size - 1) {
                                dVar6 = ((h) arrayList.get(i53 + 1)).f11732b.f11718y;
                                i51 = 0;
                            } else {
                                i51 = iVar.f11751n0;
                                dVar6 = dVar2;
                            }
                            d dVar9 = hVar3.f11732b.A;
                            hVar3.f(i40, dVar3, dVar4, dVar6, dVar5, i49, i50, i51, i52, i48);
                            iD = hVar3.d() + i54;
                            int iMax2 = Math.max(i55, hVar3.c());
                            if (i53 > 0) {
                                iD += iVar.F0;
                            }
                            i55 = iMax2;
                            i54 = iD;
                            dVar3 = dVar9;
                            i49 = 0;
                        }
                        i53++;
                        dVar = dVar7;
                        dVar2 = dVar2;
                    }
                    iArr2[0] = i54;
                    iArr2[1] = i55;
                }
            } else if (i23 != 2) {
                iArr2 = iArr;
                i25 = i12;
                i26 = i11;
                i27 = mode;
                i28 = size2;
                i29 = mode2;
                i30 = size3;
                i31 = i20;
                i32 = i21;
            } else {
                i64 = iVar.L0;
                if (i64 == 0) {
                    i75 = iVar.K0;
                    if (i75 <= 0) {
                        i76 = 0;
                        i77 = 0;
                        iCeil2 = 0;
                        while (true) {
                            i38 = i12;
                            if (i76 >= i22) {
                                break;
                            }
                            if (i76 > 0) {
                                i77 += iVar.F0;
                            }
                            fVar10 = fVarArr2[i76];
                            if (fVar10 != null) {
                                iF3 = iVar.F(fVar10, i15) + i77;
                                if (iF3 > i15) {
                                    break;
                                }
                                iCeil2++;
                                i77 = iF3;
                            }
                            i76++;
                            i12 = i38;
                        }
                    } else {
                        i38 = i12;
                        iCeil2 = i75;
                    }
                    iCeil = 0;
                } else {
                    i38 = i12;
                    iCeil = iVar.K0;
                    if (iCeil <= 0) {
                        i66 = 0;
                        i67 = 0;
                        for (i65 = 0; i65 < i22; i65++) {
                            if (i65 > 0) {
                                i66 += iVar.G0;
                            }
                            fVar4 = fVarArr2[i65];
                            if (fVar4 != null) {
                                iE2 = iVar.E(fVar4, i15) + i66;
                                if (iE2 > i15) {
                                    break;
                                }
                                i67++;
                                i66 = iE2;
                            }
                        }
                        iCeil = i67;
                    }
                    iCeil2 = 0;
                }
                if (iVar.P0 == null) {
                    iVar.P0 = new int[2];
                }
                z14 = (iCeil != 0 && i64 == 1) || (iCeil2 == 0 && i64 == 0);
                while (!z14) {
                    if (i64 == 0) {
                        iCeil = (int) Math.ceil(i22 / iCeil2);
                    } else {
                        iCeil2 = (int) Math.ceil(i22 / iCeil);
                    }
                    fVarArr3 = iVar.O0;
                    if (fVarArr3 != null || fVarArr3.length < iCeil2) {
                        iVar.O0 = new f[iCeil2];
                    } else {
                        Arrays.fill(fVarArr3, (Object) null);
                    }
                    fVarArr4 = iVar.N0;
                    if (fVarArr4 != null || fVarArr4.length < iCeil) {
                        iVar.N0 = new f[iCeil];
                    } else {
                        Arrays.fill(fVarArr4, (Object) null);
                    }
                    for (i68 = 0; i68 < iCeil2; i68++) {
                        i71 = 0;
                        while (i71 < iCeil) {
                            i72 = (i71 * iCeil2) + i68;
                            boolean z15 = z14;
                            if (i64 == 1) {
                                i72 = (i68 * iCeil) + i71;
                            }
                            i73 = i72;
                            if (i73 >= fVarArr2.length && (fVar7 = fVarArr2[i73]) != null) {
                                int iF4 = iVar.F(fVar7, i15);
                                i74 = size3;
                                fVar8 = iVar.O0[i68];
                                if (fVar8 != null || fVar8.m() < iF4) {
                                    iVar.O0[i68] = fVar7;
                                }
                                int iE4 = iVar.E(fVar7, i15);
                                fVar9 = iVar.N0[i71];
                                if (fVar9 != null || fVar9.j() < iE4) {
                                    iVar.N0[i71] = fVar7;
                                }
                            } else {
                                i74 = size3;
                            }
                            i71++;
                            z14 = z15;
                            size3 = i74;
                        }
                    }
                    boolean z16 = z14;
                    int i83 = size3;
                    iF2 = 0;
                    for (i69 = 0; i69 < iCeil2; i69++) {
                        fVar6 = iVar.O0[i69];
                        if (fVar6 == null) {
                            if (i69 > 0) {
                                iF2 += iVar.F0;
                            }
                            iF2 = iVar.F(fVar6, i15) + iF2;
                        }
                    }
                    iE3 = 0;
                    for (i70 = 0; i70 < iCeil; i70++) {
                        fVar5 = iVar.N0[i70];
                        if (fVar5 == null) {
                            if (i70 > 0) {
                                iE3 += iVar.G0;
                            }
                            iE3 = iVar.E(fVar5, i15) + iE3;
                        }
                    }
                    iArr[0] = iF2;
                    iArr[1] = iE3;
                    if (i64 == 0) {
                        if (iF2 > i15 || iCeil2 <= 1) {
                            z14 = true;
                        } else {
                            iCeil2--;
                            z14 = z16;
                        }
                    } else if (iE3 > i15 || iCeil <= 1) {
                        z14 = true;
                    } else {
                        iCeil--;
                        z14 = z16;
                    }
                    i11 = i11;
                    size3 = i83;
                }
                i39 = i11;
                i30 = size3;
                int[] iArr3 = iVar.P0;
                iArr3[0] = iCeil2;
                iArr3[1] = iCeil;
                iArr2 = iArr;
                i27 = mode;
                i28 = size2;
                i29 = mode2;
                i25 = i38;
                i31 = i20;
                i32 = i21;
                i26 = i39;
            }
            c = 0;
            c4 = 1;
            i35 = iArr2[c] + i26 + i25;
            i36 = iArr2[c4] + i32 + i31;
            i37 = i27;
            if (i37 == 1073741824) {
                iMin = i28;
            } else if (i37 == Integer.MIN_VALUE) {
                iMin = Math.min(i35, i28);
            } else if (i37 == 0) {
                iMin = i35;
            } else {
                iMin = 0;
            }
            if (i29 == 1073741824) {
                iMin2 = i30;
            } else if (i29 == -2147483648) {
                iMin2 = Math.min(i36, i30);
            } else if (i29 == 0) {
                iMin2 = i36;
            } else {
                iMin2 = 0;
            }
            iVar.f11753p0 = iMin;
            iVar.f11754q0 = iMin2;
            iVar.z(iMin);
            iVar.w(iMin2);
            if (iVar.f11765h0 > 0) {
                z10 = c4;
            } else {
                z10 = 0;
            }
            iVar.f11752o0 = z10;
        } else {
            f fVar12 = iVar.K;
            androidx.constraintlayout.widget.f fVar13 = fVar12 != null ? ((g) fVar12).f11723j0 : null;
            if (fVar13 == null) {
                iVar.f11753p0 = 0;
                iVar.f11754q0 = 0;
                iVar.f11752o0 = false;
            } else {
                for (int i84 = 0; i84 < iVar.f11765h0; i84++) {
                    f fVar14 = iVar.f11764g0[i84];
                    if (fVar14 != null && !(fVar14 instanceof k)) {
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI = fVar14.i(0);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI2 = fVar14.i(1);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                        if (constraintWidget$DimensionBehaviourI != constraintWidget$DimensionBehaviour3 || fVar14.f11704j == 1 || constraintWidget$DimensionBehaviourI2 != constraintWidget$DimensionBehaviour3 || fVar14.f11705k == 1) {
                            if (constraintWidget$DimensionBehaviourI == constraintWidget$DimensionBehaviour3) {
                                constraintWidget$DimensionBehaviourI = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            }
                            if (constraintWidget$DimensionBehaviourI2 == constraintWidget$DimensionBehaviour3) {
                                constraintWidget$DimensionBehaviourI2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            }
                            b bVar = iVar.r0;
                            bVar.f1140a = constraintWidget$DimensionBehaviourI;
                            bVar.f1141b = constraintWidget$DimensionBehaviourI2;
                            bVar.c = fVar14.m();
                            bVar.d = fVar14.j();
                            fVar13.a(fVar14, bVar);
                            fVar14.z(bVar.f1142e);
                            fVar14.w(bVar.f1143f);
                            int i85 = bVar.f1144g;
                            fVar14.R = i85;
                            fVar14.f11717w = i85 > 0;
                        }
                    }
                }
                i11 = iVar.m0;
                i12 = iVar.f11751n0;
                i13 = iVar.f11747i0;
                i14 = iVar.f11748j0;
                iArr = new int[2];
                i15 = (size2 - i11) - i12;
                i16 = iVar.L0;
                if (i16 == 1) {
                    i15 = (size3 - i13) - i14;
                }
                if (i16 == 0) {
                    if (iVar.t0 == -1) {
                        iVar.t0 = 0;
                    }
                    if (iVar.f11755u0 == -1) {
                        iVar.f11755u0 = 0;
                    }
                } else {
                    if (iVar.t0 == -1) {
                        iVar.t0 = 0;
                    }
                    if (iVar.f11755u0 == -1) {
                        iVar.f11755u0 = 0;
                    }
                }
                fVarArr = iVar.f11764g0;
                i17 = 0;
                i18 = 0;
                while (true) {
                    i19 = iVar.f11765h0;
                    if (i17 < i19) {
                        break;
                        break;
                    } else {
                        if (iVar.f11764g0[i17].X == 8) {
                            i18++;
                        }
                        i17++;
                    }
                }
                if (i18 > 0) {
                    fVarArr = new f[i19 - i18];
                    i78 = 0;
                    i19 = 0;
                    while (i78 < iVar.f11765h0) {
                        fVar11 = iVar.f11764g0[i78];
                        int i710 = i14;
                        int i86 = i13;
                        if (fVar11.X != 8) {
                            fVarArr[i19] = fVar11;
                            i19++;
                        }
                        i78++;
                        i14 = i710;
                        i13 = i86;
                    }
                }
                i20 = i14;
                i21 = i13;
                i22 = i19;
                fVarArr2 = fVarArr;
                iVar.Q0 = fVarArr2;
                iVar.R0 = i22;
                i23 = iVar.J0;
                arrayList = iVar.M0;
                if (i23 != 0) {
                    i24 = i15;
                    iArr2 = iArr;
                    i25 = i12;
                    i26 = i11;
                    i27 = mode;
                    i28 = size2;
                    i29 = mode2;
                    i30 = size3;
                    i31 = i20;
                    i32 = i21;
                    i33 = iVar.L0;
                    if (i22 == 0) {
                        if (arrayList.size() == 0) {
                            hVar = new h(iVar, i33, iVar.f11718y, iVar.f11719z, iVar.A, iVar.B, i24);
                            arrayList.add(hVar);
                        } else {
                            hVar = (h) arrayList.get(0);
                            hVar.c = 0;
                            hVar.f11732b = null;
                            hVar.f11740l = 0;
                            hVar.f11741m = 0;
                            hVar.f11742n = 0;
                            hVar.f11743o = 0;
                            hVar.f11744p = 0;
                            hVar.f(i33, iVar.f11718y, iVar.f11719z, iVar.A, iVar.B, iVar.m0, iVar.f11747i0, iVar.f11751n0, iVar.f11748j0, i24);
                        }
                        while (i34 < i22) {
                            hVar.a(fVarArr2[i34]);
                        }
                        c = 0;
                        iArr2[0] = hVar.d();
                        c4 = 1;
                        iArr2[1] = hVar.c();
                    }
                    i35 = iArr2[c] + i26 + i25;
                    i36 = iArr2[c4] + i32 + i31;
                    i37 = i27;
                    if (i37 == 1073741824) {
                        iMin = i28;
                    } else if (i37 == Integer.MIN_VALUE) {
                        iMin = Math.min(i35, i28);
                    } else if (i37 == 0) {
                        iMin = i35;
                    } else {
                        iMin = 0;
                    }
                    if (i29 == 1073741824) {
                        iMin2 = i30;
                    } else if (i29 == -2147483648) {
                        iMin2 = Math.min(i36, i30);
                    } else if (i29 == 0) {
                        iMin2 = i36;
                    } else {
                        iMin2 = 0;
                    }
                    iVar.f11753p0 = iMin;
                    iVar.f11754q0 = iMin2;
                    iVar.z(iMin);
                    iVar.w(iMin2);
                    if (iVar.f11765h0 > 0) {
                        z10 = c4;
                    } else {
                        z10 = 0;
                    }
                    iVar.f11752o0 = z10;
                } else if (i23 != 1) {
                    i38 = i12;
                    i39 = i11;
                    i30 = size3;
                    i40 = iVar.L0;
                    if (i22 == 0) {
                        iArr2 = iArr;
                        i27 = mode;
                        i28 = size2;
                        i29 = mode2;
                        i25 = i38;
                        i31 = i20;
                        i32 = i21;
                        i26 = i39;
                    } else {
                        arrayList.clear();
                        i41 = i15;
                        iArr2 = iArr;
                        i31 = i20;
                        i29 = mode2;
                        i32 = i21;
                        i25 = i38;
                        i26 = i39;
                        hVar2 = new h(iVar, i40, iVar.f11718y, iVar.f11719z, iVar.A, iVar.B, i41);
                        arrayList.add(hVar2);
                        if (i40 == 0) {
                            i42 = 0;
                            i57 = 0;
                            i58 = 0;
                            while (i58 < i22) {
                                fVar2 = fVarArr2[i58];
                                i59 = i41;
                                iF = iVar.F(fVar2, i59);
                                if (fVar2.J[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                    i42++;
                                }
                                int i87 = i42;
                                if (i57 != i59) {
                                }
                                if (!z13) {
                                    z13 = true;
                                }
                                if (z13) {
                                    i41 = i59;
                                    i61 = size2;
                                    fVar3 = fVar2;
                                    i60 = mode;
                                    i62 = i58;
                                    hVar2 = new h(iVar, i40, iVar.f11718y, iVar.f11719z, iVar.A, iVar.B, i41);
                                    hVar2.f11742n = i62;
                                    arrayList.add(hVar2);
                                } else {
                                    i41 = i59;
                                    i60 = mode;
                                    i61 = size2;
                                    fVar3 = fVar2;
                                    i62 = i58;
                                    if (i62 > 0) {
                                        i57 = iVar.F0 + iF + i57;
                                    }
                                    hVar2.a(fVar3);
                                    i58 = i62 + 1;
                                    i42 = i87;
                                    size2 = i61;
                                    mode = i60;
                                }
                                i57 = iF;
                                hVar2.a(fVar3);
                                i58 = i62 + 1;
                                i42 = i87;
                                size2 = i61;
                                mode = i60;
                            }
                            i27 = mode;
                            i28 = size2;
                        } else {
                            i27 = mode;
                            i28 = size2;
                            i42 = 0;
                            i43 = 0;
                            i44 = 0;
                            while (i44 < i22) {
                                fVar = fVarArr2[i44];
                                i45 = i41;
                                iE = iVar.E(fVar, i45);
                                if (fVar.J[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                    i42++;
                                }
                                int i88 = i42;
                                if (i43 != i45) {
                                }
                                if (!z11) {
                                    z11 = true;
                                }
                                if (z11) {
                                    i46 = i45;
                                    hVar2 = new h(iVar, i40, iVar.f11718y, iVar.f11719z, iVar.A, iVar.B, i45);
                                    hVar2.f11742n = i44;
                                    arrayList.add(hVar2);
                                } else {
                                    i46 = i45;
                                    if (i44 > 0) {
                                        i43 = iVar.G0 + iE + i43;
                                    }
                                    hVar2.a(fVar);
                                    i44++;
                                    i42 = i88;
                                    i41 = i46;
                                }
                                i43 = iE;
                                hVar2.a(fVar);
                                i44++;
                                i42 = i88;
                                i41 = i46;
                            }
                        }
                        i48 = i41;
                        size = arrayList.size();
                        i49 = iVar.m0;
                        i50 = iVar.f11747i0;
                        i51 = iVar.f11751n0;
                        i52 = iVar.f11748j0;
                        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = iVar.J;
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr2[0];
                        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        if (i42 > 0) {
                            while (i56 < size) {
                                hVar4 = (h) arrayList.get(i56);
                                if (i40 == 0) {
                                    hVar4.e(i48 - hVar4.d());
                                } else {
                                    hVar4.e(i48 - hVar4.c());
                                }
                            }
                        }
                        dVar = iVar.B;
                        dVar2 = iVar.A;
                        dVar3 = iVar.f11718y;
                        dVar4 = iVar.f11719z;
                        dVar5 = dVar;
                        dVar6 = dVar2;
                        i53 = 0;
                        i54 = 0;
                        i55 = 0;
                        while (i53 < size) {
                            dVar7 = dVar;
                            hVar3 = (h) arrayList.get(i53);
                            if (i40 == 0) {
                                if (i53 < size - 1) {
                                    dVar5 = ((h) arrayList.get(i53 + 1)).f11732b.f11719z;
                                    i52 = 0;
                                } else {
                                    i52 = iVar.f11748j0;
                                    dVar5 = dVar7;
                                }
                                d dVar10 = hVar3.f11732b.B;
                                hVar3.f(i40, dVar3, dVar4, dVar6, dVar5, i49, i50, i51, i52, i48);
                                int iMax3 = Math.max(i54, hVar3.d());
                                iC = hVar3.c() + i55;
                                if (i53 > 0) {
                                    iC += iVar.G0;
                                }
                                i55 = iC;
                                i54 = iMax3;
                                dVar4 = dVar10;
                                i50 = 0;
                            } else {
                                dVar2 = dVar2;
                                if (i53 < size - 1) {
                                    dVar6 = ((h) arrayList.get(i53 + 1)).f11732b.f11718y;
                                    i51 = 0;
                                } else {
                                    i51 = iVar.f11751n0;
                                    dVar6 = dVar2;
                                }
                                d dVar11 = hVar3.f11732b.A;
                                hVar3.f(i40, dVar3, dVar4, dVar6, dVar5, i49, i50, i51, i52, i48);
                                iD = hVar3.d() + i54;
                                int iMax4 = Math.max(i55, hVar3.c());
                                if (i53 > 0) {
                                    iD += iVar.F0;
                                }
                                i55 = iMax4;
                                i54 = iD;
                                dVar3 = dVar11;
                                i49 = 0;
                            }
                            i53++;
                            dVar = dVar7;
                            dVar2 = dVar2;
                        }
                        iArr2[0] = i54;
                        iArr2[1] = i55;
                    }
                } else if (i23 != 2) {
                    iArr2 = iArr;
                    i25 = i12;
                    i26 = i11;
                    i27 = mode;
                    i28 = size2;
                    i29 = mode2;
                    i30 = size3;
                    i31 = i20;
                    i32 = i21;
                } else {
                    i64 = iVar.L0;
                    if (i64 == 0) {
                        i75 = iVar.K0;
                        if (i75 <= 0) {
                            i76 = 0;
                            i77 = 0;
                            iCeil2 = 0;
                            while (true) {
                                i38 = i12;
                                if (i76 >= i22) {
                                    break;
                                    break;
                                }
                                if (i76 > 0) {
                                    i77 += iVar.F0;
                                }
                                fVar10 = fVarArr2[i76];
                                if (fVar10 != null) {
                                    iF3 = iVar.F(fVar10, i15) + i77;
                                    if (iF3 > i15) {
                                        break;
                                        break;
                                    } else {
                                        iCeil2++;
                                        i77 = iF3;
                                    }
                                }
                                i76++;
                                i12 = i38;
                            }
                        } else {
                            i38 = i12;
                            iCeil2 = i75;
                        }
                        iCeil = 0;
                    } else {
                        i38 = i12;
                        iCeil = iVar.K0;
                        if (iCeil <= 0) {
                            i66 = 0;
                            i67 = 0;
                            while (i65 < i22) {
                                if (i65 > 0) {
                                    i66 += iVar.G0;
                                }
                                fVar4 = fVarArr2[i65];
                                if (fVar4 != null) {
                                    iE2 = iVar.E(fVar4, i15) + i66;
                                    if (iE2 > i15) {
                                        break;
                                        break;
                                    } else {
                                        i67++;
                                        i66 = iE2;
                                    }
                                }
                            }
                            iCeil = i67;
                        }
                        iCeil2 = 0;
                    }
                    if (iVar.P0 == null) {
                        iVar.P0 = new int[2];
                    }
                    if (iCeil != 0) {
                    }
                    while (!z14) {
                        if (i64 == 0) {
                            iCeil = (int) Math.ceil(i22 / iCeil2);
                        } else {
                            iCeil2 = (int) Math.ceil(i22 / iCeil);
                        }
                        fVarArr3 = iVar.O0;
                        if (fVarArr3 != null) {
                            iVar.O0 = new f[iCeil2];
                        } else {
                            iVar.O0 = new f[iCeil2];
                        }
                        fVarArr4 = iVar.N0;
                        if (fVarArr4 != null) {
                            iVar.N0 = new f[iCeil];
                        } else {
                            iVar.N0 = new f[iCeil];
                        }
                        while (i68 < iCeil2) {
                            i71 = 0;
                            while (i71 < iCeil) {
                                i72 = (i71 * iCeil2) + i68;
                                boolean z17 = z14;
                                if (i64 == 1) {
                                    i72 = (i68 * iCeil) + i71;
                                }
                                i73 = i72;
                                if (i73 >= fVarArr2.length) {
                                    i74 = size3;
                                } else {
                                    int iF5 = iVar.F(fVar7, i15);
                                    i74 = size3;
                                    fVar8 = iVar.O0[i68];
                                    if (fVar8 != null) {
                                        iVar.O0[i68] = fVar7;
                                    } else {
                                        iVar.O0[i68] = fVar7;
                                    }
                                    int iE5 = iVar.E(fVar7, i15);
                                    fVar9 = iVar.N0[i71];
                                    if (fVar9 != null) {
                                        iVar.N0[i71] = fVar7;
                                    } else {
                                        iVar.N0[i71] = fVar7;
                                    }
                                }
                                i71++;
                                z14 = z17;
                                size3 = i74;
                            }
                        }
                        boolean z18 = z14;
                        int i89 = size3;
                        iF2 = 0;
                        while (i69 < iCeil2) {
                            fVar6 = iVar.O0[i69];
                            if (fVar6 == null) {
                                if (i69 > 0) {
                                    iF2 += iVar.F0;
                                }
                                iF2 = iVar.F(fVar6, i15) + iF2;
                            }
                        }
                        iE3 = 0;
                        while (i70 < iCeil) {
                            fVar5 = iVar.N0[i70];
                            if (fVar5 == null) {
                                if (i70 > 0) {
                                    iE3 += iVar.G0;
                                }
                                iE3 = iVar.E(fVar5, i15) + iE3;
                            }
                        }
                        iArr[0] = iF2;
                        iArr[1] = iE3;
                        if (i64 == 0) {
                            if (iF2 > i15) {
                            }
                            z14 = true;
                        } else {
                            if (iE3 > i15) {
                            }
                            z14 = true;
                        }
                        i11 = i11;
                        size3 = i89;
                    }
                    i39 = i11;
                    i30 = size3;
                    int[] iArr4 = iVar.P0;
                    iArr4[0] = iCeil2;
                    iArr4[1] = iCeil;
                    iArr2 = iArr;
                    i27 = mode;
                    i28 = size2;
                    i29 = mode2;
                    i25 = i38;
                    i31 = i20;
                    i32 = i21;
                    i26 = i39;
                }
                c = 0;
                c4 = 1;
                i35 = iArr2[c] + i26 + i25;
                i36 = iArr2[c4] + i32 + i31;
                i37 = i27;
                if (i37 == 1073741824) {
                    iMin = i28;
                } else if (i37 == Integer.MIN_VALUE) {
                    iMin = Math.min(i35, i28);
                } else if (i37 == 0) {
                    iMin = i35;
                } else {
                    iMin = 0;
                }
                if (i29 == 1073741824) {
                    iMin2 = i30;
                } else if (i29 == -2147483648) {
                    iMin2 = Math.min(i36, i30);
                } else if (i29 == 0) {
                    iMin2 = i36;
                } else {
                    iMin2 = 0;
                }
                iVar.f11753p0 = iMin;
                iVar.f11754q0 = iMin2;
                iVar.z(iMin);
                iVar.w(iMin2);
                if (iVar.f11765h0 > 0) {
                    z10 = c4;
                } else {
                    z10 = 0;
                }
                iVar.f11752o0 = z10;
            }
        }
        setMeasuredDimension(iVar.f11753p0, iVar.f11754q0);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onMeasure(int i9, int i10) {
        m(this.f921j, i9, i10);
    }

    public void setFirstHorizontalBias(float f3) {
        this.f921j.B0 = f3;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i9) {
        this.f921j.v0 = i9;
        requestLayout();
    }

    public void setFirstVerticalBias(float f3) {
        this.f921j.C0 = f3;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i9) {
        this.f921j.w0 = i9;
        requestLayout();
    }

    public void setHorizontalAlign(int i9) {
        this.f921j.H0 = i9;
        requestLayout();
    }

    public void setHorizontalBias(float f3) {
        this.f921j.f11757z0 = f3;
        requestLayout();
    }

    public void setHorizontalGap(int i9) {
        this.f921j.F0 = i9;
        requestLayout();
    }

    public void setHorizontalStyle(int i9) {
        this.f921j.t0 = i9;
        requestLayout();
    }

    public void setMaxElementsWrap(int i9) {
        this.f921j.K0 = i9;
        requestLayout();
    }

    public void setOrientation(int i9) {
        this.f921j.L0 = i9;
        requestLayout();
    }

    public void setPadding(int i9) {
        i iVar = this.f921j;
        iVar.f11747i0 = i9;
        iVar.f11748j0 = i9;
        iVar.f11749k0 = i9;
        iVar.f11750l0 = i9;
        requestLayout();
    }

    public void setPaddingBottom(int i9) {
        this.f921j.f11748j0 = i9;
        requestLayout();
    }

    public void setPaddingLeft(int i9) {
        this.f921j.m0 = i9;
        requestLayout();
    }

    public void setPaddingRight(int i9) {
        this.f921j.f11751n0 = i9;
        requestLayout();
    }

    public void setPaddingTop(int i9) {
        this.f921j.f11747i0 = i9;
        requestLayout();
    }

    public void setVerticalAlign(int i9) {
        this.f921j.I0 = i9;
        requestLayout();
    }

    public void setVerticalBias(float f3) {
        this.f921j.A0 = f3;
        requestLayout();
    }

    public void setVerticalGap(int i9) {
        this.f921j.G0 = i9;
        requestLayout();
    }

    public void setVerticalStyle(int i9) {
        this.f921j.f11755u0 = i9;
        requestLayout();
    }

    public void setWrapMode(int i9) {
        this.f921j.J0 = i9;
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
    }
}
