package og;

import java.util.function.Supplier;
import org.apache.commons.io.IOCase;
import org.apache.commons.lang3.text.StrBuilder;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12063b;

    public /* synthetic */ f(Object obj, int i9) {
        this.f12062a = i9;
        this.f12063b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        Object obj = this.f12063b;
        switch (this.f12062a) {
            case 0:
                IOCase iOCase = IOCase.SENSITIVE;
                return new IllegalArgumentException("Illegal IOCase name: " + ((String) obj));
            default:
                return new char[((StrBuilder) obj).length()];
        }
    }
}
