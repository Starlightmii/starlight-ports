package defpackage;

import java.util.function.IntConsumer;
import org.apache.commons.compress.harmony.pack200.IntList;
import org.apache.commons.compress.harmony.pack200.SegmentHeader;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c4 implements IntConsumer {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;

    public /* synthetic */ c4(int i) {
        this.a = i;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((IntList) obj).add(i);
                break;
            default:
                ((SegmentHeader) obj).appendBandCodingSpecifier(i);
                break;
        }
    }
}
