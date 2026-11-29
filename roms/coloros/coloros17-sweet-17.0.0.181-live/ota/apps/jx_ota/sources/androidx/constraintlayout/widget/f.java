package androidx.constraintlayout.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1238b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1241g;

    public f(ConstraintLayout constraintLayout) {
        this.f1237a = constraintLayout;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0152  */
    /* JADX WARN: Code duplicated, block: B:104:0x0155  */
    /* JADX WARN: Code duplicated, block: B:108:0x015c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0160  */
    /* JADX WARN: Code duplicated, block: B:114:0x0168  */
    /* JADX WARN: Code duplicated, block: B:116:0x016b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0173  */
    /* JADX WARN: Code duplicated, block: B:122:0x017e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x0191  */
    /* JADX WARN: Code duplicated, block: B:132:0x0195  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:139:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:145:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:146:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:159:0x01fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x0204 A[PHI: r0
      0x0204: PHI (r0v13 int) = (r0v8 int), (r0v8 int), (r0v15 int) binds: [B:162:0x0206, B:163:0x0208, B:160:0x01fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:162:0x0206 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x0208 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x0214 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:169:0x021b  */
    /* JADX WARN: Code duplicated, block: B:171:0x021f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0225  */
    /* JADX WARN: Code duplicated, block: B:176:0x023e  */
    /* JADX WARN: Code duplicated, block: B:177:0x0240  */
    /* JADX WARN: Code duplicated, block: B:180:0x0245  */
    /* JADX WARN: Code duplicated, block: B:184:0x024c  */
    /* JADX WARN: Code duplicated, block: B:187:0x0253  */
    /* JADX WARN: Code duplicated, block: B:188:0x0255  */
    /* JADX WARN: Code duplicated, block: B:190:0x0258  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x0109  */
    /* JADX WARN: Code duplicated, block: B:82:0x010d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0112  */
    /* JADX WARN: Code duplicated, block: B:85:0x0115  */
    /* JADX WARN: Code duplicated, block: B:87:0x0124  */
    /* JADX WARN: Code duplicated, block: B:88:0x012f  */
    /* JADX WARN: Code duplicated, block: B:91:0x013f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0141  */
    /* JADX WARN: Code duplicated, block: B:94:0x0144  */
    /* JADX WARN: Code duplicated, block: B:95:0x0146  */
    /* JADX WARN: Code duplicated, block: B:98:0x014b  */
    public final void a(n.f fVar, androidx.constraintlayout.solver.widgets.analyzer.b bVar) {
        int iMakeMeasureSpec;
        boolean z10;
        int i9;
        int iMakeMeasureSpec2;
        boolean z11;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        boolean z12;
        boolean z13;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        e eVar;
        int measuredWidth;
        int measuredHeight;
        int i10;
        int i11;
        int iMin;
        int i12;
        int i13;
        int measuredHeight2;
        int i14;
        int i15;
        int i16;
        int baseline;
        int i17;
        boolean z18;
        boolean z19;
        boolean z20;
        int childMeasureSpec;
        int i18;
        int childMeasureSpec2;
        boolean z21;
        int childMeasureSpec3;
        if (fVar == null) {
            return;
        }
        if (fVar.X == 8 && !fVar.x) {
            bVar.f1142e = 0;
            bVar.f1143f = 0;
            bVar.f1144g = 0;
            return;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = bVar.f1140a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = bVar.f1141b;
        int i19 = bVar.c;
        int i20 = bVar.d;
        int i21 = this.f1238b + this.c;
        int i22 = this.d;
        View view = fVar.W;
        int[] iArr = c.f1235a;
        int i23 = iArr[constraintWidget$DimensionBehaviour3.ordinal()];
        n.d dVar = fVar.A;
        n.d dVar2 = fVar.f11718y;
        int[] iArr2 = fVar.f11701g;
        if (i23 != 1) {
            if (i23 != 2) {
                if (i23 == 3) {
                    int i24 = this.f1240f;
                    int i25 = dVar2 != null ? dVar2.f11687e : 0;
                    if (dVar != null) {
                        i25 += dVar.f11687e;
                    }
                    childMeasureSpec3 = ViewGroup.getChildMeasureSpec(i24, i22 + i25, -1);
                    iArr2[2] = -1;
                } else if (i23 != 4) {
                    iMakeMeasureSpec = 0;
                } else {
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1240f, i22, -2);
                    boolean z22 = fVar.f11704j == 1;
                    iArr2[2] = 0;
                    if (bVar.f1147j) {
                        boolean z23 = !(!z22 || iArr2[3] == 0 || iArr2[0] == fVar.m()) || (view instanceof Placeholder);
                        if (!z22 || z23) {
                            childMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(fVar.m(), 1073741824);
                        }
                        i9 = iArr[constraintWidget$DimensionBehaviour4.ordinal()];
                        if (i9 != 1) {
                            if (i9 != 2) {
                                if (i9 != 3) {
                                    if (i9 != 4) {
                                        z11 = false;
                                        iMakeMeasureSpec2 = 0;
                                    } else {
                                        childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1241g, i21, -2);
                                        if (fVar.f11705k == 1) {
                                            z21 = true;
                                        } else {
                                            z21 = false;
                                        }
                                        iArr2[3] = 0;
                                        if (bVar.f1147j) {
                                            boolean z24 = !(z21 || iArr2[2] == 0 || iArr2[1] == fVar.j()) || (view instanceof Placeholder);
                                            if (z21 || z24) {
                                                childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(fVar.j(), 1073741824);
                                            }
                                        }
                                    }
                                    constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                                    if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviour4 == ConstraintWidget$DimensionBehaviour.FIXED) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.FIXED) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    if (z12 || fVar.N <= 0.0f) {
                                        z16 = false;
                                    } else {
                                        z16 = true;
                                    }
                                    if (z13 || fVar.N <= 0.0f) {
                                        z17 = false;
                                    } else {
                                        z17 = true;
                                    }
                                    eVar = (e) view.getLayoutParams();
                                    if (bVar.f1147j && z12 && fVar.f11704j == 0 && z13 && fVar.f11705k == 0) {
                                        i16 = 0;
                                        i17 = -1;
                                        baseline = 0;
                                        measuredHeight2 = 0;
                                    } else {
                                        if ((view instanceof VirtualLayout) || !(fVar instanceof n.i)) {
                                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                        } else {
                                            ((VirtualLayout) view).m((n.i) fVar, iMakeMeasureSpec, iMakeMeasureSpec2);
                                        }
                                        measuredWidth = view.getMeasuredWidth();
                                        measuredHeight = view.getMeasuredHeight();
                                        int baseline2 = view.getBaseline();
                                        if (z10) {
                                            i10 = 0;
                                            iArr2[0] = measuredWidth;
                                            iArr2[2] = measuredHeight;
                                        } else {
                                            i10 = 0;
                                            iArr2[0] = 0;
                                            iArr2[2] = 0;
                                        }
                                        if (z11) {
                                            iArr2[1] = measuredHeight;
                                            iArr2[3] = measuredWidth;
                                        } else {
                                            iArr2[1] = i10;
                                            iArr2[3] = i10;
                                        }
                                        i11 = fVar.f11707m;
                                        if (i11 > 0) {
                                            iMin = Math.max(i11, measuredWidth);
                                        } else {
                                            iMin = measuredWidth;
                                        }
                                        i12 = fVar.f11708n;
                                        if (i12 > 0) {
                                            iMin = Math.min(i12, iMin);
                                        }
                                        i13 = fVar.f11710p;
                                        if (i13 > 0) {
                                            measuredHeight2 = Math.max(i13, measuredHeight);
                                        } else {
                                            measuredHeight2 = measuredHeight;
                                        }
                                        i14 = fVar.f11711q;
                                        if (i14 > 0) {
                                            measuredHeight2 = Math.min(i14, measuredHeight2);
                                        }
                                        if (z16 || !z14) {
                                            if (z17 && z15) {
                                                i15 = iMin;
                                                measuredHeight2 = (int) ((iMin / fVar.N) + 0.5f);
                                            }
                                            if (measuredWidth == i15 || measuredHeight != measuredHeight2) {
                                                if (measuredWidth != i15) {
                                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                                }
                                                if (measuredHeight != measuredHeight2) {
                                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                                }
                                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                                int measuredWidth2 = view.getMeasuredWidth();
                                                measuredHeight2 = view.getMeasuredHeight();
                                                i16 = measuredWidth2;
                                                baseline = view.getBaseline();
                                                i17 = -1;
                                            } else {
                                                i16 = i15;
                                                i17 = -1;
                                                baseline = baseline2;
                                            }
                                        } else {
                                            iMin = (int) ((measuredHeight2 * fVar.N) + 0.5f);
                                        }
                                        i15 = iMin;
                                        if (measuredWidth == i15) {
                                            if (measuredWidth != i15) {
                                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                            }
                                            if (measuredHeight != measuredHeight2) {
                                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                            }
                                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                            int measuredWidth3 = view.getMeasuredWidth();
                                            measuredHeight2 = view.getMeasuredHeight();
                                            i16 = measuredWidth3;
                                            baseline = view.getBaseline();
                                            i17 = -1;
                                        } else {
                                            if (measuredWidth != i15) {
                                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                            }
                                            if (measuredHeight != measuredHeight2) {
                                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                            }
                                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                            int measuredWidth4 = view.getMeasuredWidth();
                                            measuredHeight2 = view.getMeasuredHeight();
                                            i16 = measuredWidth4;
                                            baseline = view.getBaseline();
                                            i17 = -1;
                                        }
                                    }
                                    if (baseline != i17) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    if (i16 == bVar.c || measuredHeight2 != bVar.d) {
                                        z19 = true;
                                    } else {
                                        z19 = false;
                                    }
                                    bVar.f1146i = z19;
                                    if (eVar.needsBaseline) {
                                        z20 = true;
                                    } else {
                                        z20 = z18;
                                    }
                                    if (z20 && baseline != -1 && fVar.R != baseline) {
                                        bVar.f1146i = true;
                                    }
                                    bVar.f1142e = i16;
                                    bVar.f1143f = measuredHeight2;
                                    bVar.f1145h = z20;
                                    bVar.f1144g = baseline;
                                }
                                int i26 = this.f1241g;
                                if (dVar2 != null) {
                                    i18 = fVar.f11719z.f11687e;
                                } else {
                                    i18 = 0;
                                }
                                if (dVar != null) {
                                    i18 += fVar.B.f11687e;
                                }
                                childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i26, i21 + i18, -1);
                                iArr2[3] = -1;
                                iMakeMeasureSpec2 = childMeasureSpec2;
                            } else {
                                childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1241g, i21, -2);
                                iArr2[3] = -2;
                            }
                            iMakeMeasureSpec2 = childMeasureSpec;
                            z11 = true;
                            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                            if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                            if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                                z14 = true;
                            } else {
                                z14 = true;
                            }
                            if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                                z15 = true;
                            } else {
                                z15 = true;
                            }
                            if (z12) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (z13) {
                                z17 = false;
                            } else {
                                z17 = false;
                            }
                            eVar = (e) view.getLayoutParams();
                            if (bVar.f1147j) {
                                if (view instanceof VirtualLayout) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                int baseline3 = view.getBaseline();
                                if (z10) {
                                    i10 = 0;
                                    iArr2[0] = measuredWidth;
                                    iArr2[2] = measuredHeight;
                                } else {
                                    i10 = 0;
                                    iArr2[0] = 0;
                                    iArr2[2] = 0;
                                }
                                if (z11) {
                                    iArr2[1] = measuredHeight;
                                    iArr2[3] = measuredWidth;
                                } else {
                                    iArr2[1] = i10;
                                    iArr2[3] = i10;
                                }
                                i11 = fVar.f11707m;
                                if (i11 > 0) {
                                    iMin = Math.max(i11, measuredWidth);
                                } else {
                                    iMin = measuredWidth;
                                }
                                i12 = fVar.f11708n;
                                if (i12 > 0) {
                                    iMin = Math.min(i12, iMin);
                                }
                                i13 = fVar.f11710p;
                                if (i13 > 0) {
                                    measuredHeight2 = Math.max(i13, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i14 = fVar.f11711q;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.min(i14, measuredHeight2);
                                }
                                if (z16) {
                                    if (z17) {
                                        i15 = iMin;
                                    } else {
                                        i15 = iMin;
                                    }
                                } else if (z17) {
                                    i15 = iMin;
                                } else {
                                    i15 = iMin;
                                }
                                if (measuredWidth == i15) {
                                    if (measuredWidth != i15) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    int measuredWidth5 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    i16 = measuredWidth5;
                                    baseline = view.getBaseline();
                                    i17 = -1;
                                } else {
                                    if (measuredWidth != i15) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    int measuredWidth6 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    i16 = measuredWidth6;
                                    baseline = view.getBaseline();
                                    i17 = -1;
                                }
                            } else {
                                if (view instanceof VirtualLayout) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                int baseline4 = view.getBaseline();
                                if (z10) {
                                    i10 = 0;
                                    iArr2[0] = measuredWidth;
                                    iArr2[2] = measuredHeight;
                                } else {
                                    i10 = 0;
                                    iArr2[0] = 0;
                                    iArr2[2] = 0;
                                }
                                if (z11) {
                                    iArr2[1] = measuredHeight;
                                    iArr2[3] = measuredWidth;
                                } else {
                                    iArr2[1] = i10;
                                    iArr2[3] = i10;
                                }
                                i11 = fVar.f11707m;
                                if (i11 > 0) {
                                    iMin = Math.max(i11, measuredWidth);
                                } else {
                                    iMin = measuredWidth;
                                }
                                i12 = fVar.f11708n;
                                if (i12 > 0) {
                                    iMin = Math.min(i12, iMin);
                                }
                                i13 = fVar.f11710p;
                                if (i13 > 0) {
                                    measuredHeight2 = Math.max(i13, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i14 = fVar.f11711q;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.min(i14, measuredHeight2);
                                }
                                if (z16) {
                                    if (z17) {
                                        i15 = iMin;
                                    } else {
                                        i15 = iMin;
                                    }
                                } else if (z17) {
                                    i15 = iMin;
                                } else {
                                    i15 = iMin;
                                }
                                if (measuredWidth == i15) {
                                    if (measuredWidth != i15) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    int measuredWidth7 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    i16 = measuredWidth7;
                                    baseline = view.getBaseline();
                                    i17 = -1;
                                } else {
                                    if (measuredWidth != i15) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    int measuredWidth8 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    i16 = measuredWidth8;
                                    baseline = view.getBaseline();
                                    i17 = -1;
                                }
                            }
                            if (baseline != i17) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            if (i16 == bVar.c) {
                                z19 = true;
                            } else {
                                z19 = true;
                            }
                            bVar.f1146i = z19;
                            if (eVar.needsBaseline) {
                                z20 = true;
                            } else {
                                z20 = z18;
                            }
                            if (z20) {
                                bVar.f1146i = true;
                            }
                            bVar.f1142e = i16;
                            bVar.f1143f = measuredHeight2;
                            bVar.f1145h = z20;
                            bVar.f1144g = baseline;
                        }
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i20, 1073741824);
                        iArr2[3] = i20;
                        z11 = false;
                        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                        if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                        if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (z12) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (z13) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        eVar = (e) view.getLayoutParams();
                        if (bVar.f1147j) {
                            if (view instanceof VirtualLayout) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            int baseline5 = view.getBaseline();
                            if (z10) {
                                i10 = 0;
                                iArr2[0] = measuredWidth;
                                iArr2[2] = measuredHeight;
                            } else {
                                i10 = 0;
                                iArr2[0] = 0;
                                iArr2[2] = 0;
                            }
                            if (z11) {
                                iArr2[1] = measuredHeight;
                                iArr2[3] = measuredWidth;
                            } else {
                                iArr2[1] = i10;
                                iArr2[3] = i10;
                            }
                            i11 = fVar.f11707m;
                            if (i11 > 0) {
                                iMin = Math.max(i11, measuredWidth);
                            } else {
                                iMin = measuredWidth;
                            }
                            i12 = fVar.f11708n;
                            if (i12 > 0) {
                                iMin = Math.min(i12, iMin);
                            }
                            i13 = fVar.f11710p;
                            if (i13 > 0) {
                                measuredHeight2 = Math.max(i13, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i14 = fVar.f11711q;
                            if (i14 > 0) {
                                measuredHeight2 = Math.min(i14, measuredHeight2);
                            }
                            if (z16) {
                                if (z17) {
                                    i15 = iMin;
                                } else {
                                    i15 = iMin;
                                }
                            } else if (z17) {
                                i15 = iMin;
                            } else {
                                i15 = iMin;
                            }
                            if (measuredWidth == i15) {
                                if (measuredWidth != i15) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth9 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i16 = measuredWidth9;
                                baseline = view.getBaseline();
                                i17 = -1;
                            } else {
                                if (measuredWidth != i15) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth10 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i16 = measuredWidth10;
                                baseline = view.getBaseline();
                                i17 = -1;
                            }
                        } else {
                            if (view instanceof VirtualLayout) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            int baseline6 = view.getBaseline();
                            if (z10) {
                                i10 = 0;
                                iArr2[0] = measuredWidth;
                                iArr2[2] = measuredHeight;
                            } else {
                                i10 = 0;
                                iArr2[0] = 0;
                                iArr2[2] = 0;
                            }
                            if (z11) {
                                iArr2[1] = measuredHeight;
                                iArr2[3] = measuredWidth;
                            } else {
                                iArr2[1] = i10;
                                iArr2[3] = i10;
                            }
                            i11 = fVar.f11707m;
                            if (i11 > 0) {
                                iMin = Math.max(i11, measuredWidth);
                            } else {
                                iMin = measuredWidth;
                            }
                            i12 = fVar.f11708n;
                            if (i12 > 0) {
                                iMin = Math.min(i12, iMin);
                            }
                            i13 = fVar.f11710p;
                            if (i13 > 0) {
                                measuredHeight2 = Math.max(i13, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i14 = fVar.f11711q;
                            if (i14 > 0) {
                                measuredHeight2 = Math.min(i14, measuredHeight2);
                            }
                            if (z16) {
                                if (z17) {
                                    i15 = iMin;
                                } else {
                                    i15 = iMin;
                                }
                            } else if (z17) {
                                i15 = iMin;
                            } else {
                                i15 = iMin;
                            }
                            if (measuredWidth == i15) {
                                if (measuredWidth != i15) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth11 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i16 = measuredWidth11;
                                baseline = view.getBaseline();
                                i17 = -1;
                            } else {
                                if (measuredWidth != i15) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth12 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i16 = measuredWidth12;
                                baseline = view.getBaseline();
                                i17 = -1;
                            }
                        }
                        if (baseline != i17) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (i16 == bVar.c) {
                            z19 = true;
                        } else {
                            z19 = true;
                        }
                        bVar.f1146i = z19;
                        if (eVar.needsBaseline) {
                            z20 = true;
                        } else {
                            z20 = z18;
                        }
                        if (z20) {
                            bVar.f1146i = true;
                        }
                        bVar.f1142e = i16;
                        bVar.f1143f = measuredHeight2;
                        bVar.f1145h = z20;
                        bVar.f1144g = baseline;
                    }
                }
                iMakeMeasureSpec = childMeasureSpec3;
            } else {
                int childMeasureSpec4 = ViewGroup.getChildMeasureSpec(this.f1240f, i22, -2);
                iArr2[2] = -2;
                iMakeMeasureSpec = childMeasureSpec4;
            }
            z10 = true;
            i9 = iArr[constraintWidget$DimensionBehaviour4.ordinal()];
            if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 != 3) {
                        if (i9 != 4) {
                            z11 = false;
                            iMakeMeasureSpec2 = 0;
                        } else {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1241g, i21, -2);
                            if (fVar.f11705k == 1) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            iArr2[3] = 0;
                            if (bVar.f1147j) {
                                if (z21) {
                                }
                                if (z21) {
                                }
                                childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(fVar.j(), 1073741824);
                            }
                        }
                        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                        if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                        if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (z12) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (z13) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        eVar = (e) view.getLayoutParams();
                        if (bVar.f1147j) {
                            if (view instanceof VirtualLayout) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            int baseline7 = view.getBaseline();
                            if (z10) {
                                i10 = 0;
                                iArr2[0] = measuredWidth;
                                iArr2[2] = measuredHeight;
                            } else {
                                i10 = 0;
                                iArr2[0] = 0;
                                iArr2[2] = 0;
                            }
                            if (z11) {
                                iArr2[1] = measuredHeight;
                                iArr2[3] = measuredWidth;
                            } else {
                                iArr2[1] = i10;
                                iArr2[3] = i10;
                            }
                            i11 = fVar.f11707m;
                            if (i11 > 0) {
                                iMin = Math.max(i11, measuredWidth);
                            } else {
                                iMin = measuredWidth;
                            }
                            i12 = fVar.f11708n;
                            if (i12 > 0) {
                                iMin = Math.min(i12, iMin);
                            }
                            i13 = fVar.f11710p;
                            if (i13 > 0) {
                                measuredHeight2 = Math.max(i13, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i14 = fVar.f11711q;
                            if (i14 > 0) {
                                measuredHeight2 = Math.min(i14, measuredHeight2);
                            }
                            if (z16) {
                                if (z17) {
                                    i15 = iMin;
                                } else {
                                    i15 = iMin;
                                }
                            } else if (z17) {
                                i15 = iMin;
                            } else {
                                i15 = iMin;
                            }
                            if (measuredWidth == i15) {
                                if (measuredWidth != i15) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth13 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i16 = measuredWidth13;
                                baseline = view.getBaseline();
                                i17 = -1;
                            } else {
                                if (measuredWidth != i15) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth14 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i16 = measuredWidth14;
                                baseline = view.getBaseline();
                                i17 = -1;
                            }
                        } else {
                            if (view instanceof VirtualLayout) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            int baseline8 = view.getBaseline();
                            if (z10) {
                                i10 = 0;
                                iArr2[0] = measuredWidth;
                                iArr2[2] = measuredHeight;
                            } else {
                                i10 = 0;
                                iArr2[0] = 0;
                                iArr2[2] = 0;
                            }
                            if (z11) {
                                iArr2[1] = measuredHeight;
                                iArr2[3] = measuredWidth;
                            } else {
                                iArr2[1] = i10;
                                iArr2[3] = i10;
                            }
                            i11 = fVar.f11707m;
                            if (i11 > 0) {
                                iMin = Math.max(i11, measuredWidth);
                            } else {
                                iMin = measuredWidth;
                            }
                            i12 = fVar.f11708n;
                            if (i12 > 0) {
                                iMin = Math.min(i12, iMin);
                            }
                            i13 = fVar.f11710p;
                            if (i13 > 0) {
                                measuredHeight2 = Math.max(i13, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i14 = fVar.f11711q;
                            if (i14 > 0) {
                                measuredHeight2 = Math.min(i14, measuredHeight2);
                            }
                            if (z16) {
                                if (z17) {
                                    i15 = iMin;
                                } else {
                                    i15 = iMin;
                                }
                            } else if (z17) {
                                i15 = iMin;
                            } else {
                                i15 = iMin;
                            }
                            if (measuredWidth == i15) {
                                if (measuredWidth != i15) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth15 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i16 = measuredWidth15;
                                baseline = view.getBaseline();
                                i17 = -1;
                            } else {
                                if (measuredWidth != i15) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth16 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i16 = measuredWidth16;
                                baseline = view.getBaseline();
                                i17 = -1;
                            }
                        }
                        if (baseline != i17) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (i16 == bVar.c) {
                            z19 = true;
                        } else {
                            z19 = true;
                        }
                        bVar.f1146i = z19;
                        if (eVar.needsBaseline) {
                            z20 = true;
                        } else {
                            z20 = z18;
                        }
                        if (z20) {
                            bVar.f1146i = true;
                        }
                        bVar.f1142e = i16;
                        bVar.f1143f = measuredHeight2;
                        bVar.f1145h = z20;
                        bVar.f1144g = baseline;
                    }
                    int i27 = this.f1241g;
                    if (dVar2 != null) {
                        i18 = fVar.f11719z.f11687e;
                    } else {
                        i18 = 0;
                    }
                    if (dVar != null) {
                        i18 += fVar.B.f11687e;
                    }
                    childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i27, i21 + i18, -1);
                    iArr2[3] = -1;
                    iMakeMeasureSpec2 = childMeasureSpec2;
                } else {
                    childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1241g, i21, -2);
                    iArr2[3] = -2;
                }
                iMakeMeasureSpec2 = childMeasureSpec;
                z11 = true;
                constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (z12) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z13) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                eVar = (e) view.getLayoutParams();
                if (bVar.f1147j) {
                    if (view instanceof VirtualLayout) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline9 = view.getBaseline();
                    if (z10) {
                        i10 = 0;
                        iArr2[0] = measuredWidth;
                        iArr2[2] = measuredHeight;
                    } else {
                        i10 = 0;
                        iArr2[0] = 0;
                        iArr2[2] = 0;
                    }
                    if (z11) {
                        iArr2[1] = measuredHeight;
                        iArr2[3] = measuredWidth;
                    } else {
                        iArr2[1] = i10;
                        iArr2[3] = i10;
                    }
                    i11 = fVar.f11707m;
                    if (i11 > 0) {
                        iMin = Math.max(i11, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i12 = fVar.f11708n;
                    if (i12 > 0) {
                        iMin = Math.min(i12, iMin);
                    }
                    i13 = fVar.f11710p;
                    if (i13 > 0) {
                        measuredHeight2 = Math.max(i13, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i14 = fVar.f11711q;
                    if (i14 > 0) {
                        measuredHeight2 = Math.min(i14, measuredHeight2);
                    }
                    if (z16) {
                        if (z17) {
                            i15 = iMin;
                        } else {
                            i15 = iMin;
                        }
                    } else if (z17) {
                        i15 = iMin;
                    } else {
                        i15 = iMin;
                    }
                    if (measuredWidth == i15) {
                        if (measuredWidth != i15) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth17 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i16 = measuredWidth17;
                        baseline = view.getBaseline();
                        i17 = -1;
                    } else {
                        if (measuredWidth != i15) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth18 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i16 = measuredWidth18;
                        baseline = view.getBaseline();
                        i17 = -1;
                    }
                } else {
                    if (view instanceof VirtualLayout) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline10 = view.getBaseline();
                    if (z10) {
                        i10 = 0;
                        iArr2[0] = measuredWidth;
                        iArr2[2] = measuredHeight;
                    } else {
                        i10 = 0;
                        iArr2[0] = 0;
                        iArr2[2] = 0;
                    }
                    if (z11) {
                        iArr2[1] = measuredHeight;
                        iArr2[3] = measuredWidth;
                    } else {
                        iArr2[1] = i10;
                        iArr2[3] = i10;
                    }
                    i11 = fVar.f11707m;
                    if (i11 > 0) {
                        iMin = Math.max(i11, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i12 = fVar.f11708n;
                    if (i12 > 0) {
                        iMin = Math.min(i12, iMin);
                    }
                    i13 = fVar.f11710p;
                    if (i13 > 0) {
                        measuredHeight2 = Math.max(i13, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i14 = fVar.f11711q;
                    if (i14 > 0) {
                        measuredHeight2 = Math.min(i14, measuredHeight2);
                    }
                    if (z16) {
                        if (z17) {
                            i15 = iMin;
                        } else {
                            i15 = iMin;
                        }
                    } else if (z17) {
                        i15 = iMin;
                    } else {
                        i15 = iMin;
                    }
                    if (measuredWidth == i15) {
                        if (measuredWidth != i15) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth19 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i16 = measuredWidth19;
                        baseline = view.getBaseline();
                        i17 = -1;
                    } else {
                        if (measuredWidth != i15) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth110 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i16 = measuredWidth110;
                        baseline = view.getBaseline();
                        i17 = -1;
                    }
                }
                if (baseline != i17) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (i16 == bVar.c) {
                    z19 = true;
                } else {
                    z19 = true;
                }
                bVar.f1146i = z19;
                if (eVar.needsBaseline) {
                    z20 = true;
                } else {
                    z20 = z18;
                }
                if (z20) {
                    bVar.f1146i = true;
                }
                bVar.f1142e = i16;
                bVar.f1143f = measuredHeight2;
                bVar.f1145h = z20;
                bVar.f1144g = baseline;
            }
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i20, 1073741824);
            iArr2[3] = i20;
            z11 = false;
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
            if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                z13 = true;
            } else {
                z13 = false;
            }
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
            if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                z14 = true;
            } else {
                z14 = true;
            }
            if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                z15 = true;
            } else {
                z15 = true;
            }
            if (z12) {
                z16 = false;
            } else {
                z16 = false;
            }
            if (z13) {
                z17 = false;
            } else {
                z17 = false;
            }
            eVar = (e) view.getLayoutParams();
            if (bVar.f1147j) {
                if (view instanceof VirtualLayout) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int baseline11 = view.getBaseline();
                if (z10) {
                    i10 = 0;
                    iArr2[0] = measuredWidth;
                    iArr2[2] = measuredHeight;
                } else {
                    i10 = 0;
                    iArr2[0] = 0;
                    iArr2[2] = 0;
                }
                if (z11) {
                    iArr2[1] = measuredHeight;
                    iArr2[3] = measuredWidth;
                } else {
                    iArr2[1] = i10;
                    iArr2[3] = i10;
                }
                i11 = fVar.f11707m;
                if (i11 > 0) {
                    iMin = Math.max(i11, measuredWidth);
                } else {
                    iMin = measuredWidth;
                }
                i12 = fVar.f11708n;
                if (i12 > 0) {
                    iMin = Math.min(i12, iMin);
                }
                i13 = fVar.f11710p;
                if (i13 > 0) {
                    measuredHeight2 = Math.max(i13, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i14 = fVar.f11711q;
                if (i14 > 0) {
                    measuredHeight2 = Math.min(i14, measuredHeight2);
                }
                if (z16) {
                    if (z17) {
                        i15 = iMin;
                    } else {
                        i15 = iMin;
                    }
                } else if (z17) {
                    i15 = iMin;
                } else {
                    i15 = iMin;
                }
                if (measuredWidth == i15) {
                    if (measuredWidth != i15) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth111 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i16 = measuredWidth111;
                    baseline = view.getBaseline();
                    i17 = -1;
                } else {
                    if (measuredWidth != i15) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth112 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i16 = measuredWidth112;
                    baseline = view.getBaseline();
                    i17 = -1;
                }
            } else {
                if (view instanceof VirtualLayout) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int baseline12 = view.getBaseline();
                if (z10) {
                    i10 = 0;
                    iArr2[0] = measuredWidth;
                    iArr2[2] = measuredHeight;
                } else {
                    i10 = 0;
                    iArr2[0] = 0;
                    iArr2[2] = 0;
                }
                if (z11) {
                    iArr2[1] = measuredHeight;
                    iArr2[3] = measuredWidth;
                } else {
                    iArr2[1] = i10;
                    iArr2[3] = i10;
                }
                i11 = fVar.f11707m;
                if (i11 > 0) {
                    iMin = Math.max(i11, measuredWidth);
                } else {
                    iMin = measuredWidth;
                }
                i12 = fVar.f11708n;
                if (i12 > 0) {
                    iMin = Math.min(i12, iMin);
                }
                i13 = fVar.f11710p;
                if (i13 > 0) {
                    measuredHeight2 = Math.max(i13, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i14 = fVar.f11711q;
                if (i14 > 0) {
                    measuredHeight2 = Math.min(i14, measuredHeight2);
                }
                if (z16) {
                    if (z17) {
                        i15 = iMin;
                    } else {
                        i15 = iMin;
                    }
                } else if (z17) {
                    i15 = iMin;
                } else {
                    i15 = iMin;
                }
                if (measuredWidth == i15) {
                    if (measuredWidth != i15) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth113 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i16 = measuredWidth113;
                    baseline = view.getBaseline();
                    i17 = -1;
                } else {
                    if (measuredWidth != i15) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth114 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i16 = measuredWidth114;
                    baseline = view.getBaseline();
                    i17 = -1;
                }
            }
            if (baseline != i17) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (i16 == bVar.c) {
                z19 = true;
            } else {
                z19 = true;
            }
            bVar.f1146i = z19;
            if (eVar.needsBaseline) {
                z20 = true;
            } else {
                z20 = z18;
            }
            if (z20) {
                bVar.f1146i = true;
            }
            bVar.f1142e = i16;
            bVar.f1143f = measuredHeight2;
            bVar.f1145h = z20;
            bVar.f1144g = baseline;
        }
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i19, 1073741824);
        iArr2[2] = i19;
        iMakeMeasureSpec = iMakeMeasureSpec3;
        z10 = false;
        i9 = iArr[constraintWidget$DimensionBehaviour4.ordinal()];
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 != 4) {
                        z11 = false;
                        iMakeMeasureSpec2 = 0;
                    } else {
                        childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1241g, i21, -2);
                        if (fVar.f11705k == 1) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        iArr2[3] = 0;
                        if (bVar.f1147j) {
                            if (z21) {
                            }
                            if (z21) {
                            }
                            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(fVar.j(), 1073741824);
                        }
                    }
                    constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                        z15 = true;
                    } else {
                        z15 = true;
                    }
                    if (z12) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (z13) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    eVar = (e) view.getLayoutParams();
                    if (bVar.f1147j) {
                        if (view instanceof VirtualLayout) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        int baseline13 = view.getBaseline();
                        if (z10) {
                            i10 = 0;
                            iArr2[0] = measuredWidth;
                            iArr2[2] = measuredHeight;
                        } else {
                            i10 = 0;
                            iArr2[0] = 0;
                            iArr2[2] = 0;
                        }
                        if (z11) {
                            iArr2[1] = measuredHeight;
                            iArr2[3] = measuredWidth;
                        } else {
                            iArr2[1] = i10;
                            iArr2[3] = i10;
                        }
                        i11 = fVar.f11707m;
                        if (i11 > 0) {
                            iMin = Math.max(i11, measuredWidth);
                        } else {
                            iMin = measuredWidth;
                        }
                        i12 = fVar.f11708n;
                        if (i12 > 0) {
                            iMin = Math.min(i12, iMin);
                        }
                        i13 = fVar.f11710p;
                        if (i13 > 0) {
                            measuredHeight2 = Math.max(i13, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i14 = fVar.f11711q;
                        if (i14 > 0) {
                            measuredHeight2 = Math.min(i14, measuredHeight2);
                        }
                        if (z16) {
                            if (z17) {
                                i15 = iMin;
                            } else {
                                i15 = iMin;
                            }
                        } else if (z17) {
                            i15 = iMin;
                        } else {
                            i15 = iMin;
                        }
                        if (measuredWidth == i15) {
                            if (measuredWidth != i15) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            int measuredWidth115 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            i16 = measuredWidth115;
                            baseline = view.getBaseline();
                            i17 = -1;
                        } else {
                            if (measuredWidth != i15) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            int measuredWidth116 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            i16 = measuredWidth116;
                            baseline = view.getBaseline();
                            i17 = -1;
                        }
                    } else {
                        if (view instanceof VirtualLayout) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        int baseline14 = view.getBaseline();
                        if (z10) {
                            i10 = 0;
                            iArr2[0] = measuredWidth;
                            iArr2[2] = measuredHeight;
                        } else {
                            i10 = 0;
                            iArr2[0] = 0;
                            iArr2[2] = 0;
                        }
                        if (z11) {
                            iArr2[1] = measuredHeight;
                            iArr2[3] = measuredWidth;
                        } else {
                            iArr2[1] = i10;
                            iArr2[3] = i10;
                        }
                        i11 = fVar.f11707m;
                        if (i11 > 0) {
                            iMin = Math.max(i11, measuredWidth);
                        } else {
                            iMin = measuredWidth;
                        }
                        i12 = fVar.f11708n;
                        if (i12 > 0) {
                            iMin = Math.min(i12, iMin);
                        }
                        i13 = fVar.f11710p;
                        if (i13 > 0) {
                            measuredHeight2 = Math.max(i13, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i14 = fVar.f11711q;
                        if (i14 > 0) {
                            measuredHeight2 = Math.min(i14, measuredHeight2);
                        }
                        if (z16) {
                            if (z17) {
                                i15 = iMin;
                            } else {
                                i15 = iMin;
                            }
                        } else if (z17) {
                            i15 = iMin;
                        } else {
                            i15 = iMin;
                        }
                        if (measuredWidth == i15) {
                            if (measuredWidth != i15) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            int measuredWidth117 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            i16 = measuredWidth117;
                            baseline = view.getBaseline();
                            i17 = -1;
                        } else {
                            if (measuredWidth != i15) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            int measuredWidth118 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            i16 = measuredWidth118;
                            baseline = view.getBaseline();
                            i17 = -1;
                        }
                    }
                    if (baseline != i17) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (i16 == bVar.c) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    bVar.f1146i = z19;
                    if (eVar.needsBaseline) {
                        z20 = true;
                    } else {
                        z20 = z18;
                    }
                    if (z20) {
                        bVar.f1146i = true;
                    }
                    bVar.f1142e = i16;
                    bVar.f1143f = measuredHeight2;
                    bVar.f1145h = z20;
                    bVar.f1144g = baseline;
                }
                int i28 = this.f1241g;
                if (dVar2 != null) {
                    i18 = fVar.f11719z.f11687e;
                } else {
                    i18 = 0;
                }
                if (dVar != null) {
                    i18 += fVar.B.f11687e;
                }
                childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i28, i21 + i18, -1);
                iArr2[3] = -1;
                iMakeMeasureSpec2 = childMeasureSpec2;
            } else {
                childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1241g, i21, -2);
                iArr2[3] = -2;
            }
            iMakeMeasureSpec2 = childMeasureSpec;
            z11 = true;
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
            if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                z13 = true;
            } else {
                z13 = false;
            }
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
            if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                z14 = true;
            } else {
                z14 = true;
            }
            if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                z15 = true;
            } else {
                z15 = true;
            }
            if (z12) {
                z16 = false;
            } else {
                z16 = false;
            }
            if (z13) {
                z17 = false;
            } else {
                z17 = false;
            }
            eVar = (e) view.getLayoutParams();
            if (bVar.f1147j) {
                if (view instanceof VirtualLayout) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int baseline15 = view.getBaseline();
                if (z10) {
                    i10 = 0;
                    iArr2[0] = measuredWidth;
                    iArr2[2] = measuredHeight;
                } else {
                    i10 = 0;
                    iArr2[0] = 0;
                    iArr2[2] = 0;
                }
                if (z11) {
                    iArr2[1] = measuredHeight;
                    iArr2[3] = measuredWidth;
                } else {
                    iArr2[1] = i10;
                    iArr2[3] = i10;
                }
                i11 = fVar.f11707m;
                if (i11 > 0) {
                    iMin = Math.max(i11, measuredWidth);
                } else {
                    iMin = measuredWidth;
                }
                i12 = fVar.f11708n;
                if (i12 > 0) {
                    iMin = Math.min(i12, iMin);
                }
                i13 = fVar.f11710p;
                if (i13 > 0) {
                    measuredHeight2 = Math.max(i13, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i14 = fVar.f11711q;
                if (i14 > 0) {
                    measuredHeight2 = Math.min(i14, measuredHeight2);
                }
                if (z16) {
                    if (z17) {
                        i15 = iMin;
                    } else {
                        i15 = iMin;
                    }
                } else if (z17) {
                    i15 = iMin;
                } else {
                    i15 = iMin;
                }
                if (measuredWidth == i15) {
                    if (measuredWidth != i15) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth119 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i16 = measuredWidth119;
                    baseline = view.getBaseline();
                    i17 = -1;
                } else {
                    if (measuredWidth != i15) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth1110 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i16 = measuredWidth1110;
                    baseline = view.getBaseline();
                    i17 = -1;
                }
            } else {
                if (view instanceof VirtualLayout) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int baseline16 = view.getBaseline();
                if (z10) {
                    i10 = 0;
                    iArr2[0] = measuredWidth;
                    iArr2[2] = measuredHeight;
                } else {
                    i10 = 0;
                    iArr2[0] = 0;
                    iArr2[2] = 0;
                }
                if (z11) {
                    iArr2[1] = measuredHeight;
                    iArr2[3] = measuredWidth;
                } else {
                    iArr2[1] = i10;
                    iArr2[3] = i10;
                }
                i11 = fVar.f11707m;
                if (i11 > 0) {
                    iMin = Math.max(i11, measuredWidth);
                } else {
                    iMin = measuredWidth;
                }
                i12 = fVar.f11708n;
                if (i12 > 0) {
                    iMin = Math.min(i12, iMin);
                }
                i13 = fVar.f11710p;
                if (i13 > 0) {
                    measuredHeight2 = Math.max(i13, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i14 = fVar.f11711q;
                if (i14 > 0) {
                    measuredHeight2 = Math.min(i14, measuredHeight2);
                }
                if (z16) {
                    if (z17) {
                        i15 = iMin;
                    } else {
                        i15 = iMin;
                    }
                } else if (z17) {
                    i15 = iMin;
                } else {
                    i15 = iMin;
                }
                if (measuredWidth == i15) {
                    if (measuredWidth != i15) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth1111 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i16 = measuredWidth1111;
                    baseline = view.getBaseline();
                    i17 = -1;
                } else {
                    if (measuredWidth != i15) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth1112 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i16 = measuredWidth1112;
                    baseline = view.getBaseline();
                    i17 = -1;
                }
            }
            if (baseline != i17) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (i16 == bVar.c) {
                z19 = true;
            } else {
                z19 = true;
            }
            bVar.f1146i = z19;
            if (eVar.needsBaseline) {
                z20 = true;
            } else {
                z20 = z18;
            }
            if (z20) {
                bVar.f1146i = true;
            }
            bVar.f1142e = i16;
            bVar.f1143f = measuredHeight2;
            bVar.f1145h = z20;
            bVar.f1144g = baseline;
        }
        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i20, 1073741824);
        iArr2[3] = i20;
        z11 = false;
        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
            z13 = true;
        } else {
            z13 = false;
        }
        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
        if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
            z14 = true;
        } else {
            z14 = true;
        }
        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
            z15 = true;
        } else {
            z15 = true;
        }
        if (z12) {
            z16 = false;
        } else {
            z16 = false;
        }
        if (z13) {
            z17 = false;
        } else {
            z17 = false;
        }
        eVar = (e) view.getLayoutParams();
        if (bVar.f1147j) {
            if (view instanceof VirtualLayout) {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            int baseline17 = view.getBaseline();
            if (z10) {
                i10 = 0;
                iArr2[0] = measuredWidth;
                iArr2[2] = measuredHeight;
            } else {
                i10 = 0;
                iArr2[0] = 0;
                iArr2[2] = 0;
            }
            if (z11) {
                iArr2[1] = measuredHeight;
                iArr2[3] = measuredWidth;
            } else {
                iArr2[1] = i10;
                iArr2[3] = i10;
            }
            i11 = fVar.f11707m;
            if (i11 > 0) {
                iMin = Math.max(i11, measuredWidth);
            } else {
                iMin = measuredWidth;
            }
            i12 = fVar.f11708n;
            if (i12 > 0) {
                iMin = Math.min(i12, iMin);
            }
            i13 = fVar.f11710p;
            if (i13 > 0) {
                measuredHeight2 = Math.max(i13, measuredHeight);
            } else {
                measuredHeight2 = measuredHeight;
            }
            i14 = fVar.f11711q;
            if (i14 > 0) {
                measuredHeight2 = Math.min(i14, measuredHeight2);
            }
            if (z16) {
                if (z17) {
                    i15 = iMin;
                } else {
                    i15 = iMin;
                }
            } else if (z17) {
                i15 = iMin;
            } else {
                i15 = iMin;
            }
            if (measuredWidth == i15) {
                if (measuredWidth != i15) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth1113 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                i16 = measuredWidth1113;
                baseline = view.getBaseline();
                i17 = -1;
            } else {
                if (measuredWidth != i15) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth1114 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                i16 = measuredWidth1114;
                baseline = view.getBaseline();
                i17 = -1;
            }
        } else {
            if (view instanceof VirtualLayout) {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            int baseline18 = view.getBaseline();
            if (z10) {
                i10 = 0;
                iArr2[0] = measuredWidth;
                iArr2[2] = measuredHeight;
            } else {
                i10 = 0;
                iArr2[0] = 0;
                iArr2[2] = 0;
            }
            if (z11) {
                iArr2[1] = measuredHeight;
                iArr2[3] = measuredWidth;
            } else {
                iArr2[1] = i10;
                iArr2[3] = i10;
            }
            i11 = fVar.f11707m;
            if (i11 > 0) {
                iMin = Math.max(i11, measuredWidth);
            } else {
                iMin = measuredWidth;
            }
            i12 = fVar.f11708n;
            if (i12 > 0) {
                iMin = Math.min(i12, iMin);
            }
            i13 = fVar.f11710p;
            if (i13 > 0) {
                measuredHeight2 = Math.max(i13, measuredHeight);
            } else {
                measuredHeight2 = measuredHeight;
            }
            i14 = fVar.f11711q;
            if (i14 > 0) {
                measuredHeight2 = Math.min(i14, measuredHeight2);
            }
            if (z16) {
                if (z17) {
                    i15 = iMin;
                } else {
                    i15 = iMin;
                }
            } else if (z17) {
                i15 = iMin;
            } else {
                i15 = iMin;
            }
            if (measuredWidth == i15) {
                if (measuredWidth != i15) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth1115 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                i16 = measuredWidth1115;
                baseline = view.getBaseline();
                i17 = -1;
            } else {
                if (measuredWidth != i15) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth1116 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                i16 = measuredWidth1116;
                baseline = view.getBaseline();
                i17 = -1;
            }
        }
        if (baseline != i17) {
            z18 = true;
        } else {
            z18 = false;
        }
        if (i16 == bVar.c) {
            z19 = true;
        } else {
            z19 = true;
        }
        bVar.f1146i = z19;
        if (eVar.needsBaseline) {
            z20 = true;
        } else {
            z20 = z18;
        }
        if (z20) {
            bVar.f1146i = true;
        }
        bVar.f1142e = i16;
        bVar.f1143f = measuredHeight2;
        bVar.f1145h = z20;
        bVar.f1144g = baseline;
    }
}
