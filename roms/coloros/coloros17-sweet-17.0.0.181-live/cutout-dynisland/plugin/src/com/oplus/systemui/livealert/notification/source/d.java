package com.oplus.systemui.livealert.notification.source;

import android.service.notification.StatusBarNotification;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ d(int i, ArrayList arrayList) {
        this.b = i;
        this.c = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        Pair pair;
        Object obj3;
        Pair pair2;
        Object obj4;
        Pair pair3;
        com.oplus.systemui.livealert.notification.origin.d it = (com.oplus.systemui.livealert.notification.origin.d) obj;
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                int i = 0;
                do {
                    if (i < size) {
                        obj2 = arrayList.get(i);
                        i++;
                    } else {
                        obj2 = null;
                    }
                    pair = (Pair) obj2;
                    if (pair == null) {
                        it.x();
                    }
                    return Boolean.valueOf(pair == null);
                } while (!Intrinsics.areEqual(it.a.getKey(), ((StatusBarNotification) ((Pair) obj2).c()).getKey()));
                pair = (Pair) obj2;
                if (pair == null) {
                    it.x();
                }
                return Boolean.valueOf(pair == null);
            case 1:
                Intrinsics.checkNotNullParameter(it, "it");
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                int i2 = 0;
                do {
                    if (i2 < size2) {
                        obj3 = arrayList2.get(i2);
                        i2++;
                    } else {
                        obj3 = null;
                    }
                    pair2 = (Pair) obj3;
                    if (pair2 == null) {
                        it.x();
                    }
                    return Boolean.valueOf(pair2 == null);
                } while (!Intrinsics.areEqual(it.a.getKey(), ((StatusBarNotification) ((Pair) obj3).c()).getKey()));
                pair2 = (Pair) obj3;
                if (pair2 == null) {
                    it.x();
                }
                return Boolean.valueOf(pair2 == null);
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                int i3 = 0;
                do {
                    if (i3 < size3) {
                        obj4 = arrayList3.get(i3);
                        i3++;
                    } else {
                        obj4 = null;
                    }
                    pair3 = (Pair) obj4;
                    if (pair3 == null) {
                        it.x();
                    }
                    return Boolean.valueOf(pair3 == null);
                } while (!Intrinsics.areEqual(it.a.getKey(), ((StatusBarNotification) ((Pair) obj4).c()).getKey()));
                pair3 = (Pair) obj4;
                if (pair3 == null) {
                    it.x();
                }
                return Boolean.valueOf(pair3 == null);
        }
    }
}
