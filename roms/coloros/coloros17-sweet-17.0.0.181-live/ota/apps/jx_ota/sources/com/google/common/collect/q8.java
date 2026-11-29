package com.google.common.collect;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.TreeSet;
import java.util.function.BiConsumer;
import java.util.function.Function;
import org.apache.commons.lang3.time.FastDateParser;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q8 implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6472b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q8(Object obj, int i9, Object obj2, Object obj3) {
        this.f6471a = i9;
        this.f6472b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.f6472b;
        switch (this.f6471a) {
            case 0:
                ((b4) obj).f6282a.add(ImmutableTable.cellOf(((Function) obj5).apply(obj2), ((Function) obj4).apply(obj2), ((Function) obj3).apply(obj2)));
                break;
            default:
                Integer num = (Integer) obj2;
                Comparator comparator = FastDateParser.f12399b;
                String lowerCase = ((String) obj).toLowerCase((Locale) obj5);
                if (((TreeSet) obj4).add(lowerCase)) {
                    ((HashMap) obj3).put(lowerCase, num);
                }
                break;
        }
    }
}
