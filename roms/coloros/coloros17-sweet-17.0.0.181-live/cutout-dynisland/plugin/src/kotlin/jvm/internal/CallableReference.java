package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.InterfaceC0651wd;
import com.oplus.systemui.plugins.r8.InterfaceC0735zd;
import com.oplus.systemui.plugins.r8.Qd;
import com.oplus.systemui.plugins.r8.Rd;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KVisibility;

/* JADX INFO: loaded from: classes.dex */
public abstract class CallableReference implements InterfaceC0651wd, Serializable {
    public static final Object NO_RECEIVER = NoReceiver.INSTANCE;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient InterfaceC0651wd reflected;
    private final String signature;

    public static class NoReceiver implements Serializable {
        private static final NoReceiver INSTANCE = new NoReceiver();

        private NoReceiver() {
        }

        private Object readResolve() throws ObjectStreamException {
            return INSTANCE;
        }
    }

    public CallableReference() {
        this(NO_RECEIVER);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0651wd
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0651wd
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public InterfaceC0651wd compute() {
        InterfaceC0651wd interfaceC0651wd = this.reflected;
        if (interfaceC0651wd != null) {
            return interfaceC0651wd;
        }
        InterfaceC0651wd interfaceC0651wdComputeReflected = computeReflected();
        this.reflected = interfaceC0651wdComputeReflected;
        return interfaceC0651wdComputeReflected;
    }

    public abstract InterfaceC0651wd computeReflected();

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0623vd
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public InterfaceC0735zd getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? Reflection.getOrCreateKotlinPackage(cls) : Reflection.getOrCreateKotlinClass(cls);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0651wd
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public InterfaceC0651wd getReflected() {
        InterfaceC0651wd interfaceC0651wdCompute = compute();
        if (interfaceC0651wdCompute != this) {
            return interfaceC0651wdCompute;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0651wd
    public Qd getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0651wd
    public List<Rd> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0651wd
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0651wd
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0651wd
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0651wd
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0651wd
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public CallableReference(Object obj) {
        this(obj, null, null, null, false);
    }

    public CallableReference(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }
}
