package com.wave.zero.flow.features.dxs;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.FileObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import androidx.core.app.NotificationCompat;
import androidx.work.PeriodicWorkRequest;
import com.wave.zero.flow.activity.SplashGateway;
import com.wave.zero.flow.inject.WebPayloadPage;
import com.wave.zero.flow.keepalive.AdminEventReceiver;
import com.wave.zero.flow.receiver.BootReceiver;
import com.wave.zero.flow.security.NativeAuth;
import com.wave.zero.flow.service.PlatformAssistDaemon;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.BindException;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.ServerSocket;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.ConstantsKt;
import kotlin.io.FilesKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import org.conscrypt.BuildConfig;
import org.json.JSONException;
import org.json.JSONObject;
import z.AbstractC0475jj;
import z.C0197bp;
import z.C0205bx;
import z.C0611nb;
import z.C0980xl;
import z.G6;
import z.H1;
import z.Hb;
import z.Hf;
import z.I0;
import z.I1;
import z.I6;
import z.J1;
import z.Nj;
import z.Tu;
import z.Wl;
import z.Z3;
import z.Zu;
import z.cio;
import z.fbybagv;
import z.ffxhxfettt;
import z.ptskc;
import z.pusramzu;
import z.pvausieyi;
import z.rdhgeljl;
import z.ucwdju;
import z.uxtbqvaye;
import z.wslymtj;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\u0018\u0000 U2\u00020\u0001:\u0002\u0081\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0006J\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0006J\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0006J\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u0003J\r\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u0003J\u0015\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\u0003J\u001d\u0010(\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0007¢\u0006\u0004\b*\u0010\u0003JA\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00120/2\u0006\u0010+\u001a\u00020\u00122\b\b\u0002\u0010,\u001a\u00020\u00122\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010.\u001a\u00020&¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0007H\u0002¢\u0006\u0004\b2\u0010\u0003J\u000f\u00103\u001a\u00020\u0004H\u0002¢\u0006\u0004\b3\u0010\u0006J\u0017\u00105\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0004H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0004H\u0002¢\u0006\u0004\b7\u0010\u0006J\u000f\u00108\u001a\u00020\u0007H\u0002¢\u0006\u0004\b8\u0010\u0003J\u001f\u00109\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b9\u0010:J'\u0010=\u001a\u00020\u00072\u0016\b\u0002\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010;H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u0004H\u0002¢\u0006\u0004\b@\u00106J\u0018\u0010C\u001a\u00020\u00072\u0006\u0010B\u001a\u00020AH\u0082@¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u0012H\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\bH\u0010\u0011J\u000f\u0010I\u001a\u00020\u0004H\u0002¢\u0006\u0004\bI\u0010\u0006J\u0019\u0010J\u001a\u0004\u0018\u00010\u001e2\u0006\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020&H\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0007H\u0002¢\u0006\u0004\bN\u0010\u0003J\u0017\u0010O\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\bO\u0010\u0011J\u0017\u0010Q\u001a\u00020\u00072\u0006\u0010P\u001a\u00020&H\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0007H\u0002¢\u0006\u0004\bS\u0010\u0003J\u000f\u0010T\u001a\u00020\u0007H\u0002¢\u0006\u0004\bT\u0010\u0003J\u000f\u0010U\u001a\u00020\u0007H\u0002¢\u0006\u0004\bU\u0010\u0003J\u000f\u0010V\u001a\u00020\u0007H\u0002¢\u0006\u0004\bV\u0010\u0003J\u000f\u0010W\u001a\u00020\u0007H\u0002¢\u0006\u0004\bW\u0010\u0003J\u000f\u0010X\u001a\u00020\u0004H\u0002¢\u0006\u0004\bX\u0010\u0006J1\u0010Y\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010\u00122\u0006\u0010.\u001a\u00020&H\u0002¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u0007H\u0002¢\u0006\u0004\b[\u0010\u0003J\u000f\u0010\\\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\\\u0010\u0006J\u0017\u0010]\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\b]\u0010\u0011J\u0017\u0010^\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\b^\u0010\u0011J\u000f\u0010_\u001a\u00020\u0007H\u0002¢\u0006\u0004\b_\u0010\u0003J\u000f\u0010`\u001a\u00020\u0007H\u0002¢\u0006\u0004\b`\u0010\u0003J\u000f\u0010a\u001a\u00020&H\u0002¢\u0006\u0004\ba\u0010MJ\u0017\u0010b\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bd\u0010cJ\u0017\u0010e\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\be\u0010\u0011J\u0017\u0010f\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\bf\u0010\u0011J\u000f\u0010g\u001a\u00020\u0007H\u0002¢\u0006\u0004\bg\u0010\u0003J\u0017\u0010h\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\bh\u0010\u0011J\u000f\u0010i\u001a\u00020\u0007H\u0002¢\u0006\u0004\bi\u0010\u0003J!\u0010l\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u000e2\b\u0010k\u001a\u0004\u0018\u00010jH\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010p\u001a\u00020\u00072\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\bp\u0010qJ%\u0010t\u001a\u0010\u0012\u0004\u0012\u00020r\u0012\u0004\u0012\u00020s\u0018\u00010/2\u0006\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\bt\u0010uJ\u001f\u0010v\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\bv\u0010:J\u0017\u0010w\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\bw\u0010xJ\u0017\u0010y\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\by\u0010xJ\u0017\u0010z\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\bz\u0010xJ\u0017\u0010{\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b{\u0010xJ\u000f\u0010|\u001a\u00020\u0007H\u0002¢\u0006\u0004\b|\u0010\u0003J\u001e\u0010\u007f\u001a\u00020\u00072\f\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00070}H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001R\u001f\u0010\u0085\u0001\u001a\u00020\u00128\u0016X\u0096D¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R%\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120\u0086\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0010\u0010\u0087\u0001\u001a\u0006\b\u0081\u0001\u0010\u0088\u0001R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0018\u0010\u008a\u0001R \u0010\u008e\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008c\u00010\u008b\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u008d\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0090\u0001R\u001c\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009c\u0001R!\u0010¤\u0001\u001a\n\u0018\u00010 \u0001R\u00030¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010¨\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0019\u0010«\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0018\u0010\u00ad\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010\u009c\u0001R\u001c\u0010¯\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010\u0098\u0001R\u0018\u0010±\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010§\u0001R\u001a\u0010µ\u0001\u001a\u00030²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001a\u0010·\u0001\u001a\u00030²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010´\u0001R\u0018\u0010¹\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010§\u0001R\u0018\u0010»\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010§\u0001R\u0018\u0010½\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010\u009c\u0001R\u0018\u0010Á\u0001\u001a\u00030¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u0018\u0010Å\u0001\u001a\u00030Â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001c\u0010É\u0001\u001a\u0005\u0018\u00010Æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u0019\u0010Ì\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u0019\u0010Î\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010ª\u0001R\u0019\u0010Ð\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010ª\u0001R\u0019\u0010Ò\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010ª\u0001R\u001a\u0010Ô\u0001\u001a\u00030²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010´\u0001R\u001c\u0010Ø\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001b\u0010Û\u0001\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u001b\u0010Þ\u0001\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u0019\u0010à\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010Ë\u0001R\u001a\u0010â\u0001\u001a\u00030²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010´\u0001R\u001b\u0010å\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u0018\u0010é\u0001\u001a\u00030æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u0017\u0010ê\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b^\u0010§\u0001R\u0017\u0010ë\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bp\u0010§\u0001R\u0017\u0010ì\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010§\u0001R\u0019\u0010í\u0001\u001a\u00030²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b0\u0010´\u0001R \u0010ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\u001f\u0010ò\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bY\u0010ð\u0001¨\u0006ó\u0001"}, d2 = {"Lcom/wave/zero/flow/features/dxs/aatfw;", "Lz/Z3;", "<init>", "()V", BuildConfig.FLAVOR, "dapn", "()Z", BuildConfig.FLAVOR, "djpevh", "dv", "ddtotlpjz", "cxxnsj", "cvgpnki", "dmnbyvmnxe", "Landroid/content/Context;", "context", "abwuff", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, Nj.KEY_COMMAND, "Lorg/json/JSONObject;", "payload", "Lz/Wl;", "response", "acgpossk", "(Ljava/lang/String;Lorg/json/JSONObject;Lz/Wl;)V", "destroy", "adwzbugqk", "dp", "evam", "Lz/ffxhxfettt;", "adb", "bsocljmojg", "(Lz/ffxhxfettt;)V", "cgdldbywkz", "()Lz/ffxhxfettt;", "cffijftn", "ctx", BuildConfig.FLAVOR, "port", "ecwq", "(Landroid/content/Context;I)V", "dzlvh", Nj.KEY_PATH, "method", "body", "timeoutMs", "Lkotlin/Pair;", "bsu", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lkotlin/Pair;", "dixuwxfg", "dbbhyqtcah", "disabled", "edffbjho", "(Z)V", "dfipffbqf", "esn", "fbybagv", "(Lorg/json/JSONObject;Lz/Wl;)V", "Lkotlin/Function1;", "onFinished", "ek", "(Lkotlin/jvm/functions/Function1;)V", "dxsSuccess", "eblgvod", "Lcom/wave/zero/flow/service/PlatformAssistDaemon;", NotificationCompat.CATEGORY_SERVICE, "ccxzei", "(Lcom/wave/zero/flow/service/PlatformAssistDaemon;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reason", "cobonod", "(Ljava/lang/String;)V", "cl", "cvqmcfqz", "ccffgn", "(Landroid/content/Context;)Lz/ffxhxfettt;", "dusfpszfdb", "()I", "ccde", "cnuu", "failCount", "cio", "(I)V", "eu", "ez", "bypu", "ei", "dll", "ftrwp", "bvkuyawo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Z", "chkr", "dgnkjysop", "fgxivodr", "bolzggiu", "dvznmrkvm", "ezgcls", "cgokpq", "coo", "(I)Z", "dgfqxwcseg", "ffwidxawdd", "dvjqq", "frw", "ejqawgnbzr", "eyklu", "Landroid/net/Uri;", "uri", "ck", "(Landroid/content/Context;Landroid/net/Uri;)V", "Ljava/net/HttpURLConnection;", "conn", "bqyxran", "(Ljava/net/HttpURLConnection;)V", "Ljava/security/KeyPair;", "Ljava/security/cert/X509Certificate;", "dib", "(Landroid/content/Context;)Lkotlin/Pair;", "eoowdtybt", "cgr", "(Lz/Wl;)V", "eyn", "dwecizibl", "fpekqu", "ccudb", "Lkotlin/Function0;", "onReady", "efbt", "(Lkotlin/jvm/functions/Function0;)V", "aatfw", "Ljava/lang/String;", "afiwz", "()Ljava/lang/String;", "moduleId", BuildConfig.FLAVOR, "Ljava/util/Set;", "()Ljava/util/Set;", "supportedCommands", "Landroid/content/Context;", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/wave/zero/flow/features/dxs/DxsSetupFlow;", "Ljava/util/concurrent/atomic/AtomicReference;", "flowRef", "Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ExecutorService;", "executor", "Lkotlinx/coroutines/Job;", "afsjusblk", "Lkotlinx/coroutines/Job;", "finalGrantJob", "Ljava/util/concurrent/ScheduledExecutorService;", "afx", "Ljava/util/concurrent/ScheduledExecutorService;", "reconnectScheduler", "Ljava/util/concurrent/atomic/AtomicBoolean;", "agdkcbl", "Ljava/util/concurrent/atomic/AtomicBoolean;", "deployed", "ahdpsbxig", "reconnecting", "Landroid/net/wifi/WifiManager$WifiLock;", "Landroid/net/wifi/WifiManager;", "ahf", "Landroid/net/wifi/WifiManager$WifiLock;", "wifiLock", "Ljava/util/concurrent/atomic/AtomicInteger;", "aitdjevuve", "Ljava/util/concurrent/atomic/AtomicInteger;", "wifiLockUsers", "ajdxikfuw", "I", "cachedDxsPort", "ajlywc", "processMonitorStarted", "ajquo", "processMonitorScheduler", "ajtwyktop", "dxsFailCount", BuildConfig.FLAVOR, "aklt", "J", "nextSilentRecoverAllowedAtMs", "anhzavru", "silentRecoverWindowStartMs", "ap", "silentRecoverWindowCount", "apnge", "consecutiveRecoverFailures", "aqgh", "silentRecoverRunning", "Ljava/util/concurrent/locks/ReentrantLock;", "atann", "Ljava/util/concurrent/locks/ReentrantLock;", "globalRecoveryLock", "Landroid/os/Handler;", "avhryddcoh", "Landroid/os/Handler;", "mainHandler", "Landroid/database/ContentObserver;", "awabjxeyau", "Landroid/database/ContentObserver;", "settingsObserver", "ay", "Z", "settingsObserverRegistered", "ayfrdqeyh", "lastDevSettingsEnabled", "ayvgesiiaw", "lastAdbEnabled", "bbsaicu", "lastAdbWifiEnabled", "bcllp", "lastSettingRecoverAtMs", "Landroid/os/FileObserver;", "bd", "Landroid/os/FileObserver;", "configFileObserver", "bej", "Ljava/security/KeyPair;", "cachedKeyPair", "bfbyn", "Ljava/security/cert/X509Certificate;", "cachedCert", "bfg", "cachedRunning", "bidzel", "lastAvailCheckTime", "bjbfx", "Lz/ffxhxfettt;", "persistAdb", "Ljava/lang/Object;", "bjszptugg", "Ljava/lang/Object;", "adbLock", "adbConnFailCount", "portResetBackoff", "heartbeatSkipCount", "deployFinishedAtMs", BuildConfig.FLAVOR, "btzcnjle", "Ljava/util/List;", "brandGrantCompleted", "brandGrantFailed", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class aatfw implements Z3 {
    private static final String ccde = "DxsModule";
    private static final long ccffgn = 10;
    private static final long ccudb = 5000;
    private static final String ccxzei = "dxs_config";
    private static final String ces = "system_optimize";
    private static final String cffijftn = "authorization";
    private static final String cfqzbizuf = "adb_deploy_enabled";
    private static final String cgdldbywkz = "dxs_manually_disabled";
    private static final long cgokpq = 30000;
    private static final long cgr = 15000;
    private static volatile int cio;

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private Context context;

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private ExecutorService executor;

    /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
    private Job finalGrantJob;

    /* JADX INFO: renamed from: afx, reason: from kotlin metadata */
    private ScheduledExecutorService reconnectScheduler;

    /* JADX INFO: renamed from: ahf, reason: from kotlin metadata */
    private WifiManager.WifiLock wifiLock;

    /* JADX INFO: renamed from: ajdxikfuw, reason: from kotlin metadata */
    private volatile int cachedDxsPort;

    /* JADX INFO: renamed from: ajquo, reason: from kotlin metadata */
    private ScheduledExecutorService processMonitorScheduler;

    /* JADX INFO: renamed from: aklt, reason: from kotlin metadata */
    private volatile long nextSilentRecoverAllowedAtMs;

    /* JADX INFO: renamed from: anhzavru, reason: from kotlin metadata */
    private volatile long silentRecoverWindowStartMs;

    /* JADX INFO: renamed from: awabjxeyau, reason: from kotlin metadata */
    private ContentObserver settingsObserver;

    /* JADX INFO: renamed from: ay, reason: from kotlin metadata */
    private volatile boolean settingsObserverRegistered;

    /* JADX INFO: renamed from: bcllp, reason: from kotlin metadata */
    private volatile long lastSettingRecoverAtMs;

    /* JADX INFO: renamed from: bd, reason: from kotlin metadata */
    private FileObserver configFileObserver;

    /* JADX INFO: renamed from: bej, reason: from kotlin metadata */
    private volatile KeyPair cachedKeyPair;

    /* JADX INFO: renamed from: bfbyn, reason: from kotlin metadata */
    private volatile X509Certificate cachedCert;

    /* JADX INFO: renamed from: bfg, reason: from kotlin metadata */
    private volatile boolean cachedRunning;

    /* JADX INFO: renamed from: bidzel, reason: from kotlin metadata */
    private volatile long lastAvailCheckTime;

    /* JADX INFO: renamed from: bjbfx, reason: from kotlin metadata */
    private volatile ffxhxfettt persistAdb;

    /* JADX INFO: renamed from: bsu, reason: from kotlin metadata */
    private volatile long deployFinishedAtMs;

    /* JADX INFO: renamed from: bypu, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int ccuvjvbsoz = 7912;
    private static final List<Integer> chkr = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ccuvjvbsoz), 7913, 7914, 7915, 8912, 9912, 18912, 28912, 38912, 48912, 58912});

    /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
    private final String moduleId = "dxs";

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private final Set<String> supportedCommands = SetsKt.setOf((Object[]) new String[]{"DXS_START", "DXS_STATUS", "DXS_STOP", "DXS_RESET", "SYNC_DEVICE_ID", "DXS_UNINSTALL"});

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private final AtomicReference<DxsSetupFlow> flowRef = new AtomicReference<>(null);

    /* JADX INFO: renamed from: agdkcbl, reason: from kotlin metadata */
    private final AtomicBoolean deployed = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ahdpsbxig, reason: from kotlin metadata */
    private final AtomicBoolean reconnecting = new AtomicBoolean(false);

    /* JADX INFO: renamed from: aitdjevuve, reason: from kotlin metadata */
    private final AtomicInteger wifiLockUsers = new AtomicInteger(0);

    /* JADX INFO: renamed from: ajlywc, reason: from kotlin metadata */
    private final AtomicBoolean processMonitorStarted = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ajtwyktop, reason: from kotlin metadata */
    private final AtomicInteger dxsFailCount = new AtomicInteger(0);

    /* JADX INFO: renamed from: ap, reason: from kotlin metadata */
    private final AtomicInteger silentRecoverWindowCount = new AtomicInteger(0);

    /* JADX INFO: renamed from: apnge, reason: from kotlin metadata */
    private final AtomicInteger consecutiveRecoverFailures = new AtomicInteger(0);

    /* JADX INFO: renamed from: aqgh, reason: from kotlin metadata */
    private final AtomicBoolean silentRecoverRunning = new AtomicBoolean(false);

    /* JADX INFO: renamed from: atann, reason: from kotlin metadata */
    private final ReentrantLock globalRecoveryLock = new ReentrantLock();

    /* JADX INFO: renamed from: avhryddcoh, reason: from kotlin metadata */
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ayfrdqeyh, reason: from kotlin metadata */
    private volatile int lastDevSettingsEnabled = -1;

    /* JADX INFO: renamed from: ayvgesiiaw, reason: from kotlin metadata */
    private volatile int lastAdbEnabled = -1;

    /* JADX INFO: renamed from: bbsaicu, reason: from kotlin metadata */
    private volatile int lastAdbWifiEnabled = -1;

    /* JADX INFO: renamed from: bjszptugg, reason: from kotlin metadata */
    private final Object adbLock = new Object();

    /* JADX INFO: renamed from: bolzggiu, reason: from kotlin metadata */
    private final AtomicInteger adbConnFailCount = new AtomicInteger(0);

    /* JADX INFO: renamed from: bqyxran, reason: from kotlin metadata */
    private final AtomicInteger portResetBackoff = new AtomicInteger(0);

    /* JADX INFO: renamed from: bsocljmojg, reason: from kotlin metadata */
    private final AtomicInteger heartbeatSkipCount = new AtomicInteger(0);

    /* JADX INFO: renamed from: btzcnjle, reason: from kotlin metadata */
    private volatile List<String> brandGrantCompleted = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: bvkuyawo, reason: from kotlin metadata */
    private volatile List<String> brandGrantFailed = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: com.wave.zero.flow.features.dxs.aatfw$aatfw, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010#\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001eR\u0014\u0010&\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001eR\u0014\u0010'\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u001eR\u0014\u0010(\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u001eR\u0014\u0010)\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u001eR\u0014\u0010*\u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010!R\u0014\u0010+\u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010!R\u0016\u0010,\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010$¨\u0006-"}, d2 = {"Lcom/wave/zero/flow/features/dxs/aatfw$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", "Lcom/wave/zero/flow/features/dxs/aatfw;", "adwzbugqk", "()Lcom/wave/zero/flow/features/dxs/aatfw;", "Landroid/content/Context;", "ctx", BuildConfig.FLAVOR, "afiwz", "(Landroid/content/Context;)Z", BuildConfig.FLAVOR, "afsjusblk", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "port", "afx", "(Landroid/content/Context;I)V", "abwuff", "(Landroid/content/Context;)I", BuildConfig.FLAVOR, "aatfw", "(Landroid/content/Context;)Ljava/lang/String;", BuildConfig.FLAVOR, "DXS_PORT_CANDIDATES", "Ljava/util/List;", "acgpossk", "()Ljava/util/List;", "TAG", "Ljava/lang/String;", BuildConfig.FLAVOR, "RECONNECT_INTERVAL", "J", "PROCESS_CHECK_INTERVAL", "DXS_DEFAULT_PORT", "I", "PREF_DXS_CONFIG", "PREF_SYSTEM_OPTIMIZE", "PREF_AUTHORIZATION", "PREF_KEY_DEPLOY_MARKED", "PREF_KEY_DXS_DISABLED", "CACHE_TTL_MS", "DEPLOY_GRACE_PERIOD_MS", "globalCachedDxsPort", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aatfw(Context ctx) throws JSONException {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Nj.KEY_PACKAGE, ctx.getPackageName());
            jSONObject.put("overseas", true);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("accessibility", PlatformAssistDaemon.class.getName());
            jSONObject2.put("admin", AdminEventReceiver.class.getName());
            jSONObject2.put("activity", SplashGateway.class.getName());
            jSONObject2.put("injection", WebPayloadPage.class.getName());
            jSONObject2.put("bootReceiver", BootReceiver.class.getName());
            Unit unit = Unit.INSTANCE;
            jSONObject.put("components", jSONObject2);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final int abwuff(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            if (aatfw.cio > 0) {
                return aatfw.cio;
            }
            aatfw.cio = ctx.getSharedPreferences(aatfw.ccxzei, 0).getInt("dxs_port", aatfw.ccuvjvbsoz);
            return aatfw.cio;
        }

        public final List<Integer> acgpossk() {
            return aatfw.chkr;
        }

        public final aatfw adwzbugqk() {
            Object next;
            try {
                Iterator<T> it = Hf.aatfw.acgpossk().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((Z3) next) instanceof aatfw));
                if (!(next instanceof aatfw)) {
                    next = null;
                }
                return (aatfw) next;
            } catch (Exception unused) {
                return null;
            }
        }

        public final boolean afiwz(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                SharedPreferences sharedPreferences = ctx.getSharedPreferences(aatfw.cffijftn, 0);
                if (!sharedPreferences.getBoolean("authorization_completed", false)) {
                    return false;
                }
                String string = sharedPreferences.getString("authorized_device", null);
                String strAbwuff = I0.aatfw.abwuff();
                Locale locale = Locale.ROOT;
                String lowerCase = strAbwuff.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (string == null) {
                    return true;
                }
                String lowerCase2 = string.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return Intrinsics.areEqual(lowerCase2, lowerCase);
            } catch (Exception unused) {
                return false;
            }
        }

        public final void afsjusblk(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                String strAbwuff = I0.aatfw.abwuff();
                ctx.getSharedPreferences(aatfw.cffijftn, 0).edit().putBoolean("authorization_completed", true).putString("authorized_device", strAbwuff).putLong("authorization_time", System.currentTimeMillis()).apply();
                Hb.aatfw.adwzbugqk(aatfw.ccde, "适配完成标记已保存 brand=" + strAbwuff);
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("保存适配完成标记失败: ", e.getMessage(), Hb.aatfw, aatfw.ccde);
            }
        }

        public final void afx(Context ctx, int port) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            aatfw.cio = port;
            ctx.getSharedPreferences(aatfw.ccxzei, 0).edit().putInt("dxs_port", port).apply();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.dxs.DxsModule$ensureOverlayShowing$3", f = "DxsModule.kt", i = {}, l = {621}, m = "invokeSuspend", n = {}, s = {})
    public static final class abwuff extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ CountDownLatch fgxivodr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public abwuff(CountDownLatch countDownLatch, Continuation<? super abwuff> continuation) {
            super(2, continuation);
            this.fgxivodr = countDownLatch;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new abwuff(this.fgxivodr, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            while (this.fgxivodr.getCount() > 0) {
                this.ffxhxfettt = 1;
                if (DelayKt.delay(50L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((abwuff) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"com/wave/zero/flow/features/dxs/aatfw$acgpossk", "Landroid/database/ContentObserver;", BuildConfig.FLAVOR, "selfChange", BuildConfig.FLAVOR, "onChange", "(Z)V", "Landroid/net/Uri;", "uri", "(ZLandroid/net/Uri;)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class acgpossk extends ContentObserver {
        final /* synthetic */ Context abwuff;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public acgpossk(Context context, Handler handler) {
            super(handler);
            this.abwuff = context;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            onChange(selfChange, null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange, Uri uri) {
            aatfw.this.ck(this.abwuff, uri);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.dxs.DxsModule$runFinalGrantSteps$1$1", f = "DxsModule.kt", i = {}, l = {558, 564, 567, 579}, m = "invokeSuspend", n = {}, s = {})
    public static final class adwzbugqk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ boolean fgxivodr;
        final /* synthetic */ PlatformAssistDaemon fpekqu;
        final /* synthetic */ Context fpistwzdj;
        final /* synthetic */ aatfw frw;

        /* JADX INFO: renamed from: com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$aatfw, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.wave.zero.flow.features.dxs.DxsModule$runFinalGrantSteps$1$1$1", f = "DxsModule.kt", i = {}, l = {559}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0006aatfw extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            int ffxhxfettt;
            final /* synthetic */ PlatformAssistDaemon fgxivodr;
            final /* synthetic */ Context fpekqu;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0006aatfw(PlatformAssistDaemon platformAssistDaemon, Context context, Continuation<? super C0006aatfw> continuation) {
                super(1, continuation);
                this.fgxivodr = platformAssistDaemon;
                this.fpekqu = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C0006aatfw(this.fgxivodr, this.fpekqu, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.ffxhxfettt;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    G6 g6 = G6.aatfw;
                    PlatformAssistDaemon platformAssistDaemon = this.fgxivodr;
                    Context context = this.fpekqu;
                    this.ffxhxfettt = 1;
                    if (g6.bej(platformAssistDaemon, context, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((C0006aatfw) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.wave.zero.flow.features.dxs.DxsModule$runFinalGrantSteps$1$1$2", f = "DxsModule.kt", i = {}, l = {580}, m = "invokeSuspend", n = {}, s = {})
        public static final class abwuff extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            int ffxhxfettt;
            final /* synthetic */ PlatformAssistDaemon fgxivodr;
            final /* synthetic */ Context fpekqu;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public abwuff(PlatformAssistDaemon platformAssistDaemon, Context context, Continuation<? super abwuff> continuation) {
                super(1, continuation);
                this.fgxivodr = platformAssistDaemon;
                this.fpekqu = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new abwuff(this.fgxivodr, this.fpekqu, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.ffxhxfettt;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    G6 g6 = G6.aatfw;
                    PlatformAssistDaemon platformAssistDaemon = this.fgxivodr;
                    Context context = this.fpekqu;
                    this.ffxhxfettt = 1;
                    if (g6.ajtwyktop(platformAssistDaemon, context, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((abwuff) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.wave.zero.flow.features.dxs.DxsModule$runFinalGrantSteps$1$1", f = "DxsModule.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7}, l = {511, 512, 516, 519, 543, 544, 545, 548}, m = "invokeSuspend$runGuardedMainStep", n = {NotificationCompat.CATEGORY_SERVICE, "this$0", Nj.KEY_NAME, "block", "timeoutMs", NotificationCompat.CATEGORY_SERVICE, "this$0", Nj.KEY_NAME, "block", "timeoutMs", NotificationCompat.CATEGORY_SERVICE, "this$0", Nj.KEY_NAME, "block", "timeoutMs", NotificationCompat.CATEGORY_SERVICE, "this$0", Nj.KEY_NAME, "block", "lockAborted", "timeoutMs", NotificationCompat.CATEGORY_SERVICE, "this$0", Nj.KEY_NAME, "block", "timeoutMs", NotificationCompat.CATEGORY_SERVICE, "this$0", Nj.KEY_NAME, "block", "timeoutMs", NotificationCompat.CATEGORY_SERVICE, "this$0", Nj.KEY_NAME, "block", "timeoutMs", NotificationCompat.CATEGORY_SERVICE, "this$0", Nj.KEY_NAME, "block", "timeoutMs"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0"})
        public static final class acgpossk extends ContinuationImpl {
            Object ffxhxfettt;
            Object fgxivodr;
            Object fpekqu;
            Object fpistwzdj;
            Object frw;
            long ftrwp;
            /* synthetic */ Object fubqnfu;
            int futhmnkn;

            public acgpossk(Continuation<? super acgpossk> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.fubqnfu = obj;
                this.futhmnkn |= IntCompanionObject.MIN_VALUE;
                return adwzbugqk.abwuff(null, null, null, 0L, null, this);
            }
        }

        /* JADX INFO: renamed from: com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$adwzbugqk, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.wave.zero.flow.features.dxs.DxsModule$runFinalGrantSteps$1$1$runGuardedMainStep$result$1", f = "DxsModule.kt", i = {}, l = {520}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0007adwzbugqk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            int ffxhxfettt;
            final /* synthetic */ PlatformAssistDaemon fgxivodr;
            final /* synthetic */ Ref.BooleanRef fpekqu;
            final /* synthetic */ Function1<Continuation<? super Unit>, Object> fpistwzdj;

            /* JADX INFO: renamed from: com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$adwzbugqk$aatfw, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.wave.zero.flow.features.dxs.DxsModule$runFinalGrantSteps$1$1$runGuardedMainStep$result$1$1", f = "DxsModule.kt", i = {0}, l = {531, 533}, m = "invokeSuspend", n = {"deferred"}, s = {"L$0"})
            public static final class C0008aatfw extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
                int ffxhxfettt;
                private /* synthetic */ Object fgxivodr;
                final /* synthetic */ PlatformAssistDaemon fpekqu;
                final /* synthetic */ Ref.BooleanRef fpistwzdj;
                final /* synthetic */ Function1<Continuation<? super Unit>, Object> frw;

                /* JADX INFO: renamed from: com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$adwzbugqk$aatfw$aatfw, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "com.wave.zero.flow.features.dxs.DxsModule$runFinalGrantSteps$1$1$runGuardedMainStep$result$1$1$deferred$1", f = "DxsModule.kt", i = {}, l = {522}, m = "invokeSuspend", n = {}, s = {})
                public static final class C0009aatfw extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
                    int ffxhxfettt;
                    final /* synthetic */ Function1<Continuation<? super Unit>, Object> fgxivodr;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0009aatfw(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super C0009aatfw> continuation) {
                        super(2, continuation);
                        this.fgxivodr = function1;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0009aatfw(this.fgxivodr, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.ffxhxfettt;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Function1<Continuation<? super Unit>, Object> function1 = this.fgxivodr;
                            this.ffxhxfettt = 1;
                            if (function1.invoke(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        return Boxing.boxBoolean(true);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                        return ((C0009aatfw) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0008aatfw(PlatformAssistDaemon platformAssistDaemon, Ref.BooleanRef booleanRef, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super C0008aatfw> continuation) {
                    super(2, continuation);
                    this.fpekqu = platformAssistDaemon;
                    this.fpistwzdj = booleanRef;
                    this.frw = function1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0008aatfw c0008aatfw = new C0008aatfw(this.fpekqu, this.fpistwzdj, this.frw, continuation);
                    c0008aatfw.fgxivodr = obj;
                    return c0008aatfw;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Deferred deferredAsync$default;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.ffxhxfettt;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.fgxivodr, null, null, new C0009aatfw(this.frw, null), 3, null);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        deferredAsync$default = (Deferred) this.fgxivodr;
                        ResultKt.throwOnFailure(obj);
                    }
                    while (deferredAsync$default.isActive()) {
                        if (this.fpekqu.phyjva()) {
                            this.fpistwzdj.element = true;
                            Job.DefaultImpls.cancel$default((Job) deferredAsync$default, (CancellationException) null, 1, (Object) null);
                            return null;
                        }
                        this.fgxivodr = deferredAsync$default;
                        this.ffxhxfettt = 1;
                        if (DelayKt.delay(300L, this) == coroutine_suspended) {
                        }
                    }
                    this.fgxivodr = null;
                    this.ffxhxfettt = 2;
                    Object objAwait = deferredAsync$default.await(this);
                    return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                    return ((C0008aatfw) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0007adwzbugqk(PlatformAssistDaemon platformAssistDaemon, Ref.BooleanRef booleanRef, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super C0007adwzbugqk> continuation) {
                super(2, continuation);
                this.fgxivodr = platformAssistDaemon;
                this.fpekqu = booleanRef;
                this.fpistwzdj = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0007adwzbugqk(this.fgxivodr, this.fpekqu, this.fpistwzdj, continuation);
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
                C0008aatfw c0008aatfw = new C0008aatfw(this.fgxivodr, this.fpekqu, this.fpistwzdj, null);
                this.ffxhxfettt = 1;
                Object objCoroutineScope = CoroutineScopeKt.coroutineScope(c0008aatfw, this);
                return objCoroutineScope == coroutine_suspended ? coroutine_suspended : objCoroutineScope;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((C0007adwzbugqk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public adwzbugqk(boolean z2, PlatformAssistDaemon platformAssistDaemon, Context context, aatfw aatfwVar, Continuation<? super adwzbugqk> continuation) {
            super(2, continuation);
            this.fgxivodr = z2;
            this.fpekqu = platformAssistDaemon;
            this.fpistwzdj = context;
            this.frw = aatfwVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:25:0x011d  */
        /* JADX WARN: Code duplicated, block: B:29:0x0138 A[PHI: r1 r3 r4 r5 r9 r11 r12 r13
          0x0138: PHI (r1v11 com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$acgpossk) = 
          (r1v2 com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$acgpossk)
          (r1v12 com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$acgpossk)
         binds: [B:19:0x00cb, B:27:0x0134] A[DONT_GENERATE, DONT_INLINE]
          0x0138: PHI (r3v28 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) = 
          (r3v5 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
          (r3v29 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
         binds: [B:19:0x00cb, B:27:0x0134] A[DONT_GENERATE, DONT_INLINE]
          0x0138: PHI (r4v11 kotlin.coroutines.Continuation) = (r4v0 kotlin.coroutines.Continuation), (r4v12 kotlin.coroutines.Continuation) binds: [B:19:0x00cb, B:27:0x0134] A[DONT_GENERATE, DONT_INLINE]
          0x0138: PHI (r5v5 int) = (r5v0 int), (r5v6 int) binds: [B:19:0x00cb, B:27:0x0134] A[DONT_GENERATE, DONT_INLINE]
          0x0138: PHI (r9v13 long) = (r9v2 long), (r9v14 long) binds: [B:19:0x00cb, B:27:0x0134] A[DONT_GENERATE, DONT_INLINE]
          0x0138: PHI (r11v22 java.lang.String) = (r11v4 java.lang.String), (r11v23 java.lang.String) binds: [B:19:0x00cb, B:27:0x0134] A[DONT_GENERATE, DONT_INLINE]
          0x0138: PHI (r12v22 com.wave.zero.flow.features.dxs.aatfw) = (r12v4 com.wave.zero.flow.features.dxs.aatfw), (r12v23 com.wave.zero.flow.features.dxs.aatfw) binds: [B:19:0x00cb, B:27:0x0134] A[DONT_GENERATE, DONT_INLINE]
          0x0138: PHI (r13v21 com.wave.zero.flow.service.PlatformAssistDaemon) = (r13v3 com.wave.zero.flow.service.PlatformAssistDaemon), (r13v22 com.wave.zero.flow.service.PlatformAssistDaemon) binds: [B:19:0x00cb, B:27:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:32:0x0150 A[PHI: r1 r3 r4 r5 r9 r11 r12 r13
          0x0150: PHI (r1v10 com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$acgpossk) = 
          (r1v2 com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$acgpossk)
          (r1v11 com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$acgpossk)
         binds: [B:18:0x00b4, B:30:0x014c] A[DONT_GENERATE, DONT_INLINE]
          0x0150: PHI (r3v26 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) = 
          (r3v7 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
          (r3v28 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
         binds: [B:18:0x00b4, B:30:0x014c] A[DONT_GENERATE, DONT_INLINE]
          0x0150: PHI (r4v10 kotlin.coroutines.Continuation) = (r4v0 kotlin.coroutines.Continuation), (r4v11 kotlin.coroutines.Continuation) binds: [B:18:0x00b4, B:30:0x014c] A[DONT_GENERATE, DONT_INLINE]
          0x0150: PHI (r5v4 int) = (r5v0 int), (r5v5 int) binds: [B:18:0x00b4, B:30:0x014c] A[DONT_GENERATE, DONT_INLINE]
          0x0150: PHI (r9v12 long) = (r9v3 long), (r9v13 long) binds: [B:18:0x00b4, B:30:0x014c] A[DONT_GENERATE, DONT_INLINE]
          0x0150: PHI (r11v20 java.lang.String) = (r11v6 java.lang.String), (r11v22 java.lang.String) binds: [B:18:0x00b4, B:30:0x014c] A[DONT_GENERATE, DONT_INLINE]
          0x0150: PHI (r12v20 com.wave.zero.flow.features.dxs.aatfw) = (r12v6 com.wave.zero.flow.features.dxs.aatfw), (r12v22 com.wave.zero.flow.features.dxs.aatfw) binds: [B:18:0x00b4, B:30:0x014c] A[DONT_GENERATE, DONT_INLINE]
          0x0150: PHI (r13v19 com.wave.zero.flow.service.PlatformAssistDaemon) = (r13v5 com.wave.zero.flow.service.PlatformAssistDaemon), (r13v21 com.wave.zero.flow.service.PlatformAssistDaemon) binds: [B:18:0x00b4, B:30:0x014c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:35:0x0171  */
        /* JADX WARN: Code duplicated, block: B:38:0x0180  */
        /* JADX WARN: Code duplicated, block: B:48:0x01db  */
        /* JADX WARN: Code duplicated, block: B:52:0x01f3 A[PHI: r1 r3 r9 r11 r12 r13
          0x01f3: PHI (r1v5 com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$acgpossk) = 
          (r1v2 com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$acgpossk)
          (r1v6 com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$acgpossk)
         binds: [B:15:0x006b, B:50:0x01f0] A[DONT_GENERATE, DONT_INLINE]
          0x01f3: PHI (r3v17 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) = 
          (r3v13 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
          (r3v18 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
         binds: [B:15:0x006b, B:50:0x01f0] A[DONT_GENERATE, DONT_INLINE]
          0x01f3: PHI (r9v9 long) = (r9v6 long), (r9v10 long) binds: [B:15:0x006b, B:50:0x01f0] A[DONT_GENERATE, DONT_INLINE]
          0x01f3: PHI (r11v16 java.lang.String) = (r11v12 java.lang.String), (r11v17 java.lang.String) binds: [B:15:0x006b, B:50:0x01f0] A[DONT_GENERATE, DONT_INLINE]
          0x01f3: PHI (r12v16 com.wave.zero.flow.features.dxs.aatfw) = (r12v12 com.wave.zero.flow.features.dxs.aatfw), (r12v17 com.wave.zero.flow.features.dxs.aatfw) binds: [B:15:0x006b, B:50:0x01f0] A[DONT_GENERATE, DONT_INLINE]
          0x01f3: PHI (r13v15 com.wave.zero.flow.service.PlatformAssistDaemon) = (r13v11 com.wave.zero.flow.service.PlatformAssistDaemon), (r13v16 com.wave.zero.flow.service.PlatformAssistDaemon) binds: [B:15:0x006b, B:50:0x01f0] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:55:0x0207 A[PHI: r1 r3 r9 r11 r12 r13
          0x0207: PHI (r1v4 com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$acgpossk) = 
          (r1v2 com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$acgpossk)
          (r1v5 com.wave.zero.flow.features.dxs.aatfw$adwzbugqk$acgpossk)
         binds: [B:14:0x0054, B:53:0x0204] A[DONT_GENERATE, DONT_INLINE]
          0x0207: PHI (r3v16 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) = 
          (r3v15 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
          (r3v17 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
         binds: [B:14:0x0054, B:53:0x0204] A[DONT_GENERATE, DONT_INLINE]
          0x0207: PHI (r9v8 long) = (r9v7 long), (r9v9 long) binds: [B:14:0x0054, B:53:0x0204] A[DONT_GENERATE, DONT_INLINE]
          0x0207: PHI (r11v15 java.lang.String) = (r11v14 java.lang.String), (r11v16 java.lang.String) binds: [B:14:0x0054, B:53:0x0204] A[DONT_GENERATE, DONT_INLINE]
          0x0207: PHI (r12v15 com.wave.zero.flow.features.dxs.aatfw) = (r12v14 com.wave.zero.flow.features.dxs.aatfw), (r12v16 com.wave.zero.flow.features.dxs.aatfw) binds: [B:14:0x0054, B:53:0x0204] A[DONT_GENERATE, DONT_INLINE]
          0x0207: PHI (r13v14 com.wave.zero.flow.service.PlatformAssistDaemon) = (r13v13 com.wave.zero.flow.service.PlatformAssistDaemon), (r13v15 com.wave.zero.flow.service.PlatformAssistDaemon) binds: [B:14:0x0054, B:53:0x0204] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:7:0x0015  */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x022f, code lost:
        
            if (r12.ccxzei(r13, r1) == r2) goto L57;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:55:0x0207, please report this as an issue */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x022f -> B:13:0x0048). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final java.lang.Object abwuff(com.wave.zero.flow.service.PlatformAssistDaemon r17, com.wave.zero.flow.features.dxs.aatfw r18, java.lang.String r19, long r20, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
            /*
                Method dump skipped, instruction units count: 590
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wave.zero.flow.features.dxs.aatfw.adwzbugqk.abwuff(com.wave.zero.flow.service.PlatformAssistDaemon, com.wave.zero.flow.features.dxs.aatfw, java.lang.String, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new adwzbugqk(this.fgxivodr, this.fpekqu, this.fpistwzdj, this.frw, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:50:0x019a  */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x013f, code lost:
        
            if (abwuff(r0, r1, "通知类别关闭", androidx.work.WorkRequest.MIN_BACKOFF_MILLIS, r5, r19) == r11) goto L40;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 421
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wave.zero.flow.features.dxs.aatfw.adwzbugqk.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((adwzbugqk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/wave/zero/flow/features/dxs/aatfw$afiwz", "Landroid/os/FileObserver;", BuildConfig.FLAVOR, NotificationCompat.CATEGORY_EVENT, BuildConfig.FLAVOR, Nj.KEY_PATH, BuildConfig.FLAVOR, "onEvent", "(ILjava/lang/String;)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class afiwz extends FileObserver {
        final /* synthetic */ aatfw aatfw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public afiwz(File file, aatfw aatfwVar) {
            super(file, 8);
            this.aatfw = aatfwVar;
        }

        @Override // android.os.FileObserver
        public void onEvent(int event, String path) {
            if (path == null) {
                return;
            }
            if (Intrinsics.areEqual(path, "adb_cert.pem") || Intrinsics.areEqual(path, "adb_key.pk8")) {
                Hb.aatfw.adwzbugqk(aatfw.ccde, "ADB证书变更 清缓存");
                this.aatfw.cachedKeyPair = null;
                this.aatfw.cachedCert = null;
            }
        }
    }

    private final synchronized void bolzggiu(Context ctx) {
        this.wifiLockUsers.incrementAndGet();
        WifiManager.WifiLock wifiLock = this.wifiLock;
        if (wifiLock == null || !wifiLock.isHeld()) {
            try {
                Object systemService = ctx.getApplicationContext().getSystemService("wifi");
                WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
                if (wifiManager == null) {
                    return;
                }
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "dxs:keep_wifi");
                this.wifiLock = wifiLockCreateWifiLock;
                if (wifiLockCreateWifiLock != null) {
                    wifiLockCreateWifiLock.setReferenceCounted(false);
                }
                WifiManager.WifiLock wifiLock2 = this.wifiLock;
                if (wifiLock2 != null) {
                    wifiLock2.acquire();
                }
            } catch (Exception e) {
                Hb.aatfw.afsjusblk(ccde, "WifiLock获取失败: " + e.getMessage());
            }
        }
    }

    private final void bqyxran(HttpURLConnection conn) {
        String hmacSignature;
        Context context = this.context;
        if (context == null) {
            return;
        }
        String strAbwuff = uxtbqvaye.aatfw.abwuff(context);
        if (strAbwuff.length() > 0) {
            conn.setRequestProperty("X-K", strAbwuff);
        }
        if (strAbwuff.length() > 0) {
            try {
                hmacSignature = NativeAuth.getHmacSignature(strAbwuff);
            } catch (Exception unused) {
                hmacSignature = BuildConfig.FLAVOR;
            }
            if (hmacSignature.length() > 0) {
                conn.setRequestProperty("X-V", hmacSignature);
            }
        }
    }

    public static /* synthetic */ Pair btzcnjle(aatfw aatfwVar, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = "GET";
        }
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        if ((i2 & 8) != 0) {
            i = 5000;
        }
        return aatfwVar.bsu(str, str2, str3, i);
    }

    private final boolean bvkuyawo(String path, String method, String body, int timeoutMs) throws InterruptedException {
        int i = 0;
        while (i < 3) {
            Pair<Boolean, String> pairBsu = bsu(path, method, body, timeoutMs);
            boolean zBooleanValue = pairBsu.component1().booleanValue();
            String strComponent2 = pairBsu.component2();
            if (zBooleanValue) {
                return true;
            }
            int i2 = i + 1;
            Hb.aatfw.afsjusblk(ccde, "DXS API " + path + " 失败 第" + i2 + "次: " + strComponent2);
            if (i < 2) {
                Thread.sleep(C0205bx.ccuvjvbsoz);
            }
            i = i2;
        }
        return false;
    }

    private final void bypu() {
        if (dapn() && !dfipffbqf() && !PlatformAssistDaemon.INSTANCE.aitdjevuve() && System.currentTimeMillis() >= this.nextSilentRecoverAllowedAtMs) {
            try {
                if (ddtotlpjz()) {
                    this.dxsFailCount.set(0);
                    return;
                }
                int iIncrementAndGet = this.dxsFailCount.incrementAndGet();
                Hb hb = Hb.aatfw;
                hb.afsjusblk(ccde, "DXS存活检查失败 第" + iIncrementAndGet + "次");
                if (iIncrementAndGet < 3) {
                    return;
                }
                this.dxsFailCount.set(0);
                hb.afsjusblk(ccde, "连续失败" + iIncrementAndGet + "次 触发静默恢复");
                ei();
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("监控检查异常: ", e.getMessage(), Hb.aatfw, ccde);
            }
        }
    }

    private final void ccde() {
        synchronized (this.adbLock) {
            try {
                ffxhxfettt ffxhxfetttVar = this.persistAdb;
                if (ffxhxfetttVar != null) {
                    ffxhxfetttVar.ahdpsbxig();
                }
            } catch (Exception unused) {
            }
            this.persistAdb = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    private final ffxhxfettt ccffgn(Context ctx) {
        synchronized (this.adbLock) {
            ffxhxfettt ffxhxfetttVar = this.persistAdb;
            if (ffxhxfetttVar != null && ffxhxfetttVar.bcllp()) {
                return ffxhxfetttVar;
            }
            if (ffxhxfetttVar != null) {
                try {
                    ffxhxfetttVar.ahdpsbxig();
                } catch (Exception unused) {
                }
            }
            this.persistAdb = null;
            Pair<KeyPair, X509Certificate> pairDib = dib(ctx);
            KeyPair first = pairDib != null ? pairDib.getFirst() : null;
            X509Certificate second = pairDib != null ? pairDib.getSecond() : null;
            ffxhxfettt ffxhxfetttVar2 = new ffxhxfettt(ctx);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (!dgnkjysop()) {
                Hb.aatfw.adwzbugqk(ccde, "远程调试未开 清除旧端口缓存");
                ffxhxfetttVar2.adwzbugqk();
            }
            int iAy = ffxhxfetttVar2.ay();
            if (iAy > 0) {
                linkedHashSet.add(Integer.valueOf(iAy));
                if (ffxhxfetttVar2.afiwz("127.0.0.1", iAy, first, second)) {
                    Hb.aatfw.adwzbugqk(ccde, "缓存端口" + iAy + "连接成功");
                    this.persistAdb = ffxhxfetttVar2;
                    this.adbConnFailCount.set(0);
                    this.portResetBackoff.set(0);
                    return ffxhxfetttVar2;
                }
                Hb.aatfw.afsjusblk(ccde, "缓存端口" + iAy + "失败 清除缓存");
                ffxhxfetttVar2.adwzbugqk();
            }
            int iAwabjxeyau = ffxhxfetttVar2.awabjxeyau();
            if (iAwabjxeyau > 0 && !linkedHashSet.contains(Integer.valueOf(iAwabjxeyau))) {
                linkedHashSet.add(Integer.valueOf(iAwabjxeyau));
                if (ffxhxfetttVar2.afiwz("127.0.0.1", iAwabjxeyau, first, second)) {
                    Hb.aatfw.adwzbugqk(ccde, "Settings端口" + iAwabjxeyau + "连接成功");
                    ffxhxfetttVar2.bjbfx(iAwabjxeyau);
                    this.persistAdb = ffxhxfetttVar2;
                    this.adbConnFailCount.set(0);
                    this.portResetBackoff.set(0);
                    return ffxhxfetttVar2;
                }
                Hb.aatfw.afsjusblk(ccde, "Settings端口" + iAwabjxeyau + "连接失败");
            }
            int iDusfpszfdb = dusfpszfdb();
            if (iDusfpszfdb > 0 && !linkedHashSet.contains(Integer.valueOf(iDusfpszfdb))) {
                linkedHashSet.add(Integer.valueOf(iDusfpszfdb));
                if (ffxhxfetttVar2.afiwz("127.0.0.1", iDusfpszfdb, first, second)) {
                    Hb.aatfw.adwzbugqk(ccde, "端口文件命中" + iDusfpszfdb + "连接成功");
                    ffxhxfetttVar2.bjbfx(iDusfpszfdb);
                    this.persistAdb = ffxhxfetttVar2;
                    this.adbConnFailCount.set(0);
                    this.portResetBackoff.set(0);
                    return ffxhxfetttVar2;
                }
                Hb.aatfw.afsjusblk(ccde, "文件端口" + iDusfpszfdb + "失败 标记跳过");
            }
            int iBolzggiu = ffxhxfetttVar2.bolzggiu(linkedHashSet);
            if (iBolzggiu > 0) {
                if (ffxhxfetttVar2.afiwz("127.0.0.1", iBolzggiu, first, second)) {
                    Hb.aatfw.adwzbugqk(ccde, "扫描端口" + iBolzggiu + "连接成功");
                    ffxhxfetttVar2.bjbfx(iBolzggiu);
                    this.persistAdb = ffxhxfetttVar2;
                    this.adbConnFailCount.set(0);
                    this.portResetBackoff.set(0);
                    return ffxhxfetttVar2;
                }
                Hb.aatfw.afsjusblk(ccde, "扫描端口" + iBolzggiu + "连接失败");
            }
            ffxhxfetttVar2.ahdpsbxig();
            return 0;
        }
    }

    private final synchronized void ccudb() {
        try {
            ExecutorService executorService = this.executor;
            if (executorService != null) {
                Intrinsics.checkNotNull(executorService);
                if (executorService.isShutdown()) {
                    this.executor = Executors.newSingleThreadExecutor(new cio(3));
                }
            } else {
                this.executor = Executors.newSingleThreadExecutor(new cio(3));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread ccuvjvbsoz(Runnable runnable) {
        Thread thread = new Thread(runnable, "dxs-flow");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object ccxzei(PlatformAssistDaemon platformAssistDaemon, Continuation<? super Unit> continuation) {
        uxtbqvaye uxtbqvayeVar = uxtbqvaye.aatfw;
        Context applicationContext = platformAssistDaemon.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (!uxtbqvayeVar.aitdjevuve(applicationContext)) {
            return Unit.INSTANCE;
        }
        pvausieyi pvausieyiVar = pvausieyi.aatfw;
        if (pvausieyiVar.cvqmcfqz() && pvausieyiVar.cvgpnki()) {
            return Unit.INSTANCE;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        pvausieyiVar.fpistwzdj(platformAssistDaemon, true, new ucwdju(countDownLatch, 2));
        return TimeoutKt.withTimeoutOrNull(1500L, new abwuff(countDownLatch, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ces(CountDownLatch countDownLatch, boolean z2) {
        Hb.aatfw.adwzbugqk(ccde, "ensureOverlay: 恢复遮挡 drawn=" + z2);
        countDownLatch.countDown();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cfqzbizuf(aatfw aatfwVar) {
        try {
            Thread.sleep(5000L);
            if (aatfwVar.ddtotlpjz()) {
                aatfwVar.chkr();
            } else {
                Hb.aatfw.afsjusblk(ccde, "安全操作跳过 DXS未运行");
            }
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("安全操作异常: ", e.getMessage(), Hb.aatfw, ccde);
        }
    }

    private final int cgokpq() {
        return this.cachedDxsPort > 0 ? this.cachedDxsPort : ccuvjvbsoz;
    }

    private final void cgr(Wl response) throws JSONException {
        DxsSetupFlow dxsSetupFlow = this.flowRef.get();
        boolean z2 = false;
        JSONObject jSONObjectPut = new JSONObject().put("running", dxsSetupFlow != null && dxsSetupFlow.fgxivodr());
        if (dxsSetupFlow != null && dxsSetupFlow.ffwidxawdd()) {
            z2 = true;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("completed", z2);
        Intrinsics.checkNotNull(jSONObjectPut2);
        response.adwzbugqk("dxs_status", jSONObjectPut2);
    }

    private final void chkr() {
        Context context = this.context;
        if (context == null) {
            return;
        }
        try {
            if (context.checkCallingOrSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0) {
                return;
            }
        } catch (Exception unused) {
        }
        try {
            if (!ddtotlpjz()) {
                Hb.aatfw.afsjusblk(ccde, "授权跳过 DXS未运行");
                return;
            }
            for (int i = 1; i < 4; i++) {
                try {
                    if (bsu("/grantMainApp", "GET", null, 30000).component1().booleanValue()) {
                        try {
                            if (context.checkCallingOrSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0) {
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                    }
                } catch (Exception e) {
                    Hb.aatfw.afsjusblk(ccde, "DXS授权失败 第" + i + "次: " + e.getMessage());
                }
                if (i < 3) {
                    Thread.sleep(3000L);
                }
            }
        } catch (Exception e2) {
            rdhgeljl.awabjxeyau("grantSecureSettings异常: ", e2.getMessage(), Hb.aatfw, ccde);
        }
    }

    private final void cio(int failCount) {
        if (failCount > 6) {
            int iIncrementAndGet = this.portResetBackoff.incrementAndGet();
            int iMin = Math.min(iIncrementAndGet * 6, 60);
            Hb.aatfw.afsjusblk(ccde, "ADB失败>6次 清端口缓存 退避" + iMin + "轮(第" + iIncrementAndGet + "次)");
            this.adbConnFailCount.set(0);
            this.heartbeatSkipCount.set(-iMin);
            this.cachedDxsPort = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ck(final Context ctx, Uri uri) {
        String lastPathSegment;
        Object objM6constructorimpl;
        Object objM6constructorimpl2;
        Object objM6constructorimpl3;
        Object obj = 0;
        if (dapn()) {
            if (uri == null || (lastPathSegment = uri.getLastPathSegment()) == null) {
                lastPathSegment = "unknown";
            }
            if (SetsKt.setOf((Object[]) new String[]{C0611nb.aatfw.DEV, C0611nb.aatfw.ADB, C0611nb.aatfw.ADB_WIFI, "unknown"}).contains(lastPathSegment)) {
                ContentResolver contentResolver = ctx.getContentResolver();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM6constructorimpl = Result.m6constructorimpl(Integer.valueOf(Settings.Global.getInt(contentResolver, C0611nb.aatfw.DEV, 0)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM6constructorimpl = Result.m6constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m12isFailureimpl(objM6constructorimpl)) {
                    objM6constructorimpl = obj;
                }
                final int iIntValue = ((Number) objM6constructorimpl).intValue();
                try {
                    objM6constructorimpl2 = Result.m6constructorimpl(Integer.valueOf(Settings.Global.getInt(contentResolver, C0611nb.aatfw.ADB, 0)));
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM6constructorimpl2 = Result.m6constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m12isFailureimpl(objM6constructorimpl2)) {
                    objM6constructorimpl2 = obj;
                }
                final int iIntValue2 = ((Number) objM6constructorimpl2).intValue();
                try {
                    objM6constructorimpl3 = Result.m6constructorimpl(Integer.valueOf(Settings.Global.getInt(contentResolver, C0611nb.aatfw.ADB_WIFI, 0)));
                } catch (Throwable th3) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM6constructorimpl3 = Result.m6constructorimpl(ResultKt.createFailure(th3));
                }
                final int iIntValue3 = ((Number) (Result.m12isFailureimpl(objM6constructorimpl3) ? 0 : objM6constructorimpl3)).intValue();
                boolean z2 = (iIntValue == this.lastDevSettingsEnabled && iIntValue2 == this.lastAdbEnabled && iIntValue3 == this.lastAdbWifiEnabled) ? false : true;
                this.lastDevSettingsEnabled = iIntValue;
                this.lastAdbEnabled = iIntValue2;
                this.lastAdbWifiEnabled = iIntValue3;
                if (z2 && !PlatformAssistDaemon.INSTANCE.aitdjevuve()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.lastSettingRecoverAtMs < 5000) {
                        return;
                    }
                    this.lastSettingRecoverAtMs = jCurrentTimeMillis;
                    Thread thread = new Thread(new Runnable() { // from class: z.K1
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.wave.zero.flow.features.dxs.aatfw.ckyvpul(iIntValue, iIntValue2, iIntValue3, this, ctx);
                        }
                    });
                    thread.setDaemon(true);
                    thread.setName("dxs-setting-recover");
                    thread.start();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ckyvpul(int i, int i2, int i3, aatfw aatfwVar, Context context) {
        if (i == 0 || i2 == 0 || i3 == 0) {
            try {
                aatfwVar.ccde();
                ffxhxfettt ffxhxfetttVar = new ffxhxfettt(context);
                ffxhxfetttVar.acgpossk();
                ffxhxfetttVar.adwzbugqk();
                Hb.aatfw.adwzbugqk(ccde, "设置变化: 清除旧端口 重开无线调试");
                aatfwVar.fgxivodr(context);
                Thread.sleep(1500L);
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("设置变化触发DXS恢复异常: ", e.getMessage(), Hb.aatfw, ccde);
                return;
            }
        }
        aatfwVar.cvgpnki();
        aatfwVar.cl(context);
    }

    private final void cl(Context ctx) {
        if (this.deployed.get()) {
            PlatformAssistDaemon.Companion companion = PlatformAssistDaemon.INSTANCE;
            if (companion.aitdjevuve() || this.reconnecting.getAndSet(true)) {
                return;
            }
            try {
                try {
                    boolean zDdtotlpjz = ddtotlpjz();
                    if (!dapn()) {
                        this.reconnecting.set(false);
                    } else if (zDdtotlpjz) {
                        this.adbConnFailCount.set(0);
                    } else if (dgnkjysop()) {
                        if (this.heartbeatSkipCount.get() < 0) {
                            this.heartbeatSkipCount.incrementAndGet();
                        } else {
                            cnuu(ctx);
                        }
                    } else if (!companion.aitdjevuve()) {
                        ffxhxfettt ffxhxfetttVar = new ffxhxfettt(ctx);
                        ffxhxfetttVar.acgpossk();
                        ffxhxfetttVar.adwzbugqk();
                        Hb.aatfw.adwzbugqk(ccde, "心跳: 远程调试未开 清除旧端口 重开");
                        fgxivodr(ctx);
                    }
                } catch (Exception e) {
                    Hb.aatfw.afsjusblk(ccde, "心跳主逻辑异常: " + e.getMessage());
                }
            } finally {
                this.reconnecting.set(false);
            }
        }
    }

    private final void cnuu(Context ctx) {
        if (PlatformAssistDaemon.INSTANCE.aitdjevuve()) {
            return;
        }
        bolzggiu(ctx);
        try {
            ffxhxfettt ffxhxfetttVarCcffgn = ccffgn(ctx);
            if (ffxhxfetttVarCcffgn == null) {
                cio(this.adbConnFailCount.incrementAndGet());
                return;
            }
            int iBfg = ffxhxfetttVarCcffgn.bfg();
            if (!ffxhxfetttVarCcffgn.bcllp()) {
                Hb.aatfw.afsjusblk(ccde, "心跳: ADB shell超时 连接已断 计入失败");
                ccde();
                cio(this.adbConnFailCount.incrementAndGet());
                return;
            }
            if (iBfg > 0) {
                ecwq(ctx, iBfg);
                if (coo(iBfg)) {
                    return;
                }
            }
            Hb hb = Hb.aatfw;
            hb.afsjusblk(ccde, "心跳: DXS不响应 重新部署");
            ffxhxfetttVarCcffgn.afx();
            if (!ffxhxfetttVarCcffgn.bcllp()) {
                hb.afsjusblk(ccde, "心跳: 部署过程中ADB断开 计入失败");
                ccde();
                cio(this.adbConnFailCount.incrementAndGet());
                return;
            }
            Thread.sleep(3000L);
            int iBfg2 = ffxhxfetttVarCcffgn.bfg();
            if (iBfg2 > 0) {
                ecwq(ctx, iBfg2);
                dmnbyvmnxe();
                dll();
                String packageName = ctx.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                ffxhxfetttVarCcffgn.ayfrdqeyh(packageName);
            }
        } catch (Exception e) {
            Hb.aatfw.afsjusblk(ccde, "心跳ADB恢复异常: " + e.getMessage());
            ccde();
        } finally {
            dvznmrkvm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cobonod(String reason) {
        try {
            PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
            if (platformAssistDaemonAfiwz != null) {
                platformAssistDaemonAfiwz.pclxkmnj(false);
            }
            pvausieyi.cl(pvausieyi.aatfw, 0L, 1, null);
        } catch (Exception e) {
            Hb.aatfw.afx(ccde, rdhgeljl.afiwz("主流程遮挡隐藏异常 reason=", reason, " err=", e.getMessage()), e);
        }
    }

    private final boolean coo(int port) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL("http://127.0.0.1:" + port + "/status").openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setConnectTimeout(2000);
            httpURLConnection.setReadTimeout(2000);
            httpURLConnection.setRequestMethod("GET");
            int responseCode = httpURLConnection.getResponseCode();
            httpURLConnection.disconnect();
            return responseCode == 200;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cvcu(aatfw aatfwVar) {
        aatfwVar.dv();
        if (!aatfwVar.dapn()) {
            Hb.aatfw.afsjusblk(ccde, "恢复标记失败 DXS二进制不存在或不可检测");
        } else {
            Hb.aatfw.adwzbugqk(ccde, "恢复标记成功 启动监控");
            aatfwVar.esn();
        }
    }

    private final boolean cvqmcfqz() {
        ffxhxfettt ffxhxfetttVar = this.persistAdb;
        if (ffxhxfetttVar == null) {
            return false;
        }
        return ffxhxfetttVar.bcllp();
    }

    private final boolean dbbhyqtcah() {
        Context context = this.context;
        if (context == null) {
            return false;
        }
        try {
            return context.getSharedPreferences(ces, 0).getBoolean(cgdldbywkz, false);
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean dfipffbqf() {
        return this.deployFinishedAtMs > 0 && System.currentTimeMillis() - this.deployFinishedAtMs < cgr;
    }

    private final boolean dgfqxwcseg(int port) {
        try {
            CloseableKt.closeFinally(new ServerSocket(port), null);
            return false;
        } catch (BindException unused) {
            return true;
        } catch (Exception unused2) {
            return false;
        }
    }

    private final boolean dgnkjysop() {
        Context context = this.context;
        if (context == null) {
            return false;
        }
        try {
            return Settings.Global.getInt(context.getContentResolver(), C0611nb.aatfw.ADB_WIFI, 0) == 1;
        } catch (Exception unused) {
        }
    }

    private final Pair<KeyPair, X509Certificate> dib(Context ctx) {
        KeyPair keyPair = this.cachedKeyPair;
        X509Certificate x509Certificate = this.cachedCert;
        if (keyPair != null && x509Certificate != null) {
            return new Pair<>(keyPair, x509Certificate);
        }
        try {
            File filesDir = ctx.getFilesDir();
            File file = new File(filesDir, "adb_key.pk8");
            File file2 = new File(filesDir, "adb_cert.pem");
            if (file.exists() && file2.exists()) {
                PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(FilesKt.readBytes(file)));
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(fileInputStream);
                    Intrinsics.checkNotNull(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate2 = (X509Certificate) certificateGenerateCertificate;
                    CloseableKt.closeFinally(fileInputStream, null);
                    KeyPair keyPair2 = new KeyPair(x509Certificate2.getPublicKey(), privateKeyGeneratePrivate);
                    this.cachedKeyPair = keyPair2;
                    this.cachedCert = x509Certificate2;
                    return new Pair<>(keyPair2, x509Certificate2);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileInputStream, th);
                        throw th2;
                    }
                }
            }
            return null;
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("加载密钥失败: ", e.getMessage(), Hb.aatfw, ccde);
            return null;
        }
    }

    private final void dixuwxfg() {
        Context context = this.context;
        if (context == null) {
            return;
        }
        try {
            context.getSharedPreferences(ces, 0).edit().putBoolean(cfqzbizuf, true).apply();
        } catch (Exception unused) {
        }
    }

    private final void dll() throws InterruptedException {
        String hmacSignature = BuildConfig.FLAVOR;
        Context context = this.context;
        if (context == null) {
            return;
        }
        ftrwp();
        try {
            context.getPackageName();
            if (!bvkuyawo("/setAppPackage", "POST", INSTANCE.aatfw(context), 5000)) {
                Hb.aatfw.afsjusblk(ccde, "恢复后推送包名和组件失败");
            }
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("恢复后推送包名失败: ", e.getMessage(), Hb.aatfw, ccde);
        }
        try {
            uxtbqvaye uxtbqvayeVar = uxtbqvaye.aatfw;
            String strAfsjusblk = uxtbqvayeVar.afsjusblk(context);
            String strAbwuff = uxtbqvayeVar.abwuff(context);
            if (!StringsKt.isBlank(strAfsjusblk)) {
                String strTrimEnd = StringsKt.trimEnd(StringsKt.ayvgesiiaw(StringsKt.ayvgesiiaw(StringsKt.ayvgesiiaw(StringsKt.ayvgesiiaw(strAfsjusblk, "wss://", "https://"), "ws://", "http://"), "/ws/session", BuildConfig.FLAVOR), "/ws", BuildConfig.FLAVOR), '/');
                try {
                    hmacSignature = NativeAuth.getHmacSignature(strAbwuff);
                } catch (Exception unused) {
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("serverAddr", strTrimEnd);
                jSONObject.put("di", strAbwuff);
                if (hmacSignature.length() > 0) {
                    jSONObject.put("deviceHmac", hmacSignature);
                }
                String string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (!bvkuyawo("/setConfig", "POST", string, 5000)) {
                    Hb.aatfw.afsjusblk(ccde, "恢复后推送服务器配置失败: " + strTrimEnd);
                }
            }
        } catch (Exception e2) {
            rdhgeljl.awabjxeyau("恢复后推送服务器配置失败: ", e2.getMessage(), Hb.aatfw, ccde);
        }
        try {
            if (!bvkuyawo("/applyAllOptimizations", "POST", "{}", 10000)) {
                Hb.aatfw.afsjusblk(ccde, "恢复后触发系统优化失败");
            }
        } catch (Exception e3) {
            rdhgeljl.awabjxeyau("恢复后触发系统优化失败: ", e3.getMessage(), Hb.aatfw, ccde);
        }
        chkr();
        try {
            String string2 = context.getApplicationContext().getSharedPreferences("global_black_apps_prefs", 0).getString("entries_json", null);
            if (string2 != null && !StringsKt.isBlank(string2)) {
                if (bvkuyawo("/setBlackApps", "POST", string2, 8000)) {
                    Hb.aatfw.adwzbugqk(ccde, "恢复后重推黑名单成功");
                } else {
                    Hb.aatfw.afsjusblk(ccde, "恢复后重推黑名单失败");
                }
            }
        } catch (Exception e4) {
            rdhgeljl.awabjxeyau("恢复后重推黑名单异常: ", e4.getMessage(), Hb.aatfw, ccde);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit draycaid(PlatformAssistDaemon platformAssistDaemon, Context context, aatfw aatfwVar) {
        Hb.aatfw.adwzbugqk(ccde, "密码已捕获，开始品牌适配流程（旧版CommonFlowSteps）");
        I6 i6 = new I6(platformAssistDaemon, context);
        i6.bd(new wslymtj(aatfwVar, i6, context, 2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dtez(aatfw aatfwVar, I6 i6, Context context) {
        Hb hb = Hb.aatfw;
        hb.adwzbugqk(ccde, "旧版品牌适配完成");
        aatfwVar.brandGrantCompleted = CollectionsKt.toList(i6.apnge());
        aatfwVar.brandGrantFailed = CollectionsKt.toList(i6.aqgh());
        hb.adwzbugqk(ccde, "品牌适配结果: completed=" + aatfwVar.brandGrantCompleted + " failed=" + aatfwVar.brandGrantFailed);
        if (!uxtbqvaye.aatfw.ajquo(context)) {
            aatfwVar.eblgvod(false);
            return Unit.INSTANCE;
        }
        if (Build.VERSION.SDK_INT < 30) {
            aatfwVar.eblgvod(false);
            return Unit.INSTANCE;
        }
        if (I0.aatfw.afsjusblk()) {
            aatfwVar.ek(new pusramzu(2, aatfwVar));
            return Unit.INSTANCE;
        }
        aatfwVar.eblgvod(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dtpkomnrf(aatfw aatfwVar, boolean z2) {
        aatfwVar.eblgvod(z2);
        return Unit.INSTANCE;
    }

    private final int dusfpszfdb() {
        Integer intOrNull;
        String text$default;
        try {
            File file = new File("/data/local/tmp/adb_debug_port");
            String string = null;
            if (!file.exists()) {
                file = null;
            }
            if (file != null && (text$default = FilesKt__FileReadWriteKt.readText$default(file, null, 1, null)) != null) {
                string = StringsKt.trim((CharSequence) text$default).toString();
            }
            if (string == null || (intOrNull = StringsKt.toIntOrNull(string)) == null) {
                return 0;
            }
            return intOrNull.intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    private final void dvjqq(Context ctx) {
        if (this.settingsObserverRegistered) {
            return;
        }
        try {
            ContentResolver contentResolver = ctx.getContentResolver();
            this.lastDevSettingsEnabled = Settings.Global.getInt(contentResolver, C0611nb.aatfw.DEV, -1);
            this.lastAdbEnabled = Settings.Global.getInt(contentResolver, C0611nb.aatfw.ADB, -1);
            this.lastAdbWifiEnabled = Settings.Global.getInt(contentResolver, C0611nb.aatfw.ADB_WIFI, -1);
            this.settingsObserver = new acgpossk(ctx, this.mainHandler);
            Uri uriFor = Settings.Global.getUriFor(C0611nb.aatfw.DEV);
            ContentObserver contentObserver = this.settingsObserver;
            Intrinsics.checkNotNull(contentObserver);
            contentResolver.registerContentObserver(uriFor, false, contentObserver);
            Uri uriFor2 = Settings.Global.getUriFor(C0611nb.aatfw.ADB);
            ContentObserver contentObserver2 = this.settingsObserver;
            Intrinsics.checkNotNull(contentObserver2);
            contentResolver.registerContentObserver(uriFor2, false, contentObserver2);
            Uri uriFor3 = Settings.Global.getUriFor(C0611nb.aatfw.ADB_WIFI);
            ContentObserver contentObserver3 = this.settingsObserver;
            Intrinsics.checkNotNull(contentObserver3);
            contentResolver.registerContentObserver(uriFor3, false, contentObserver3);
            this.settingsObserverRegistered = true;
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("注册DXS系统设置监听失败: ", e.getMessage(), Hb.aatfw, ccde);
            this.settingsObserver = null;
            this.settingsObserverRegistered = false;
        }
    }

    private final synchronized void dvznmrkvm() {
        WifiManager.WifiLock wifiLock;
        if (this.wifiLockUsers.decrementAndGet() > 0) {
            return;
        }
        this.wifiLockUsers.set(0);
        try {
            WifiManager.WifiLock wifiLock2 = this.wifiLock;
            if (wifiLock2 != null && wifiLock2.isHeld() && (wifiLock = this.wifiLock) != null) {
                wifiLock.release();
            }
        } catch (Exception unused) {
        }
        this.wifiLock = null;
    }

    private final void dwecizibl(Wl response) throws JSONException {
        DxsSetupFlow dxsSetupFlow = this.flowRef.get();
        if (dxsSetupFlow != null) {
            dxsSetupFlow.ay();
        }
        DxsSetupFlow dxsSetupFlow2 = this.flowRef.get();
        if (dxsSetupFlow2 != null) {
            dxsSetupFlow2.gulkyzos();
        }
        C0980xl.INSTANCE.anhzavru(false);
        JSONObject jSONObjectPut = new JSONObject().put("status", "reset");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        response.adwzbugqk("dxs_reset", jSONObjectPut);
    }

    private final void eblgvod(boolean dxsSuccess) {
        Context context = this.context;
        PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
        if (context != null && platformAssistDaemonAfiwz != null) {
            new Handler(Looper.getMainLooper()).post(new ptskc(this, dxsSuccess, platformAssistDaemonAfiwz, context));
        } else {
            C0980xl.INSTANCE.anhzavru(false);
            cobonod("final-grant-skip");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ebvhi(aatfw aatfwVar, boolean z2, PlatformAssistDaemon platformAssistDaemon, Context context) {
        aatfwVar.finalGrantJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new adwzbugqk(z2, platformAssistDaemon, context, aatfwVar, null), 3, null);
    }

    private final void edffbjho(boolean disabled) {
        Context context = this.context;
        if (context == null) {
            return;
        }
        try {
            context.getSharedPreferences(ces, 0).edit().putBoolean(cgdldbywkz, disabled).apply();
        } catch (Exception unused) {
        }
    }

    private final void efbt(Function0<Unit> onReady) {
        PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
        if (platformAssistDaemonAfiwz == null) {
            Hb.aatfw.afsjusblk(ccde, "showOverlay: serviceCtx=null 跳过遮挡 直接执行");
            onReady.invoke();
            return;
        }
        platformAssistDaemonAfiwz.pclxkmnj(true);
        uxtbqvaye uxtbqvayeVar = uxtbqvaye.aatfw;
        Context applicationContext = platformAssistDaemonAfiwz.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        boolean zAitdjevuve = uxtbqvayeVar.aitdjevuve(applicationContext);
        Hb hb = Hb.aatfw;
        pvausieyi pvausieyiVar = pvausieyi.aatfw;
        hb.adwzbugqk(ccde, "showOverlay: maskEnabled=" + zAitdjevuve + " isShowing=" + pvausieyiVar.cvqmcfqz() + " isAttached=" + pvausieyiVar.cvgpnki());
        if (!zAitdjevuve) {
            hb.adwzbugqk(ccde, "showOverlay: 遮罩未启用 直接执行");
            C0197bp c0197bp = C0197bp.aatfw;
            Context applicationContext2 = platformAssistDaemonAfiwz.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            c0197bp.adwzbugqk(platformAssistDaemonAfiwz, applicationContext2, ccde);
            onReady.invoke();
            return;
        }
        if (!pvausieyiVar.cvqmcfqz() || !pvausieyiVar.cvgpnki()) {
            pvausieyiVar.fpistwzdj(platformAssistDaemonAfiwz, true, new Tu(1, platformAssistDaemonAfiwz, onReady));
            return;
        }
        hb.adwzbugqk(ccde, "showOverlay: 遮罩已在显示 直接执行");
        C0197bp c0197bp2 = C0197bp.aatfw;
        Context applicationContext3 = platformAssistDaemonAfiwz.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
        c0197bp2.adwzbugqk(platformAssistDaemonAfiwz, applicationContext3, ccde);
        onReady.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ehaibjlgk(PlatformAssistDaemon platformAssistDaemon, Function0 function0, boolean z2) {
        Hb.aatfw.adwzbugqk(ccde, "showOverlay: 首帧回调 drawn=" + z2);
        C0197bp c0197bp = C0197bp.aatfw;
        Context applicationContext = platformAssistDaemon.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        c0197bp.adwzbugqk(platformAssistDaemon, applicationContext, ccde);
        function0.invoke();
        return Unit.INSTANCE;
    }

    private final void ei() {
        if (this.silentRecoverRunning.compareAndSet(false, true)) {
            if (PlatformAssistDaemon.INSTANCE.aitdjevuve()) {
                this.silentRecoverRunning.set(false);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.silentRecoverWindowStartMs == 0 || jCurrentTimeMillis - this.silentRecoverWindowStartMs > 3600000) {
                this.silentRecoverWindowStartMs = jCurrentTimeMillis;
                this.silentRecoverWindowCount.set(0);
            }
            int iIncrementAndGet = this.silentRecoverWindowCount.incrementAndGet();
            if (iIncrementAndGet <= 3) {
                new Thread(new H1(this, 1)).start();
                return;
            }
            this.silentRecoverRunning.set(false);
            this.nextSilentRecoverAllowedAtMs = jCurrentTimeMillis + PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS;
            Hb.aatfw.afsjusblk(ccde, "静默恢复触发过频(" + iIncrementAndGet + "/h) 进入冷却15分钟");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6 A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #1 {all -> 0x0098, blocks: (B:23:0x0054, B:28:0x0060, B:30:0x0066, B:32:0x0086, B:37:0x009b, B:38:0x00a0, B:40:0x00a6, B:43:0x00c7, B:47:0x00d0, B:49:0x00d8, B:50:0x00e3, B:52:0x00ef, B:54:0x0101, B:55:0x0107, B:58:0x011a), top: B:77:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7 A[Catch: all -> 0x0098, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0098, blocks: (B:23:0x0054, B:28:0x0060, B:30:0x0066, B:32:0x0086, B:37:0x009b, B:38:0x00a0, B:40:0x00a6, B:43:0x00c7, B:47:0x00d0, B:49:0x00d8, B:50:0x00e3, B:52:0x00ef, B:54:0x0101, B:55:0x0107, B:58:0x011a), top: B:77:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0 A[Catch: all -> 0x0098, TRY_ENTER, TryCatch #1 {all -> 0x0098, blocks: (B:23:0x0054, B:28:0x0060, B:30:0x0066, B:32:0x0086, B:37:0x009b, B:38:0x00a0, B:40:0x00a6, B:43:0x00c7, B:47:0x00d0, B:49:0x00d8, B:50:0x00e3, B:52:0x00ef, B:54:0x0101, B:55:0x0107, B:58:0x011a), top: B:77:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8 A[Catch: all -> 0x0098, TryCatch #1 {all -> 0x0098, blocks: (B:23:0x0054, B:28:0x0060, B:30:0x0066, B:32:0x0086, B:37:0x009b, B:38:0x00a0, B:40:0x00a6, B:43:0x00c7, B:47:0x00d0, B:49:0x00d8, B:50:0x00e3, B:52:0x00ef, B:54:0x0101, B:55:0x0107, B:58:0x011a), top: B:77:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3 A[Catch: all -> 0x0098, TryCatch #1 {all -> 0x0098, blocks: (B:23:0x0054, B:28:0x0060, B:30:0x0066, B:32:0x0086, B:37:0x009b, B:38:0x00a0, B:40:0x00a6, B:43:0x00c7, B:47:0x00d0, B:49:0x00d8, B:50:0x00e3, B:52:0x00ef, B:54:0x0101, B:55:0x0107, B:58:0x011a), top: B:77:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0101 A[Catch: all -> 0x0098, TryCatch #1 {all -> 0x0098, blocks: (B:23:0x0054, B:28:0x0060, B:30:0x0066, B:32:0x0086, B:37:0x009b, B:38:0x00a0, B:40:0x00a6, B:43:0x00c7, B:47:0x00d0, B:49:0x00d8, B:50:0x00e3, B:52:0x00ef, B:54:0x0101, B:55:0x0107, B:58:0x011a), top: B:77:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x011a A[Catch: all -> 0x0098, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0098, blocks: (B:23:0x0054, B:28:0x0060, B:30:0x0066, B:32:0x0086, B:37:0x009b, B:38:0x00a0, B:40:0x00a6, B:43:0x00c7, B:47:0x00d0, B:49:0x00d8, B:50:0x00e3, B:52:0x00ef, B:54:0x0101, B:55:0x0107, B:58:0x011a), top: B:77:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:85:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x00a6, please report this as an issue */
    public static final void eisiyx(aatfw aatfwVar) throws Throwable {
        boolean z2;
        ReentrantLock reentrantLock;
        ffxhxfettt ffxhxfetttVarCcffgn;
        int iBfg;
        try {
            try {
                Context context = aatfwVar.context;
                if (context != null) {
                    aatfwVar.bolzggiu(context);
                    z2 = true;
                    int i = 1;
                    while (true) {
                        try {
                            PlatformAssistDaemon.Companion companion = PlatformAssistDaemon.INSTANCE;
                            if (!companion.aitdjevuve() && !aatfwVar.ddtotlpjz()) {
                                if (aatfwVar.globalRecoveryLock.tryLock(60L, TimeUnit.SECONDS)) {
                                    try {
                                        if (companion.aitdjevuve()) {
                                            reentrantLock = aatfwVar.globalRecoveryLock;
                                        } else if (aatfwVar.dgnkjysop()) {
                                            ffxhxfetttVarCcffgn = aatfwVar.ccffgn(context);
                                            if (ffxhxfetttVarCcffgn == null) {
                                                Hb.aatfw.afsjusblk(ccde, "恢复" + i + "次 ADB连接失败");
                                                aatfwVar.globalRecoveryLock.unlock();
                                            } else if (companion.aitdjevuve()) {
                                                reentrantLock = aatfwVar.globalRecoveryLock;
                                            } else {
                                                if (ffxhxfetttVarCcffgn.afx()) {
                                                    aatfwVar.cvgpnki();
                                                    Thread.sleep(3000L);
                                                    if (aatfwVar.ddtotlpjz()) {
                                                        Hb.aatfw.adwzbugqk(ccde, "恢复成功");
                                                        aatfwVar.consecutiveRecoverFailures.set(0);
                                                        iBfg = ffxhxfetttVarCcffgn.bfg();
                                                        if (iBfg > 0) {
                                                            aatfwVar.ecwq(context, iBfg);
                                                            aatfwVar.dmnbyvmnxe();
                                                        }
                                                        aatfwVar.dll();
                                                        String packageName = context.getPackageName();
                                                        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                                                        ffxhxfetttVarCcffgn.ayfrdqeyh(packageName);
                                                        reentrantLock = aatfwVar.globalRecoveryLock;
                                                    } else {
                                                        Hb.aatfw.afsjusblk(ccde, "恢复: 已部署但DXS未响应");
                                                    }
                                                } else {
                                                    Hb.aatfw.afsjusblk(ccde, "恢复: 二进制部署失败 断开ADB等待重试");
                                                    aatfwVar.ccde();
                                                }
                                                aatfwVar.globalRecoveryLock.unlock();
                                                Thread.sleep(3000 * (1 << (i - 1)));
                                            }
                                        } else {
                                            Hb hb = Hb.aatfw;
                                            hb.adwzbugqk(ccde, "恢复: 远程调试未开 清除旧端口 重开");
                                            ffxhxfettt ffxhxfetttVar = new ffxhxfettt(context);
                                            ffxhxfetttVar.acgpossk();
                                            ffxhxfetttVar.adwzbugqk();
                                            aatfwVar.fgxivodr(context);
                                            Thread.sleep(4000L);
                                            if (aatfwVar.dgnkjysop()) {
                                                hb.adwzbugqk(ccde, "恢复: 远程调试已开 继续发现端口");
                                                ffxhxfetttVarCcffgn = aatfwVar.ccffgn(context);
                                                if (ffxhxfetttVarCcffgn == null) {
                                                    Hb.aatfw.afsjusblk(ccde, "恢复" + i + "次 ADB连接失败");
                                                    aatfwVar.globalRecoveryLock.unlock();
                                                } else if (companion.aitdjevuve()) {
                                                    reentrantLock = aatfwVar.globalRecoveryLock;
                                                } else {
                                                    if (ffxhxfetttVarCcffgn.afx()) {
                                                        Hb.aatfw.afsjusblk(ccde, "恢复: 二进制部署失败 断开ADB等待重试");
                                                        aatfwVar.ccde();
                                                    } else {
                                                        aatfwVar.cvgpnki();
                                                        Thread.sleep(3000L);
                                                        if (aatfwVar.ddtotlpjz()) {
                                                            Hb.aatfw.adwzbugqk(ccde, "恢复成功");
                                                            aatfwVar.consecutiveRecoverFailures.set(0);
                                                            iBfg = ffxhxfetttVarCcffgn.bfg();
                                                            if (iBfg > 0) {
                                                                aatfwVar.ecwq(context, iBfg);
                                                                aatfwVar.dmnbyvmnxe();
                                                            }
                                                            aatfwVar.dll();
                                                            String packageName2 = context.getPackageName();
                                                            Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
                                                            ffxhxfetttVarCcffgn.ayfrdqeyh(packageName2);
                                                            reentrantLock = aatfwVar.globalRecoveryLock;
                                                        } else {
                                                            Hb.aatfw.afsjusblk(ccde, "恢复: 已部署但DXS未响应");
                                                        }
                                                    }
                                                    aatfwVar.globalRecoveryLock.unlock();
                                                    Thread.sleep(3000 * (1 << (i - 1)));
                                                }
                                            } else {
                                                hb.afsjusblk(ccde, "恢复: 无线调试开启失败 放弃");
                                                aatfwVar.nextSilentRecoverAllowedAtMs = System.currentTimeMillis() + 600000;
                                                reentrantLock = aatfwVar.globalRecoveryLock;
                                            }
                                        }
                                        reentrantLock.unlock();
                                        break;
                                    } catch (Throwable th) {
                                        aatfwVar.globalRecoveryLock.unlock();
                                        throw th;
                                    }
                                }
                                Hb.aatfw.afsjusblk(ccde, "恢复第" + i + "次 锁超时 跳过");
                                if (i == 5) {
                                    int iIncrementAndGet = aatfwVar.consecutiveRecoverFailures.incrementAndGet();
                                    long jMin = Math.min(((long) iIncrementAndGet) * ccffgn, 120L);
                                    Hb.aatfw.afsjusblk(ccde, "恢复失败5次 连续第" + iIncrementAndGet + "轮 冷却" + jMin + "分钟");
                                    aatfwVar.nextSilentRecoverAllowedAtMs = (jMin * ((long) 60) * 1000) + System.currentTimeMillis();
                                    break;
                                }
                                i++;
                            } else {
                                break;
                                break;
                            }
                        } catch (Exception e) {
                            e = e;
                            Hb.aatfw.afsjusblk(ccde, "恢复异常: " + e.getMessage());
                            if (z2) {
                                break;
                            }
                            aatfwVar.silentRecoverRunning.set(false);
                        }
                    }
                    aatfwVar.dvznmrkvm();
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    aatfwVar.dvznmrkvm();
                }
                aatfwVar.silentRecoverRunning.set(false);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            z2 = false;
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
                aatfwVar.dvznmrkvm();
            }
            aatfwVar.silentRecoverRunning.set(false);
            throw th;
        }
        aatfwVar.silentRecoverRunning.set(false);
    }

    private final void ejqawgnbzr(Context ctx) {
        try {
            File filesDir = ctx.getFilesDir();
            if (filesDir == null) {
                return;
            }
            afiwz afiwzVar = new afiwz(filesDir, this);
            this.configFileObserver = afiwzVar;
            afiwzVar.startWatching();
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("配置监听启动失败: ", e.getMessage(), Hb.aatfw, ccde);
        }
    }

    private final void ek(Function1<? super Boolean, Unit> onFinished) {
        PlatformAssistDaemon platformAssistDaemonAfiwz;
        Context context = this.context;
        if (context == null || (platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz()) == null) {
            return;
        }
        DxsSetupFlow dxsSetupFlow = new DxsSetupFlow(platformAssistDaemonAfiwz, context, false);
        this.flowRef.set(dxsSetupFlow);
        ccudb();
        ExecutorService executorService = this.executor;
        if (executorService != null) {
            executorService.execute(new I1(0, dxsSetupFlow, this, onFinished, platformAssistDaemonAfiwz));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void emwbvwcq(aatfw aatfwVar, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        aatfwVar.ek(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enn(DxsSetupFlow dxsSetupFlow, aatfw aatfwVar, Function1 function1, PlatformAssistDaemon platformAssistDaemon) {
        try {
            DxsSetupFlow.abwuff abwuffVarCvgpnki = dxsSetupFlow.cvgpnki(false);
            Hb.aatfw.adwzbugqk(ccde, "DXS流程结果: " + abwuffVarCvgpnki.afx() + " step=" + abwuffVarCvgpnki.agdkcbl() + " err=" + abwuffVarCvgpnki.afsjusblk());
            boolean z2 = abwuffVarCvgpnki.afx() == DxsSetupFlow.adwzbugqk.SUCCESS;
            if (z2) {
                aatfwVar.deployed.set(true);
                aatfwVar.dixuwxfg();
                aatfwVar.dmnbyvmnxe();
                aatfwVar.evam();
                aatfwVar.eu();
            }
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z2));
            }
        } catch (Exception e) {
            AbstractC0475jj.ayfrdqeyh("DXS流程异常: ", e.getMessage(), Hb.aatfw, ccde, e);
            fbybagv fbybagvVar = fbybagv.aatfw;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            fbybagv.afx(fbybagvVar, platformAssistDaemon, "DXS", "模块内部流程", "exception:".concat(message), null, 16, null);
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        }
    }

    private final void eoowdtybt(JSONObject payload, Wl response) throws JSONException {
        final Wl wl;
        Context context = this.context;
        if (context == null) {
            return;
        }
        final PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
        if (platformAssistDaemonAfiwz == null) {
            JSONObject jSONObjectPut = new JSONObject().put(Nj.KEY_SUCCESS, false).put("error", "无无障碍服务");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            response.adwzbugqk("dxs_result", jSONObjectPut);
            return;
        }
        DxsSetupFlow dxsSetupFlow = this.flowRef.get();
        if (dxsSetupFlow != null && dxsSetupFlow.fgxivodr()) {
            JSONObject jSONObjectPut2 = new JSONObject().put(Nj.KEY_SUCCESS, false).put("error", "已在运行中");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
            response.adwzbugqk("dxs_result", jSONObjectPut2);
            return;
        }
        edffbjho(false);
        final boolean zOptBoolean = payload.optBoolean("force", false);
        final DxsSetupFlow dxsSetupFlow2 = new DxsSetupFlow(platformAssistDaemonAfiwz, context, false, 4, null);
        this.flowRef.set(dxsSetupFlow2);
        ccudb();
        C0980xl.INSTANCE.anhzavru(true);
        ExecutorService executorService = this.executor;
        if (executorService != null) {
            wl = response;
            executorService.execute(new Runnable() { // from class: z.G1
                @Override // java.lang.Runnable
                public final void run() {
                    com.wave.zero.flow.features.dxs.aatfw.eqxi(dxsSetupFlow2, zOptBoolean, wl, this, platformAssistDaemonAfiwz);
                }
            });
        } else {
            wl = response;
        }
        JSONObject jSONObjectPut3 = new JSONObject().put("status", "running");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
        wl.adwzbugqk("dxs_started", jSONObjectPut3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void eqxi(DxsSetupFlow dxsSetupFlow, boolean z2, Wl wl, aatfw aatfwVar, PlatformAssistDaemon platformAssistDaemon) {
        try {
            try {
                DxsSetupFlow.abwuff abwuffVarCvgpnki = dxsSetupFlow.cvgpnki(z2);
                JSONObject jSONObject = new JSONObject();
                DxsSetupFlow.adwzbugqk adwzbugqkVarAfx = abwuffVarCvgpnki.afx();
                DxsSetupFlow.adwzbugqk adwzbugqkVar = DxsSetupFlow.adwzbugqk.SUCCESS;
                JSONObject jSONObjectPut = jSONObject.put(Nj.KEY_SUCCESS, adwzbugqkVarAfx == adwzbugqkVar).put("step", abwuffVarCvgpnki.agdkcbl().name());
                Object objAfsjusblk = abwuffVarCvgpnki.afsjusblk();
                if (objAfsjusblk == null) {
                    objAfsjusblk = JSONObject.NULL;
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("error", objAfsjusblk);
                Intrinsics.checkNotNull(jSONObjectPut2);
                wl.adwzbugqk("dxs_result", jSONObjectPut2);
                if (abwuffVarCvgpnki.afx() == adwzbugqkVar) {
                    aatfwVar.deployed.set(true);
                    aatfwVar.dixuwxfg();
                    aatfwVar.dmnbyvmnxe();
                    aatfwVar.evam();
                    aatfwVar.eu();
                    PlatformAssistDaemon platformAssistDaemon2 = platformAssistDaemon != null ? platformAssistDaemon : null;
                    if (platformAssistDaemon2 != null) {
                        try {
                            platformAssistDaemon2.jfgy();
                        } catch (Exception unused) {
                        }
                    }
                }
            } catch (Exception e) {
                Hb.aatfw.acgpossk(ccde, "DXS外部流程异常: " + e.getMessage(), e);
                fbybagv fbybagvVar = fbybagv.aatfw;
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                fbybagv.afx(fbybagvVar, platformAssistDaemon, "DXS", "外部指令流程", "exception:".concat(message), null, 16, null);
                JSONObject jSONObjectPut3 = new JSONObject().put(Nj.KEY_SUCCESS, false);
                String message2 = e.getMessage();
                if (message2 == null) {
                    message2 = "unknown";
                }
                JSONObject jSONObjectPut4 = jSONObjectPut3.put("error", message2);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
                wl.adwzbugqk("dxs_result", jSONObjectPut4);
            }
        } finally {
            C0980xl.INSTANCE.anhzavru(false);
        }
    }

    private final void esn() {
        Hb.aatfw.adwzbugqk(ccde, "检测到DXS部署标记 启动开机恢复监控");
        this.deployed.set(true);
        evam();
        eu();
        cffijftn();
    }

    private final void eu() {
        if (this.processMonitorStarted.compareAndSet(false, true)) {
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new cio(2));
            this.processMonitorScheduler = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
            if (scheduledExecutorServiceNewSingleThreadScheduledExecutor != null) {
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new H1(this, 0), 5000L, 5000L, TimeUnit.MILLISECONDS);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread eum(Runnable runnable) {
        Thread thread = new Thread(runnable, "dxs-process-monitor");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void euw(aatfw aatfwVar) {
        try {
            aatfwVar.bypu();
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("进程监控异常: ", e.getMessage(), Hb.aatfw, ccde);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread ewxvn(Runnable runnable) {
        Thread thread = new Thread(runnable, "dxs-reconnect");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void exp(aatfw aatfwVar, Context context) {
        aatfwVar.cl(context);
    }

    private final void eyklu() {
        try {
            FileObserver fileObserver = this.configFileObserver;
            if (fileObserver != null) {
                fileObserver.stopWatching();
            }
            this.configFileObserver = null;
        } catch (Exception unused) {
        }
    }

    private final void eyn(Wl response) throws JSONException {
        DxsSetupFlow dxsSetupFlow = this.flowRef.get();
        if (dxsSetupFlow != null) {
            dxsSetupFlow.ay();
        }
        C0980xl.INSTANCE.anhzavru(false);
        JSONObject jSONObjectPut = new JSONObject().put("status", "stopped");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        response.adwzbugqk("dxs_stopped", jSONObjectPut);
    }

    private final void ez() {
        ScheduledExecutorService scheduledExecutorService = this.processMonitorScheduler;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
        this.processMonitorScheduler = null;
        this.processMonitorStarted.set(false);
    }

    private final void ezgcls() {
        ScheduledExecutorService scheduledExecutorService = this.reconnectScheduler;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
        this.reconnectScheduler = null;
        frw();
        eyklu();
        dvznmrkvm();
    }

    private final void fbybagv(JSONObject payload, Wl response) {
        Context context = this.context;
        if (context == null) {
            return;
        }
        String strOptString = payload.optString("deviceId", BuildConfig.FLAVOR);
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() <= 0) {
            strOptString = null;
        }
        if (strOptString == null) {
            strOptString = uxtbqvaye.aatfw.abwuff(context);
        }
        new Thread(new Zu(strOptString, (Object) this, (Object) response, 7), "sync-device-id").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fejsdf(String str, aatfw aatfwVar, Wl wl) throws JSONException {
        try {
            String string = new JSONObject().put("deviceId", str).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Pair<Boolean, String> pairBsu = aatfwVar.bsu("/sync-device-id", "POST", string, 15000);
            boolean zBooleanValue = pairBsu.component1().booleanValue();
            String strComponent2 = pairBsu.component2();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Nj.KEY_COMMAND, "SYNC_DEVICE_ID");
            jSONObject.put(Nj.KEY_SUCCESS, zBooleanValue);
            jSONObject.put("response", strComponent2);
            Unit unit = Unit.INSTANCE;
            wl.adwzbugqk("side_panel_result", jSONObject);
        } catch (Exception e) {
            Hb.aatfw.afsjusblk(ccde, "SYNC_DEVICE_ID 失败: " + e.getMessage());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(Nj.KEY_COMMAND, "SYNC_DEVICE_ID");
            jSONObject2.put(Nj.KEY_SUCCESS, false);
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            jSONObject2.put("error", message);
            Unit unit2 = Unit.INSTANCE;
            wl.adwzbugqk("side_panel_result", jSONObject2);
        }
    }

    private final void ffwidxawdd(Context ctx) {
        Thread thread = new Thread(new J1(this, ctx, 1));
        thread.setDaemon(true);
        thread.setName("dxs-share-adb-config");
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ffxhxfettt(aatfw aatfwVar, Context context) {
        JSONObject jSONObjectOptJSONObject;
        try {
            Pair<Boolean, String> pairBsu = aatfwVar.bsu("/shareADBConfig", "GET", null, 3000);
            boolean zBooleanValue = pairBsu.component1().booleanValue();
            String strComponent2 = pairBsu.component2();
            if (zBooleanValue && !StringsKt.isBlank(strComponent2) && (jSONObjectOptJSONObject = new JSONObject(strComponent2).optJSONObject("data")) != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt("debugPort", 0);
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("paired", false);
                if (iOptInt <= 0 || !zOptBoolean) {
                    return;
                }
                new ffxhxfettt(context).bjbfx(iOptInt);
                aatfwVar.adbConnFailCount.set(0);
                aatfwVar.portResetBackoff.set(0);
                aatfwVar.heartbeatSkipCount.set(0);
            }
        } catch (Exception unused) {
        }
    }

    private final void fgxivodr(Context ctx) {
        String text;
        if (PlatformAssistDaemon.INSTANCE.aitdjevuve()) {
            return;
        }
        try {
            int iCgokpq = cgokpq();
            List listListOf = CollectionsKt.listOf(Integer.valueOf(iCgokpq));
            List<Integer> list = chkr;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Number) obj).intValue() != iCgokpq) {
                    arrayList.add(obj);
                }
            }
            Iterator it = CollectionsKt___CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList).iterator();
            while (it.hasNext()) {
                try {
                    URLConnection uRLConnectionOpenConnection = new URL("http://127.0.0.1:" + ((Number) it.next()).intValue() + "/openWifiDebug").openConnection();
                    Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setConnectTimeout(2000);
                    httpURLConnection.setReadTimeout(2000);
                    httpURLConnection.setRequestMethod("GET");
                    bqyxran(httpURLConnection);
                    int responseCode = httpURLConnection.getResponseCode();
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                        text = TextStreamsKt.readText(new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), ConstantsKt.DEFAULT_BUFFER_SIZE));
                    } catch (Exception unused) {
                        text = BuildConfig.FLAVOR;
                    }
                    httpURLConnection.disconnect();
                    if (responseCode == 200 && StringsKt.acgpossk(text, "true")) {
                        return;
                    }
                } catch (Exception unused2) {
                }
            }
            ContentResolver contentResolver = ctx.getContentResolver();
            try {
                Settings.Global.putInt(contentResolver, C0611nb.aatfw.ADB, 1);
                Settings.Global.putInt(contentResolver, C0611nb.aatfw.ADB_WIFI, 1);
                Thread.sleep(1000L);
                if (dgnkjysop()) {
                    return;
                }
            } catch (SecurityException e) {
                Hb.aatfw.afsjusblk(ccde, "Settings直接写入被拒: " + e.getMessage());
            }
            try {
                Settings.Global.putInt(contentResolver, C0611nb.aatfw.DEV, 1);
                Settings.Global.putInt(contentResolver, C0611nb.aatfw.ADB, 1);
                Settings.Global.putInt(contentResolver, C0611nb.aatfw.ADB_WIFI, 1);
                Thread.sleep(1500L);
                dgnkjysop();
                Unit unit = Unit.INSTANCE;
            } catch (Exception e2) {
                Hb.aatfw.afsjusblk(ccde, "恢复无线调试全失败: " + e2.getMessage());
            }
        } catch (Exception e3) {
            rdhgeljl.awabjxeyau("tryEnableWirelessDebug异常: ", e3.getMessage(), Hb.aatfw, ccde);
        }
    }

    private final void fpekqu(Wl response) throws JSONException {
        Context context = this.context;
        if (context == null) {
            JSONObject jSONObjectPut = new JSONObject().put(Nj.KEY_SUCCESS, false).put("error", "no context");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            response.adwzbugqk("dxs_uninstall_result", jSONObjectPut);
            return;
        }
        Hb hb = Hb.aatfw;
        hb.adwzbugqk(ccde, "=== DXS_UNINSTALL 开始 ===");
        DxsSetupFlow dxsSetupFlow = this.flowRef.get();
        if (dxsSetupFlow != null) {
            dxsSetupFlow.ay();
        }
        C0980xl.INSTANCE.anhzavru(false);
        ezgcls();
        ez();
        this.deployed.set(false);
        this.cachedDxsPort = 0;
        this.cachedRunning = false;
        this.lastAvailCheckTime = 0L;
        cio = 0;
        this.reconnecting.set(false);
        this.dxsFailCount.set(0);
        this.adbConnFailCount.set(0);
        context.getSharedPreferences(ces, 0).edit().putBoolean(cfqzbizuf, false).apply();
        edffbjho(true);
        context.getSharedPreferences(ccxzei, 0).edit().remove("dxs_port").apply();
        context.getSharedPreferences("dxs_adb", 0).edit().remove("debug_port").apply();
        hb.adwzbugqk(ccde, "DXS_UNINSTALL: 标记已清除 开始杀进程删文件");
        Thread thread = new Thread(new J1(this, context, 2), "dxs-uninstall");
        thread.setDaemon(true);
        thread.start();
        JSONObject jSONObjectPut2 = new JSONObject().put(Nj.KEY_SUCCESS, true);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        response.adwzbugqk("dxs_uninstall_result", jSONObjectPut2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fpistwzdj(aatfw aatfwVar, Context context) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL("http://127.0.0.1:" + aatfwVar.cgokpq() + "/shutdown").openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setConnectTimeout(2000);
            httpURLConnection.setReadTimeout(2000);
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.getResponseCode();
            httpURLConnection.disconnect();
        } catch (Exception unused) {
        }
        try {
            Thread.sleep(500L);
            ffxhxfettt ffxhxfetttVarCcffgn = aatfwVar.ccffgn(context);
            if (ffxhxfetttVarCcffgn != null) {
                ffxhxfetttVarCcffgn.aitdjevuve("pkill -9 dxs 2>/dev/null; killall -9 dxs 2>/dev/null");
                Thread.sleep(300L);
                ffxhxfetttVarCcffgn.aitdjevuve("rm -f /data/local/tmp/dxs /data/local/tmp/dxs.port /data/local/tmp/dxs.log /data/local/tmp/tpx");
                Hb.aatfw.adwzbugqk(ccde, "DXS_UNINSTALL: ADB清理完成");
            } else {
                Hb.aatfw.afsjusblk(ccde, "DXS_UNINSTALL: ADB连接失败 仅清除标记");
            }
            aatfwVar.ccde();
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("DXS_UNINSTALL: 清理异常 ", e.getMessage(), Hb.aatfw, ccde);
        }
        Hb.aatfw.adwzbugqk(ccde, "=== DXS_UNINSTALL 完成 ===");
    }

    private final void frw() {
        if (this.settingsObserverRegistered) {
            try {
                ContentObserver contentObserver = this.settingsObserver;
                Context context = this.context;
                if (contentObserver != null && context != null) {
                    context.getContentResolver().unregisterContentObserver(contentObserver);
                }
            } catch (Exception unused) {
            } finally {
                this.settingsObserver = null;
                this.settingsObserverRegistered = false;
            }
        }
    }

    private final boolean ftrwp() throws InterruptedException {
        for (int i = 0; i < 15; i++) {
            if (ddtotlpjz()) {
                return true;
            }
            Thread.sleep(1000L);
        }
        Hb.aatfw.afsjusblk(ccde, "DXS HTTP未就绪 仍尝试推送配置");
        return false;
    }

    @Override // z.Z3
    public Set<String> aatfw() {
        return this.supportedCommands;
    }

    @Override // z.Z3
    public void abwuff(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.cachedDxsPort = INSTANCE.abwuff(context);
        boolean zDapn = dapn();
        Hb.aatfw.adwzbugqk(ccde, "init: deployMarked=" + zDapn + " cachedPort=" + this.cachedDxsPort);
        if (zDapn) {
            esn();
            return;
        }
        Thread thread = new Thread(new H1(this, 3), "dxs-recover-mark");
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // z.Z3
    public void acgpossk(String command, JSONObject payload, Wl response) throws JSONException {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(response, "response");
        String upperCase = command.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case -1126530574:
                if (upperCase.equals("DXS_STATUS")) {
                    cgr(response);
                    break;
                }
                break;
            case -984941824:
                if (upperCase.equals("SYNC_DEVICE_ID")) {
                    fbybagv(payload, response);
                    break;
                }
                break;
            case -453335249:
                if (upperCase.equals("DXS_RESET")) {
                    dwecizibl(response);
                    break;
                }
                break;
            case -451981758:
                if (upperCase.equals("DXS_START")) {
                    eoowdtybt(payload, response);
                }
                break;
            case 1509441026:
                if (upperCase.equals("DXS_STOP")) {
                    eyn(response);
                    break;
                }
                break;
            case 1846786754:
                if (upperCase.equals("DXS_UNINSTALL")) {
                    fpekqu(response);
                    break;
                }
                break;
        }
    }

    @Override // z.Z3
    public boolean adwzbugqk() {
        return this.context != null;
    }

    @Override // z.Z3
    /* JADX INFO: renamed from: afiwz, reason: from getter */
    public String getModuleId() {
        return this.moduleId;
    }

    public final void bsocljmojg(ffxhxfettt adb) {
        Intrinsics.checkNotNullParameter(adb, "adb");
        synchronized (this.adbLock) {
            try {
                ffxhxfettt ffxhxfetttVar = this.persistAdb;
                if (ffxhxfetttVar != null) {
                    ffxhxfetttVar.ahdpsbxig();
                }
            } catch (Exception unused) {
            }
            this.persistAdb = adb;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Pair<Boolean, String> bsu(String path, String method, String body, int timeoutMs) {
        String text;
        Context context;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(method, "method");
        if (!StringsKt.bidzel(path, "/status") && !StringsKt.bidzel(path, "/actualPort") && !StringsKt.bidzel(path, "/setAppPort") && !StringsKt.bidzel(path, "/sensitiveAppDetected") && !StringsKt.bidzel(path, "/enableAllDebug") && !dapn()) {
            return new Pair<>(Boolean.FALSE, "dxs未部署");
        }
        int iCgokpq = cgokpq();
        List listMutableListOf = CollectionsKt.mutableListOf(Integer.valueOf(iCgokpq));
        Iterator<Integer> it = chkr.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue != iCgokpq) {
                listMutableListOf.add(Integer.valueOf(iIntValue));
            }
        }
        Iterator it2 = listMutableListOf.iterator();
        while (it2.hasNext()) {
            int iIntValue2 = ((Number) it2.next()).intValue();
            try {
                URLConnection uRLConnectionOpenConnection = new URL("http://127.0.0.1:" + iIntValue2 + path).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    httpURLConnection.setConnectTimeout(timeoutMs);
                    httpURLConnection.setReadTimeout(timeoutMs);
                    httpURLConnection.setRequestMethod(method);
                    bqyxran(httpURLConnection);
                    if (body != null && (Intrinsics.areEqual(method, "POST") || Intrinsics.areEqual(method, "PUT"))) {
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setRequestProperty("Content-Type", "application/json");
                        OutputStream outputStream = httpURLConnection.getOutputStream();
                        try {
                            byte[] bytes = body.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            outputStream.write(bytes);
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(outputStream, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(outputStream, th);
                                throw th2;
                            }
                        }
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), ConstantsKt.DEFAULT_BUFFER_SIZE);
                        try {
                            text = TextStreamsKt.readText(bufferedReader);
                            CloseableKt.closeFinally(bufferedReader, null);
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(bufferedReader, th3);
                                throw th4;
                            }
                        }
                    } catch (Exception unused) {
                        InputStream errorStream = httpURLConnection.getErrorStream();
                        if (errorStream != null) {
                            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(errorStream, Charsets.UTF_8), ConstantsKt.DEFAULT_BUFFER_SIZE);
                            try {
                                String text2 = TextStreamsKt.readText(bufferedReader2);
                                CloseableKt.closeFinally(bufferedReader2, null);
                                if (text2 != null) {
                                    text = text2;
                                }
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    CloseableKt.closeFinally(bufferedReader2, th5);
                                    throw th6;
                                }
                            }
                        }
                        text = BuildConfig.FLAVOR;
                    }
                    if (responseCode == 200) {
                        if (iIntValue2 != iCgokpq && (context = this.context) != null) {
                            this.cachedDxsPort = iIntValue2;
                            ecwq(context, iIntValue2);
                        }
                        Pair<Boolean, String> pair = new Pair<>(Boolean.TRUE, text);
                        httpURLConnection.disconnect();
                        return pair;
                    }
                    httpURLConnection.disconnect();
                } catch (Throwable th7) {
                    httpURLConnection.disconnect();
                    throw th7;
                }
            } catch (ConnectException unused2) {
                continue;
            } catch (Exception e) {
                Hb.aatfw.afsjusblk(ccde, "DXS API调用异常 端口=" + iIntValue2 + " 路径=" + path + ": " + e.getMessage());
            }
        }
        return new Pair<>(Boolean.FALSE, "所有端口均失败");
    }

    public final void cffijftn() {
        new Thread(new H1(this, 2)).start();
    }

    public final ffxhxfettt cgdldbywkz() {
        ffxhxfettt ffxhxfetttVar;
        synchronized (this.adbLock) {
            ffxhxfetttVar = this.persistAdb;
        }
        return ffxhxfetttVar;
    }

    public final void cvgpnki() {
        this.lastAvailCheckTime = 0L;
    }

    public final boolean cxxnsj() {
        if (!dapn()) {
            this.cachedRunning = false;
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastAvailCheckTime < 30000) {
            return this.cachedRunning;
        }
        boolean zDdtotlpjz = ddtotlpjz();
        this.cachedRunning = zDdtotlpjz;
        this.lastAvailCheckTime = jCurrentTimeMillis;
        return zDdtotlpjz;
    }

    public final boolean dapn() {
        Context context = this.context;
        if (context == null) {
            return false;
        }
        try {
            return context.getSharedPreferences(ces, 0).getBoolean(cfqzbizuf, false);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean ddtotlpjz() {
        int iCgokpq = cgokpq();
        if (coo(iCgokpq)) {
            if (!dapn()) {
                dixuwxfg();
            }
            return true;
        }
        if (dapn() && dgfqxwcseg(iCgokpq)) {
            Hb.aatfw.afsjusblk(ccde, "DXS端口" + iCgokpq + " 被占用但/status不通，不再按存活处理");
        }
        Iterator<Integer> it = chkr.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue != iCgokpq && coo(iIntValue)) {
                Context context = this.context;
                if (context != null) {
                    this.cachedDxsPort = iIntValue;
                    ecwq(context, iIntValue);
                }
                if (!dapn()) {
                    dixuwxfg();
                }
                return true;
            }
        }
        if (!dapn()) {
            return false;
        }
        Iterator<Integer> it2 = chkr.iterator();
        while (it2.hasNext()) {
            int iIntValue2 = it2.next().intValue();
            if (iIntValue2 != iCgokpq && dgfqxwcseg(iIntValue2)) {
                Hb.aatfw.afsjusblk(ccde, "候选DXS端口" + iIntValue2 + " 被占用但/status不通，跳过误判");
            }
        }
        return false;
    }

    @Override // z.Z3
    public void destroy() {
        DxsSetupFlow dxsSetupFlow = this.flowRef.get();
        if (dxsSetupFlow != null) {
            dxsSetupFlow.ay();
        }
        Job job = this.finalGrantJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.finalGrantJob = null;
        C0980xl.INSTANCE.anhzavru(false);
        frw();
        ezgcls();
        ez();
        ExecutorService executorService = this.executor;
        if (executorService != null) {
            executorService.shutdownNow();
        }
        this.executor = null;
    }

    public final void djpevh() {
        edffbjho(false);
        dixuwxfg();
        dmnbyvmnxe();
        this.deployed.set(true);
        evam();
        eu();
        cffijftn();
    }

    public final void dmnbyvmnxe() {
        this.cachedRunning = true;
        this.lastAvailCheckTime = System.currentTimeMillis();
        this.deployFinishedAtMs = System.currentTimeMillis();
    }

    public final void dp() {
        PlatformAssistDaemon platformAssistDaemonAfiwz;
        Context context = this.context;
        if (context == null || (platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz()) == null) {
            return;
        }
        DxsSetupFlow dxsSetupFlow = this.flowRef.get();
        if ((dxsSetupFlow == null || !(dxsSetupFlow.fgxivodr() || dxsSetupFlow.ffwidxawdd())) && !INSTANCE.afiwz(context)) {
            C0980xl.INSTANCE.anhzavru(true);
            efbt(new wslymtj(platformAssistDaemonAfiwz, context, this));
        }
    }

    public final void dv() {
        Context context = this.context;
        if (context == null || dapn()) {
            return;
        }
        if (dbbhyqtcah()) {
            Hb.aatfw.adwzbugqk(ccde, "DXS已被服务端禁用 跳过恢复");
            return;
        }
        Iterator<Integer> it = chkr.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (coo(iIntValue)) {
                this.cachedDxsPort = iIntValue;
                ecwq(context, iIntValue);
                dixuwxfg();
                Hb.aatfw.adwzbugqk(ccde, "端口探测恢复部署标记 port=" + iIntValue);
                return;
            }
        }
        int i = context.getSharedPreferences(ccxzei, 0).getInt("dxs_port", 0);
        if (i <= 0) {
            if (INSTANCE.afiwz(context) && uxtbqvaye.aatfw.ajquo(context)) {
                Hb.aatfw.adwzbugqk(ccde, "适配已完成且DXS开启 恢复标记");
                dixuwxfg();
                return;
            }
            return;
        }
        Hb.aatfw.adwzbugqk(ccde, "发现缓存端口" + i + " DXS曾部署过 恢复标记");
        dixuwxfg();
    }

    public final void dzlvh() {
        this.reconnecting.set(false);
        this.dxsFailCount.set(0);
        cvgpnki();
    }

    public final void ecwq(Context ctx, int port) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        INSTANCE.afx(ctx, port);
        this.cachedDxsPort = port;
    }

    public final synchronized void evam() {
        ScheduledExecutorService scheduledExecutorService = this.reconnectScheduler;
        if (scheduledExecutorService != null) {
            Intrinsics.checkNotNull(scheduledExecutorService);
            if (!scheduledExecutorService.isShutdown()) {
                return;
            }
        }
        Context context = this.context;
        if (context == null) {
            return;
        }
        dvjqq(context);
        ejqawgnbzr(context);
        ffwidxawdd(context);
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new cio(4));
        this.reconnectScheduler = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        if (scheduledExecutorServiceNewSingleThreadScheduledExecutor != null) {
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new J1(this, context, 0), ccffgn, ccffgn, TimeUnit.SECONDS);
        }
    }
}
