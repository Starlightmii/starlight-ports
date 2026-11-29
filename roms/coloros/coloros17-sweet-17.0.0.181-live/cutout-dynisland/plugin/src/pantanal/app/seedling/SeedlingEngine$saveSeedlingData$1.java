package pantanal.app.seedling;

import com.oplus.seedling.sdk.seedling.ISeedling;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
final class SeedlingEngine$saveSeedlingData$1 extends Lambda implements Function0<String> {
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeedlingEngine$saveSeedlingData$1(d dVar) {
        super(0);
        this.this$0 = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        ISeedling iSeedling = this.this$0.q;
        if (iSeedling != null) {
            return iSeedling.getCurrentPageId();
        }
        return null;
    }
}
