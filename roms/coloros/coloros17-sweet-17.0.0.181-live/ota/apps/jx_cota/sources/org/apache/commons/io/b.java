package org.apache.commons.io;

import java.util.Set;
import java.util.function.IntPredicate;
import org.apache.commons.io.input.CharacterSetFilterReader;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements IntPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7702b;

    public /* synthetic */ b(int i7, Object obj) {
        this.f7701a = i7;
        this.f7702b = obj;
    }

    @Override // java.util.function.IntPredicate
    public final boolean test(int i7) {
        int i10 = this.f7701a;
        Object obj = this.f7702b;
        switch (i10) {
            case 0:
                return ((FileSystem) obj).isIllegalFileNameChar(i7);
            default:
                return CharacterSetFilterReader.lambda$toIntPredicate$0((Set) obj, i7);
        }
    }
}
