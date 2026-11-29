package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.Ad;
import com.oplus.systemui.plugins.r8.InterfaceC0651wd;

/* JADX INFO: loaded from: classes.dex */
public class FunctionReference extends CallableReference implements FunctionBase, Ad {
    private final int arity;
    private final int flags;

    public FunctionReference(int i) {
        this(i, CallableReference.NO_RECEIVER, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC0651wd computeReflected() {
        return Reflection.function(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference functionReference = (FunctionReference) obj;
            return getName().equals(functionReference.getName()) && getSignature().equals(functionReference.getSignature()) && this.flags == functionReference.flags && this.arity == functionReference.arity && Intrinsics.areEqual(getBoundReceiver(), functionReference.getBoundReceiver()) && Intrinsics.areEqual(getOwner(), functionReference.getOwner());
        }
        if (obj instanceof Ad) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // com.oplus.systemui.plugins.r8.Ad
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // com.oplus.systemui.plugins.r8.Ad
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // com.oplus.systemui.plugins.r8.Ad
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // com.oplus.systemui.plugins.r8.Ad
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.CallableReference, com.oplus.systemui.plugins.r8.InterfaceC0651wd
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC0651wd interfaceC0651wdCompute = compute();
        if (interfaceC0651wdCompute != this) {
            return interfaceC0651wdCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public FunctionReference(int i, Object obj) {
        this(i, obj, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public Ad getReflected() {
        return (Ad) super.getReflected();
    }

    public FunctionReference(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = i2 >> 1;
    }
}
