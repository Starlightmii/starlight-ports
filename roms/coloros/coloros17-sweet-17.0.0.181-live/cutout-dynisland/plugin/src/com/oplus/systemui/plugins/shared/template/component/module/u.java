package com.oplus.systemui.plugins.shared.template.component.module;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.C0299jo;
import com.oplus.systemui.plugins.r8.C0388n1;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.T7;
import com.oplus.systemui.plugins.r8.X;
import com.oplus.systemui.plugins.shared.template.component.model.H;
import com.oplus.systemui.plugins.shared.template.component.model.M;
import com.oplus.systemui.plugins.shared.template.component.model.N;
import com.oplus.systemui.plugins.shared.template.component.model.O;
import com.oplus.systemui.plugins.shared.template.component.model.ProgressModel$TrackPosition;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomProgressBarView;
import com.oplus.systemui.plugins.shared.template.component.view.ProgressBarSubView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeSet;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends AbstractC0863a {
    public final CustomProgressBarView c;
    public final Lm d;
    public final boolean e;
    public s f;
    public final int g;

    public u(Context context, ViewGroup root, CustomProgressBarView progressView, Lm isAlwaysOnDisplayMode, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(progressView, "progressView");
        Intrinsics.checkNotNullParameter(isAlwaysOnDisplayMode, "isAlwaysOnDisplayMode");
        Intrinsics.checkNotNullParameter("progress", "name");
        this.c = progressView;
        this.d = isAlwaysOnDisplayMode;
        this.e = z;
        this.g = T7.a(context, R.color.default_progress_color);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void f(boolean z) {
        this.a = z;
        q();
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void g(boolean z) {
        this.b = z;
        q();
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final Class j() {
        return O.class;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final String k() {
        return "progress";
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void l() {
        CustomProgressBarView customProgressBarView = this.c;
        customProgressBarView.a();
        customProgressBarView.setVisibility(8);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void n() {
        this.c.setVisibility(0);
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0480  */
    /* JADX WARN: Code duplicated, block: B:137:0x0485  */
    /* JADX WARN: Code duplicated, block: B:143:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:147:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:166:0x0525  */
    /* JADX WARN: Code duplicated, block: B:169:0x0535  */
    /* JADX WARN: Code duplicated, block: B:177:0x057d  */
    /* JADX WARN: Code duplicated, block: B:184:0x0596  */
    /* JADX WARN: Code duplicated, block: B:196:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:199:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:201:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:203:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:204:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:206:0x064b  */
    /* JADX WARN: Code duplicated, block: B:208:0x065b  */
    /* JADX WARN: Code duplicated, block: B:210:0x0671  */
    /* JADX WARN: Code duplicated, block: B:213:0x068f  */
    /* JADX WARN: Code duplicated, block: B:222:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:224:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:227:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:232:0x0709  */
    /* JADX WARN: Code duplicated, block: B:234:0x0710  */
    /* JADX WARN: Code duplicated, block: B:237:0x0723 A[LOOP:0: B:233:0x070e->B:237:0x0723, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:244:0x0720 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0107  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [int] */
    /* JADX WARN: Type inference failed for: r15v7 */
    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void b(O data) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i;
        boolean z;
        Drawable drawable;
        int i2;
        int i3;
        s model;
        com.oplus.systemui.plugins.shared.template.component.model.w wVar;
        com.oplus.systemui.plugins.shared.template.component.model.r rVar;
        ArrayList arrayList4;
        int i4;
        boolean z2;
        CustomProgressBarView customProgressBarView;
        CustomLottieView customLottieView;
        C0388n1 c0388n1;
        int currentProgress;
        long jF;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        C0388n1 c0388n2;
        ProgressBarSubView progressBarSubView;
        ValueAnimator valueAnimator;
        ?? points;
        int size;
        ?? r15;
        Object obj;
        int i5;
        boolean z8;
        ProgressBarSubView progressBarSubView2;
        int i6;
        boolean z9;
        Object obj2;
        int i7;
        int i8;
        ArrayList arrayList5;
        Iterator it;
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList6 = new ArrayList();
        boolean z10 = data.h;
        H h = data.a;
        if (h == null) {
            h = null;
        }
        Drawable drawable2 = h != null ? h.a : null;
        ArrayList segments = new ArrayList();
        ArrayList points2 = new ArrayList();
        ArrayList arrayList7 = data.d;
        boolean zIsEmpty = arrayList7.isEmpty();
        boolean z11 = !zIsEmpty;
        ArrayList arrayList8 = data.j;
        boolean zP = p(arrayList8);
        int i9 = Build.VERSION.SDK_INT;
        int iM = this.g;
        int i10 = data.e;
        if (i9 >= 36) {
            ArrayList arrayList9 = data.c;
            if (data.i) {
                if (!arrayList9.isEmpty()) {
                    iM = com.heytap.log.core.bean.b.M(((N) arrayList9.get(0)).b);
                }
                arrayList = arrayList8;
                i2 = iM;
                arrayList2 = segments;
                arrayList3 = points2;
                i = 0;
                i3 = 0;
                drawable = null;
                z = false;
            } else {
                segments.addAll(arrayList9);
                points2.addAll(arrayList7);
                ArrayList arrayList10 = new ArrayList();
                int size2 = segments.size();
                Drawable drawable3 = drawable2;
                int i11 = 0;
                int i12 = 0;
                while (i11 < size2) {
                    N n = (N) segments.get(i11);
                    i11++;
                    int i13 = n.a;
                    if (i13 >= 0) {
                        try {
                            int iAddExact = Math.addExact(i12, i13);
                            int i14 = size2;
                            arrayList10.add(new N(n.a, n.b, n.c));
                            size2 = i14;
                            i12 = iAddExact;
                        } catch (ArithmeticException unused) {
                            arrayList10.clear();
                            i12 = 100;
                        }
                    }
                }
                if (arrayList10.isEmpty()) {
                    arrayList10.add(new N(100, iM, null));
                    i6 = 100;
                } else {
                    if (arrayList10.size() > 10) {
                        if (arrayList10.isEmpty()) {
                            z9 = true;
                        } else {
                            int i15 = ((N) L6.b0(arrayList10)).b;
                            int size3 = arrayList10.size();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size3) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = arrayList10.get(i16);
                                i16++;
                                int i17 = size3;
                                if (((N) obj2).b != i15) {
                                    break;
                                } else {
                                    size3 = i17;
                                }
                            }
                            if (((N) obj2) != null) {
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                        }
                        int i18 = ((N) L6.b0(arrayList10)).b;
                        arrayList10.clear();
                        if (!z9) {
                            i18 = iM;
                        }
                        arrayList10.add(new N(i12, i18, null));
                    }
                    i6 = i12;
                }
                segments.clear();
                segments.addAll(arrayList10);
                ArrayList arrayList11 = new ArrayList(I6.W(segments));
                int i19 = 0;
                for (int size4 = segments.size(); i19 < size4; size4 = size4) {
                    Object obj3 = segments.get(i19);
                    i19++;
                    N n2 = (N) obj3;
                    n2.b = com.heytap.log.core.bean.b.M(n2.b);
                    arrayList11.add(Unit.a);
                }
                int iMin = Math.min(i10, Math.max(i6, 0));
                ArrayList arrayList12 = new ArrayList();
                int size5 = points2.size();
                int i20 = 0;
                while (true) {
                    if (i20 >= size5) {
                        i7 = iM;
                        break;
                    }
                    Object obj4 = points2.get(i20);
                    int i21 = i20 + 1;
                    M m = (M) obj4;
                    int i22 = size5;
                    i7 = iM;
                    arrayList12.add(new M(m.a, m.b, m.c, m.d));
                    if (arrayList12.size() == 5) {
                        break;
                    }
                    size5 = i22;
                    i20 = i21;
                    iM = i7;
                }
                points2.clear();
                points2.addAll(arrayList12);
                if (data.k == 1 && !segments.isEmpty()) {
                    int i23 = ((N) L6.b0(segments)).b;
                    int size6 = segments.size();
                    int i24 = 0;
                    while (i24 < size6) {
                        Object obj5 = segments.get(i24);
                        i24++;
                        ((N) obj5).b = i23;
                    }
                    ArrayList arrayList13 = new ArrayList(I6.W(points2));
                    int size7 = points2.size();
                    for (int i25 = 0; i25 < size7; i25++) {
                        M m2 = (M) points2.get(i25);
                        arrayList13.add(new M(m2.a, m2.b, i23, m2.d));
                        size7 = size7;
                    }
                    points2.clear();
                    points2.addAll(arrayList13);
                }
                N n3 = (N) L6.c0(segments);
                int iIntValue = ((Number) com.heytap.log.core.bean.b.G(arrayList8, n3 != null ? n3.b : i7).d()).intValue();
                Intrinsics.checkNotNullParameter(segments, "segments");
                Intrinsics.checkNotNullParameter(points2, "points");
                if (Build.VERSION.SDK_INT >= 36) {
                    int size8 = segments.size();
                    int i26 = 0;
                    int i27 = 0;
                    while (i27 < size8) {
                        Object obj6 = segments.get(i27);
                        i27++;
                        i26 += ((N) obj6).a;
                    }
                    if (i6 == i26) {
                        int size9 = segments.size();
                        int i28 = 0;
                        while (true) {
                            if (i28 >= size9) {
                                if (iMin >= 0 && iMin <= i6) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    ArrayList arrayList14 = new ArrayList(I6.W(segments));
                                    int size10 = segments.size();
                                    int i29 = 0;
                                    int i30 = 0;
                                    while (i30 < size10) {
                                        Object obj7 = segments.get(i30);
                                        i30++;
                                        int i31 = size10;
                                        N n4 = (N) obj7;
                                        int i32 = i29;
                                        linkedHashMap.put(Integer.valueOf(i32), n4);
                                        i29 = i32 + n4.a;
                                        arrayList14.add(Unit.a);
                                        size10 = i31;
                                    }
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    ArrayList arrayList15 = new ArrayList(I6.W(points2));
                                    int size11 = points2.size();
                                    int i33 = 0;
                                    while (i33 < size11) {
                                        Object obj8 = points2.get(i33);
                                        i33++;
                                        int i34 = size11;
                                        M m3 = (M) obj8;
                                        arrayList15.add((M) linkedHashMap2.put(Integer.valueOf(m3.a), m3));
                                        arrayList8 = arrayList8;
                                        size11 = i34;
                                    }
                                    arrayList = arrayList8;
                                    TreeSet<Integer> treeSet = new TreeSet(linkedHashMap.keySet());
                                    treeSet.addAll(linkedHashMap2.keySet());
                                    Iterator it2 = treeSet.iterator();
                                    int iIntValue2 = 0;
                                    while (it2.hasNext()) {
                                        Integer num = (Integer) it2.next();
                                        if (num != null && num.intValue() == 0) {
                                            it = it2;
                                        } else {
                                            it = it2;
                                            if (num.intValue() < i6) {
                                                if (linkedHashMap.containsKey(num)) {
                                                    iIntValue2 = num.intValue();
                                                    it2 = it;
                                                } else {
                                                    N n5 = (N) linkedHashMap.get(Integer.valueOf(iIntValue2));
                                                    if (n5 != null) {
                                                        int i35 = iIntValue2;
                                                        N n6 = new N(num.intValue() - i35, n5.b, null);
                                                        int i36 = i35 + n5.a;
                                                        Intrinsics.checkNotNull(num);
                                                        N n7 = new N(i36 - num.intValue(), n5.b, null);
                                                        linkedHashMap.put(Integer.valueOf(i35), n6);
                                                        linkedHashMap.put(num, n7);
                                                        iIntValue2 = num.intValue();
                                                        it2 = it;
                                                    }
                                                    iIntValue = iIntValue;
                                                    segments = segments;
                                                    points2 = points2;
                                                }
                                            }
                                        }
                                        it2 = it;
                                        iIntValue2 = iIntValue2;
                                        iIntValue = iIntValue;
                                        segments = segments;
                                        points2 = points2;
                                    }
                                    i8 = iIntValue;
                                    arrayList2 = segments;
                                    arrayList3 = points2;
                                    com.oplus.systemui.plugins.common.util.o.d("Template", "ProgressModule", "startToSegmentMap :" + linkedHashMap + ", positionToPointMap :" + linkedHashMap2 + ",sortedPos:" + treeSet + " ,splitSegmentsByPoints：" + linkedHashMap + " ,progressMax:" + i6, null, 8);
                                    ArrayList arrayList16 = new ArrayList();
                                    for (Integer num2 : treeSet) {
                                        M m4 = (M) linkedHashMap2.get(num2);
                                        if (m4 != null) {
                                            arrayList16.add(new r(m4.c, m4.b));
                                        }
                                        N n8 = (N) linkedHashMap.get(num2);
                                        if (n8 != null) {
                                            int i37 = n8.a;
                                            arrayList16.add(new t(i37 / i6, n8.b, i37));
                                        }
                                    }
                                    arrayList5 = arrayList16;
                                    break;
                                }
                                arrayList = arrayList8;
                                i8 = iIntValue;
                                arrayList2 = segments;
                                arrayList3 = points2;
                                com.oplus.systemui.plugins.common.util.o.j("Template", "ProgressModule", "Invalid progress : " + iMin, 8);
                                arrayList5 = new ArrayList();
                                break;
                            }
                            Object obj9 = segments.get(i28);
                            i28++;
                            int i38 = ((N) obj9).a;
                            if (i38 < 0) {
                                com.oplus.systemui.plugins.common.util.o.j("Template", "ProgressModule", "Invalid segment length : " + i38, 8);
                                arrayList5 = new ArrayList();
                            }
                        }
                    } else {
                        com.oplus.systemui.plugins.common.util.o.j("Template", "ProgressModule", "Invalid progressMax : " + i6, 8);
                        arrayList5 = new ArrayList();
                    }
                    arrayList = arrayList8;
                    i8 = iIntValue;
                    arrayList2 = segments;
                    arrayList3 = points2;
                    break;
                } else {
                    arrayList = arrayList8;
                    i8 = iIntValue;
                    arrayList2 = segments;
                    arrayList3 = points2;
                    arrayList5 = new ArrayList();
                }
                arrayList6.addAll(arrayList5);
                i3 = i6;
                i = iMin;
                z = z10;
                drawable = drawable3;
                i2 = i8;
            }
            wVar = data.g;
            if (wVar != null) {
                rVar = wVar.a;
            } else {
                rVar = null;
            }
            ProgressModel$TrackPosition position = data.b;
            arrayList4 = arrayList3;
            model = new s(arrayList6, i, i3, drawable, z, iM, arrayList2, arrayList4, position, data.f, data.k, z11, arrayList, zP, i2, this.e, rVar);
            ArrayList arrayList17 = arrayList;
            i4 = i;
            if (this.a || !p(arrayList17)) {
                z2 = false;
            } else {
                z2 = true;
            }
            customProgressBarView = this.c;
            customProgressBarView.setCanStartAnimation(z2);
            if (drawable == null && iM == 0) {
                CustomLottieView customLottieView2 = customProgressBarView.c;
                if (customLottieView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
                    customLottieView2 = null;
                }
                customLottieView2.setImageDrawable(drawable);
                CustomLottieView customLottieView3 = customProgressBarView.c;
                if (customLottieView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
                    customLottieView3 = null;
                }
                customLottieView3.setVisibility(0);
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                customProgressBarView.f = (intrinsicWidth <= 0 || intrinsicHeight <= 0) ? 0 : (int) (intrinsicWidth * (customProgressBarView.getContext().getResources().getDimensionPixelSize(R.dimen.notification_progress_tracker_height) / intrinsicHeight));
                C0388n1 c0388n3 = customProgressBarView.e;
                if (c0388n3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tracker");
                    c0388n3 = null;
                }
                c0388n3.o();
            } else {
                drawable = drawable;
                z = z;
                customLottieView = customProgressBarView.c;
                if (customLottieView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
                    customLottieView = null;
                }
                customLottieView.setVisibility(8);
                customProgressBarView.f = 0;
                c0388n1 = customProgressBarView.e;
                if (c0388n1 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tracker");
                    c0388n1 = null;
                }
                ((CustomLottieView) c0388n1.d).setTranslationY(0.0f);
                ((ProgressBarSubView) c0388n1.c).removeCallbacks((com.oplus.systemui.plugins.seedling.data.interactor.a) c0388n1.f);
            }
            customProgressBarView.a();
            currentProgress = customProgressBarView.getCurrentProgress();
            int i39 = ProgressBarSubView.Q;
            jF = (long) (1000 * (com.heytap.log.strategy.f.F(i4, i3) - com.heytap.log.strategy.f.F(currentProgress, i3)));
            Intrinsics.checkNotNullParameter(model, "model");
            int i40 = iM;
            String strC = CustomProgressBarView.c(model);
            str = customProgressBarView.l;
            if (str != null || Intrinsics.areEqual(str, strC)) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.f = model;
            boolean zBooleanValue = ((Boolean) this.d.getValue()).booleanValue();
            if (z && drawable == null) {
                z4 = false;
            } else {
                z4 = true;
            }
            boolean zIsShown = customProgressBarView.isShown();
            if (i4 <= currentProgress && jF > 0 && i40 == 0 && z4 && !zBooleanValue && z3 && zIsShown) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z12 = z3;
            z6 = z5;
            if (z6) {
                customProgressBarView.setProgressMax(i3);
                Intrinsics.checkNotNullParameter(model, "model");
                if (customProgressBarView.isAttachedToWindow()) {
                    z7 = false;
                    z8 = true;
                } else if (customProgressBarView.isShown()) {
                    int currentProgress2 = customProgressBarView.getCurrentProgress();
                    currentProgress = currentProgress;
                    int iE = AbstractC0594uc.e(i4, 0, i3);
                    customProgressBarView.j = currentProgress2;
                    arrayList4 = arrayList4;
                    StringBuilder sbN = com.heytap.log.a.n("startProgressAnimator (", currentProgress2, iE, "->", ") hasNodes=");
                    sbN.append(z11);
                    sbN.append(" duration=");
                    sbN.append(jF);
                    sbN.append(" conicLight=");
                    sbN.append(zP);
                    com.oplus.systemui.plugins.common.util.o.t("Template", "CustomProgressBarView", sbN.toString());
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setInterpolator(new C0057b4(2));
                    valueAnimatorOfFloat.setDuration(jF);
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                    valueAnimatorOfFloat.addListener(new C0299jo(12, customProgressBarView, model));
                    valueAnimatorOfFloat.addUpdateListener(new com.oplus.systemui.plugins.shared.template.component.view.d(currentProgress2, iE, customProgressBarView, model));
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "apply(...)");
                    customProgressBarView.i = valueAnimatorOfFloat;
                    s sVarB = CustomProgressBarView.b(model, currentProgress2);
                    z7 = false;
                    customProgressBarView.d(sVarB, false);
                    progressBarSubView2 = customProgressBarView.b;
                    if (progressBarSubView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                        progressBarSubView2 = null;
                    }
                    progressBarSubView2.post(new com.oplus.systemui.livealert.classic.source.d(26, customProgressBarView, valueAnimatorOfFloat));
                } else {
                    z8 = true;
                    z7 = false;
                }
                customProgressBarView.d(model, z8);
                customProgressBarView.setCurProgress(i4);
                customProgressBarView.setProgressMax(i3);
                customProgressBarView.h = com.heytap.log.strategy.f.F(i4, i3);
            } else {
                currentProgress = currentProgress;
                arrayList4 = arrayList4;
                z7 = false;
                customProgressBarView.d(model, true);
                customProgressBarView.setCurProgress(i4);
                customProgressBarView.setProgressMax(i3);
                customProgressBarView.h = com.heytap.log.strategy.f.F(i4, i3);
            }
            Intrinsics.checkNotNullParameter(position, "position");
            c0388n2 = customProgressBarView.e;
            if (c0388n2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tracker");
                c0388n2 = null;
            }
            c0388n2.getClass();
            Intrinsics.checkNotNullParameter(position, "position");
            c0388n2.e = position;
            c0388n2.o();
            if (!zIsEmpty || i40 == 0) {
                progressBarSubView = customProgressBarView.b;
                if (progressBarSubView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    progressBarSubView = null;
                }
                valueAnimator = progressBarSubView.E;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                progressBarSubView.E = null;
            } else {
                ProgressBarSubView progressBarSubView3 = customProgressBarView.b;
                if (progressBarSubView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    progressBarSubView3 = null;
                }
                progressBarSubView3.getClass();
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat2.setDuration(800L);
                valueAnimatorOfFloat2.addUpdateListener(new com.oplus.systemui.plugins.seedling.util.k(3, progressBarSubView3, valueAnimatorOfFloat2));
                valueAnimatorOfFloat2.addListener(new X(16, progressBarSubView3));
                progressBarSubView3.E = valueAnimatorOfFloat2;
            }
            boolean z13 = this.a;
            boolean z14 = this.b;
            boolean zV = com.heytap.log.core.bean.b.v(arrayList17);
            int size12 = arrayList17.size();
            points = arrayList4;
            Intrinsics.checkNotNullParameter(points, "points");
            if (!points.isEmpty()) {
                size = points.size();
                r15 = z7;
                while (r15 < size) {
                    obj = points.get(r15);
                    i5 = r15 + 1;
                    if (((M) obj).a == i4) {
                        z7 = true;
                    } else {
                        r15 = i5;
                    }
                }
                z7 = false;
            }
            StringBuilder sbN2 = com.heytap.log.a.n("bind progress=", i4, currentProgress, " current=", " animate=");
            sbN2.append(z6);
            sbN2.append(" duration=");
            sbN2.append(jF);
            sbN2.append(" structureUnchanged=");
            sbN2.append(z12);
            sbN2.append(" styleAllowsAnimate=");
            sbN2.append(z4);
            sbN2.append(" isDisplaying=");
            sbN2.append(zIsShown);
            sbN2.append(" moduleAnim=");
            sbN2.append(z13);
            sbN2.append(" isAod=");
            sbN2.append(zBooleanValue);
            sbN2.append(" enableOtherLight=");
            sbN2.append(z14);
            sbN2.append(" conicLight=");
            sbN2.append(zP);
            sbN2.append(" hasConicType=");
            sbN2.append(zV);
            sbN2.append(" multiLightSize=");
            sbN2.append(size12);
            sbN2.append(" hasNodes=");
            sbN2.append(z11);
            sbN2.append(" atNode=");
            sbN2.append(z7);
            com.oplus.systemui.plugins.common.util.o.t("Template", "ProgressModule", sbN2.toString());
        }
        Drawable drawable4 = drawable2;
        arrayList = arrayList8;
        arrayList2 = segments;
        arrayList3 = points2;
        i = i10;
        z = z10;
        drawable = drawable4;
        i2 = iM;
        i3 = 0;
        iM = 0;
        wVar = data.g;
        if (wVar != null) {
            rVar = wVar.a;
        } else {
            rVar = null;
        }
        ProgressModel$TrackPosition position2 = data.b;
        arrayList4 = arrayList3;
        model = new s(arrayList6, i, i3, drawable, z, iM, arrayList2, arrayList4, position2, data.f, data.k, z11, arrayList, zP, i2, this.e, rVar);
        ArrayList arrayList18 = arrayList;
        i4 = i;
        if (this.a) {
            z2 = false;
        } else {
            z2 = false;
        }
        customProgressBarView = this.c;
        customProgressBarView.setCanStartAnimation(z2);
        if (drawable == null) {
            drawable = drawable;
            z = z;
            customLottieView = customProgressBarView.c;
            if (customLottieView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
                customLottieView = null;
            }
            customLottieView.setVisibility(8);
            customProgressBarView.f = 0;
            c0388n1 = customProgressBarView.e;
            if (c0388n1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tracker");
                c0388n1 = null;
            }
            ((CustomLottieView) c0388n1.d).setTranslationY(0.0f);
            ((ProgressBarSubView) c0388n1.c).removeCallbacks((com.oplus.systemui.plugins.seedling.data.interactor.a) c0388n1.f);
        } else {
            drawable = drawable;
            z = z;
            customLottieView = customProgressBarView.c;
            if (customLottieView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
                customLottieView = null;
            }
            customLottieView.setVisibility(8);
            customProgressBarView.f = 0;
            c0388n1 = customProgressBarView.e;
            if (c0388n1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tracker");
                c0388n1 = null;
            }
            ((CustomLottieView) c0388n1.d).setTranslationY(0.0f);
            ((ProgressBarSubView) c0388n1.c).removeCallbacks((com.oplus.systemui.plugins.seedling.data.interactor.a) c0388n1.f);
        }
        customProgressBarView.a();
        currentProgress = customProgressBarView.getCurrentProgress();
        int i310 = ProgressBarSubView.Q;
        jF = (long) (1000 * (com.heytap.log.strategy.f.F(i4, i3) - com.heytap.log.strategy.f.F(currentProgress, i3)));
        Intrinsics.checkNotNullParameter(model, "model");
        int i41 = iM;
        String strC2 = CustomProgressBarView.c(model);
        str = customProgressBarView.l;
        if (str != null) {
            z3 = true;
        } else {
            z3 = true;
        }
        this.f = model;
        boolean zBooleanValue2 = ((Boolean) this.d.getValue()).booleanValue();
        if (z) {
            z4 = true;
        } else {
            z4 = true;
        }
        boolean zIsShown2 = customProgressBarView.isShown();
        if (i4 <= currentProgress) {
            z5 = false;
        } else {
            z5 = false;
        }
        boolean z15 = z3;
        z6 = z5;
        if (z6) {
            customProgressBarView.setProgressMax(i3);
            Intrinsics.checkNotNullParameter(model, "model");
            if (customProgressBarView.isAttachedToWindow()) {
                z7 = false;
                z8 = true;
            } else if (customProgressBarView.isShown()) {
                z8 = true;
                z7 = false;
            } else {
                int currentProgress3 = customProgressBarView.getCurrentProgress();
                currentProgress = currentProgress;
                int iE2 = AbstractC0594uc.e(i4, 0, i3);
                customProgressBarView.j = currentProgress3;
                arrayList4 = arrayList4;
                StringBuilder sbN3 = com.heytap.log.a.n("startProgressAnimator (", currentProgress3, iE2, "->", ") hasNodes=");
                sbN3.append(z11);
                sbN3.append(" duration=");
                sbN3.append(jF);
                sbN3.append(" conicLight=");
                sbN3.append(zP);
                com.oplus.systemui.plugins.common.util.o.t("Template", "CustomProgressBarView", sbN3.toString());
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat3.setInterpolator(new C0057b4(2));
                valueAnimatorOfFloat3.setDuration(jF);
                Intrinsics.checkNotNull(valueAnimatorOfFloat3);
                valueAnimatorOfFloat3.addListener(new C0299jo(12, customProgressBarView, model));
                valueAnimatorOfFloat3.addUpdateListener(new com.oplus.systemui.plugins.shared.template.component.view.d(currentProgress3, iE2, customProgressBarView, model));
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "apply(...)");
                customProgressBarView.i = valueAnimatorOfFloat3;
                s sVarB2 = CustomProgressBarView.b(model, currentProgress3);
                z7 = false;
                customProgressBarView.d(sVarB2, false);
                progressBarSubView2 = customProgressBarView.b;
                if (progressBarSubView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    progressBarSubView2 = null;
                }
                progressBarSubView2.post(new com.oplus.systemui.livealert.classic.source.d(26, customProgressBarView, valueAnimatorOfFloat3));
            }
            customProgressBarView.d(model, z8);
            customProgressBarView.setCurProgress(i4);
            customProgressBarView.setProgressMax(i3);
            customProgressBarView.h = com.heytap.log.strategy.f.F(i4, i3);
        } else {
            currentProgress = currentProgress;
            arrayList4 = arrayList4;
            z7 = false;
            customProgressBarView.d(model, true);
            customProgressBarView.setCurProgress(i4);
            customProgressBarView.setProgressMax(i3);
            customProgressBarView.h = com.heytap.log.strategy.f.F(i4, i3);
        }
        Intrinsics.checkNotNullParameter(position2, "position");
        c0388n2 = customProgressBarView.e;
        if (c0388n2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tracker");
            c0388n2 = null;
        }
        c0388n2.getClass();
        Intrinsics.checkNotNullParameter(position2, "position");
        c0388n2.e = position2;
        c0388n2.o();
        if (zIsEmpty) {
            progressBarSubView = customProgressBarView.b;
            if (progressBarSubView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                progressBarSubView = null;
            }
            valueAnimator = progressBarSubView.E;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            progressBarSubView.E = null;
        } else {
            progressBarSubView = customProgressBarView.b;
            if (progressBarSubView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                progressBarSubView = null;
            }
            valueAnimator = progressBarSubView.E;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            progressBarSubView.E = null;
        }
        boolean z16 = this.a;
        boolean z17 = this.b;
        boolean zV2 = com.heytap.log.core.bean.b.v(arrayList18);
        int size13 = arrayList18.size();
        points = arrayList4;
        Intrinsics.checkNotNullParameter(points, "points");
        if (!points.isEmpty()) {
            size = points.size();
            r15 = z7;
            while (r15 < size) {
                obj = points.get(r15);
                i5 = r15 + 1;
                if (((M) obj).a == i4) {
                    z7 = true;
                } else {
                    r15 = i5;
                }
            }
            z7 = false;
        }
        StringBuilder sbN4 = com.heytap.log.a.n("bind progress=", i4, currentProgress, " current=", " animate=");
        sbN4.append(z6);
        sbN4.append(" duration=");
        sbN4.append(jF);
        sbN4.append(" structureUnchanged=");
        sbN4.append(z15);
        sbN4.append(" styleAllowsAnimate=");
        sbN4.append(z4);
        sbN4.append(" isDisplaying=");
        sbN4.append(zIsShown2);
        sbN4.append(" moduleAnim=");
        sbN4.append(z16);
        sbN4.append(" isAod=");
        sbN4.append(zBooleanValue2);
        sbN4.append(" enableOtherLight=");
        sbN4.append(z17);
        sbN4.append(" conicLight=");
        sbN4.append(zP);
        sbN4.append(" hasConicType=");
        sbN4.append(zV2);
        sbN4.append(" multiLightSize=");
        sbN4.append(size13);
        sbN4.append(" hasNodes=");
        sbN4.append(z11);
        sbN4.append(" atNode=");
        sbN4.append(z7);
        com.oplus.systemui.plugins.common.util.o.t("Template", "ProgressModule", sbN4.toString());
    }

    public final boolean p(List list) {
        return this.b && !((Boolean) this.d.getValue()).booleanValue() && com.heytap.log.core.bean.b.v(list);
    }

    public final void q() {
        CustomProgressBarView customProgressBarView;
        s sVar = this.f;
        if (sVar == null) {
            return;
        }
        List list = sVar.m;
        boolean zP = p(list);
        boolean z = this.a && p(list);
        boolean z2 = sVar.n;
        CustomProgressBarView customProgressBarView2 = this.c;
        if (z2 != zP) {
            List parts = sVar.a;
            Intrinsics.checkNotNullParameter(parts, "parts");
            List progressSegments = sVar.g;
            Intrinsics.checkNotNullParameter(progressSegments, "progressSegments");
            List progressPoints = sVar.h;
            Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
            ProgressModel$TrackPosition trackerIconPosition = sVar.i;
            Intrinsics.checkNotNullParameter(trackerIconPosition, "trackerIconPosition");
            List multiLightModel = sVar.m;
            Intrinsics.checkNotNullParameter(multiLightModel, "multiLightModel");
            customProgressBarView = customProgressBarView2;
            s sVar2 = new s(parts, sVar.b, sVar.c, sVar.d, sVar.e, sVar.f, progressSegments, progressPoints, trackerIconPosition, sVar.j, sVar.k, sVar.l, multiLightModel, zP, sVar.o, sVar.p, sVar.q);
            this.f = sVar2;
            Intrinsics.checkNotNull(sVar2);
            customProgressBarView.d(sVar2, false);
        } else {
            customProgressBarView = customProgressBarView2;
        }
        customProgressBarView.setCanStartAnimation(z);
    }
}
