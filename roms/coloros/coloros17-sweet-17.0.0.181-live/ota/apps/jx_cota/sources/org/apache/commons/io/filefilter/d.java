package org.apache.commons.io.filefilter;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.function.Predicate;
import org.apache.commons.lang3.reflect.MethodUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f7731c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d(String str, Class[] clsArr) {
        this.f7729a = 4;
        this.f7730b = str;
        this.f7731c = clsArr;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f7729a) {
            case 0:
                return ((NameFileFilter) this.f7731c).lambda$acceptBaseName$0(this.f7730b, (String) obj);
            case 1:
                return ((PrefixFileFilter) this.f7731c).lambda$accept$0(this.f7730b, (String) obj);
            case 2:
                return ((SuffixFileFilter) this.f7731c).lambda$accept$0(this.f7730b, (String) obj);
            case 3:
                return ((WildcardFileFilter) this.f7731c).lambda$accept$0(this.f7730b, (String) obj);
            default:
                return MethodUtils.lambda$getMatchingAccessibleMethod$0(this.f7730b, (Class[]) this.f7731c, (Method) obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d(AbstractFileFilter abstractFileFilter, String str, int i7) {
        this.f7729a = i7;
        this.f7731c = (Serializable) abstractFileFilter;
        this.f7730b = str;
    }
}
