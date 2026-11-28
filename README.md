# Keyword callsites in GraalVM native-image

Clojure master (92ce2a8), GraalVM 25.0.4.

`reflect-config.json` registers `clojure.lang.IFn` for the
`findVirtual` lookup in `VarCallSite.bootstrap`.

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

## Direct linking

```
clojure -M:1.12:bench
clojure -M:1.12:dl:bench
clojure -M:bench
clojure -M:dl:bench
```

Mean ns per call, criterium `quick-benchmark`, JDK 25:

| | 1.12.7 | 1.12.7 + DL | master | master + DL |
|---|---|---|---|---|
| `(:a record)` | 2.02 | 0.95 | 1.25 | 2.91 |
| `(get record :a)` | 3.11 | 3.14 | 3.50 | 2.48 |
| `(:a map)` | 5.28 | 5.15 | 1.78 | 3.33 |
| `(get map :a)` | 4.02 | 3.90 | 2.67 | 3.22 |

With direct linking, `(:a record)` compiles to a call to `get-const-kw` instead of an `ILookupThunk` field read.
