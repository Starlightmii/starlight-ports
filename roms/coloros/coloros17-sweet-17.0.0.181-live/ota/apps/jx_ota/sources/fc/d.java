package fc;

import com.google.android.managementapi.oemsystemupdate.model.Instruction;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f8915a;

    static {
        int[] iArr = new int[Instruction.InstructionType.values().length];
        f8915a = iArr;
        try {
            iArr[Instruction.InstructionType.BLOCK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f8915a[Instruction.InstructionType.USER_PROMPT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
