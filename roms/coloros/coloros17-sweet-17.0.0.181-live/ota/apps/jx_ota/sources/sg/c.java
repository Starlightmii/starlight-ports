package sg;

import java.io.File;
import java.util.function.Predicate;
import org.apache.commons.io.IOCase;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f13087b;

    public /* synthetic */ c(File file, int i9) {
        this.f13086a = i9;
        this.f13087b = file;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        File file = this.f13087b;
        switch (this.f13086a) {
            case 0:
                return ((e) obj).accept(file);
            case 1:
                return ((e) obj).accept(file);
            default:
                String name = file.getName();
                String[] strArr = og.d.f12058a;
                return og.d.b(name, (String) obj, IOCase.SENSITIVE);
        }
    }
}
