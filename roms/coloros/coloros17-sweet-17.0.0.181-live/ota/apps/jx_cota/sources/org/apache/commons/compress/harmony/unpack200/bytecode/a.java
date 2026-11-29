package org.apache.commons.compress.harmony.unpack200.bytecode;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ClassConstantPool f7683b;

    public /* synthetic */ a(ClassConstantPool classConstantPool, int i7) {
        this.f7682a = i7;
        this.f7683b = classConstantPool;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i7 = this.f7682a;
        ClassConstantPool classConstantPool = this.f7683b;
        switch (i7) {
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
