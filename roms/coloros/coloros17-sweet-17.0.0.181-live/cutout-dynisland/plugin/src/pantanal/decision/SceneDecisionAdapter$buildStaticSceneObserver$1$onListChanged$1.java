package pantanal.decision;

import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.pantanal.server.content.recommendlist.SceneInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "pantanal.decision.SceneDecisionAdapter$buildStaticSceneObserver$1$onListChanged$1", f = "SceneDecisionAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SceneDecisionAdapter$buildStaticSceneObserver$1$onListChanged$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $entranceType;
    final /* synthetic */ List<SceneInfo> $originList;
    final /* synthetic */ boolean $supportMultiInstance;
    int label;
    final /* synthetic */ SceneDecisionAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SceneDecisionAdapter$buildStaticSceneObserver$1$onListChanged$1(SceneDecisionAdapter sceneDecisionAdapter, int i, List<SceneInfo> list, boolean z, Continuation<? super SceneDecisionAdapter$buildStaticSceneObserver$1$onListChanged$1> continuation) {
        super(2, continuation);
        this.this$0 = sceneDecisionAdapter;
        this.$entranceType = i;
        this.$originList = list;
        this.$supportMultiInstance = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SceneDecisionAdapter$buildStaticSceneObserver$1$onListChanged$1(this.this$0, this.$entranceType, this.$originList, this.$supportMultiInstance, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((SceneDecisionAdapter$buildStaticSceneObserver$1$onListChanged$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        this.this$0.parseSceneListAndNotity(this.$entranceType, this.$originList, this.$supportMultiInstance);
        return Unit.a;
    }
}
