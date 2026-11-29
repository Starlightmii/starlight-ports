package defpackage;

import java.util.function.Consumer;
import org.apache.commons.compress.harmony.unpack200.bytecode.Attribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.ByteCode;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassConstantPool;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry;
import org.apache.commons.compress.harmony.unpack200.bytecode.ExceptionTableEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o4 implements Consumer {
    public final /* synthetic */ int a;
    public /* synthetic */ ClassConstantPool b;

    public /* synthetic */ o4(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        ClassConstantPool classConstantPool = this.b;
        switch (i) {
            case 0:
                ((Attribute) obj).resolve(classConstantPool);
                break;
            case 1:
                classConstantPool.lambda$resolve$3((ClassFileEntry) obj);
                break;
            case 2:
                classConstantPool.lambda$resolve$4((ClassFileEntry) obj);
                break;
            case 3:
                ((Attribute) obj).resolve(classConstantPool);
                break;
            case 4:
                ((ByteCode) obj).resolve(classConstantPool);
                break;
            default:
                ((ExceptionTableEntry) obj).resolve(classConstantPool);
                break;
        }
    }
}
