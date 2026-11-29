package org.apache.commons.lang3;

import java.util.function.Function;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7938a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function f7939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7940c;

    public /* synthetic */ j(String str, Function function) {
        this.f7940c = str;
        this.f7939b = function;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f7938a) {
            case 0:
                return EnumUtils.lambda$getFirstEnumIgnoreCase$1(this.f7940c, this.f7939b, (Enum) obj);
            default:
                return ThreadUtils.lambda$namePredicate$3(this.f7939b, this.f7940c, obj);
        }
    }

    public /* synthetic */ j(Function function, String str) {
        this.f7939b = function;
        this.f7940c = str;
    }
}
