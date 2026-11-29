package com.oplus.nearx.cloudconfig.datasource;

import android.content.Context;
import androidx.view.e;
import com.oplus.nearx.cloudconfig.bean.UpdateConfigItem;
import com.oplus.nearx.cloudconfig.datasource.task.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.j;
import kotlin.n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/oplus/nearx/cloudconfig/datasource/task/d;", "downloadRet", "Lkotlin/n;", "invoke", "(Lcom/oplus/nearx/cloudconfig/datasource/task/d;)V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class ConfigsUpdateLogic$downloadConfig$1 extends Lambda implements sf.b {
    final /* synthetic */ sf.b $callback;
    final /* synthetic */ UpdateConfigItem $config;
    final /* synthetic */ Context $context;
    final /* synthetic */ Ref$BooleanRef $success;
    final /* synthetic */ String $tag;
    final /* synthetic */ com.oplus.nearx.cloudconfig.stat.a $taskStat;
    final /* synthetic */ a this$0;

    /* JADX INFO: renamed from: com.oplus.nearx.cloudconfig.datasource.ConfigsUpdateLogic$downloadConfig$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/n;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    public static final class AnonymousClass1 extends Lambda implements sf.a {
        public AnonymousClass1() {
            super(0);
        }

        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo43invoke() {
            m36invoke();
            return n.f10928a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m36invoke() {
            ConfigsUpdateLogic$downloadConfig$1 configsUpdateLogic$downloadConfig$1 = ConfigsUpdateLogic$downloadConfig$1.this;
            Ref$BooleanRef ref$BooleanRef = configsUpdateLogic$downloadConfig$1.$success;
            configsUpdateLogic$downloadConfig$1.getClass();
            ConfigsUpdateLogic$downloadConfig$1.this.getClass();
            ConfigsUpdateLogic$downloadConfig$1 configsUpdateLogic$downloadConfig$2 = ConfigsUpdateLogic$downloadConfig$1.this;
            UpdateConfigItem updateConfigItem = configsUpdateLogic$downloadConfig$2.$config;
            Context context = configsUpdateLogic$downloadConfig$2.$context;
            String str = configsUpdateLogic$downloadConfig$2.$tag;
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.oplus.nearx.cloudconfig.datasource.ConfigsUpdateLogic$downloadConfig$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/n;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    public static final class AnonymousClass2 extends Lambda implements sf.a {
        public AnonymousClass2() {
            super(0);
        }

        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo43invoke() {
            m37invoke();
            return n.f10928a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m37invoke() {
            ConfigsUpdateLogic$downloadConfig$1 configsUpdateLogic$downloadConfig$1 = ConfigsUpdateLogic$downloadConfig$1.this;
            Ref$BooleanRef ref$BooleanRef = configsUpdateLogic$downloadConfig$1.$success;
            configsUpdateLogic$downloadConfig$1.getClass();
            ConfigsUpdateLogic$downloadConfig$1.this.getClass();
            ConfigsUpdateLogic$downloadConfig$1 configsUpdateLogic$downloadConfig$2 = ConfigsUpdateLogic$downloadConfig$1.this;
            UpdateConfigItem updateConfigItem = configsUpdateLogic$downloadConfig$2.$config;
            Context context = configsUpdateLogic$downloadConfig$2.$context;
            String str = configsUpdateLogic$downloadConfig$2.$tag;
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.oplus.nearx.cloudconfig.datasource.ConfigsUpdateLogic$downloadConfig$1$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/n;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    public static final class AnonymousClass3 extends Lambda implements sf.a {
        public AnonymousClass3() {
            super(0);
        }

        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo43invoke() {
            m38invoke();
            return n.f10928a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m38invoke() {
            ConfigsUpdateLogic$downloadConfig$1 configsUpdateLogic$downloadConfig$1 = ConfigsUpdateLogic$downloadConfig$1.this;
            Ref$BooleanRef ref$BooleanRef = configsUpdateLogic$downloadConfig$1.$success;
            configsUpdateLogic$downloadConfig$1.getClass();
            ConfigsUpdateLogic$downloadConfig$1.this.getClass();
            ConfigsUpdateLogic$downloadConfig$1 configsUpdateLogic$downloadConfig$2 = ConfigsUpdateLogic$downloadConfig$1.this;
            UpdateConfigItem updateConfigItem = configsUpdateLogic$downloadConfig$2.$config;
            Context context = configsUpdateLogic$downloadConfig$2.$context;
            String str = configsUpdateLogic$downloadConfig$2.$tag;
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigsUpdateLogic$downloadConfig$1(a aVar, String str, UpdateConfigItem updateConfigItem, com.oplus.nearx.cloudconfig.stat.a aVar2, Ref$BooleanRef ref$BooleanRef, Context context, sf.b bVar) {
        super(1);
        this.$tag = str;
        this.$config = updateConfigItem;
        this.$success = ref$BooleanRef;
        this.$context = context;
        this.$callback = bVar;
    }

    public final void invoke(d downloadRet) {
        j.h(downloadRet, "downloadRet");
        throw null;
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        e.y(obj);
        invoke((d) null);
        return n.f10928a;
    }
}
