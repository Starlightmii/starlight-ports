package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.Ad;
import com.oplus.systemui.plugins.r8.Dd;
import com.oplus.systemui.plugins.r8.Fd;
import com.oplus.systemui.plugins.r8.Hd;
import com.oplus.systemui.plugins.r8.InterfaceC0679xd;
import com.oplus.systemui.plugins.r8.InterfaceC0707yd;
import com.oplus.systemui.plugins.r8.InterfaceC0735zd;
import com.oplus.systemui.plugins.r8.Kd;
import com.oplus.systemui.plugins.r8.Md;
import com.oplus.systemui.plugins.r8.Od;
import com.oplus.systemui.plugins.r8.Qd;
import com.oplus.systemui.plugins.r8.Rd;
import com.oplus.systemui.plugins.r8.Sd;
import java.util.List;
import kotlin.reflect.KVariance;

/* JADX INFO: loaded from: classes.dex */
public class ReflectionFactory {
    private static final String KOTLIN_JVM_FUNCTIONS = "kotlin.jvm.functions.";

    public InterfaceC0679xd createKotlinClass(Class cls) {
        return new ClassReference(cls);
    }

    public Ad function(FunctionReference functionReference) {
        return functionReference;
    }

    public InterfaceC0679xd getOrCreateKotlinClass(Class cls) {
        return new ClassReference(cls);
    }

    public InterfaceC0735zd getOrCreateKotlinPackage(Class cls, String str) {
        return new PackageReference(cls, str);
    }

    public Qd mutableCollectionType(Qd qd) {
        TypeReference typeReference = (TypeReference) qd;
        return new TypeReference(qd.getClassifier(), qd.getArguments(), typeReference.getPlatformTypeUpperBound$kotlin_stdlib(), typeReference.getFlags$kotlin_stdlib() | 2);
    }

    public Dd mutableProperty0(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    public Fd mutableProperty1(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    public Hd mutableProperty2(MutablePropertyReference2 mutablePropertyReference2) {
        return mutablePropertyReference2;
    }

    public Qd nothingType(Qd qd) {
        TypeReference typeReference = (TypeReference) qd;
        return new TypeReference(qd.getClassifier(), qd.getArguments(), typeReference.getPlatformTypeUpperBound$kotlin_stdlib(), typeReference.getFlags$kotlin_stdlib() | 4);
    }

    public Qd platformType(Qd qd, Qd qd2) {
        return new TypeReference(qd.getClassifier(), qd.getArguments(), qd2, ((TypeReference) qd).getFlags$kotlin_stdlib());
    }

    public Kd property0(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    public Md property1(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }

    public Od property2(PropertyReference2 propertyReference2) {
        return propertyReference2;
    }

    public String renderLambdaToString(Lambda lambda) {
        return renderLambdaToString((FunctionBase) lambda);
    }

    public void setUpperBounds(Rd rd, List<Qd> list) {
        ((TypeParameterReference) rd).setUpperBounds(list);
    }

    public Qd typeOf(InterfaceC0707yd interfaceC0707yd, List<Sd> list, boolean z) {
        return new TypeReference(interfaceC0707yd, list, z);
    }

    public Rd typeParameter(Object obj, String str, KVariance kVariance, boolean z) {
        return new TypeParameterReference(obj, str, kVariance, z);
    }

    public InterfaceC0679xd createKotlinClass(Class cls, String str) {
        return new ClassReference(cls);
    }

    public InterfaceC0679xd getOrCreateKotlinClass(Class cls, String str) {
        return new ClassReference(cls);
    }

    public String renderLambdaToString(FunctionBase functionBase) {
        String string = functionBase.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
