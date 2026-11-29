package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.apache.commons.compress.archivers.sevenz.SevenZFile;
import org.apache.commons.compress.archivers.zip.ZipFile;
import org.apache.commons.compress.harmony.pack200.CPClass;
import org.apache.commons.compress.harmony.pack200.CPMethodOrField;
import org.apache.commons.compress.harmony.pack200.ClassBands;
import org.apache.commons.compress.harmony.unpack200.IcBands;
import org.apache.commons.compress.harmony.unpack200.SegmentConstantPoolArrayCache;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassConstantPool;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g4 implements Function {
    public final /* synthetic */ int a;

    public /* synthetic */ g4(int i) {
        this.a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(((CPMethodOrField) obj).getIndexInClass());
            case 1:
                return Integer.valueOf(((CPMethodOrField) obj).getIndexInClassForConstructor());
            case 2:
                return new ArrayList((List) obj);
            case 3:
                return ClassBands.lambda$currentClassReferencesInnerClass$1((CPClass) obj);
            case 4:
                return ClassConstantPool.lambda$initialSort$1((ClassFileEntry) obj);
            case 5:
                return ClassConstantPool.lambda$initialSort$2((ClassFileEntry) obj);
            case 6:
                return (String) ((Map.Entry) obj).getValue();
            case 7:
                return (String) ((Map.Entry) obj).getKey();
            case 8:
                return IcBands.lambda$unpack$1((String) obj);
            case 9:
                return SegmentConstantPoolArrayCache.CachedArray.lambda$cacheIndexes$0((String) obj);
            case 10:
                return SevenZFile.lambda$checkEntryIsInitialized$0((Integer) obj);
            default:
                return ZipFile.lambda$fillNameMap$1((String) obj);
        }
    }
}
