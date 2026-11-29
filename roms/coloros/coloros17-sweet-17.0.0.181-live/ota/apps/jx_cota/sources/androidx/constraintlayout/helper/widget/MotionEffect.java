package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
import java.util.ArrayList;
import java.util.HashMap;
import pa.d;
import t.a0;
import t.d0;
import t.e;
import t.i;
import t.n;
import t.x;

/* JADX INFO: loaded from: classes.dex */
public class MotionEffect extends MotionHelper {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f952m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f953n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f954o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f955p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f956q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f957r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f958s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f959t;

    public MotionEffect(Context context) {
        super(context);
        this.f952m = 0.1f;
        this.f953n = 49;
        this.f954o = 50;
        this.f955p = 0;
        this.f956q = 0;
        this.f957r = true;
        this.f958s = -1;
        this.f959t = -1;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0204  */
    /* JADX WARN: Code duplicated, block: B:102:0x0212  */
    /* JADX WARN: Code duplicated, block: B:106:0x0236  */
    /* JADX WARN: Code duplicated, block: B:107:0x023c A[LOOP:3: B:101:0x0210->B:107:0x023c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x0243 A[EDGE_INSN: B:119:0x0243->B:108:0x0243 BREAK  A[LOOP:3: B:101:0x0210->B:107:0x023c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0224 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0193  */
    /* JADX WARN: Code duplicated, block: B:60:0x0198  */
    /* JADX WARN: Code duplicated, block: B:92:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fe  */
    @Override // androidx.constraintlayout.motion.widget.MotionHelper
    public final void r(MotionLayout motionLayout, HashMap map) {
        e eVar;
        e eVar2;
        e eVar3;
        int i7;
        int i10;
        int i11;
        View[] viewArr;
        int i12;
        a0 a0Var;
        ArrayList arrayList;
        int size;
        int i13;
        int i14;
        d0 d0Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i15;
        int i16;
        MotionEffect motionEffect = this;
        HashMap map2 = map;
        View[] viewArrJ = motionEffect.j((ConstraintLayout) motionEffect.getParent());
        if (viewArrJ == null) {
            Log.v("FadeMove", d.h() + " views = null");
            return;
        }
        e eVar4 = new e();
        e eVar5 = new e();
        eVar4.g(Float.valueOf(motionEffect.f952m), "alpha");
        eVar5.g(Float.valueOf(motionEffect.f952m), "alpha");
        int i17 = motionEffect.f953n;
        eVar4.f9154a = i17;
        eVar5.f9154a = motionEffect.f954o;
        i iVar = new i();
        iVar.f9154a = i17;
        iVar.f9212m = 0;
        iVar.g(0, "percentX");
        iVar.g(0, "percentY");
        i iVar2 = new i();
        iVar2.f9154a = motionEffect.f954o;
        iVar2.f9212m = 0;
        int i18 = 1;
        iVar2.g(1, "percentX");
        iVar2.g(1, "percentY");
        e eVar6 = null;
        if (motionEffect.f955p > 0) {
            eVar = new e();
            eVar2 = new e();
            eVar.g(Integer.valueOf(motionEffect.f955p), "translationX");
            eVar.f9154a = motionEffect.f954o;
            eVar2.g(0, "translationX");
            eVar2.f9154a = motionEffect.f954o - 1;
        } else {
            eVar = null;
            eVar2 = null;
        }
        if (motionEffect.f956q > 0) {
            eVar6 = new e();
            eVar3 = new e();
            eVar6.g(Integer.valueOf(motionEffect.f956q), "translationY");
            eVar6.f9154a = motionEffect.f954o;
            eVar3.g(0, "translationY");
            eVar3.f9154a = motionEffect.f954o - 1;
        } else {
            eVar3 = null;
        }
        int i19 = motionEffect.f959t;
        if (i19 == -1) {
            int[] iArr = new int[4];
            int i20 = 0;
            i10 = 3;
            i11 = 2;
            while (i20 < viewArrJ.length) {
                n nVar = (n) map2.get(viewArrJ[i20]);
                if (nVar == null) {
                    i16 = i20;
                    i15 = i18;
                } else {
                    i15 = i18;
                    x xVar = nVar.f9235g;
                    float f2 = xVar.f9291e;
                    x xVar2 = nVar.f9234f;
                    i16 = i20;
                    float f10 = f2 - xVar2.f9291e;
                    float f11 = xVar.f9292f - xVar2.f9292f;
                    if (f11 < 0.0f) {
                        iArr[i15] = iArr[i15] + 1;
                    }
                    if (f11 > 0.0f) {
                        iArr[0] = iArr[0] + 1;
                    }
                    if (f10 > 0.0f) {
                        iArr[3] = iArr[3] + 1;
                    }
                    if (f10 < 0.0f) {
                        iArr[2] = iArr[2] + 1;
                    }
                }
                i20 = i16 + 1;
                i18 = i15;
            }
            i7 = i18;
            int i21 = iArr[0];
            i19 = 0;
            for (int i22 = i7; i22 < 4; i22++) {
                int i23 = iArr[i22];
                if (i21 < i23) {
                    i21 = i23;
                    i19 = i22;
                }
            }
        } else {
            i7 = 1;
            i10 = 3;
            i11 = 2;
        }
        int i24 = 0;
        while (i24 < viewArrJ.length) {
            n nVar2 = (n) map2.get(viewArrJ[i24]);
            if (nVar2 == null) {
                viewArr = viewArrJ;
            } else {
                x xVar3 = nVar2.f9235g;
                float f12 = xVar3.f9291e;
                x xVar4 = nVar2.f9234f;
                viewArr = viewArrJ;
                float f13 = f12 - xVar4.f9291e;
                float f14 = xVar3.f9292f - xVar4.f9292f;
                if (i19 == 0) {
                    if (f14 <= 0.0f || (motionEffect.f957r && f13 != 0.0f)) {
                        i12 = motionEffect.f958s;
                        if (i12 == -1) {
                            nVar2.a(eVar4);
                            nVar2.a(eVar5);
                            nVar2.a(iVar);
                            nVar2.a(iVar2);
                            if (motionEffect.f955p > 0) {
                                nVar2.a(eVar);
                                nVar2.a(eVar2);
                            }
                            if (motionEffect.f956q > 0) {
                                nVar2.a(eVar6);
                                nVar2.a(eVar3);
                            }
                        } else {
                            a0Var = motionLayout.f964a;
                            if (a0Var != null) {
                                arrayList = (ArrayList) a0Var.f9127q.f5639c;
                                size = arrayList.size();
                                i13 = 0;
                                while (true) {
                                    if (i13 < size) {
                                        Object obj = arrayList.get(i13);
                                        i14 = i13 + 1;
                                        d0Var = (d0) obj;
                                        arrayList2 = arrayList;
                                        if (d0Var.f9169a == i12) {
                                            arrayList3 = (ArrayList) d0Var.f9173f.f9203a.get(-1);
                                            if (arrayList3 == null) {
                                                break;
                                            }
                                            nVar2.f9250w.addAll(arrayList3);
                                            break;
                                        }
                                        arrayList = arrayList2;
                                        i13 = i14;
                                    }
                                }
                            }
                        }
                        i24++;
                        map2 = map;
                        viewArrJ = viewArr;
                        i10 = 3;
                        i11 = 2;
                        i7 = 1;
                        motionEffect = this;
                    }
                } else if (i19 == i7) {
                    if (f14 >= 0.0f || (motionEffect.f957r && f13 != 0.0f)) {
                        i12 = motionEffect.f958s;
                        if (i12 == -1) {
                            nVar2.a(eVar4);
                            nVar2.a(eVar5);
                            nVar2.a(iVar);
                            nVar2.a(iVar2);
                            if (motionEffect.f955p > 0) {
                                nVar2.a(eVar);
                                nVar2.a(eVar2);
                            }
                            if (motionEffect.f956q > 0) {
                                nVar2.a(eVar6);
                                nVar2.a(eVar3);
                            }
                        } else {
                            a0Var = motionLayout.f964a;
                            if (a0Var != null) {
                                arrayList = (ArrayList) a0Var.f9127q.f5639c;
                                size = arrayList.size();
                                i13 = 0;
                                while (true) {
                                    if (i13 < size) {
                                        Object obj2 = arrayList.get(i13);
                                        i14 = i13 + 1;
                                        d0Var = (d0) obj2;
                                        arrayList2 = arrayList;
                                        if (d0Var.f9169a == i12) {
                                            arrayList3 = (ArrayList) d0Var.f9173f.f9203a.get(-1);
                                            if (arrayList3 == null) {
                                                nVar2.f9250w.addAll(arrayList3);
                                                break;
                                                break;
                                            } else {
                                                break;
                                                break;
                                            }
                                        }
                                        arrayList = arrayList2;
                                        i13 = i14;
                                    }
                                }
                            }
                        }
                        i24++;
                        map2 = map;
                        viewArrJ = viewArr;
                        i10 = 3;
                        i11 = 2;
                        i7 = 1;
                        motionEffect = this;
                    }
                } else if (i19 != i11) {
                    if (i19 != i10 || f13 <= 0.0f || (motionEffect.f957r && f14 != 0.0f)) {
                        i12 = motionEffect.f958s;
                        if (i12 == -1) {
                            nVar2.a(eVar4);
                            nVar2.a(eVar5);
                            nVar2.a(iVar);
                            nVar2.a(iVar2);
                            if (motionEffect.f955p > 0) {
                                nVar2.a(eVar);
                                nVar2.a(eVar2);
                            }
                            if (motionEffect.f956q > 0) {
                                nVar2.a(eVar6);
                                nVar2.a(eVar3);
                            }
                        } else {
                            a0Var = motionLayout.f964a;
                            if (a0Var != null) {
                                arrayList = (ArrayList) a0Var.f9127q.f5639c;
                                size = arrayList.size();
                                i13 = 0;
                                while (true) {
                                    if (i13 < size) {
                                        Object obj3 = arrayList.get(i13);
                                        i14 = i13 + 1;
                                        d0Var = (d0) obj3;
                                        arrayList2 = arrayList;
                                        if (d0Var.f9169a == i12) {
                                            arrayList3 = (ArrayList) d0Var.f9173f.f9203a.get(-1);
                                            if (arrayList3 == null) {
                                                nVar2.f9250w.addAll(arrayList3);
                                                break;
                                                break;
                                            } else {
                                                break;
                                                break;
                                            }
                                        }
                                        arrayList = arrayList2;
                                        i13 = i14;
                                    }
                                }
                            }
                        }
                    }
                    i24++;
                    map2 = map;
                    viewArrJ = viewArr;
                    i10 = 3;
                    i11 = 2;
                    i7 = 1;
                    motionEffect = this;
                } else if (f13 >= 0.0f || (motionEffect.f957r && f14 != 0.0f)) {
                    i12 = motionEffect.f958s;
                    if (i12 == -1) {
                        nVar2.a(eVar4);
                        nVar2.a(eVar5);
                        nVar2.a(iVar);
                        nVar2.a(iVar2);
                        if (motionEffect.f955p > 0) {
                            nVar2.a(eVar);
                            nVar2.a(eVar2);
                        }
                        if (motionEffect.f956q > 0) {
                            nVar2.a(eVar6);
                            nVar2.a(eVar3);
                        }
                    } else {
                        a0Var = motionLayout.f964a;
                        if (a0Var != null) {
                            arrayList = (ArrayList) a0Var.f9127q.f5639c;
                            size = arrayList.size();
                            i13 = 0;
                            while (true) {
                                if (i13 < size) {
                                    Object obj4 = arrayList.get(i13);
                                    i14 = i13 + 1;
                                    d0Var = (d0) obj4;
                                    arrayList2 = arrayList;
                                    if (d0Var.f9169a == i12) {
                                        arrayList3 = (ArrayList) d0Var.f9173f.f9203a.get(-1);
                                        if (arrayList3 == null) {
                                            nVar2.f9250w.addAll(arrayList3);
                                            break;
                                            break;
                                        } else {
                                            break;
                                            break;
                                        }
                                    }
                                    arrayList = arrayList2;
                                    i13 = i14;
                                }
                            }
                        }
                    }
                    i24++;
                    map2 = map;
                    viewArrJ = viewArr;
                    i10 = 3;
                    i11 = 2;
                    i7 = 1;
                    motionEffect = this;
                }
            }
            i24++;
            map2 = map;
            viewArrJ = viewArr;
            i10 = 3;
            i11 = 2;
            i7 = 1;
            motionEffect = this;
        }
    }

    public final void s(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MotionEffect);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.MotionEffect_motionEffect_start) {
                    int i10 = typedArrayObtainStyledAttributes.getInt(index, this.f953n);
                    this.f953n = i10;
                    this.f953n = Math.max(Math.min(i10, 99), 0);
                } else if (index == R$styleable.MotionEffect_motionEffect_end) {
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f954o);
                    this.f954o = i11;
                    this.f954o = Math.max(Math.min(i11, 99), 0);
                } else if (index == R$styleable.MotionEffect_motionEffect_translationX) {
                    this.f955p = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f955p);
                } else if (index == R$styleable.MotionEffect_motionEffect_translationY) {
                    this.f956q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f956q);
                } else if (index == R$styleable.MotionEffect_motionEffect_alpha) {
                    this.f952m = typedArrayObtainStyledAttributes.getFloat(index, this.f952m);
                } else if (index == R$styleable.MotionEffect_motionEffect_move) {
                    this.f959t = typedArrayObtainStyledAttributes.getInt(index, this.f959t);
                } else if (index == R$styleable.MotionEffect_motionEffect_strict) {
                    this.f957r = typedArrayObtainStyledAttributes.getBoolean(index, this.f957r);
                } else if (index == R$styleable.MotionEffect_motionEffect_viewTransition) {
                    this.f958s = typedArrayObtainStyledAttributes.getResourceId(index, this.f958s);
                }
            }
            int i12 = this.f953n;
            int i13 = this.f954o;
            if (i12 == i13) {
                if (i12 > 0) {
                    this.f953n = i12 - 1;
                } else {
                    this.f954o = i13 + 1;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public MotionEffect(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f952m = 0.1f;
        this.f953n = 49;
        this.f954o = 50;
        this.f955p = 0;
        this.f956q = 0;
        this.f957r = true;
        this.f958s = -1;
        this.f959t = -1;
        s(context, attributeSet);
    }

    public MotionEffect(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f952m = 0.1f;
        this.f953n = 49;
        this.f954o = 50;
        this.f955p = 0;
        this.f956q = 0;
        this.f957r = true;
        this.f958s = -1;
        this.f959t = -1;
        s(context, attributeSet);
    }
}
