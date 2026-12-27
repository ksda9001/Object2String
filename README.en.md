# Object2String — Java object-to-string utility

[中文](./readme.md) · **English**

A small Java utility that converts common objects to strings for application field processing. It is not a JSON serializer.

## Conversion rules

| Input | Result |
| --- | --- |
| `null` | Empty string |
| `String` | Original string with ordinary spaces removed |
| `String[]` | First item if index 0 is non-null; an empty array returns an empty string |
| `Date` | Midnight formats as `yyyy-MM-dd`; other times return `yyyy-MM-ddHH:mm:ss` after the final space removal |
| `Long` and other objects | `String.valueOf` |
| Conversion exception | Empty string |

## Usage

Copy [ObjectUtil.java](ObjectUtil.java) into a Java 8+ project and add Apache Commons Lang 3 (`org.apache.commons.lang3.StringUtils`):

```java
String result = ObjectUtil.getString("a b "); // "ab"
String empty = ObjectUtil.getString(null);     // ""
```

Date formatting uses the system time zone. The implementation removes every ordinary space, not just leading/trailing spaces; it is unsuitable where original whitespace must be preserved.

## Files

- `ObjectUtil.java`: implementation using immutable `DateTimeFormatter`.
- `ObjectUtilOld.java`: older `ThreadLocal<SimpleDateFormat>` implementation with `clearThreadLocals()`. Both files declare the public class `ObjectUtil`; choose one and match the filename instead of compiling both. The old implementation uses Java 8 lambda/withInitial, so its comment alone does not establish Java 7 support.

## Minimal runnable example

In a Java 8+ Maven project, place [ObjectUtil.java](ObjectUtil.java) in the caller's package and add Apache Commons Lang 3. Example dependency coordinates (align the version with your project's supported dependencies):

```xml
<dependency>
  <groupId>org.apache.commons</groupId>
  <artifactId>commons-lang3</artifactId>
  <version>3.12.0</version>
</dependency>
```

```java
public class Demo {
    public static void main(String[] args) {
        System.out.println(ObjectUtil.getString(" A B "));  // AB
        System.out.println(ObjectUtil.getString(new String[]{"first", "second"})); // first
        System.out.println(ObjectUtil.getString(42L)); // 42
        System.out.println("[" + ObjectUtil.getString(null) + "]"); // []
    }
}
```

The final return statement also removes the space in formatted dates. Accordingly, 2025-01-02 03:04:05 in the system time zone returns `2025-01-0203:04:05`, whereas midnight returns `2025-01-02`. If you need to keep the date separator, business-text whitespace or original object types, or distinguish conversion errors from null, use a dedicated conversion or serialization tool.

## Status

This repository contains source examples rather than a standalone package. No build manifest, tests or independent license file were found; integration and testing are required in the consuming project.

