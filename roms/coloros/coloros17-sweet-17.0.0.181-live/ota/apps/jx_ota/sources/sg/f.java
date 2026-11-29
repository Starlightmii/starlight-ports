package sg;

import java.util.function.Predicate;
import org.apache.commons.io.filefilter.NameFileFilter;
import org.apache.commons.io.filefilter.PrefixFileFilter;
import org.apache.commons.io.filefilter.SuffixFileFilter;
import org.apache.commons.io.filefilter.WildcardFileFilter;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f13092b;
    public final /* synthetic */ a c;

    public /* synthetic */ f(a aVar, String str, int i9) {
        this.f13091a = i9;
        this.c = aVar;
        this.f13092b = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f13091a) {
            case 0:
                return ((NameFileFilter) this.c).ioCase.checkEquals(this.f13092b, (String) obj);
            case 1:
                return ((PrefixFileFilter) this.c).isCase.checkStartsWith(this.f13092b, (String) obj);
            case 2:
                return ((SuffixFileFilter) this.c).ioCase.checkEndsWith(this.f13092b, (String) obj);
            default:
                return og.d.b(this.f13092b, (String) obj, ((WildcardFileFilter) this.c).ioCase);
        }
    }
}
