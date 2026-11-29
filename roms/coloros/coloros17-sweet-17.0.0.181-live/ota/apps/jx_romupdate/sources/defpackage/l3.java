package defpackage;

import java.util.function.ToIntFunction;
import org.apache.commons.compress.harmony.pack200.Archive;
import org.apache.commons.compress.harmony.pack200.MetadataBandGroup;
import org.apache.commons.compress.harmony.pack200.Pack200ClassReader;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassConstantPool;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l3 implements ToIntFunction {
    public final /* synthetic */ int a;

    public /* synthetic */ l3(int i) {
        this.a = i;
    }

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        switch (this.a) {
            case 0:
                return Archive.b.lambda$new$0((Pack200ClassReader) obj);
            case 1:
                return Archive.b.lambda$new$1((Archive.a) obj);
            case 2:
                return ((Integer) obj).intValue();
            case 3:
                return ClassConstantPool.lambda$initialSort$0((ClassFileEntry) obj);
            default:
                return MetadataBandGroup.lambda$tagListToArray$7((String) obj);
        }
    }
}
