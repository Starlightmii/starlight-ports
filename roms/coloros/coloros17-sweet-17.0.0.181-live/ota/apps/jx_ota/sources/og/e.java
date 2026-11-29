package og;

import java.util.function.Predicate;
import org.apache.commons.io.IOCase;
import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12061b;

    public /* synthetic */ e(String str, int i9) {
        this.f12060a = i9;
        this.f12061b = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        String str = this.f12061b;
        switch (this.f12060a) {
            case 0:
                IOCase iOCase = IOCase.SENSITIVE;
                return ((IOCase) obj).getName().equals(str);
            case 1:
                String[] strArr = d.f12058a;
                return d.b(str, (String) obj, IOCase.SENSITIVE);
            case 2:
                String str2 = (String) ((Pair) obj).getKey();
                if (str == null) {
                    return str2 == null;
                }
                return str.equals(str2);
            case 3:
                String str3 = (String) ((Pair) obj).getKey();
                if (str == null) {
                    return str3 == null;
                }
                return str.equals(str3);
            default:
                String str4 = (String) ((Pair) obj).getKey();
                if (str == null) {
                    return str4 == null;
                }
                return str.equals(str4);
        }
    }
}
