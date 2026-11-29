package defpackage;

import java.util.function.BiConsumer;
import org.apache.commons.compress.harmony.pack200.AttributeDefinitionBands;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u3 implements BiConsumer {
    public /* synthetic */ AttributeDefinitionBands a;
    public /* synthetic */ int[] b;
    public /* synthetic */ int c;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.a.lambda$addAttributeDefinitions$0(this.b, this.c, (String) obj, (String) obj2);
    }
}
