package defpackage;

import java.util.function.IntFunction;
import org.apache.commons.compress.archivers.sevenz.SevenZFile;
import org.apache.commons.compress.harmony.unpack200.ClassBands;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y4 implements IntFunction {
    public final /* synthetic */ int a;

    public /* synthetic */ y4(int i) {
        this.a = i;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i) {
        switch (this.a) {
            case 0:
                return ClassBands.lambda$parseCodeBands$1(i);
            case 1:
                return ClassBands.lambda$parseClassAttrBands$0(i);
            default:
                return SevenZFile.lambda$readFilesInfo$1(i);
        }
    }
}
