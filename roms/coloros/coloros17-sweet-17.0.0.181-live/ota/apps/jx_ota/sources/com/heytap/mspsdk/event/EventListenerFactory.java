package com.heytap.mspsdk.event;

/* JADX INFO: loaded from: classes.dex */
public interface EventListenerFactory {

    public static class DefaultEventListener implements EventListener {
        @Override // com.heytap.mspsdk.event.EventListener
        public void onAssembleTargetBundleEnd() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onAssembleTargetBundleStart() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onCallEnd() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onCallException() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onCallInvoke() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onCallInvokeEnd() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onCheckCoreBinderEnd() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onCheckCoreBinderStart() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onCheckMspVersionEnd() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onCheckMspVersionStart() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onCheckTargetCpEnd() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onCheckTargetCpStart() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onCoreActivityResult() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onCoreActivityStart() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onRelativeConnectDetectEnd() {
        }

        @Override // com.heytap.mspsdk.event.EventListener
        public void onRelativeConnectDetectStart() {
        }
    }

    EventListener createListener();
}
