package com.wave.zero.flow.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.conscrypt.BuildConfig;
import org.json.JSONObject;
import z.C0611nb;
import z.Hf;
import z.Mp;
import z.Nj;
import z.Z3;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/wave/zero/flow/service/PlatformAssistDaemon$registerDxsActionReceiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PlatformAssistDaemon$registerDxsActionReceiver$1 extends BroadcastReceiver {
    final /* synthetic */ String aatfw;
    final /* synthetic */ PlatformAssistDaemon abwuff;

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.service.PlatformAssistDaemon$registerDxsActionReceiver$1$onReceive$1", f = "PlatformAssistDaemon.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class aatfw extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ com.wave.zero.flow.features.dxs.aatfw fgxivodr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public aatfw(com.wave.zero.flow.features.dxs.aatfw aatfwVar, Continuation<? super aatfw> continuation) {
            super(2, continuation);
            this.fgxivodr = aatfwVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new aatfw(this.fgxivodr, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                int iAjlywc = C0611nb.aatfw.ajlywc();
                this.fgxivodr.bsu("/setAppPort?port=" + iAjlywc, "GET", null, 3000);
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((aatfw) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public PlatformAssistDaemon$registerDxsActionReceiver$1(String str, PlatformAssistDaemon platformAssistDaemon) {
        this.aatfw = str;
        this.abwuff = platformAssistDaemon;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        if (Intrinsics.areEqual(action, this.aatfw + ".ACTION_DXS_STARTED") || StringsKt.ahdpsbxig(action, ".ACTION_DXS_STARTED")) {
            int intExtra = intent.getIntExtra("port", 0);
            if (intExtra > 0) {
                Iterator<T> it = Hf.aatfw.acgpossk().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((Z3) next) instanceof com.wave.zero.flow.features.dxs.aatfw));
                if (!(next instanceof com.wave.zero.flow.features.dxs.aatfw)) {
                    next = null;
                }
                com.wave.zero.flow.features.dxs.aatfw aatfwVar = (com.wave.zero.flow.features.dxs.aatfw) next;
                if (aatfwVar != null) {
                    aatfwVar.ecwq(context, intExtra);
                    aatfwVar.djpevh();
                    aatfwVar.cvgpnki();
                    BuildersKt__Builders_commonKt.launch$default(this.abwuff.scope, Dispatchers.getIO(), null, new aatfw(aatfwVar, null), 2, null);
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(action, this.aatfw + ".ACTION_REQUEST_CONFIG_SYNC") || StringsKt.ahdpsbxig(action, ".ACTION_REQUEST_CONFIG_SYNC")) {
            try {
                Mp mpLgt = this.abwuff.lgt();
                if (mpLgt != null) {
                    mpLgt.atann("request_init_config", new JSONObject());
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (Intrinsics.areEqual(action, this.aatfw + ".ACTION_PAUSE_ACCESSIBILITY") || StringsKt.ahdpsbxig(action, ".ACTION_PAUSE_ACCESSIBILITY") || StringsKt.ahdpsbxig(action, ".pause.accessibility")) {
            String stringExtra = intent.getStringExtra(Nj.KEY_PACKAGE);
            if (stringExtra == null) {
                stringExtra = BuildConfig.FLAVOR;
            }
            PlatformAssistDaemon.INSTANCE.ajlywc(stringExtra);
            return;
        }
        if (Intrinsics.areEqual(action, this.aatfw + ".ACTION_RESUME_ACCESSIBILITY") || StringsKt.ahdpsbxig(action, ".ACTION_RESUME_ACCESSIBILITY") || StringsKt.ahdpsbxig(action, ".resume.accessibility")) {
            PlatformAssistDaemon.INSTANCE.anhzavru();
        }
    }
}
