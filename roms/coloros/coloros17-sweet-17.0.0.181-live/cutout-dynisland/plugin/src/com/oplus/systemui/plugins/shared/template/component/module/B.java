package com.oplus.systemui.plugins.shared.template.component.module;

import android.animation.ValueAnimator;
import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.C0299jo;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.T7;
import com.oplus.systemui.plugins.r8.X;
import com.oplus.systemui.plugins.shared.template.component.model.P;
import com.oplus.systemui.plugins.shared.template.component.view.NotificationProgressBarView;
import com.oplus.systemui.plugins.shared.template.component.view.NotificationProgressSubView;
import com.oplus.systemui.plugins.shared.template.component.view.ProgressBarSubView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends AbstractC0863a {
    public final NotificationProgressBarView c;
    public final boolean d;
    public final int e;

    public B(Context context, ViewGroup root, NotificationProgressBarView progressView, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(progressView, "progressView");
        Intrinsics.checkNotNullParameter("progress", "name");
        this.c = progressView;
        this.d = z;
        this.e = T7.a(context, R.color.default_progress_color);
    }

    public static boolean o(ArrayList arrayList) {
        Object obj;
        if (arrayList.isEmpty()) {
            return true;
        }
        int color = com.oplus.systemui.livealert.notification.origin.a.g(L6.b0(arrayList)).getColor();
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (com.oplus.systemui.livealert.notification.origin.a.g(obj).getColor() == color);
        return com.oplus.systemui.livealert.notification.origin.a.g(obj) == null;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0263  */
    /* JADX WARN: Code duplicated, block: B:107:0x0268  */
    /* JADX WARN: Code duplicated, block: B:108:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:111:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:113:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:115:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:117:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:120:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:129:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ef A[LOOP:2: B:32:0x00ed->B:33:0x00ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x011d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0159  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01df  */
    /* JADX WARN: Code duplicated, block: B:77:0x0204 A[EDGE_INSN: B:77:0x0204->B:94:0x0246 BREAK  A[LOOP:0: B:79:0x020d->B:92:0x023d]] */
    /* JADX WARN: Code duplicated, block: B:78:0x0208  */
    /* JADX WARN: Code duplicated, block: B:80:0x020f  */
    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void b(com.oplus.systemui.plugins.shared.template.component.model.v vVar) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        z model;
        NotificationProgressBarView notificationProgressBarView;
        ImageView imageView;
        ValueAnimator valueAnimator;
        float F;
        long progressBarFraction;
        int size;
        int i5;
        boolean z2;
        boolean z3;
        x xVar;
        float progressBarFraction2;
        int i6;
        boolean z4;
        int i7;
        NotificationProgressSubView notificationProgressSubView;
        ValueAnimator valueAnimator2;
        NotificationProgressSubView notificationProgressSubView2;
        int dimensionPixelSize;
        int i8;
        boolean zO;
        int color;
        ArrayList arrayList;
        int size2;
        int i9;
        int size3;
        int i10;
        int position;
        int i11 = 1;
        P data = (P) vVar;
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList parts = new ArrayList();
        boolean z5 = data.g;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i12 = Build.VERSION.SDK_INT;
        Drawable drawable = data.f;
        int i13 = data.a;
        if (i12 >= 36) {
            boolean z6 = data.h;
            int iM = this.e;
            List list = data.d;
            if (z6) {
                if (!list.isEmpty()) {
                    iM = com.heytap.log.core.bean.b.M(((Notification.ProgressStyle.Segment) list.get(0)).getColor());
                }
                i = 0;
                z = false;
                i4 = 0;
                i3 = iM;
                drawable = null;
                i2 = 0;
            } else {
                arrayList2.addAll(list);
                arrayList3.addAll(data.e);
                ArrayList arrayList4 = new ArrayList();
                int size4 = arrayList2.size();
                int i14 = 0;
                int iAddExact = 0;
                while (true) {
                    i8 = 100;
                    if (i14 >= size4) {
                        break;
                    }
                    Object obj = arrayList2.get(i14);
                    i14 += i11;
                    Notification.ProgressStyle.Segment segment = (Notification.ProgressStyle.Segment) obj;
                    i11 = i11;
                    int length = segment.getLength();
                    if (length >= 0) {
                        try {
                            iAddExact = Math.addExact(iAddExact, length);
                            Notification.ProgressStyle.Segment segment2 = new Notification.ProgressStyle.Segment(segment.getLength());
                            segment2.setId(segment.getId());
                            segment2.setColor(segment.getColor());
                            arrayList4.add(segment2);
                        } catch (ArithmeticException unused) {
                            arrayList4.clear();
                            iAddExact = 100;
                        }
                    }
                    if (arrayList4.isEmpty()) {
                        Notification.ProgressStyle.Segment segment3 = new Notification.ProgressStyle.Segment(100);
                        segment3.setColor(iM);
                        arrayList4.add(segment3);
                    } else {
                        if (arrayList4.size() > 10) {
                            zO = o(arrayList4);
                            color = ((Notification.ProgressStyle.Segment) L6.b0(arrayList4)).getColor();
                            arrayList4.clear();
                            Notification.ProgressStyle.Segment segment4 = new Notification.ProgressStyle.Segment(iAddExact);
                            if (!zO) {
                                color = iM;
                            }
                            segment4.setColor(color);
                            arrayList4.add(segment4);
                        }
                        i8 = iAddExact;
                    }
                    arrayList2.clear();
                    arrayList2.addAll(arrayList4);
                    arrayList = new ArrayList(I6.W(arrayList2));
                    size2 = arrayList2.size();
                    i9 = 0;
                    while (i9 < size2) {
                        Object obj2 = arrayList2.get(i9);
                        i9++;
                        Notification.ProgressStyle.Segment segment5 = (Notification.ProgressStyle.Segment) obj2;
                        segment5.setColor(com.heytap.log.core.bean.b.M(segment5.getColor()));
                        arrayList.add(Unit.a);
                    }
                    int iMin = Math.min(i13, Math.max(i8, 0));
                    ArrayList arrayList5 = new ArrayList();
                    size3 = arrayList3.size();
                    i10 = 0;
                    while (i10 < size3) {
                        Object obj3 = arrayList3.get(i10);
                        i10++;
                        Notification.ProgressStyle.Point point = (Notification.ProgressStyle.Point) obj3;
                        position = point.getPosition();
                        if (position <= 0 && position < i8) {
                            Notification.ProgressStyle.Point point2 = new Notification.ProgressStyle.Point(position);
                            point2.setId(point.getId());
                            point2.setColor(point.getColor());
                            arrayList5.add(point2);
                            if (arrayList5.size() == 4) {
                                break;
                            }
                        }
                    }
                    arrayList3.clear();
                    arrayList3.addAll(arrayList5);
                    if (arrayList2.size() > i11 || o(arrayList2)) {
                        iM = 0;
                    }
                    parts.addAll(w.a(arrayList2, arrayList3, iMin, i8));
                    i4 = iM;
                    i = iMin;
                    i3 = 0;
                    i2 = i8;
                }
                i11 = i11;
                if (arrayList4.isEmpty()) {
                    Notification.ProgressStyle.Segment segment6 = new Notification.ProgressStyle.Segment(100);
                    segment6.setColor(iM);
                    arrayList4.add(segment6);
                } else {
                    if (arrayList4.size() > 10) {
                        zO = o(arrayList4);
                        color = ((Notification.ProgressStyle.Segment) L6.b0(arrayList4)).getColor();
                        arrayList4.clear();
                        Notification.ProgressStyle.Segment segment7 = new Notification.ProgressStyle.Segment(iAddExact);
                        if (!zO) {
                            color = iM;
                        }
                        segment7.setColor(color);
                        arrayList4.add(segment7);
                    }
                    i8 = iAddExact;
                }
                arrayList2.clear();
                arrayList2.addAll(arrayList4);
                arrayList = new ArrayList(I6.W(arrayList2));
                size2 = arrayList2.size();
                i9 = 0;
                while (i9 < size2) {
                    Object obj4 = arrayList2.get(i9);
                    i9++;
                    Notification.ProgressStyle.Segment segment8 = (Notification.ProgressStyle.Segment) obj4;
                    segment8.setColor(com.heytap.log.core.bean.b.M(segment8.getColor()));
                    arrayList.add(Unit.a);
                }
                int iMin2 = Math.min(i13, Math.max(i8, 0));
                ArrayList arrayList6 = new ArrayList();
                size3 = arrayList3.size();
                i10 = 0;
                while (i10 < size3) {
                    Object obj5 = arrayList3.get(i10);
                    i10++;
                    Notification.ProgressStyle.Point point3 = (Notification.ProgressStyle.Point) obj5;
                    position = point3.getPosition();
                    if (position <= 0) {
                    }
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList6);
                if (arrayList2.size() > i11) {
                    iM = 0;
                } else {
                    iM = 0;
                }
                parts.addAll(w.a(arrayList2, arrayList3, iMin2, i8));
                i4 = iM;
                i = iMin2;
                i3 = 0;
                i2 = i8;
            }
            model = new z(parts, i, i2, drawable, z, i3, i4, arrayList2, arrayList3);
            notificationProgressBarView = this.c;
            notificationProgressBarView.setStartIcon(data.b);
            notificationProgressBarView.setEndIcon(data.c);
            if (drawable == null && i3 == 0) {
                ImageView imageView2 = notificationProgressBarView.c;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
                    imageView2 = null;
                }
                imageView2.setImageDrawable(drawable);
                ImageView imageView3 = notificationProgressBarView.c;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
                    imageView3 = null;
                }
                imageView3.setVisibility(0);
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                    dimensionPixelSize = 0;
                } else {
                    dimensionPixelSize = (int) (intrinsicWidth * (notificationProgressBarView.getContext().getResources().getDimensionPixelSize(R.dimen.notification_progress_tracker_height) / intrinsicHeight));
                }
                notificationProgressBarView.f = dimensionPixelSize;
            } else {
                imageView = notificationProgressBarView.c;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
                    imageView = null;
                }
                imageView.setVisibility(8);
                notificationProgressBarView.f = 0;
            }
            valueAnimator = notificationProgressBarView.j;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i15 = ProgressBarSubView.Q;
            F = com.heytap.log.strategy.f.F(i, i2);
            progressBarFraction = (long) ((F - notificationProgressBarView.getProgressBarFraction()) * 1000);
            Intrinsics.checkNotNullParameter(parts, "parts");
            if (parts.size() != notificationProgressBarView.i.size()) {
                size = parts.size();
                i5 = 0;
                while (true) {
                    if (i5 < size) {
                        z2 = true;
                        z3 = true;
                        break;
                    }
                    xVar = (x) parts.get(i5);
                    x xVar2 = (x) notificationProgressBarView.i.get(i5);
                    if ((!(xVar instanceof A) && (!(xVar2 instanceof A) || ((A) xVar).a != ((A) xVar2).a)) || ((xVar instanceof y) && !(xVar2 instanceof y))) {
                        z3 = false;
                        z2 = true;
                        break;
                    }
                }
            } else {
                z3 = false;
                z2 = true;
                break;
            }
            progressBarFraction2 = notificationProgressBarView.getProgressBarFraction();
            boolean z7 = this.d;
            i6 = model.f;
            if (progressBarFraction2 < F || i6 != 0 || ((!model.e && model.d == null) || z7 || !z3)) {
                z4 = false;
            } else {
                z4 = z2;
            }
            i7 = model.b;
            if (z4) {
                Intrinsics.checkNotNullParameter(model, "model");
                int i16 = notificationProgressBarView.g;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setInterpolator(new C0057b4(0));
                valueAnimatorOfFloat.setDuration(progressBarFraction);
                valueAnimatorOfFloat.addUpdateListener(new com.oplus.systemui.plugins.shared.template.component.view.d(notificationProgressBarView, i16, i7, model));
                valueAnimatorOfFloat.addListener(new C0299jo(13, notificationProgressBarView, model));
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "apply(...)");
                notificationProgressBarView.j = valueAnimatorOfFloat;
                valueAnimatorOfFloat.start();
            } else {
                notificationProgressBarView.setProgressFromModel(model);
                notificationProgressBarView.setCurProgress(i7);
                int i17 = model.c;
                notificationProgressBarView.setProgressMax(i17);
                int i18 = ProgressBarSubView.Q;
                notificationProgressBarView.h = com.heytap.log.strategy.f.F(i7, i17);
            }
            if (i6 != 0) {
                notificationProgressSubView2 = notificationProgressBarView.b;
                if (notificationProgressSubView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    notificationProgressSubView2 = null;
                }
                notificationProgressSubView2.getClass();
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat2.setDuration(800L);
                valueAnimatorOfFloat2.addUpdateListener(new com.oplus.systemui.plugins.seedling.util.k(2, notificationProgressSubView2, valueAnimatorOfFloat2));
                valueAnimatorOfFloat2.addListener(new X(15, notificationProgressSubView2));
                notificationProgressSubView2.G = valueAnimatorOfFloat2;
            } else {
                notificationProgressSubView = notificationProgressBarView.b;
                if (notificationProgressSubView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    notificationProgressSubView = null;
                }
                valueAnimator2 = notificationProgressSubView.G;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                notificationProgressSubView.G = null;
            }
            com.oplus.systemui.plugins.common.util.o.d("Template", "ProgressNotificationDataModel", " bind animate " + z4 + " duration=" + progressBarFraction + "  " + notificationProgressBarView.getCurrentProgress() + "  ,isAlwaysOnDisplayMode :" + z7 + ", noPartsChange = " + z3 + ",dataModel  " + model, null, 8);
        }
        i = i13;
        i2 = 0;
        i3 = 0;
        i4 = 0;
        z = z5;
        model = new z(parts, i, i2, drawable, z, i3, i4, arrayList2, arrayList3);
        notificationProgressBarView = this.c;
        notificationProgressBarView.setStartIcon(data.b);
        notificationProgressBarView.setEndIcon(data.c);
        if (drawable == null) {
            imageView = notificationProgressBarView.c;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
                imageView = null;
            }
            imageView.setVisibility(8);
            notificationProgressBarView.f = 0;
        } else {
            imageView = notificationProgressBarView.c;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
                imageView = null;
            }
            imageView.setVisibility(8);
            notificationProgressBarView.f = 0;
        }
        valueAnimator = notificationProgressBarView.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i19 = ProgressBarSubView.Q;
        F = com.heytap.log.strategy.f.F(i, i2);
        progressBarFraction = (long) ((F - notificationProgressBarView.getProgressBarFraction()) * 1000);
        Intrinsics.checkNotNullParameter(parts, "parts");
        if (parts.size() != notificationProgressBarView.i.size()) {
            size = parts.size();
            i5 = 0;
            while (true) {
                if (i5 < size) {
                    z2 = true;
                    z3 = true;
                    break;
                }
                xVar = (x) parts.get(i5);
                x xVar3 = (x) notificationProgressBarView.i.get(i5);
                i5 = !(xVar instanceof A) ? i5 + 1 : i5 + 1;
                z3 = false;
                z2 = true;
                break;
            }
        }
        z3 = false;
        z2 = true;
        break;
        progressBarFraction2 = notificationProgressBarView.getProgressBarFraction();
        boolean z8 = this.d;
        i6 = model.f;
        if (progressBarFraction2 < F) {
            z4 = false;
        } else {
            z4 = false;
        }
        i7 = model.b;
        if (z4) {
            Intrinsics.checkNotNullParameter(model, "model");
            int i110 = notificationProgressBarView.g;
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat3.setInterpolator(new C0057b4(0));
            valueAnimatorOfFloat3.setDuration(progressBarFraction);
            valueAnimatorOfFloat3.addUpdateListener(new com.oplus.systemui.plugins.shared.template.component.view.d(notificationProgressBarView, i110, i7, model));
            valueAnimatorOfFloat3.addListener(new C0299jo(13, notificationProgressBarView, model));
            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "apply(...)");
            notificationProgressBarView.j = valueAnimatorOfFloat3;
            valueAnimatorOfFloat3.start();
        } else {
            notificationProgressBarView.setProgressFromModel(model);
            notificationProgressBarView.setCurProgress(i7);
            int i111 = model.c;
            notificationProgressBarView.setProgressMax(i111);
            int i112 = ProgressBarSubView.Q;
            notificationProgressBarView.h = com.heytap.log.strategy.f.F(i7, i111);
        }
        if (i6 != 0) {
            notificationProgressSubView2 = notificationProgressBarView.b;
            if (notificationProgressSubView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                notificationProgressSubView2 = null;
            }
            notificationProgressSubView2.getClass();
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat4.setDuration(800L);
            valueAnimatorOfFloat4.addUpdateListener(new com.oplus.systemui.plugins.seedling.util.k(2, notificationProgressSubView2, valueAnimatorOfFloat4));
            valueAnimatorOfFloat4.addListener(new X(15, notificationProgressSubView2));
            notificationProgressSubView2.G = valueAnimatorOfFloat4;
        } else {
            notificationProgressSubView = notificationProgressBarView.b;
            if (notificationProgressSubView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                notificationProgressSubView = null;
            }
            valueAnimator2 = notificationProgressSubView.G;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            notificationProgressSubView.G = null;
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "ProgressNotificationDataModel", " bind animate " + z4 + " duration=" + progressBarFraction + "  " + notificationProgressBarView.getCurrentProgress() + "  ,isAlwaysOnDisplayMode :" + z8 + ", noPartsChange = " + z3 + ",dataModel  " + model, null, 8);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final Class j() {
        return P.class;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final String k() {
        return "progress";
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void l() {
        this.c.setVisibility(8);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void n() {
        this.c.setVisibility(0);
    }
}
