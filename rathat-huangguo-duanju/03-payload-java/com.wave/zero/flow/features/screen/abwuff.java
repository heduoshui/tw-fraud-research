package com.wave.zero.flow.features.screen;

import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.wave.zero.flow.activity.GrantRequestPage;
import com.wave.zero.flow.service.PlatformAssistDaemon;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.conscrypt.BuildConfig;
import org.json.JSONException;
import org.json.JSONObject;
import z.Aj;
import z.Bj;
import z.Hb;
import z.Mp;
import z.Nj;
import z.rdhgeljl;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 J2\u00020\u0001:\u00011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\bJ\u001d\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\bJ\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bJ\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bJ\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\bJ%\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\bJ\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\bJ(\u0010)\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\fH\u0082@¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0017\u00108\u001a\u0002038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R$\u0010E\u001a\u00020 2\u0006\u0010A\u001a\u00020 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010\"R$\u0010I\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020\u001d8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010\u001f¨\u0006K"}, d2 = {"Lcom/wave/zero/flow/features/screen/abwuff;", BuildConfig.FLAVOR, "Lcom/wave/zero/flow/service/PlatformAssistDaemon;", NotificationCompat.CATEGORY_SERVICE, "<init>", "(Lcom/wave/zero/flow/service/PlatformAssistDaemon;)V", BuildConfig.FLAVOR, "aklt", "()V", "avhryddcoh", "bidzel", "ayfrdqeyh", BuildConfig.FLAVOR, "resultCode", "Landroid/content/Intent;", "data", "atann", "(ILandroid/content/Intent;)V", "bd", "bfg", "ay", "ayvgesiiaw", "aitdjevuve", Nj.KEY_QUALITY, Nj.KEY_FPS, BuildConfig.FLAVOR, Nj.KEY_SCALE, "bcllp", "(IID)V", BuildConfig.FLAVOR, "apnge", "()Z", BuildConfig.FLAVOR, "ajlywc", "()Ljava/lang/String;", "Lorg/json/JSONObject;", "ajtwyktop", "()Lorg/json/JSONObject;", "ahf", "awabjxeyau", "waitLimit", "bej", "(ILandroid/content/Intent;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ahdpsbxig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", BuildConfig.FLAVOR, "frameData", "bbsaicu", "([B)V", "aatfw", "Lcom/wave/zero/flow/service/PlatformAssistDaemon;", "Lcom/wave/zero/flow/features/screen/aatfw;", "abwuff", "Lcom/wave/zero/flow/features/screen/aatfw;", "ajdxikfuw", "()Lcom/wave/zero/flow/features/screen/aatfw;", "accessibilityCapture", "Lz/Bj;", "acgpossk", "Lz/Bj;", "projectionRecovery", "Lkotlinx/coroutines/CoroutineScope;", "adwzbugqk", "Lkotlinx/coroutines/CoroutineScope;", "scope", "value", "afiwz", "Ljava/lang/String;", "ajquo", "currentMode", "afsjusblk", "Z", "aqgh", "isPaused", "afx", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class abwuff {
    private static final String agdkcbl = "投屏管理";
    public static final String ahdpsbxig = "accessibility";
    public static final String ahf = "mediaprojection";
    public static final String aitdjevuve = "off";

    /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
    private final PlatformAssistDaemon service;

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private final aatfw accessibilityCapture;

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private Bj projectionRecovery;

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private volatile String currentMode;

    /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
    private volatile boolean isPaused;

    /* JADX INFO: renamed from: com.wave.zero.flow.features.screen.abwuff$abwuff, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.screen.ScreenManager", f = "ScreenManager.kt", i = {}, l = {291}, m = "attemptProjectionRecovery", n = {}, s = {})
    public static final class C0012abwuff extends ContinuationImpl {
        /* synthetic */ Object ffxhxfettt;
        int fpekqu;

        public C0012abwuff(Continuation<? super C0012abwuff> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.ffxhxfettt = obj;
            this.fpekqu |= IntCompanionObject.MIN_VALUE;
            return abwuff.this.ahdpsbxig(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.screen.ScreenManager$initialize$2", f = "ScreenManager.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
    public static final class acgpossk extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int ffxhxfettt;

        public acgpossk(Continuation<? super acgpossk> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return abwuff.this.new acgpossk(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            abwuff abwuffVar = abwuff.this;
            this.ffxhxfettt = 1;
            Object objAhdpsbxig = abwuffVar.ahdpsbxig(this);
            return objAhdpsbxig == coroutine_suspended ? coroutine_suspended : objAhdpsbxig;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((acgpossk) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.screen.ScreenManager$onMediaProjectionGranted$1", f = "ScreenManager.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
    public static final class adwzbugqk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ int fpekqu;
        final /* synthetic */ Intent fpistwzdj;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public adwzbugqk(int i, Intent intent, Continuation<? super adwzbugqk> continuation) {
            super(2, continuation);
            this.fpekqu = i;
            this.fpistwzdj = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return abwuff.this.new adwzbugqk(this.fpekqu, this.fpistwzdj, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Hb.aatfw.adwzbugqk(abwuff.agdkcbl, "系统投屏权限已获取 切换中");
                    abwuff.this.getAccessibilityCapture().ccffgn();
                    Aj.aatfw.afiwz(this.fpekqu, this.fpistwzdj);
                    abwuff abwuffVar = abwuff.this;
                    int i2 = this.fpekqu;
                    Intent intent = this.fpistwzdj;
                    this.ffxhxfettt = 1;
                    obj = abwuffVar.bej(i2, intent, 100, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    abwuff.this.currentMode = abwuff.ahf;
                    abwuff.this.isPaused = false;
                    Boxing.boxInt(Hb.aatfw.adwzbugqk(abwuff.agdkcbl, "系统投屏已启动"));
                } else {
                    Hb.aatfw.afsjusblk(abwuff.agdkcbl, "系统投屏服务启动超时 回退无感投屏");
                    abwuff.this.bidzel();
                }
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("系统投屏启动异常: ", e.getMessage(), Hb.aatfw, abwuff.agdkcbl);
                abwuff.this.bidzel();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((adwzbugqk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.screen.ScreenManager$onNetworkReconnected$1", f = "ScreenManager.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
    public static final class afiwz extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;

        public afiwz(Continuation<? super afiwz> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return abwuff.this.new afiwz(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.ffxhxfettt = 1;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!abwuff.this.getAccessibilityCapture().getIsCapturing() && !Intrinsics.areEqual(abwuff.this.getCurrentMode(), "off")) {
                Hb.aatfw.adwzbugqk(abwuff.agdkcbl, "投屏未运行 自动重启");
                aatfw.INSTANCE.aatfw();
                abwuff.this.bidzel();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((afiwz) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.screen.ScreenManager$startCapture$1", f = "ScreenManager.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
    public static final class afsjusblk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ Pair<Integer, Intent> fpekqu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public afsjusblk(Pair<Integer, ? extends Intent> pair, Continuation<? super afsjusblk> continuation) {
            super(2, continuation);
            this.fpekqu = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return abwuff.this.new afsjusblk(this.fpekqu, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                abwuff abwuffVar = abwuff.this;
                int iIntValue = this.fpekqu.getFirst().intValue();
                Intent second = this.fpekqu.getSecond();
                Intrinsics.checkNotNull(second);
                this.ffxhxfettt = 1;
                obj = abwuffVar.bej(iIntValue, second, 50, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                abwuff.this.currentMode = abwuff.ahf;
                abwuff.this.isPaused = false;
            } else {
                abwuff.this.bidzel();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((afsjusblk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.screen.ScreenManager", f = "ScreenManager.kt", i = {0, 0, 0}, l = {278}, m = "startSystemProjection", n = {"this", "waitLimit", "waitCount"}, s = {"L$0", "I$0", "I$1"})
    public static final class afx extends ContinuationImpl {
        Object ffxhxfettt;
        int fgxivodr;
        int fpekqu;
        /* synthetic */ Object fpistwzdj;
        int ftrwp;

        public afx(Continuation<? super afx> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.fpistwzdj = obj;
            this.ftrwp |= IntCompanionObject.MIN_VALUE;
            return abwuff.this.bej(0, null, 0, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.screen.ScreenManager$switchToAccessibility$1", f = "ScreenManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class agdkcbl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;

        public agdkcbl(Continuation<? super agdkcbl> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return abwuff.this.new agdkcbl(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Hb.aatfw.adwzbugqk(abwuff.agdkcbl, "切换到无感投屏");
                ScreenCastService.Companion companion = ScreenCastService.INSTANCE;
                if (companion.agdkcbl() || companion.acgpossk() != null) {
                    companion.ap(abwuff.this.service);
                }
                abwuff.this.currentMode = "accessibility";
                abwuff.this.isPaused = false;
                abwuff.this.getAccessibilityCapture().ccde();
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("切换无感投屏失败: ", e.getMessage(), Hb.aatfw, abwuff.agdkcbl);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((agdkcbl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public abwuff(PlatformAssistDaemon service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
        this.accessibilityCapture = new aatfw(service);
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        this.currentMode = "off";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ahdpsbxig(Continuation<? super Boolean> continuation) {
        C0012abwuff c0012abwuff;
        if (continuation instanceof C0012abwuff) {
            c0012abwuff = (C0012abwuff) continuation;
            int i = c0012abwuff.fpekqu;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c0012abwuff.fpekqu = i - IntCompanionObject.MIN_VALUE;
            } else {
                c0012abwuff = new C0012abwuff(continuation);
            }
        } else {
            c0012abwuff = new C0012abwuff(continuation);
        }
        Object objBej = c0012abwuff.ffxhxfettt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0012abwuff.fpekqu;
        boolean zBooleanValue = false;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objBej);
                Pair<Integer, Intent> pairAbwuff = Aj.aatfw.abwuff();
                if (pairAbwuff == null) {
                    return Boxing.boxBoolean(false);
                }
                Intent second = pairAbwuff.getSecond();
                if (second == null) {
                    return Boxing.boxBoolean(false);
                }
                int iIntValue = pairAbwuff.getFirst().intValue();
                c0012abwuff.fpekqu = 1;
                objBej = bej(iIntValue, second, 50, c0012abwuff);
                if (objBej == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBej);
            }
            zBooleanValue = ((Boolean) objBej).booleanValue();
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("恢复系统投屏失败: ", e.getMessage(), Hb.aatfw, agdkcbl);
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit anhzavru(abwuff abwuffVar) {
        abwuffVar.awabjxeyau();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ap(abwuff abwuffVar) {
        abwuffVar.bidzel();
        return Unit.INSTANCE;
    }

    private final void awabjxeyau() {
        Hb.aatfw.afsjusblk(agdkcbl, "系统投屏权限丢失");
        Bj bj = this.projectionRecovery;
        if (bj != null) {
            bj.agdkcbl();
        }
    }

    private final void bbsaicu(byte[] frameData) {
        if (frameData.length == 0) {
            return;
        }
        try {
            Mp mpAbwuff = Mp.Companion.abwuff(Mp.INSTANCE, null, 1, null);
            if (mpAbwuff != null) {
                mpAbwuff.bqyxran(frameData);
            }
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("发送帧失败: ", e.getMessage(), Hb.aatfw, agdkcbl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x005b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:22:0x006d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x006b -> B:23:0x006e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object bej(int r9, android.content.Intent r10, int r11, kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.wave.zero.flow.features.screen.abwuff.afx
            if (r0 == 0) goto L13
            r0 = r12
            com.wave.zero.flow.features.screen.abwuff$afx r0 = (com.wave.zero.flow.features.screen.abwuff.afx) r0
            int r1 = r0.ftrwp
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.ftrwp = r1
            goto L18
        L13:
            com.wave.zero.flow.features.screen.abwuff$afx r0 = new com.wave.zero.flow.features.screen.abwuff$afx
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.fpistwzdj
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ftrwp
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 != r4) goto L35
            int r9 = r0.fpekqu
            int r10 = r0.fgxivodr
            java.lang.Object r11 = r0.ffxhxfettt
            com.wave.zero.flow.features.screen.abwuff r11 = (com.wave.zero.flow.features.screen.abwuff) r11
            kotlin.ResultKt.throwOnFailure(r12)
            r7 = r11
            r11 = r10
            r10 = r7
            goto L6e
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            kotlin.ResultKt.throwOnFailure(r12)
            com.wave.zero.flow.features.screen.ScreenCastService$aatfw r12 = com.wave.zero.flow.features.screen.ScreenCastService.INSTANCE
            boolean r2 = r12.agdkcbl()
            if (r2 != 0) goto L70
            com.wave.zero.flow.service.PlatformAssistDaemon r2 = r8.service
            int r5 = r12.afsjusblk()
            r12.aklt(r2, r9, r10, r5)
            r10 = r8
            r9 = r3
        L53:
            com.wave.zero.flow.features.screen.ScreenCastService$aatfw r12 = com.wave.zero.flow.features.screen.ScreenCastService.INSTANCE
            boolean r12 = r12.agdkcbl()
            if (r12 != 0) goto L71
            if (r9 >= r11) goto L71
            r0.ffxhxfettt = r10
            r0.fgxivodr = r11
            r0.fpekqu = r9
            r0.ftrwp = r4
            r5 = 100
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r5, r0)
            if (r12 != r1) goto L6e
            return r1
        L6e:
            int r9 = r9 + r4
            goto L53
        L70:
            r10 = r8
        L71:
            com.wave.zero.flow.features.screen.ScreenCastService$aatfw r9 = com.wave.zero.flow.features.screen.ScreenCastService.INSTANCE
            boolean r11 = r9.agdkcbl()
            if (r11 != 0) goto L7e
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r9
        L7e:
            z.pusramzu r11 = new z.pusramzu
            r12 = 8
            r11.<init>(r12, r10)
            r9.aitdjevuve(r11)
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wave.zero.flow.features.screen.abwuff.bej(int, android.content.Intent, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bfbyn(abwuff abwuffVar, byte[] frameData) {
        Intrinsics.checkNotNullParameter(frameData, "frameData");
        abwuffVar.bbsaicu(frameData);
        return Unit.INSTANCE;
    }

    public final void ahf() {
        aitdjevuve();
        Bj bj = this.projectionRecovery;
        if (bj != null) {
            bj.afsjusblk();
        }
        this.projectionRecovery = null;
        ScreenCastService.INSTANCE.ajdxikfuw(null);
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
    }

    public final void aitdjevuve() {
        bfg();
        this.accessibilityCapture.bfg();
    }

    /* JADX INFO: renamed from: ajdxikfuw, reason: from getter */
    public final aatfw getAccessibilityCapture() {
        return this.accessibilityCapture;
    }

    public final String ajlywc() {
        if (!apnge() && !this.isPaused) {
            return "off";
        }
        String str = this.currentMode;
        if (Intrinsics.areEqual(str, "accessibility")) {
            return "acc";
        }
        return Intrinsics.areEqual(str, ahf) ? "sys" : "off";
    }

    /* JADX INFO: renamed from: ajquo, reason: from getter */
    public final String getCurrentMode() {
        return this.currentMode;
    }

    public final JSONObject ajtwyktop() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mode", this.currentMode);
        jSONObject.put("capturing", apnge());
        jSONObject.put("paused", this.isPaused);
        jSONObject.put("accCapturing", this.accessibilityCapture.getIsCapturing());
        jSONObject.put("sysCapturing", ScreenCastService.INSTANCE.agdkcbl());
        return jSONObject;
    }

    public final void aklt() {
        Hb.aatfw.adwzbugqk(agdkcbl, "投屏管理器初始化");
        final int i = 0;
        ScreenCastService.INSTANCE.ajdxikfuw(new Function0(this) { // from class: z.uo
            public final /* synthetic */ com.wave.zero.flow.features.screen.abwuff fgxivodr;

            {
                this.fgxivodr = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return com.wave.zero.flow.features.screen.abwuff.anhzavru(this.fgxivodr);
                    default:
                        return com.wave.zero.flow.features.screen.abwuff.ap(this.fgxivodr);
                }
            }
        });
        final int i2 = 1;
        this.projectionRecovery = new Bj(new acgpossk(null), new Function0(this) { // from class: z.uo
            public final /* synthetic */ com.wave.zero.flow.features.screen.abwuff fgxivodr;

            {
                this.fgxivodr = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return com.wave.zero.flow.features.screen.abwuff.anhzavru(this.fgxivodr);
                    default:
                        return com.wave.zero.flow.features.screen.abwuff.ap(this.fgxivodr);
                }
            }
        });
    }

    public final boolean apnge() {
        return this.accessibilityCapture.getIsCapturing() || ScreenCastService.INSTANCE.agdkcbl();
    }

    /* JADX INFO: renamed from: aqgh, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    public final void atann(int resultCode, Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new adwzbugqk(resultCode, data, null), 3, null);
    }

    public final void avhryddcoh() {
        Hb.aatfw.adwzbugqk(agdkcbl, "网络重连 检查投屏状态");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new afiwz(null), 3, null);
    }

    public final void ay() {
        this.isPaused = true;
        this.accessibilityCapture.bfbyn();
        ScreenCastService.INSTANCE.ajlywc(true);
    }

    public final void ayfrdqeyh() {
        Pair<Integer, Intent> pairAbwuff = Aj.aatfw.abwuff();
        if (pairAbwuff != null && pairAbwuff.getSecond() != null) {
            Hb.aatfw.adwzbugqk(agdkcbl, "使用缓存的投屏权限");
            int iIntValue = pairAbwuff.getFirst().intValue();
            Intent second = pairAbwuff.getSecond();
            Intrinsics.checkNotNull(second);
            atann(iIntValue, second);
            return;
        }
        try {
            Hb.aatfw.adwzbugqk(agdkcbl, "请求系统投屏权限");
            Intent intent = new Intent(this.service, (Class<?>) GrantRequestPage.class);
            intent.addFlags(268435456);
            intent.addFlags(67108864);
            intent.addFlags(536870912);
            intent.addFlags(8388608);
            intent.putExtra(GrantRequestPage.fxwdeqg, true);
            if (Build.VERSION.SDK_INT >= 29) {
                intent.addFlags(524288);
            }
            this.service.startActivity(intent);
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("请求投屏权限失败: ", e.getMessage(), Hb.aatfw, agdkcbl);
        }
    }

    public final void ayvgesiiaw() {
        this.isPaused = false;
        this.accessibilityCapture.bidzel();
        ScreenCastService.INSTANCE.ajlywc(false);
        if (this.accessibilityCapture.getIsCapturing() || !Intrinsics.areEqual(this.currentMode, "accessibility")) {
            return;
        }
        this.accessibilityCapture.ccde();
    }

    public final void bcllp(int quality, int fps, double scale) {
        int iCoerceIn = RangesKt.coerceIn(quality, 10, 100);
        int iCoerceIn2 = RangesKt.coerceIn(fps, 1, 30);
        float fCoerceIn = RangesKt.coerceIn((float) scale, 0.2f, 1.0f);
        this.accessibilityCapture.bsu(iCoerceIn, iCoerceIn2, fCoerceIn);
        ScreenCastService.Companion companion = ScreenCastService.INSTANCE;
        companion.ajquo(iCoerceIn);
        companion.ahf(iCoerceIn2);
        companion.ajtwyktop(fCoerceIn);
        ScreenCastService screenCastServiceAcgpossk = companion.acgpossk();
        if (screenCastServiceAcgpossk != null) {
            screenCastServiceAcgpossk.bbsaicu(iCoerceIn, iCoerceIn2, fCoerceIn);
        }
    }

    public final void bd() {
        if (this.isPaused) {
            return;
        }
        String str = this.currentMode;
        int iHashCode = str.hashCode();
        if (iHashCode == -1489720013) {
            if (str.equals(ahf)) {
                Pair<Integer, Intent> pairAbwuff = Aj.aatfw.abwuff();
                if (pairAbwuff == null || pairAbwuff.getSecond() == null) {
                    bidzel();
                    return;
                } else {
                    BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new afsjusblk(pairAbwuff, null), 3, null);
                    return;
                }
            }
            return;
        }
        if (iHashCode == -213139122) {
            if (str.equals("accessibility")) {
                this.accessibilityCapture.ccde();
            }
        } else if (iHashCode == 109935 && str.equals("off")) {
            bidzel();
        }
    }

    public final void bfg() {
        this.accessibilityCapture.ccffgn();
        ScreenCastService.Companion companion = ScreenCastService.INSTANCE;
        if (companion.agdkcbl()) {
            companion.ap(this.service);
        }
        this.currentMode = "off";
        this.isPaused = false;
    }

    public final void bidzel() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new agdkcbl(null), 3, null);
    }
}
