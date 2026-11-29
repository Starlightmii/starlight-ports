package kotlin.text;

import com.oplus.systemui.livealert.seedling.source.g;
import com.oplus.systemui.plugins.r8.AbstractC0274j;
import com.oplus.systemui.plugins.r8.AbstractC0547sl;
import com.oplus.systemui.plugins.r8.C0271io;
import com.oplus.systemui.plugins.r8.E2;
import com.oplus.systemui.plugins.r8.Rc;
import java.util.Iterator;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class MatcherMatchResult$groups$1 extends AbstractC0274j implements MatchNamedGroupCollection {
    final /* synthetic */ MatcherMatchResult this$0;

    public MatcherMatchResult$groups$1(MatcherMatchResult matcherMatchResult) {
        this.this$0 = matcherMatchResult;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0274j, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof MatchGroup) {
            return contains((MatchGroup) obj);
        }
        return false;
    }

    @Override // kotlin.text.MatchGroupCollection
    public MatchGroup get(int i) {
        Rc rcRange = RegexKt.range(this.this$0.getMatchResult(), i);
        if (rcRange.b < 0) {
            return null;
        }
        String strGroup = this.this$0.getMatchResult().group(i);
        Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
        return new MatchGroup(strGroup, rcRange);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0274j
    public int getSize() {
        return this.this$0.getMatchResult().groupCount() + 1;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0274j, java.util.Collection
    public boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<MatchGroup> iterator() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        Rc rc = new Rc(0, size() - 1, 1);
        Intrinsics.checkNotNullParameter(rc, "<this>");
        return new C0271io(AbstractC0547sl.M(new E2(1, rc), new g(2, this)));
    }

    public /* bridge */ boolean contains(MatchGroup matchGroup) {
        return super.contains((Object) matchGroup);
    }

    @Override // kotlin.text.MatchNamedGroupCollection
    public MatchGroup get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        java.util.regex.MatchResult matchResult = this.this$0.getMatchResult();
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        Intrinsics.checkNotNullParameter(name, "name");
        Matcher matcher = matchResult instanceof Matcher ? (Matcher) matchResult : null;
        if (matcher != null) {
            int iStart = matcher.start(name);
            Rc rc = new Rc(iStart, matcher.end(name) - 1, 1);
            if (iStart < 0) {
                return null;
            }
            String strGroup = matcher.group(name);
            Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
            return new MatchGroup(strGroup, rc);
        }
        throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
    }
}
