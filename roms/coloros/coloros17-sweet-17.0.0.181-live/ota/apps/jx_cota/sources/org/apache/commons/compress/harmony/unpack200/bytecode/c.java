package org.apache.commons.compress.harmony.unpack200.bytecode;

import java.lang.reflect.Method;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f7686b;

    public /* synthetic */ c(List list, int i7) {
        this.f7685a = i7;
        this.f7686b = list;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i7 = this.f7685a;
        List list = this.f7686b;
        switch (i7) {
            case 0:
                ((ExceptionTableEntry) obj).renumber(list);
                break;
            default:
                list.add((Method) obj);
                break;
        }
    }
}
