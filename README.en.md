# Object2String — Java object-to-string utility

[中文](./readme.md) · **English**

A small Java utility that converts common objects to strings for application field processing. It is not a JSON serializer.

## Conversion rules

| Input | Result |
| --- | --- |
| `null` | Empty string |
| `String` | Original string with ordinary spaces removed |
| `String[]` | First item if index 0 is non-null; an empty array returns an empty string |
| `Date` | Midnight formats as `yyyy-MM-dd`; other times as `yyyy-MM-dd HH:mm:ss` |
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

## Status

This repository contains source examples rather than a standalone package. No build manifest, tests or independent license file were found; integration and testing are required in the consuming project.
