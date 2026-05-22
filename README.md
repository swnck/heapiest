
# heapiest

A small Java + JNI playground for simulating heap allocation from native code.

The project currently contains a single Java entry point, which loads a native library and calls a JNI method that allocates and fills a large buffer on the native heap.

## Requirements
- Java 21 or newer recommended
- Gradle Wrapper (./gradlew)
- A native toolchain if you want to build the JNI library
  - macOS: clang or gcc
  - Linux: gcc
  - Windows: MSVC or MinGW, depending on how you build the native library

## Build 

Build the native library and run the application:
```bash
javac -h . src/main/java/com/swnck/heapiest/SimulateHeapOverflow.java 

gcc -shared -fPIC \
  -I"$JAVA_HOME/include" \
  -I"$JAVA_HOME/include/darwin" \
  com_swnck_heapiest_SimulateHeapOverflow.c \
  -o libnative.dylib
```

```bash
./gradlew build

java -jar build/libs/heapiest-1.0-SNAPSHOT.jar
```

## Warning
We enable native access to the JVM by default.
This is not recommended for production use.