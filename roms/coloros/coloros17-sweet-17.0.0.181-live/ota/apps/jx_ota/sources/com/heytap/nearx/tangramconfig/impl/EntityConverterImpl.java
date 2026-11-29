package com.heytap.nearx.tangramconfig.impl;

import com.allawn.cryptography.security.attestation.AttestationProperties;
import com.heytap.mcssdk.mode.Message;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.anotation.FieldIndex;
import com.heytap.nearx.tangramconfig.api.EntityConverter;
import com.heytap.nearx.tangramconfig.api.QueryConverter;
import com.heytap.nearx.tangramconfig.bean.CoreEntity;
import com.heytap.nearx.tangramconfig.util.LogUtils;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.u;
import kotlin.text.v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001e*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u00022&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004:\u0001\u001eB#\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u0016\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010\u0018J(\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0017\u0010\u001d\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001c\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\u0018R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/EntityConverterImpl;", "T", "Lcom/heytap/nearx/tangramconfig/api/EntityConverter;", "Lcom/heytap/nearx/tangramconfig/bean/CoreEntity;", "Lcom/heytap/nearx/tangramconfig/api/QueryConverter;", "", "", Message.TYPE, "Ljava/lang/reflect/Type;", "annotations", "", "", "retrofit", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;)V", "getAnnotations", "()[Ljava/lang/annotation/Annotation;", "[Ljava/lang/annotation/Annotation;", "getRetrofit", "()Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "getType", "()Ljava/lang/reflect/Type;", "convert", "value", "(Lcom/heytap/nearx/tangramconfig/bean/CoreEntity;)Ljava/lang/Object;", "convertQuery", "convertToBase", "", AttestationProperties.SIGNING_CERT_ENTITY, "convertToObj", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EntityConverterImpl<T> implements EntityConverter<CoreEntity, T>, QueryConverter<Map<String, ? extends String>, Map<String, ? extends String>> {
    private final Annotation[] annotations;
    private final TangramConfigCtrl retrofit;
    private final Type type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final EntityConverter.Factory DEFAULT = new EntityConverter.Factory() { // from class: com.heytap.nearx.tangramconfig.impl.EntityConverterImpl$Companion$DEFAULT$1
        @Override // com.heytap.nearx.tangramconfig.api.EntityConverter.Factory
        public <T> EntityConverter<CoreEntity, T> entityConverter(Type type, Annotation[] annotations, TangramConfigCtrl retrofit) {
            j.g(type, "type");
            j.g(annotations, "annotations");
            j.g(retrofit, "retrofit");
            return new EntityConverterImpl(type, annotations, retrofit);
        }
    };
    private static final EntityConverter.ConverterFactory CoreEntityFactory = new EntityConverter.ConverterFactory() { // from class: com.heytap.nearx.tangramconfig.impl.EntityConverterImpl$Companion$CoreEntityFactory$1
        @Override // com.heytap.nearx.tangramconfig.api.EntityConverter.ConverterFactory
        public <In, Out> EntityConverter<In, Out> createConverter(TangramConfigCtrl retrofit, Type inType, Type outType) {
            j.g(retrofit, "retrofit");
            j.g(inType, "inType");
            j.g(outType, "outType");
            return inType.equals(CoreEntity.class) ? new EntityConverterImpl(outType, new Annotation[0], retrofit) : super.createConverter(retrofit, inType, outType);
        }
    };

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/EntityConverterImpl$Companion;", "", "()V", "CoreEntityFactory", "Lcom/heytap/nearx/tangramconfig/api/EntityConverter$ConverterFactory;", "getCoreEntityFactory", "()Lcom/heytap/nearx/tangramconfig/api/EntityConverter$ConverterFactory;", "DEFAULT", "Lcom/heytap/nearx/tangramconfig/api/EntityConverter$Factory;", "getDEFAULT", "()Lcom/heytap/nearx/tangramconfig/api/EntityConverter$Factory;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final EntityConverter.ConverterFactory getCoreEntityFactory() {
            return EntityConverterImpl.CoreEntityFactory;
        }

        public final EntityConverter.Factory getDEFAULT() {
            return EntityConverterImpl.DEFAULT;
        }

        private Companion() {
        }
    }

    public EntityConverterImpl(Type type, Annotation[] annotations, TangramConfigCtrl retrofit) {
        j.g(type, "type");
        j.g(annotations, "annotations");
        j.g(retrofit, "retrofit");
        this.type = type;
        this.annotations = annotations;
        this.retrofit = retrofit;
    }

    private final Object convertToBase(String entity, Type type) {
        if (j.b(type, String.class)) {
            return entity;
        }
        if (j.b(type, Short.TYPE)) {
            return v.Y(entity);
        }
        if (j.b(type, Integer.TYPE)) {
            return v.W(entity);
        }
        if (j.b(type, Long.TYPE)) {
            return v.X(entity);
        }
        if (j.b(type, Float.TYPE)) {
            return u.L(entity);
        }
        if (j.b(type, Double.TYPE)) {
            return u.K(entity);
        }
        if (j.b(type, Boolean.TYPE)) {
            return Boolean.valueOf(Boolean.parseBoolean(entity));
        }
        return null;
    }

    private final T convertToObj(CoreEntity entity) {
        Object objConvertToBase;
        try {
            Type type = this.type;
            j.e(type, "null cannot be cast to non-null type java.lang.Class<T of com.heytap.nearx.tangramconfig.impl.EntityConverterImpl>");
            Class cls = (Class) type;
            T t4 = (T) cls.newInstance();
            if (t4 == null) {
                return null;
            }
            Field[] declaredFields = cls.getDeclaredFields();
            j.f(declaredFields, "clazz.declaredFields");
            for (Field field : declaredFields) {
                FieldIndex fieldIndex = (FieldIndex) field.getAnnotation(FieldIndex.class);
                if (fieldIndex == null) {
                    fieldIndex = null;
                }
                if (fieldIndex != null) {
                    switch (fieldIndex.index()) {
                        case 1:
                            String data1 = entity.getData1();
                            Class<?> type2 = field.getType();
                            j.f(type2, "field.type");
                            objConvertToBase = convertToBase(data1, type2);
                            break;
                        case 2:
                            String data2 = entity.getData2();
                            Class<?> type3 = field.getType();
                            j.f(type3, "field.type");
                            objConvertToBase = convertToBase(data2, type3);
                            break;
                        case 3:
                            String data3 = entity.getData3();
                            Class<?> type4 = field.getType();
                            j.f(type4, "field.type");
                            objConvertToBase = convertToBase(data3, type4);
                            break;
                        case 4:
                            String data4 = entity.getData4();
                            Class<?> type5 = field.getType();
                            j.f(type5, "field.type");
                            objConvertToBase = convertToBase(data4, type5);
                            break;
                        case 5:
                            String data5 = entity.getData5();
                            Class<?> type6 = field.getType();
                            j.f(type6, "field.type");
                            objConvertToBase = convertToBase(data5, type6);
                            break;
                        case 6:
                            String data6 = entity.getData6();
                            Class<?> type7 = field.getType();
                            j.f(type7, "field.type");
                            objConvertToBase = convertToBase(data6, type7);
                            break;
                        case 7:
                            String data7 = entity.getData7();
                            Class<?> type8 = field.getType();
                            j.f(type8, "field.type");
                            objConvertToBase = convertToBase(data7, type8);
                            break;
                        case 8:
                            String data8 = entity.getData8();
                            Class<?> type9 = field.getType();
                            j.f(type9, "field.type");
                            objConvertToBase = convertToBase(data8, type9);
                            break;
                        case 9:
                            String data9 = entity.getData9();
                            Class<?> type10 = field.getType();
                            j.f(type10, "field.type");
                            objConvertToBase = convertToBase(data9, type10);
                            break;
                        case 10:
                            String data10 = entity.getData10();
                            Class<?> type11 = field.getType();
                            j.f(type11, "field.type");
                            objConvertToBase = convertToBase(data10, type11);
                            break;
                        case 11:
                            String data11 = entity.getData11();
                            Class<?> type12 = field.getType();
                            j.f(type12, "field.type");
                            objConvertToBase = convertToBase(data11, type12);
                            break;
                        case 12:
                            String data12 = entity.getData12();
                            Class<?> type13 = field.getType();
                            j.f(type13, "field.type");
                            objConvertToBase = convertToBase(data12, type13);
                            break;
                        case 13:
                            String data13 = entity.getData13();
                            Class<?> type14 = field.getType();
                            j.f(type14, "field.type");
                            objConvertToBase = convertToBase(data13, type14);
                            break;
                        case 14:
                            String data14 = entity.getData14();
                            Class<?> type15 = field.getType();
                            j.f(type15, "field.type");
                            objConvertToBase = convertToBase(data14, type15);
                            break;
                        case 15:
                            String data15 = entity.getData15();
                            Class<?> type16 = field.getType();
                            j.f(type16, "field.type");
                            objConvertToBase = convertToBase(data15, type16);
                            break;
                        case 16:
                            String data16 = entity.getData16();
                            Class<?> type17 = field.getType();
                            j.f(type17, "field.type");
                            objConvertToBase = convertToBase(data16, type17);
                            break;
                        case 17:
                            String data17 = entity.getData17();
                            Class<?> type18 = field.getType();
                            j.f(type18, "field.type");
                            objConvertToBase = convertToBase(data17, type18);
                            break;
                        case 18:
                            String data18 = entity.getData18();
                            Class<?> type19 = field.getType();
                            j.f(type19, "field.type");
                            objConvertToBase = convertToBase(data18, type19);
                            break;
                        case 19:
                            String data19 = entity.getData19();
                            Class<?> type20 = field.getType();
                            j.f(type20, "field.type");
                            objConvertToBase = convertToBase(data19, type20);
                            break;
                        case 20:
                            String data20 = entity.getData20();
                            Class<?> type21 = field.getType();
                            j.f(type21, "field.type");
                            objConvertToBase = convertToBase(data20, type21);
                            break;
                        case 21:
                            String data21 = entity.getData21();
                            Class<?> type22 = field.getType();
                            j.f(type22, "field.type");
                            objConvertToBase = convertToBase(data21, type22);
                            break;
                        case 22:
                            String data22 = entity.getData22();
                            Class<?> type23 = field.getType();
                            j.f(type23, "field.type");
                            objConvertToBase = convertToBase(data22, type23);
                            break;
                        case 23:
                            String data23 = entity.getData23();
                            Class<?> type24 = field.getType();
                            j.f(type24, "field.type");
                            objConvertToBase = convertToBase(data23, type24);
                            break;
                        case 24:
                            String data24 = entity.getData24();
                            Class<?> type25 = field.getType();
                            j.f(type25, "field.type");
                            objConvertToBase = convertToBase(data24, type25);
                            break;
                        case 25:
                            String data25 = entity.getData25();
                            Class<?> type26 = field.getType();
                            j.f(type26, "field.type");
                            objConvertToBase = convertToBase(data25, type26);
                            break;
                        case 26:
                            String data26 = entity.getData26();
                            Class<?> type27 = field.getType();
                            j.f(type27, "field.type");
                            objConvertToBase = convertToBase(data26, type27);
                            break;
                        case 27:
                            String data27 = entity.getData27();
                            Class<?> type28 = field.getType();
                            j.f(type28, "field.type");
                            objConvertToBase = convertToBase(data27, type28);
                            break;
                        case 28:
                            String data28 = entity.getData28();
                            Class<?> type29 = field.getType();
                            j.f(type29, "field.type");
                            objConvertToBase = convertToBase(data28, type29);
                            break;
                        case 29:
                            String data29 = entity.getData29();
                            Class<?> type30 = field.getType();
                            j.f(type30, "field.type");
                            objConvertToBase = convertToBase(data29, type30);
                            break;
                        case 30:
                            String data30 = entity.getData30();
                            Class<?> type31 = field.getType();
                            j.f(type31, "field.type");
                            objConvertToBase = convertToBase(data30, type31);
                            break;
                        case 31:
                            String data31 = entity.getData31();
                            Class<?> type32 = field.getType();
                            j.f(type32, "field.type");
                            objConvertToBase = convertToBase(data31, type32);
                            break;
                        case 32:
                            String data32 = entity.getData32();
                            Class<?> type33 = field.getType();
                            j.f(type33, "field.type");
                            objConvertToBase = convertToBase(data32, type33);
                            break;
                        case 33:
                            String data33 = entity.getData33();
                            Class<?> type34 = field.getType();
                            j.f(type34, "field.type");
                            objConvertToBase = convertToBase(data33, type34);
                            break;
                        case 34:
                            String data34 = entity.getData34();
                            Class<?> type35 = field.getType();
                            j.f(type35, "field.type");
                            objConvertToBase = convertToBase(data34, type35);
                            break;
                        case 35:
                            String data35 = entity.getData35();
                            Class<?> type36 = field.getType();
                            j.f(type36, "field.type");
                            objConvertToBase = convertToBase(data35, type36);
                            break;
                        case 36:
                            String data36 = entity.getData36();
                            Class<?> type37 = field.getType();
                            j.f(type37, "field.type");
                            objConvertToBase = convertToBase(data36, type37);
                            break;
                        case 37:
                            String data37 = entity.getData37();
                            Class<?> type38 = field.getType();
                            j.f(type38, "field.type");
                            objConvertToBase = convertToBase(data37, type38);
                            break;
                        case 38:
                            String data38 = entity.getData38();
                            Class<?> type39 = field.getType();
                            j.f(type39, "field.type");
                            objConvertToBase = convertToBase(data38, type39);
                            break;
                        case 39:
                            String data39 = entity.getData39();
                            Class<?> type40 = field.getType();
                            j.f(type40, "field.type");
                            objConvertToBase = convertToBase(data39, type40);
                            break;
                        case 40:
                            String data40 = entity.getData40();
                            Class<?> type41 = field.getType();
                            j.f(type41, "field.type");
                            objConvertToBase = convertToBase(data40, type41);
                            break;
                        case 41:
                            String data41 = entity.getData41();
                            Class<?> type42 = field.getType();
                            j.f(type42, "field.type");
                            objConvertToBase = convertToBase(data41, type42);
                            break;
                        case 42:
                            String data42 = entity.getData42();
                            Class<?> type43 = field.getType();
                            j.f(type43, "field.type");
                            objConvertToBase = convertToBase(data42, type43);
                            break;
                        case 43:
                            String data43 = entity.getData43();
                            Class<?> type44 = field.getType();
                            j.f(type44, "field.type");
                            objConvertToBase = convertToBase(data43, type44);
                            break;
                        case 44:
                            String data44 = entity.getData44();
                            Class<?> type45 = field.getType();
                            j.f(type45, "field.type");
                            objConvertToBase = convertToBase(data44, type45);
                            break;
                        case 45:
                            String data45 = entity.getData45();
                            Class<?> type46 = field.getType();
                            j.f(type46, "field.type");
                            objConvertToBase = convertToBase(data45, type46);
                            break;
                        case 46:
                            String data46 = entity.getData46();
                            Class<?> type47 = field.getType();
                            j.f(type47, "field.type");
                            objConvertToBase = convertToBase(data46, type47);
                            break;
                        case 47:
                            String data47 = entity.getData47();
                            Class<?> type48 = field.getType();
                            j.f(type48, "field.type");
                            objConvertToBase = convertToBase(data47, type48);
                            break;
                        case 48:
                            String data48 = entity.getData48();
                            Class<?> type49 = field.getType();
                            j.f(type49, "field.type");
                            objConvertToBase = convertToBase(data48, type49);
                            break;
                        case 49:
                            String data49 = entity.getData49();
                            Class<?> type50 = field.getType();
                            j.f(type50, "field.type");
                            objConvertToBase = convertToBase(data49, type50);
                            break;
                        case 50:
                            String data50 = entity.getData50();
                            Class<?> type51 = field.getType();
                            j.f(type51, "field.type");
                            objConvertToBase = convertToBase(data50, type51);
                            break;
                        case 51:
                            String data51 = entity.getData51();
                            Class<?> type52 = field.getType();
                            j.f(type52, "field.type");
                            objConvertToBase = convertToBase(data51, type52);
                            break;
                        case 52:
                            String data52 = entity.getData52();
                            Class<?> type53 = field.getType();
                            j.f(type53, "field.type");
                            objConvertToBase = convertToBase(data52, type53);
                            break;
                        case 53:
                            String data53 = entity.getData53();
                            Class<?> type54 = field.getType();
                            j.f(type54, "field.type");
                            objConvertToBase = convertToBase(data53, type54);
                            break;
                        case 54:
                            String data54 = entity.getData54();
                            Class<?> type55 = field.getType();
                            j.f(type55, "field.type");
                            objConvertToBase = convertToBase(data54, type55);
                            break;
                        case 55:
                            String data55 = entity.getData55();
                            Class<?> type56 = field.getType();
                            j.f(type56, "field.type");
                            objConvertToBase = convertToBase(data55, type56);
                            break;
                        case 56:
                            String data56 = entity.getData56();
                            Class<?> type57 = field.getType();
                            j.f(type57, "field.type");
                            objConvertToBase = convertToBase(data56, type57);
                            break;
                        case 57:
                            String data57 = entity.getData57();
                            Class<?> type58 = field.getType();
                            j.f(type58, "field.type");
                            objConvertToBase = convertToBase(data57, type58);
                            break;
                        case 58:
                            String data58 = entity.getData58();
                            Class<?> type59 = field.getType();
                            j.f(type59, "field.type");
                            objConvertToBase = convertToBase(data58, type59);
                            break;
                        case 59:
                            String data59 = entity.getData59();
                            Class<?> type60 = field.getType();
                            j.f(type60, "field.type");
                            objConvertToBase = convertToBase(data59, type60);
                            break;
                        case 60:
                            String data60 = entity.getData60();
                            Class<?> type61 = field.getType();
                            j.f(type61, "field.type");
                            objConvertToBase = convertToBase(data60, type61);
                            break;
                        case 61:
                            String data61 = entity.getData61();
                            Class<?> type62 = field.getType();
                            j.f(type62, "field.type");
                            objConvertToBase = convertToBase(data61, type62);
                            break;
                        case 62:
                            String data62 = entity.getData62();
                            Class<?> type63 = field.getType();
                            j.f(type63, "field.type");
                            objConvertToBase = convertToBase(data62, type63);
                            break;
                        case 63:
                            String data63 = entity.getData63();
                            Class<?> type64 = field.getType();
                            j.f(type64, "field.type");
                            objConvertToBase = convertToBase(data63, type64);
                            break;
                        case 64:
                            String data64 = entity.getData64();
                            Class<?> type65 = field.getType();
                            j.f(type65, "field.type");
                            objConvertToBase = convertToBase(data64, type65);
                            break;
                        case 65:
                            String data65 = entity.getData65();
                            Class<?> type66 = field.getType();
                            j.f(type66, "field.type");
                            objConvertToBase = convertToBase(data65, type66);
                            break;
                        case 66:
                            String data66 = entity.getData66();
                            Class<?> type67 = field.getType();
                            j.f(type67, "field.type");
                            objConvertToBase = convertToBase(data66, type67);
                            break;
                        case 67:
                            String data67 = entity.getData67();
                            Class<?> type68 = field.getType();
                            j.f(type68, "field.type");
                            objConvertToBase = convertToBase(data67, type68);
                            break;
                        case 68:
                            String data68 = entity.getData68();
                            Class<?> type69 = field.getType();
                            j.f(type69, "field.type");
                            objConvertToBase = convertToBase(data68, type69);
                            break;
                        case 69:
                            String data69 = entity.getData69();
                            Class<?> type70 = field.getType();
                            j.f(type70, "field.type");
                            objConvertToBase = convertToBase(data69, type70);
                            break;
                        case 70:
                            String data70 = entity.getData70();
                            Class<?> type71 = field.getType();
                            j.f(type71, "field.type");
                            objConvertToBase = convertToBase(data70, type71);
                            break;
                        case 71:
                            String data71 = entity.getData71();
                            Class<?> type72 = field.getType();
                            j.f(type72, "field.type");
                            objConvertToBase = convertToBase(data71, type72);
                            break;
                        case 72:
                            String data72 = entity.getData72();
                            Class<?> type73 = field.getType();
                            j.f(type73, "field.type");
                            objConvertToBase = convertToBase(data72, type73);
                            break;
                        case 73:
                            String data73 = entity.getData73();
                            Class<?> type74 = field.getType();
                            j.f(type74, "field.type");
                            objConvertToBase = convertToBase(data73, type74);
                            break;
                        case 74:
                            String data74 = entity.getData74();
                            Class<?> type75 = field.getType();
                            j.f(type75, "field.type");
                            objConvertToBase = convertToBase(data74, type75);
                            break;
                        case 75:
                            String data75 = entity.getData75();
                            Class<?> type76 = field.getType();
                            j.f(type76, "field.type");
                            objConvertToBase = convertToBase(data75, type76);
                            break;
                        case 76:
                            String data76 = entity.getData76();
                            Class<?> type77 = field.getType();
                            j.f(type77, "field.type");
                            objConvertToBase = convertToBase(data76, type77);
                            break;
                        case 77:
                            String data77 = entity.getData77();
                            Class<?> type78 = field.getType();
                            j.f(type78, "field.type");
                            objConvertToBase = convertToBase(data77, type78);
                            break;
                        case 78:
                            String data78 = entity.getData78();
                            Class<?> type79 = field.getType();
                            j.f(type79, "field.type");
                            objConvertToBase = convertToBase(data78, type79);
                            break;
                        case 79:
                            String data79 = entity.getData79();
                            Class<?> type80 = field.getType();
                            j.f(type80, "field.type");
                            objConvertToBase = convertToBase(data79, type80);
                            break;
                        case 80:
                            String data80 = entity.getData80();
                            Class<?> type81 = field.getType();
                            j.f(type81, "field.type");
                            objConvertToBase = convertToBase(data80, type81);
                            break;
                        case 81:
                            String data81 = entity.getData81();
                            Class<?> type82 = field.getType();
                            j.f(type82, "field.type");
                            objConvertToBase = convertToBase(data81, type82);
                            break;
                        case 82:
                            String data82 = entity.getData82();
                            Class<?> type83 = field.getType();
                            j.f(type83, "field.type");
                            objConvertToBase = convertToBase(data82, type83);
                            break;
                        case 83:
                            String data83 = entity.getData83();
                            Class<?> type84 = field.getType();
                            j.f(type84, "field.type");
                            objConvertToBase = convertToBase(data83, type84);
                            break;
                        case 84:
                            String data84 = entity.getData84();
                            Class<?> type85 = field.getType();
                            j.f(type85, "field.type");
                            objConvertToBase = convertToBase(data84, type85);
                            break;
                        case 85:
                            String data85 = entity.getData85();
                            Class<?> type86 = field.getType();
                            j.f(type86, "field.type");
                            objConvertToBase = convertToBase(data85, type86);
                            break;
                        case 86:
                            String data86 = entity.getData86();
                            Class<?> type87 = field.getType();
                            j.f(type87, "field.type");
                            objConvertToBase = convertToBase(data86, type87);
                            break;
                        case 87:
                            String data87 = entity.getData87();
                            Class<?> type88 = field.getType();
                            j.f(type88, "field.type");
                            objConvertToBase = convertToBase(data87, type88);
                            break;
                        case 88:
                            String data88 = entity.getData88();
                            Class<?> type89 = field.getType();
                            j.f(type89, "field.type");
                            objConvertToBase = convertToBase(data88, type89);
                            break;
                        case 89:
                            String data89 = entity.getData89();
                            Class<?> type90 = field.getType();
                            j.f(type90, "field.type");
                            objConvertToBase = convertToBase(data89, type90);
                            break;
                        case 90:
                            String data90 = entity.getData90();
                            Class<?> type91 = field.getType();
                            j.f(type91, "field.type");
                            objConvertToBase = convertToBase(data90, type91);
                            break;
                        case 91:
                            String data91 = entity.getData91();
                            Class<?> type92 = field.getType();
                            j.f(type92, "field.type");
                            objConvertToBase = convertToBase(data91, type92);
                            break;
                        case 92:
                            String data92 = entity.getData92();
                            Class<?> type93 = field.getType();
                            j.f(type93, "field.type");
                            objConvertToBase = convertToBase(data92, type93);
                            break;
                        case 93:
                            String data93 = entity.getData93();
                            Class<?> type94 = field.getType();
                            j.f(type94, "field.type");
                            objConvertToBase = convertToBase(data93, type94);
                            break;
                        case 94:
                            String data94 = entity.getData94();
                            Class<?> type95 = field.getType();
                            j.f(type95, "field.type");
                            objConvertToBase = convertToBase(data94, type95);
                            break;
                        case 95:
                            String data95 = entity.getData95();
                            Class<?> type96 = field.getType();
                            j.f(type96, "field.type");
                            objConvertToBase = convertToBase(data95, type96);
                            break;
                        case 96:
                            String data96 = entity.getData96();
                            Class<?> type97 = field.getType();
                            j.f(type97, "field.type");
                            objConvertToBase = convertToBase(data96, type97);
                            break;
                        case 97:
                            String data97 = entity.getData97();
                            Class<?> type98 = field.getType();
                            j.f(type98, "field.type");
                            objConvertToBase = convertToBase(data97, type98);
                            break;
                        case 98:
                            String data98 = entity.getData98();
                            Class<?> type99 = field.getType();
                            j.f(type99, "field.type");
                            objConvertToBase = convertToBase(data98, type99);
                            break;
                        case 99:
                            String data99 = entity.getData99();
                            Class<?> type100 = field.getType();
                            j.f(type100, "field.type");
                            objConvertToBase = convertToBase(data99, type100);
                            break;
                        case 100:
                            String data100 = entity.getData100();
                            Class<?> type101 = field.getType();
                            j.f(type101, "field.type");
                            objConvertToBase = convertToBase(data100, type101);
                            break;
                        default:
                            objConvertToBase = null;
                            break;
                    }
                    if (objConvertToBase != null) {
                        field.setAccessible(true);
                        field.set(t4, objConvertToBase);
                    }
                }
            }
            return t4;
        } catch (Exception e3) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String message = e3.getMessage();
            if (message == null) {
                message = "convertToObjError";
            }
            logUtils.w("EntityConverterImpl", message, e3, new Object[0]);
            return null;
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.QueryConverter
    public /* bridge */ /* synthetic */ Map<String, ? extends String> convertQuery(Map<String, ? extends String> map) {
        return convertQuery2((Map<String, String>) map);
    }

    public final Annotation[] getAnnotations() {
        return this.annotations;
    }

    public final TangramConfigCtrl getRetrofit() {
        return this.retrofit;
    }

    public final Type getType() {
        return this.type;
    }

    @Override // com.heytap.nearx.tangramconfig.api.EntityConverter
    public T convert(CoreEntity value) {
        j.g(value, "value");
        Type type = this.type;
        if (j.b(type, String.class)) {
            return (T) value.getData1();
        }
        if (j.b(type, Short.TYPE)) {
            return (T) v.Y(value.getData1());
        }
        if (j.b(type, Integer.TYPE)) {
            return (T) v.W(value.getData1());
        }
        if (j.b(type, Long.TYPE)) {
            return (T) v.X(value.getData1());
        }
        if (j.b(type, Float.TYPE)) {
            return (T) u.L(value.getData1());
        }
        if (j.b(type, Double.TYPE)) {
            return (T) u.K(value.getData1());
        }
        return j.b(type, Boolean.TYPE) ? (T) Boolean.valueOf(Boolean.parseBoolean(value.getData1())) : convertToObj(value);
    }

    /* JADX INFO: renamed from: convertQuery, reason: avoid collision after fix types in other method */
    public Map<String, String> convertQuery2(Map<String, String> value) {
        j.g(value, "value");
        try {
            Type type = this.type;
            j.e(type, "null cannot be cast to non-null type java.lang.Class<T of com.heytap.nearx.tangramconfig.impl.EntityConverterImpl>");
            Class cls = (Class) type;
            if (Object.class.isAssignableFrom(cls) && !cls.equals(String.class)) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                Field[] declaredFields = cls.getDeclaredFields();
                j.f(declaredFields, "clazz.declaredFields");
                ArrayList<Field> arrayList = new ArrayList();
                for (Field field : declaredFields) {
                    if (value.containsKey(field.getName())) {
                        arrayList.add(field);
                    }
                }
                for (Field field2 : arrayList) {
                    FieldIndex fieldIndex = (FieldIndex) field2.getAnnotation(FieldIndex.class);
                    if (fieldIndex != null) {
                        concurrentHashMap.put(ClientDataEntity.COL_DATA + fieldIndex.index(), String.valueOf(value.get(field2.getName())));
                    }
                }
                return concurrentHashMap;
            }
        } catch (Exception e3) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String message = e3.getMessage();
            if (message == null) {
                message = "convertQueryError";
            }
            logUtils.w("EntityConverterImpl", message, e3, new Object[0]);
        }
        return value;
    }
}
