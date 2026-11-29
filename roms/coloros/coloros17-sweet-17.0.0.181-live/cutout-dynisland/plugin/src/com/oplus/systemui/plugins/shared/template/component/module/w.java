package com.oplus.systemui.plugins.shared.template.component.module;

import android.app.Notification;
import android.os.Build;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.TreeSet;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w {
    public static ArrayList a(ArrayList segments, ArrayList points, int i, int i2) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(points, "points");
        if (Build.VERSION.SDK_INT < 36) {
            return new ArrayList();
        }
        int size = segments.size();
        int iIntValue = 0;
        int length = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = segments.get(i3);
            i3++;
            length += com.oplus.systemui.livealert.notification.origin.a.g(obj).getLength();
        }
        if (i2 != length) {
            com.oplus.systemui.plugins.common.util.o.j("Template", "ProgressNotificationDataModel", "Invalid progressMax : " + i2, 8);
            return new ArrayList();
        }
        Iterator it = segments.iterator();
        while (it.hasNext()) {
            Notification.ProgressStyle.Segment segmentG = com.oplus.systemui.livealert.notification.origin.a.g(it.next());
            if (segmentG.getLength() < 0) {
                com.oplus.systemui.plugins.common.util.o.j("Template", "ProgressNotificationDataModel", "Invalid segment length : " + segmentG.getLength(), 8);
                return new ArrayList();
            }
        }
        if (i < 0 || i > i2) {
            com.oplus.systemui.plugins.common.util.o.j("Template", "ProgressNotificationDataModel", "Invalid progress : " + i, 8);
            return new ArrayList();
        }
        int size2 = points.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = points.get(i4);
            i4++;
            Notification.ProgressStyle.Point pointD = com.oplus.systemui.livealert.notification.origin.a.d(obj2);
            if (pointD.getPosition() < 0 || pointD.getPosition() > i2) {
                com.oplus.systemui.plugins.common.util.o.j("Template", "ProgressNotificationDataModel", "Invalid segment length : " + pointD.getPosition(), 8);
                return new ArrayList();
            }
        }
        L6.s0(points).removeIf(new com.oplus.systemui.livealert.notification.source.e(10, new v(i2)));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList(I6.W(segments));
        int size3 = segments.size();
        int length2 = 0;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = segments.get(i5);
            i5++;
            Notification.ProgressStyle.Segment segmentG2 = com.oplus.systemui.livealert.notification.origin.a.g(obj3);
            linkedHashMap.put(Integer.valueOf(length2), segmentG2);
            length2 += segmentG2.getLength();
            arrayList.add(Unit.a);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList(I6.W(points));
        int size4 = points.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = points.get(i6);
            i6++;
            Notification.ProgressStyle.Point pointD2 = com.oplus.systemui.livealert.notification.origin.a.d(obj4);
            arrayList2.add(com.oplus.systemui.livealert.notification.origin.a.d(linkedHashMap2.put(Integer.valueOf(pointD2.getPosition()), pointD2)));
        }
        TreeSet<Integer> treeSet = new TreeSet(linkedHashMap.keySet());
        treeSet.addAll(linkedHashMap2.keySet());
        for (Integer num : treeSet) {
            if (num == null || num.intValue() != 0) {
                if (num == null || num.intValue() != i2) {
                    if (linkedHashMap.containsKey(num)) {
                        iIntValue = num.intValue();
                    } else {
                        Notification.ProgressStyle.Segment segmentG3 = com.oplus.systemui.livealert.notification.origin.a.g(linkedHashMap.get(Integer.valueOf(iIntValue)));
                        if (segmentG3 != null) {
                            com.oplus.systemui.livealert.notification.origin.a.n();
                            Notification.ProgressStyle.Segment color = com.oplus.systemui.livealert.notification.origin.a.e(num.intValue() - iIntValue).setColor(segmentG3.getColor());
                            Intrinsics.checkNotNullExpressionValue(color, "setColor(...)");
                            com.oplus.systemui.livealert.notification.origin.a.n();
                            int length3 = segmentG3.getLength() + iIntValue;
                            Intrinsics.checkNotNull(num);
                            Notification.ProgressStyle.Segment color2 = com.oplus.systemui.livealert.notification.origin.a.e(length3 - num.intValue()).setColor(segmentG3.getColor());
                            Intrinsics.checkNotNullExpressionValue(color2, "setColor(...)");
                            linkedHashMap.put(Integer.valueOf(iIntValue), color);
                            linkedHashMap.put(num, color2);
                            iIntValue = num.intValue();
                        }
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Integer num2 : treeSet) {
            Notification.ProgressStyle.Point pointD3 = com.oplus.systemui.livealert.notification.origin.a.d(linkedHashMap2.get(num2));
            if (pointD3 != null) {
                arrayList3.add(new y(pointD3.getColor()));
            }
            Notification.ProgressStyle.Segment segmentG4 = com.oplus.systemui.livealert.notification.origin.a.g(linkedHashMap.get(num2));
            if (segmentG4 != null) {
                arrayList3.add(new A(segmentG4.getLength() / i2, segmentG4.getColor(), segmentG4.getLength()));
            }
        }
        return arrayList3;
    }
}
