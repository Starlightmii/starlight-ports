package defpackage;

import java.util.function.IntUnaryOperator;
import org.apache.commons.compress.harmony.unpack200.bytecode.OperandManager;
import org.apache.commons.compress.harmony.unpack200.bytecode.forms.LookupSwitchForm;
import org.apache.commons.compress.harmony.unpack200.bytecode.forms.TableSwitchForm;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q9 implements IntUnaryOperator {
    public final /* synthetic */ int a;
    public /* synthetic */ OperandManager b;

    public /* synthetic */ q9(int i) {
        this.a = i;
    }

    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i) {
        int i2 = this.a;
        OperandManager operandManager = this.b;
        switch (i2) {
            case 0:
                return LookupSwitchForm.lambda$setByteCodeOperands$0(operandManager, i);
            case 1:
                return LookupSwitchForm.lambda$setByteCodeOperands$1(operandManager, i);
            default:
                return TableSwitchForm.lambda$setByteCodeOperands$0(operandManager, i);
        }
    }
}
