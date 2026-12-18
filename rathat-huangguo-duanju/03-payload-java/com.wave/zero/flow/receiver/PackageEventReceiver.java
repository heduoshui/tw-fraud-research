package com.wave.zero.flow.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.nmmedit.protect.NativeUtil;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.conscrypt.BuildConfig;
import z.Hb;
import z.Nj;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/wave/zero/flow/receiver/PackageEventReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, Nj.KEY_ACTION, BuildConfig.FLAVOR, "abwuff", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Intent;", "intent", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PackageEventReceiver extends BroadcastReceiver {
    private static final String abwuff = "包事件恢复";
    private static final Set<String> acgpossk;
    private static final Set<String> adwzbugqk;

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.receiver.PackageEventReceiver", f = "PackageEventReceiver.kt", i = {0, 0}, l = {36}, m = "handlePackageChange", n = {"context", Nj.KEY_ACTION}, s = {"L$0", "L$1"})
    public static final class abwuff extends ContinuationImpl {
        Object ffxhxfettt;
        Object fgxivodr;
        /* synthetic */ Object fpekqu;
        int frw;

        public abwuff(Continuation<? super abwuff> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.fpekqu = obj;
            this.frw |= IntCompanionObject.MIN_VALUE;
            return PackageEventReceiver.this.abwuff(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.receiver.PackageEventReceiver$onReceive$1", f = "PackageEventReceiver.kt", i = {}, l = {NotificationCompat.MessagingStyle.MAXIMUM_RETAINED_MESSAGES}, m = "invokeSuspend", n = {}, s = {})
    public static final class acgpossk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ Context fpekqu;
        final /* synthetic */ String fpistwzdj;
        final /* synthetic */ BroadcastReceiver.PendingResult frw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public acgpossk(Context context, String str, BroadcastReceiver.PendingResult pendingResult, Continuation<? super acgpossk> continuation) {
            super(2, continuation);
            this.fpekqu = context;
            this.fpistwzdj = str;
            this.frw = pendingResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackageEventReceiver.this.new acgpossk(this.fpekqu, this.fpistwzdj, this.frw, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PackageEventReceiver packageEventReceiver = PackageEventReceiver.this;
                    Context applicationContext = this.fpekqu.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    String str = this.fpistwzdj;
                    this.ffxhxfettt = 1;
                    if (packageEventReceiver.abwuff(applicationContext, str, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                Hb.aatfw.afsjusblk(PackageEventReceiver.abwuff, "包事件恢复异常 action=" + this.fpistwzdj + " err=" + e.getMessage());
            } finally {
                this.frw.finish();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((acgpossk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        NativeUtil.classesInit0(95);
        INSTANCE = new Companion(null);
        acgpossk = SetsKt.setOf((Object[]) new String[]{"android.intent.action.PACKAGE_ADDED", "android.intent.action.PACKAGE_REPLACED", "android.intent.action.PACKAGE_REMOVED", "android.intent.action.PACKAGE_CHANGED"});
        adwzbugqk = SetsKt.setOf((Object[]) new String[]{"android.intent.action.PACKAGE_ADDED", "android.intent.action.PACKAGE_REPLACED"});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native Object abwuff(Context context, String str, Continuation<? super Unit> continuation);

    @Override // android.content.BroadcastReceiver
    public native void onReceive(Context context, Intent intent);
}
