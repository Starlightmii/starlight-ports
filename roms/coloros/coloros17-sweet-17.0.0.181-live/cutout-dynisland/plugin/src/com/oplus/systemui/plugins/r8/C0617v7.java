package com.oplus.systemui.plugins.r8;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.v7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0617v7 {
    public ConstraintLayout a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX WARN: Code duplicated, block: B:102:0x0171  */
    /* JADX WARN: Code duplicated, block: B:105:0x0179  */
    /* JADX WARN: Code duplicated, block: B:107:0x017d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0185  */
    /* JADX WARN: Code duplicated, block: B:113:0x0193 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:124:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:125:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:132:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:135:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:142:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:145:0x01fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x0205 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x0207 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x0211 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x0213  */
    /* JADX WARN: Code duplicated, block: B:154:0x0217  */
    /* JADX WARN: Code duplicated, block: B:156:0x021d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0234  */
    /* JADX WARN: Code duplicated, block: B:160:0x0237  */
    /* JADX WARN: Code duplicated, block: B:163:0x023d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0245  */
    /* JADX WARN: Code duplicated, block: B:170:0x024d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0251  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x00de  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:66:0x0107  */
    /* JADX WARN: Code duplicated, block: B:67:0x0109  */
    /* JADX WARN: Code duplicated, block: B:73:0x011a  */
    /* JADX WARN: Code duplicated, block: B:75:0x011e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x0131  */
    /* JADX WARN: Code duplicated, block: B:81:0x013f  */
    /* JADX WARN: Code duplicated, block: B:84:0x014e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0150  */
    /* JADX WARN: Code duplicated, block: B:87:0x0154  */
    /* JADX WARN: Code duplicated, block: B:88:0x0156  */
    /* JADX WARN: Code duplicated, block: B:91:0x015e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x0164  */
    /* JADX WARN: Code duplicated, block: B:96:0x0167 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x016d  */
    public final void a(E7 e7, C0167f3 c0167f3) {
        int iMakeMeasureSpec;
        boolean z;
        int iOrdinal;
        int iMakeMeasureSpec2;
        boolean z2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        boolean z3;
        boolean z4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        C0589u7 c0589u7;
        int measuredWidth;
        int measuredHeight;
        int baseline;
        int i;
        int measuredWidth2;
        int i2;
        int i3;
        int measuredHeight2;
        int i4;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int i5;
        if (e7.W == 8) {
            c0167f3.e = 0;
            c0167f3.f = 0;
            c0167f3.g = 0;
            return;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = c0167f3.a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = c0167f3.b;
        int i6 = c0167f3.c;
        int i7 = c0167f3.d;
        int i8 = this.b + this.c;
        int i9 = this.d;
        View view = e7.V;
        int iOrdinal2 = constraintWidget$DimensionBehaviour3.ordinal();
        C0478q7 c0478q7 = e7.z;
        C0478q7 c0478q8 = e7.x;
        int[] iArr = e7.g;
        int i10 = 2;
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                i10 = 2;
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i9, -2);
                iArr[2] = -2;
            } else {
                if (iOrdinal2 != 2) {
                    if (iOrdinal2 != 3) {
                        i10 = 2;
                        iMakeMeasureSpec = 0;
                        z = false;
                    } else {
                        int i11 = this.f;
                        int i12 = c0478q8 != null ? c0478q8.e : 0;
                        if (c0478q7 != null) {
                            i12 += c0478q7.e;
                        }
                        iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i11, i9 + i12, -1);
                        iArr[i10] = -1;
                    }
                    iOrdinal = constraintWidget$DimensionBehaviour4.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i8, -2);
                            iArr[3] = -2;
                        } else {
                            if (iOrdinal != i10) {
                                if (iOrdinal != 3) {
                                    iMakeMeasureSpec2 = 0;
                                    z2 = false;
                                } else {
                                    int i13 = this.g;
                                    if (c0478q8 != null) {
                                        i5 = e7.y.e;
                                    } else {
                                        i5 = 0;
                                    }
                                    if (c0478q7 != null) {
                                        i5 += e7.A.e;
                                    }
                                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i13, i8 + i5, -1);
                                    iArr[3] = -1;
                                }
                                constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.d;
                                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.e;
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.b;
                                if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour5) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z3 || e7.M <= 0.0f) {
                                    z7 = false;
                                } else {
                                    z7 = true;
                                }
                                if (z4 || e7.M <= 0.0f) {
                                    z8 = false;
                                } else {
                                    z8 = true;
                                }
                                c0589u7 = (C0589u7) view.getLayoutParams();
                                if (c0167f3.j && z3 && e7.j == 0 && z4 && e7.k == 0) {
                                    measuredWidth2 = 0;
                                    measuredHeight2 = 0;
                                    baseline = 0;
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth = view.getMeasuredWidth();
                                    measuredHeight = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                    if (z) {
                                        iArr[0] = measuredWidth;
                                        iArr[2] = measuredHeight;
                                    } else {
                                        iArr[0] = 0;
                                        iArr[2] = 0;
                                    }
                                    if (z2) {
                                        iArr[1] = measuredHeight;
                                        iArr[3] = measuredWidth;
                                    } else {
                                        iArr[1] = 0;
                                        iArr[3] = 0;
                                    }
                                    i = e7.m;
                                    if (i > 0) {
                                        measuredWidth2 = Math.max(i, measuredWidth);
                                    } else {
                                        measuredWidth2 = measuredWidth;
                                    }
                                    i2 = e7.n;
                                    if (i2 > 0) {
                                        measuredWidth2 = Math.min(i2, measuredWidth2);
                                    }
                                    i3 = e7.p;
                                    if (i3 > 0) {
                                        measuredHeight2 = Math.max(i3, measuredHeight);
                                    } else {
                                        measuredHeight2 = measuredHeight;
                                    }
                                    i4 = e7.q;
                                    if (i4 > 0) {
                                        measuredHeight2 = Math.min(i4, measuredHeight2);
                                    }
                                    if (!z7 && z5) {
                                        measuredWidth2 = (int) ((measuredHeight2 * e7.M) + 0.5f);
                                    } else if (z8 && z6) {
                                        measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                                    }
                                    if (measuredWidth == measuredWidth2 || measuredHeight != measuredHeight2) {
                                        if (measuredWidth != measuredWidth2) {
                                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                        }
                                        if (measuredHeight != measuredHeight2) {
                                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                        }
                                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                        measuredWidth2 = view.getMeasuredWidth();
                                        measuredHeight2 = view.getMeasuredHeight();
                                        baseline = view.getBaseline();
                                    }
                                }
                                if (baseline != -1) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (measuredWidth2 == c0167f3.c || measuredHeight2 != c0167f3.d) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                c0167f3.i = z10;
                                if (c0589u7.X) {
                                    z9 = true;
                                }
                                if (z9 && baseline != -1 && e7.Q != baseline) {
                                    c0167f3.i = true;
                                }
                                c0167f3.e = measuredWidth2;
                                c0167f3.f = measuredHeight2;
                                c0167f3.h = z9;
                                c0167f3.g = baseline;
                            }
                            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i8, -2);
                            if (e7.k == 1) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            iArr[3] = 0;
                            if (c0167f3.j) {
                                if (z11 || iArr[2] == 0 || iArr[1] == e7.g()) {
                                    z12 = false;
                                } else {
                                    z12 = true;
                                }
                                if (z11 || z12) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(e7.g(), 1073741824);
                                }
                            }
                        }
                        z2 = true;
                        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.d;
                        if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.e;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.b;
                        if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (z3) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        if (z4) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        c0589u7 = (C0589u7) view.getLayoutParams();
                        if (c0167f3.j) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z) {
                                iArr[0] = measuredWidth;
                                iArr[2] = measuredHeight;
                            } else {
                                iArr[0] = 0;
                                iArr[2] = 0;
                            }
                            if (z2) {
                                iArr[1] = measuredHeight;
                                iArr[3] = measuredWidth;
                            } else {
                                iArr[1] = 0;
                                iArr[3] = 0;
                            }
                            i = e7.m;
                            if (i > 0) {
                                measuredWidth2 = Math.max(i, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i2 = e7.n;
                            if (i2 > 0) {
                                measuredWidth2 = Math.min(i2, measuredWidth2);
                            }
                            i3 = e7.p;
                            if (i3 > 0) {
                                measuredHeight2 = Math.max(i3, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i4 = e7.q;
                            if (i4 > 0) {
                                measuredHeight2 = Math.min(i4, measuredHeight2);
                            }
                            if (!z7) {
                                if (z8) {
                                    measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                                }
                            } else if (z8) {
                                measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z) {
                                iArr[0] = measuredWidth;
                                iArr[2] = measuredHeight;
                            } else {
                                iArr[0] = 0;
                                iArr[2] = 0;
                            }
                            if (z2) {
                                iArr[1] = measuredHeight;
                                iArr[3] = measuredWidth;
                            } else {
                                iArr[1] = 0;
                                iArr[3] = 0;
                            }
                            i = e7.m;
                            if (i > 0) {
                                measuredWidth2 = Math.max(i, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i2 = e7.n;
                            if (i2 > 0) {
                                measuredWidth2 = Math.min(i2, measuredWidth2);
                            }
                            i3 = e7.p;
                            if (i3 > 0) {
                                measuredHeight2 = Math.max(i3, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i4 = e7.q;
                            if (i4 > 0) {
                                measuredHeight2 = Math.min(i4, measuredHeight2);
                            }
                            if (!z7) {
                                if (z8) {
                                    measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                                }
                            } else if (z8) {
                                measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        }
                        if (baseline != -1) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (measuredWidth2 == c0167f3.c) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        c0167f3.i = z10;
                        if (c0589u7.X) {
                            z9 = true;
                        }
                        if (z9) {
                            c0167f3.i = true;
                        }
                        c0167f3.e = measuredWidth2;
                        c0167f3.f = measuredHeight2;
                        c0167f3.h = z9;
                        c0167f3.g = baseline;
                    }
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                    iArr[3] = i7;
                    z2 = false;
                    constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.d;
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.e;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.b;
                    if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (z3) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    if (z4) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    c0589u7 = (C0589u7) view.getLayoutParams();
                    if (c0167f3.j) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (z) {
                            iArr[0] = measuredWidth;
                            iArr[2] = measuredHeight;
                        } else {
                            iArr[0] = 0;
                            iArr[2] = 0;
                        }
                        if (z2) {
                            iArr[1] = measuredHeight;
                            iArr[3] = measuredWidth;
                        } else {
                            iArr[1] = 0;
                            iArr[3] = 0;
                        }
                        i = e7.m;
                        if (i > 0) {
                            measuredWidth2 = Math.max(i, measuredWidth);
                        } else {
                            measuredWidth2 = measuredWidth;
                        }
                        i2 = e7.n;
                        if (i2 > 0) {
                            measuredWidth2 = Math.min(i2, measuredWidth2);
                        }
                        i3 = e7.p;
                        if (i3 > 0) {
                            measuredHeight2 = Math.max(i3, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i4 = e7.q;
                        if (i4 > 0) {
                            measuredHeight2 = Math.min(i4, measuredHeight2);
                        }
                        if (!z7) {
                            if (z8) {
                                measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                            }
                        } else if (z8) {
                            measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                        }
                        if (measuredWidth == measuredWidth2) {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (z) {
                            iArr[0] = measuredWidth;
                            iArr[2] = measuredHeight;
                        } else {
                            iArr[0] = 0;
                            iArr[2] = 0;
                        }
                        if (z2) {
                            iArr[1] = measuredHeight;
                            iArr[3] = measuredWidth;
                        } else {
                            iArr[1] = 0;
                            iArr[3] = 0;
                        }
                        i = e7.m;
                        if (i > 0) {
                            measuredWidth2 = Math.max(i, measuredWidth);
                        } else {
                            measuredWidth2 = measuredWidth;
                        }
                        i2 = e7.n;
                        if (i2 > 0) {
                            measuredWidth2 = Math.min(i2, measuredWidth2);
                        }
                        i3 = e7.p;
                        if (i3 > 0) {
                            measuredHeight2 = Math.max(i3, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i4 = e7.q;
                        if (i4 > 0) {
                            measuredHeight2 = Math.min(i4, measuredHeight2);
                        }
                        if (!z7) {
                            if (z8) {
                                measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                            }
                        } else if (z8) {
                            measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                        }
                        if (measuredWidth == measuredWidth2) {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                    }
                    if (baseline != -1) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (measuredWidth2 == c0167f3.c) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    c0167f3.i = z10;
                    if (c0589u7.X) {
                        z9 = true;
                    }
                    if (z9) {
                        c0167f3.i = true;
                    }
                    c0167f3.e = measuredWidth2;
                    c0167f3.f = measuredHeight2;
                    c0167f3.h = z9;
                    c0167f3.g = baseline;
                }
                i10 = 2;
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i9, -2);
                boolean z13 = e7.j == 1;
                iArr[2] = 0;
                if (c0167f3.j) {
                    boolean z14 = (!z13 || iArr[3] == 0 || iArr[0] == e7.j()) ? false : true;
                    if (!z13 || z14) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(e7.j(), 1073741824);
                    }
                }
            }
            z = true;
            iOrdinal = constraintWidget$DimensionBehaviour4.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i8, -2);
                    iArr[3] = -2;
                } else {
                    if (iOrdinal != i10) {
                        if (iOrdinal != 3) {
                            iMakeMeasureSpec2 = 0;
                            z2 = false;
                        } else {
                            int i14 = this.g;
                            if (c0478q8 != null) {
                                i5 = e7.y.e;
                            } else {
                                i5 = 0;
                            }
                            if (c0478q7 != null) {
                                i5 += e7.A.e;
                            }
                            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i14, i8 + i5, -1);
                            iArr[3] = -1;
                        }
                        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.d;
                        if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.e;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.b;
                        if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (z3) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        if (z4) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        c0589u7 = (C0589u7) view.getLayoutParams();
                        if (c0167f3.j) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z) {
                                iArr[0] = measuredWidth;
                                iArr[2] = measuredHeight;
                            } else {
                                iArr[0] = 0;
                                iArr[2] = 0;
                            }
                            if (z2) {
                                iArr[1] = measuredHeight;
                                iArr[3] = measuredWidth;
                            } else {
                                iArr[1] = 0;
                                iArr[3] = 0;
                            }
                            i = e7.m;
                            if (i > 0) {
                                measuredWidth2 = Math.max(i, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i2 = e7.n;
                            if (i2 > 0) {
                                measuredWidth2 = Math.min(i2, measuredWidth2);
                            }
                            i3 = e7.p;
                            if (i3 > 0) {
                                measuredHeight2 = Math.max(i3, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i4 = e7.q;
                            if (i4 > 0) {
                                measuredHeight2 = Math.min(i4, measuredHeight2);
                            }
                            if (!z7) {
                                if (z8) {
                                    measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                                }
                            } else if (z8) {
                                measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z) {
                                iArr[0] = measuredWidth;
                                iArr[2] = measuredHeight;
                            } else {
                                iArr[0] = 0;
                                iArr[2] = 0;
                            }
                            if (z2) {
                                iArr[1] = measuredHeight;
                                iArr[3] = measuredWidth;
                            } else {
                                iArr[1] = 0;
                                iArr[3] = 0;
                            }
                            i = e7.m;
                            if (i > 0) {
                                measuredWidth2 = Math.max(i, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i2 = e7.n;
                            if (i2 > 0) {
                                measuredWidth2 = Math.min(i2, measuredWidth2);
                            }
                            i3 = e7.p;
                            if (i3 > 0) {
                                measuredHeight2 = Math.max(i3, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i4 = e7.q;
                            if (i4 > 0) {
                                measuredHeight2 = Math.min(i4, measuredHeight2);
                            }
                            if (!z7) {
                                if (z8) {
                                    measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                                }
                            } else if (z8) {
                                measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        }
                        if (baseline != -1) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (measuredWidth2 == c0167f3.c) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        c0167f3.i = z10;
                        if (c0589u7.X) {
                            z9 = true;
                        }
                        if (z9) {
                            c0167f3.i = true;
                        }
                        c0167f3.e = measuredWidth2;
                        c0167f3.f = measuredHeight2;
                        c0167f3.h = z9;
                        c0167f3.g = baseline;
                    }
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i8, -2);
                    if (e7.k == 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    iArr[3] = 0;
                    if (c0167f3.j) {
                        if (z11) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        if (z11) {
                        }
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(e7.g(), 1073741824);
                    }
                }
                z2 = true;
                constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.d;
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.e;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.b;
                if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (z3) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (z4) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                c0589u7 = (C0589u7) view.getLayoutParams();
                if (c0167f3.j) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    if (z) {
                        iArr[0] = measuredWidth;
                        iArr[2] = measuredHeight;
                    } else {
                        iArr[0] = 0;
                        iArr[2] = 0;
                    }
                    if (z2) {
                        iArr[1] = measuredHeight;
                        iArr[3] = measuredWidth;
                    } else {
                        iArr[1] = 0;
                        iArr[3] = 0;
                    }
                    i = e7.m;
                    if (i > 0) {
                        measuredWidth2 = Math.max(i, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i2 = e7.n;
                    if (i2 > 0) {
                        measuredWidth2 = Math.min(i2, measuredWidth2);
                    }
                    i3 = e7.p;
                    if (i3 > 0) {
                        measuredHeight2 = Math.max(i3, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i4 = e7.q;
                    if (i4 > 0) {
                        measuredHeight2 = Math.min(i4, measuredHeight2);
                    }
                    if (!z7) {
                        if (z8) {
                            measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                        }
                    } else if (z8) {
                        measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    if (z) {
                        iArr[0] = measuredWidth;
                        iArr[2] = measuredHeight;
                    } else {
                        iArr[0] = 0;
                        iArr[2] = 0;
                    }
                    if (z2) {
                        iArr[1] = measuredHeight;
                        iArr[3] = measuredWidth;
                    } else {
                        iArr[1] = 0;
                        iArr[3] = 0;
                    }
                    i = e7.m;
                    if (i > 0) {
                        measuredWidth2 = Math.max(i, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i2 = e7.n;
                    if (i2 > 0) {
                        measuredWidth2 = Math.min(i2, measuredWidth2);
                    }
                    i3 = e7.p;
                    if (i3 > 0) {
                        measuredHeight2 = Math.max(i3, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i4 = e7.q;
                    if (i4 > 0) {
                        measuredHeight2 = Math.min(i4, measuredHeight2);
                    }
                    if (!z7) {
                        if (z8) {
                            measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                        }
                    } else if (z8) {
                        measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                }
                if (baseline != -1) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (measuredWidth2 == c0167f3.c) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                c0167f3.i = z10;
                if (c0589u7.X) {
                    z9 = true;
                }
                if (z9) {
                    c0167f3.i = true;
                }
                c0167f3.e = measuredWidth2;
                c0167f3.f = measuredHeight2;
                c0167f3.h = z9;
                c0167f3.g = baseline;
            }
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
            iArr[3] = i7;
            z2 = false;
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.d;
            if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                z4 = true;
            } else {
                z4 = false;
            }
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.e;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = ConstraintWidget$DimensionBehaviour.b;
            if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (z3) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (z4) {
                z8 = false;
            } else {
                z8 = false;
            }
            c0589u7 = (C0589u7) view.getLayoutParams();
            if (c0167f3.j) {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                if (z) {
                    iArr[0] = measuredWidth;
                    iArr[2] = measuredHeight;
                } else {
                    iArr[0] = 0;
                    iArr[2] = 0;
                }
                if (z2) {
                    iArr[1] = measuredHeight;
                    iArr[3] = measuredWidth;
                } else {
                    iArr[1] = 0;
                    iArr[3] = 0;
                }
                i = e7.m;
                if (i > 0) {
                    measuredWidth2 = Math.max(i, measuredWidth);
                } else {
                    measuredWidth2 = measuredWidth;
                }
                i2 = e7.n;
                if (i2 > 0) {
                    measuredWidth2 = Math.min(i2, measuredWidth2);
                }
                i3 = e7.p;
                if (i3 > 0) {
                    measuredHeight2 = Math.max(i3, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i4 = e7.q;
                if (i4 > 0) {
                    measuredHeight2 = Math.min(i4, measuredHeight2);
                }
                if (!z7) {
                    if (z8) {
                        measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                    }
                } else if (z8) {
                    measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                }
                if (measuredWidth == measuredWidth2) {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                if (z) {
                    iArr[0] = measuredWidth;
                    iArr[2] = measuredHeight;
                } else {
                    iArr[0] = 0;
                    iArr[2] = 0;
                }
                if (z2) {
                    iArr[1] = measuredHeight;
                    iArr[3] = measuredWidth;
                } else {
                    iArr[1] = 0;
                    iArr[3] = 0;
                }
                i = e7.m;
                if (i > 0) {
                    measuredWidth2 = Math.max(i, measuredWidth);
                } else {
                    measuredWidth2 = measuredWidth;
                }
                i2 = e7.n;
                if (i2 > 0) {
                    measuredWidth2 = Math.min(i2, measuredWidth2);
                }
                i3 = e7.p;
                if (i3 > 0) {
                    measuredHeight2 = Math.max(i3, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i4 = e7.q;
                if (i4 > 0) {
                    measuredHeight2 = Math.min(i4, measuredHeight2);
                }
                if (!z7) {
                    if (z8) {
                        measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                    }
                } else if (z8) {
                    measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                }
                if (measuredWidth == measuredWidth2) {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
            }
            if (baseline != -1) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (measuredWidth2 == c0167f3.c) {
                z10 = true;
            } else {
                z10 = true;
            }
            c0167f3.i = z10;
            if (c0589u7.X) {
                z9 = true;
            }
            if (z9) {
                c0167f3.i = true;
            }
            c0167f3.e = measuredWidth2;
            c0167f3.f = measuredHeight2;
            c0167f3.h = z9;
            c0167f3.g = baseline;
        }
        i10 = 2;
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
        iArr[2] = i6;
        iMakeMeasureSpec = iMakeMeasureSpec3;
        z = false;
        iOrdinal = constraintWidget$DimensionBehaviour4.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i8, -2);
                iArr[3] = -2;
            } else {
                if (iOrdinal != i10) {
                    if (iOrdinal != 3) {
                        iMakeMeasureSpec2 = 0;
                        z2 = false;
                    } else {
                        int i15 = this.g;
                        if (c0478q8 != null) {
                            i5 = e7.y.e;
                        } else {
                            i5 = 0;
                        }
                        if (c0478q7 != null) {
                            i5 += e7.A.e;
                        }
                        iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i15, i8 + i5, -1);
                        iArr[3] = -1;
                    }
                    constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.d;
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.e;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = ConstraintWidget$DimensionBehaviour.b;
                    if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (z3) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    if (z4) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    c0589u7 = (C0589u7) view.getLayoutParams();
                    if (c0167f3.j) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (z) {
                            iArr[0] = measuredWidth;
                            iArr[2] = measuredHeight;
                        } else {
                            iArr[0] = 0;
                            iArr[2] = 0;
                        }
                        if (z2) {
                            iArr[1] = measuredHeight;
                            iArr[3] = measuredWidth;
                        } else {
                            iArr[1] = 0;
                            iArr[3] = 0;
                        }
                        i = e7.m;
                        if (i > 0) {
                            measuredWidth2 = Math.max(i, measuredWidth);
                        } else {
                            measuredWidth2 = measuredWidth;
                        }
                        i2 = e7.n;
                        if (i2 > 0) {
                            measuredWidth2 = Math.min(i2, measuredWidth2);
                        }
                        i3 = e7.p;
                        if (i3 > 0) {
                            measuredHeight2 = Math.max(i3, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i4 = e7.q;
                        if (i4 > 0) {
                            measuredHeight2 = Math.min(i4, measuredHeight2);
                        }
                        if (!z7) {
                            if (z8) {
                                measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                            }
                        } else if (z8) {
                            measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                        }
                        if (measuredWidth == measuredWidth2) {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (z) {
                            iArr[0] = measuredWidth;
                            iArr[2] = measuredHeight;
                        } else {
                            iArr[0] = 0;
                            iArr[2] = 0;
                        }
                        if (z2) {
                            iArr[1] = measuredHeight;
                            iArr[3] = measuredWidth;
                        } else {
                            iArr[1] = 0;
                            iArr[3] = 0;
                        }
                        i = e7.m;
                        if (i > 0) {
                            measuredWidth2 = Math.max(i, measuredWidth);
                        } else {
                            measuredWidth2 = measuredWidth;
                        }
                        i2 = e7.n;
                        if (i2 > 0) {
                            measuredWidth2 = Math.min(i2, measuredWidth2);
                        }
                        i3 = e7.p;
                        if (i3 > 0) {
                            measuredHeight2 = Math.max(i3, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i4 = e7.q;
                        if (i4 > 0) {
                            measuredHeight2 = Math.min(i4, measuredHeight2);
                        }
                        if (!z7) {
                            if (z8) {
                                measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                            }
                        } else if (z8) {
                            measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                        }
                        if (measuredWidth == measuredWidth2) {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                    }
                    if (baseline != -1) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (measuredWidth2 == c0167f3.c) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    c0167f3.i = z10;
                    if (c0589u7.X) {
                        z9 = true;
                    }
                    if (z9) {
                        c0167f3.i = true;
                    }
                    c0167f3.e = measuredWidth2;
                    c0167f3.f = measuredHeight2;
                    c0167f3.h = z9;
                    c0167f3.g = baseline;
                }
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i8, -2);
                if (e7.k == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                iArr[3] = 0;
                if (c0167f3.j) {
                    if (z11) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    if (z11) {
                    }
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(e7.g(), 1073741824);
                }
            }
            z2 = true;
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.d;
            if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
                z4 = true;
            } else {
                z4 = false;
            }
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.e;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour12 = ConstraintWidget$DimensionBehaviour.b;
            if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (z3) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (z4) {
                z8 = false;
            } else {
                z8 = false;
            }
            c0589u7 = (C0589u7) view.getLayoutParams();
            if (c0167f3.j) {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                if (z) {
                    iArr[0] = measuredWidth;
                    iArr[2] = measuredHeight;
                } else {
                    iArr[0] = 0;
                    iArr[2] = 0;
                }
                if (z2) {
                    iArr[1] = measuredHeight;
                    iArr[3] = measuredWidth;
                } else {
                    iArr[1] = 0;
                    iArr[3] = 0;
                }
                i = e7.m;
                if (i > 0) {
                    measuredWidth2 = Math.max(i, measuredWidth);
                } else {
                    measuredWidth2 = measuredWidth;
                }
                i2 = e7.n;
                if (i2 > 0) {
                    measuredWidth2 = Math.min(i2, measuredWidth2);
                }
                i3 = e7.p;
                if (i3 > 0) {
                    measuredHeight2 = Math.max(i3, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i4 = e7.q;
                if (i4 > 0) {
                    measuredHeight2 = Math.min(i4, measuredHeight2);
                }
                if (!z7) {
                    if (z8) {
                        measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                    }
                } else if (z8) {
                    measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                }
                if (measuredWidth == measuredWidth2) {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                if (z) {
                    iArr[0] = measuredWidth;
                    iArr[2] = measuredHeight;
                } else {
                    iArr[0] = 0;
                    iArr[2] = 0;
                }
                if (z2) {
                    iArr[1] = measuredHeight;
                    iArr[3] = measuredWidth;
                } else {
                    iArr[1] = 0;
                    iArr[3] = 0;
                }
                i = e7.m;
                if (i > 0) {
                    measuredWidth2 = Math.max(i, measuredWidth);
                } else {
                    measuredWidth2 = measuredWidth;
                }
                i2 = e7.n;
                if (i2 > 0) {
                    measuredWidth2 = Math.min(i2, measuredWidth2);
                }
                i3 = e7.p;
                if (i3 > 0) {
                    measuredHeight2 = Math.max(i3, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i4 = e7.q;
                if (i4 > 0) {
                    measuredHeight2 = Math.min(i4, measuredHeight2);
                }
                if (!z7) {
                    if (z8) {
                        measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                    }
                } else if (z8) {
                    measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                }
                if (measuredWidth == measuredWidth2) {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
            }
            if (baseline != -1) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (measuredWidth2 == c0167f3.c) {
                z10 = true;
            } else {
                z10 = true;
            }
            c0167f3.i = z10;
            if (c0589u7.X) {
                z9 = true;
            }
            if (z9) {
                c0167f3.i = true;
            }
            c0167f3.e = measuredWidth2;
            c0167f3.f = measuredHeight2;
            c0167f3.h = z9;
            c0167f3.g = baseline;
        }
        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
        iArr[3] = i7;
        z2 = false;
        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.d;
        if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour) {
            z4 = true;
        } else {
            z4 = false;
        }
        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.e;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour13 = ConstraintWidget$DimensionBehaviour.b;
        if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (z3) {
            z7 = false;
        } else {
            z7 = false;
        }
        if (z4) {
            z8 = false;
        } else {
            z8 = false;
        }
        c0589u7 = (C0589u7) view.getLayoutParams();
        if (c0167f3.j) {
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            baseline = view.getBaseline();
            if (z) {
                iArr[0] = measuredWidth;
                iArr[2] = measuredHeight;
            } else {
                iArr[0] = 0;
                iArr[2] = 0;
            }
            if (z2) {
                iArr[1] = measuredHeight;
                iArr[3] = measuredWidth;
            } else {
                iArr[1] = 0;
                iArr[3] = 0;
            }
            i = e7.m;
            if (i > 0) {
                measuredWidth2 = Math.max(i, measuredWidth);
            } else {
                measuredWidth2 = measuredWidth;
            }
            i2 = e7.n;
            if (i2 > 0) {
                measuredWidth2 = Math.min(i2, measuredWidth2);
            }
            i3 = e7.p;
            if (i3 > 0) {
                measuredHeight2 = Math.max(i3, measuredHeight);
            } else {
                measuredHeight2 = measuredHeight;
            }
            i4 = e7.q;
            if (i4 > 0) {
                measuredHeight2 = Math.min(i4, measuredHeight2);
            }
            if (!z7) {
                if (z8) {
                    measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                }
            } else if (z8) {
                measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
            }
            if (measuredWidth == measuredWidth2) {
                if (measuredWidth != measuredWidth2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                measuredWidth2 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
            } else {
                if (measuredWidth != measuredWidth2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                measuredWidth2 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
            }
        } else {
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            baseline = view.getBaseline();
            if (z) {
                iArr[0] = measuredWidth;
                iArr[2] = measuredHeight;
            } else {
                iArr[0] = 0;
                iArr[2] = 0;
            }
            if (z2) {
                iArr[1] = measuredHeight;
                iArr[3] = measuredWidth;
            } else {
                iArr[1] = 0;
                iArr[3] = 0;
            }
            i = e7.m;
            if (i > 0) {
                measuredWidth2 = Math.max(i, measuredWidth);
            } else {
                measuredWidth2 = measuredWidth;
            }
            i2 = e7.n;
            if (i2 > 0) {
                measuredWidth2 = Math.min(i2, measuredWidth2);
            }
            i3 = e7.p;
            if (i3 > 0) {
                measuredHeight2 = Math.max(i3, measuredHeight);
            } else {
                measuredHeight2 = measuredHeight;
            }
            i4 = e7.q;
            if (i4 > 0) {
                measuredHeight2 = Math.min(i4, measuredHeight2);
            }
            if (!z7) {
                if (z8) {
                    measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
                }
            } else if (z8) {
                measuredHeight2 = (int) ((measuredWidth2 / e7.M) + 0.5f);
            }
            if (measuredWidth == measuredWidth2) {
                if (measuredWidth != measuredWidth2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                measuredWidth2 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
            } else {
                if (measuredWidth != measuredWidth2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                measuredWidth2 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
            }
        }
        if (baseline != -1) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (measuredWidth2 == c0167f3.c) {
            z10 = true;
        } else {
            z10 = true;
        }
        c0167f3.i = z10;
        if (c0589u7.X) {
            z9 = true;
        }
        if (z9) {
            c0167f3.i = true;
        }
        c0167f3.e = measuredWidth2;
        c0167f3.f = measuredHeight2;
        c0167f3.h = z9;
        c0167f3.g = baseline;
    }
}
