package org.apache.commons.io.serialization;

import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f7842b;

    public /* synthetic */ a(List list, int i7) {
        this.f7841a = i7;
        this.f7842b = list;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i7 = this.f7841a;
        List list = this.f7842b;
        switch (i7) {
            case 0:
                list.add((FullClassNameMatcher) obj);
                break;
            default:
                list.add((WildcardClassNameMatcher) obj);
                break;
        }
    }
}
