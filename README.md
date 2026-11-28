# Keyword callsites in GraalVM native-image

Clojure master (92ce2a8), GraalVM 25.0.4.

`reflect-config.json` registers `clojure.lang.IFn` for the
`findVirtual` lookup in `VarCallSite.bootstrap`.

`src-java/repro/graal/Target_clojure_lang_VarCallSite.java` substitutes
`VarCallSite.bootstrap` to return a `ConstantCallSite` bound to an invoker
with a mutable delegate. With it, the native image prints `1`.

## Install Clojure master

```
git clone https://github.com/clojure/clojure.git
cd clojure
mvn -Dmaven.test.skip=true install
```

## Clojure master

```
clojure -T:build uber
java -jar target/repro.jar
native-image -jar target/repro.jar -o target/repro
./target/repro
```

JVM:

```
Clojure 1.13.0-master-SNAPSHOT
1
```

Native:

```
Clojure 1.13.0-master-SNAPSHOT
Exception in thread "main" java.lang.BootstrapMethodError: com.oracle.svm.core.jdk.UnsupportedFeatureError: Unsupported method java.lang.invoke.MethodHandleNatives.setCallSiteTargetNormal(CallSite, MethodHandle) is reachable
	at repro.core$lookup.invokeStatic(core.clj:4)
	...
Caused by: com.oracle.svm.core.jdk.UnsupportedFeatureError: Unsupported method java.lang.invoke.MethodHandleNatives.setCallSiteTargetNormal(CallSite, MethodHandle) is reachable
	...
	at java.base/java.lang.invoke.MutableCallSite.setTarget(MutableCallSite.java:156)
	at clojure.lang.VarCallSite.setInvoker(VarCallSite.java:50)
```

## Clojure 1.12.7

```
clojure -T:build uber :aliases '[:1.12]'
native-image -jar target/repro.jar -o target/repro
./target/repro
```

```
Clojure 1.12.7
1
```
