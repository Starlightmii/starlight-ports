package org.apache.commons.compress.harmony.unpack200.bytecode;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ExceptionTableEntry {
    private final CPClass catchType;
    private int catchTypeIndex;
    private final int endPC;
    private int endPcRenumbered;
    private final int handlerPC;
    private int handlerPcRenumbered;
    private final int startPC;
    private int startPcRenumbered;

    public ExceptionTableEntry(int i7, int i10, int i11, CPClass cPClass) {
        this.startPC = i7;
        this.endPC = i10;
        this.handlerPC = i11;
        this.catchType = cPClass;
    }

    public CPClass getCatchType() {
        return this.catchType;
    }

    public void renumber(List<Integer> list) {
        this.startPcRenumbered = list.get(this.startPC).intValue();
        int i7 = this.startPC + this.endPC;
        this.endPcRenumbered = list.get(i7).intValue();
        this.handlerPcRenumbered = list.get(i7 + this.handlerPC).intValue();
    }

    public void resolve(ClassConstantPool classConstantPool) {
        CPClass cPClass = this.catchType;
        if (cPClass == null) {
            this.catchTypeIndex = 0;
        } else {
            cPClass.resolve(classConstantPool);
            this.catchTypeIndex = classConstantPool.indexOf(this.catchType);
        }
    }

    public void write(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeShort(this.startPcRenumbered);
        dataOutputStream.writeShort(this.endPcRenumbered);
        dataOutputStream.writeShort(this.handlerPcRenumbered);
        dataOutputStream.writeShort(this.catchTypeIndex);
    }
}
