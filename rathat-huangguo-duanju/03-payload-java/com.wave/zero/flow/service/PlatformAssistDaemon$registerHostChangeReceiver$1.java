package com.wave.zero.flow.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.Result;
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
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.conscrypt.BuildConfig;
import org.json.JSONObject;
import z.AbstractC0475jj;
import z.Hb;
import z.Mp;
import z.X6;
import z.Xl;
import z.uxtbqvaye;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/wave/zero/flow/service/PlatformAssistDaemon$registerHostChangeReceiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PlatformAssistDaemon$registerHostChangeReceiver$1 extends BroadcastReceiver {
    final /* synthetic */ PlatformAssistDaemon aatfw;

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.service.PlatformAssistDaemon$registerHostChangeReceiver$1$onReceive$1", f = "PlatformAssistDaemon.kt", i = {1, 1}, l = {3114, 3122}, m = "invokeSuspend", n = {"serverUrl", "devId"}, s = {"L$0", "L$1"})
    public static final class aatfw extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object ffxhxfettt;
        Object fgxivodr;
        int fpekqu;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ PlatformAssistDaemon frw;
        final /* synthetic */ int ftrwp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public aatfw(String str, PlatformAssistDaemon platformAssistDaemon, int i, Continuation<? super aatfw> continuation) {
            super(2, continuation);
            this.fpistwzdj = str;
            this.frw = platformAssistDaemon;
            this.ftrwp = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new aatfw(this.fpistwzdj, this.frw, this.ftrwp, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            String strAbwuff;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.fpekqu;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Hb.aatfw.adwzbugqk("主服务", "开始切换到新域名: " + this.fpistwzdj);
                    Mp mpLgt = this.frw.lgt();
                    if (mpLgt != null) {
                        mpLgt.bypu();
                    }
                    this.frw.socket = null;
                    this.fpekqu = 1;
                    if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    strAbwuff = (String) this.fgxivodr;
                    str2 = (String) this.ffxhxfettt;
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).getValue();
                }
                this.frw.igggtyhsa(str2, strAbwuff);
                Hb.aatfw.adwzbugqk("主服务", "已切换到新域名: " + str2);
                return Unit.INSTANCE;
                int i2 = this.ftrwp;
                if (i2 != 443) {
                    str = "https://" + this.fpistwzdj + ":" + i2;
                } else {
                    str = "https://" + this.fpistwzdj;
                }
                strAbwuff = this.frw.deviceId;
                PlatformAssistDaemon platformAssistDaemon = this.frw;
                if (StringsKt.isBlank(strAbwuff)) {
                    uxtbqvaye uxtbqvayeVar = uxtbqvaye.aatfw;
                    Context applicationContext = platformAssistDaemon.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    strAbwuff = uxtbqvayeVar.abwuff(applicationContext);
                }
                Xl.Companion companion = Xl.INSTANCE;
                Context applicationContext2 = this.frw.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                Xl xlAbwuff = companion.abwuff(applicationContext2);
                xlAbwuff.apnge(str, strAbwuff);
                X6 x6 = X6.aatfw;
                Context applicationContext3 = this.frw.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                JSONObject jSONObjectAhf = x6.ahf(applicationContext3);
                this.ffxhxfettt = str;
                this.fgxivodr = strAbwuff;
                this.fpekqu = 2;
                if (xlAbwuff.bcllp(jSONObjectAhf, this) != coroutine_suspended) {
                    str2 = str;
                    this.frw.igggtyhsa(str2, strAbwuff);
                    Hb.aatfw.adwzbugqk("主服务", "已切换到新域名: " + str2);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Exception e) {
                AbstractC0475jj.ay("切换域名失败: ", e.getMessage(), Hb.aatfw, "主服务");
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((aatfw) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public PlatformAssistDaemon$registerHostChangeReceiver$1(PlatformAssistDaemon platformAssistDaemon) {
        this.aatfw = platformAssistDaemon;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("new_host")) == null) {
            return;
        }
        int intExtra = intent.getIntExtra("new_port", 443);
        Hb.aatfw.adwzbugqk("主服务", "收到 FCM 域名变更广播: " + stringExtra + ":" + intExtra);
        BuildersKt__Builders_commonKt.launch$default(this.aatfw.scope, Dispatchers.getIO(), null, new aatfw(stringExtra, this.aatfw, intExtra, null), 2, null);
    }
}
