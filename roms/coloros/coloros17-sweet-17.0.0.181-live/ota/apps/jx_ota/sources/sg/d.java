package sg;

import java.io.File;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f13089b;
    public final /* synthetic */ String c;

    public /* synthetic */ d(String str, int i9, File file) {
        this.f13088a = i9;
        this.f13089b = file;
        this.c = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        e eVar = (e) obj;
        switch (this.f13088a) {
            case 0:
                break;
        }
        return eVar.accept(this.f13089b, this.c);
    }
}
