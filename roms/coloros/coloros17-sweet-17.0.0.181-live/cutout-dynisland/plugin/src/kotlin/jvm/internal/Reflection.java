package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.Ad;
import com.oplus.systemui.plugins.r8.Dd;
import com.oplus.systemui.plugins.r8.F2;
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
import java.util.Arrays;
import java.util.Collections;
import kotlin.reflect.KVariance;

/* JADX INFO: loaded from: classes.dex */
public class Reflection {
    private static final InterfaceC0679xd[] EMPTY_K_CLASS_ARRAY;
    static final String REFLECTION_NOT_AVAILABLE = " (Kotlin reflection is not available)";
    private static final ReflectionFactory factory;

    static {
        ReflectionFactory reflectionFactory = null;
        try {
            reflectionFactory = (ReflectionFactory) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (reflectionFactory == null) {
            reflectionFactory = new ReflectionFactory();
        }
        factory = reflectionFactory;
        EMPTY_K_CLASS_ARRAY = new InterfaceC0679xd[0];
    }

    public static InterfaceC0679xd createKotlinClass(Class cls) {
        return factory.createKotlinClass(cls);
    }

    public static Ad function(FunctionReference functionReference) {
        return factory.function(functionReference);
    }

    public static InterfaceC0679xd getOrCreateKotlinClass(Class cls) {
        return factory.getOrCreateKotlinClass(cls);
    }

    public static InterfaceC0679xd[] getOrCreateKotlinClasses(Class[] clsArr) {
        int length = clsArr.length;
        if (length == 0) {
            return EMPTY_K_CLASS_ARRAY;
        }
        InterfaceC0679xd[] interfaceC0679xdArr = new InterfaceC0679xd[length];
        for (int i = 0; i < length; i++) {
            interfaceC0679xdArr[i] = getOrCreateKotlinClass(clsArr[i]);
        }
        return interfaceC0679xdArr;
    }

    public static InterfaceC0735zd getOrCreateKotlinPackage(Class cls) {
        return factory.getOrCreateKotlinPackage(cls, "");
    }

    public static Qd mutableCollectionType(Qd qd) {
        return factory.mutableCollectionType(qd);
    }

    public static Dd mutableProperty0(MutablePropertyReference0 mutablePropertyReference0) {
        return factory.mutableProperty0(mutablePropertyReference0);
    }

    public static Fd mutableProperty1(MutablePropertyReference1 mutablePropertyReference1) {
        return factory.mutableProperty1(mutablePropertyReference1);
    }

    public static Hd mutableProperty2(MutablePropertyReference2 mutablePropertyReference2) {
        return factory.mutableProperty2(mutablePropertyReference2);
    }

    public static Qd nothingType(Qd qd) {
        return factory.nothingType(qd);
    }

    public static Qd nullableTypeOf(InterfaceC0707yd interfaceC0707yd) {
        return factory.typeOf(interfaceC0707yd, Collections.EMPTY_LIST, true);
    }

    public static Qd platformType(Qd qd, Qd qd2) {
        return factory.platformType(qd, qd2);
    }

    public static Kd property0(PropertyReference0 propertyReference0) {
        return factory.property0(propertyReference0);
    }

    public static Md property1(PropertyReference1 propertyReference1) {
        return factory.property1(propertyReference1);
    }

    public static Od property2(PropertyReference2 propertyReference2) {
        return factory.property2(propertyReference2);
    }

    public static String renderLambdaToString(Lambda lambda) {
        return factory.renderLambdaToString(lambda);
    }

    public static void setUpperBounds(Rd rd, Qd qd) {
        factory.setUpperBounds(rd, Collections.singletonList(qd));
    }

    public static Qd typeOf(InterfaceC0707yd interfaceC0707yd) {
        return factory.typeOf(interfaceC0707yd, Collections.EMPTY_LIST, false);
    }

    public static Rd typeParameter(Object obj, String str, KVariance kVariance, boolean z) {
        return factory.typeParameter(obj, str, kVariance, z);
    }

    public static InterfaceC0679xd createKotlinClass(Class cls, String str) {
        return factory.createKotlinClass(cls, str);
    }

    public static InterfaceC0679xd getOrCreateKotlinClass(Class cls, String str) {
        return factory.getOrCreateKotlinClass(cls, str);
    }

    public static InterfaceC0735zd getOrCreateKotlinPackage(Class cls, String str) {
        return factory.getOrCreateKotlinPackage(cls, str);
    }

    public static Qd nullableTypeOf(Class cls) {
        return factory.typeOf(getOrCreateKotlinClass(cls), Collections.EMPTY_LIST, true);
    }

    public static String renderLambdaToString(FunctionBase functionBase) {
        return factory.renderLambdaToString(functionBase);
    }

    public static void setUpperBounds(Rd rd, Qd... qdArr) {
        factory.setUpperBounds(rd, F2.W(qdArr));
    }

    public static Qd typeOf(Class cls) {
        return factory.typeOf(getOrCreateKotlinClass(cls), Collections.EMPTY_LIST, false);
    }

    public static Qd nullableTypeOf(Class cls, Sd sd) {
        return factory.typeOf(getOrCreateKotlinClass(cls), Collections.singletonList(sd), true);
    }

    public static Qd typeOf(Class cls, Sd sd) {
        return factory.typeOf(getOrCreateKotlinClass(cls), Collections.singletonList(sd), false);
    }

    public static Qd nullableTypeOf(Class cls, Sd sd, Sd sd2) {
        return factory.typeOf(getOrCreateKotlinClass(cls), Arrays.asList(sd, sd2), true);
    }

    public static Qd typeOf(Class cls, Sd sd, Sd sd2) {
        return factory.typeOf(getOrCreateKotlinClass(cls), Arrays.asList(sd, sd2), false);
    }

    public static Qd nullableTypeOf(Class cls, Sd... sdArr) {
        return factory.typeOf(getOrCreateKotlinClass(cls), F2.W(sdArr), true);
    }

    public static Qd typeOf(Class cls, Sd... sdArr) {
        return factory.typeOf(getOrCreateKotlinClass(cls), F2.W(sdArr), false);
    }
}
