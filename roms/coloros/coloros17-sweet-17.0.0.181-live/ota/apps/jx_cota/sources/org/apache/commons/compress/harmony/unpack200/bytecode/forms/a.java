package org.apache.commons.compress.harmony.unpack200.bytecode.forms;

import java.util.function.IntUnaryOperator;
import org.apache.commons.compress.harmony.unpack200.bytecode.OperandManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements IntUnaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OperandManager f7688b;

    public /* synthetic */ a(OperandManager operandManager, int i7) {
        this.f7687a = i7;
        this.f7688b = operandManager;
    }

    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i7) {
        int i10 = this.f7687a;
        OperandManager operandManager = this.f7688b;
        switch (i10) {
            case 0:
                return LookupSwitchForm.lambda$setByteCodeOperands$0(operandManager, i7);
            case 1:
                return LookupSwitchForm.lambda$setByteCodeOperands$1(operandManager, i7);
            default:
                return TableSwitchForm.lambda$setByteCodeOperands$0(operandManager, i7);
        }
    }
}
