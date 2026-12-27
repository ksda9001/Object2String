# Object2String — Java 对象转换为字符串

**中文** · [English](README.en.md)

轻量 Java 工具类，将常见对象转换为适合业务字段处理的字符串。它不是 JSON 序列化器。

## 行为

| 输入 | 输出规则 |
| --- | --- |
| `null` | 空字符串 |
| `String` | 原字符串去除普通空格 |
| `String[]` | 取索引 0 的元素；空数组或首元素为 null 时返回空字符串 |
| `Date` | 午夜为 `yyyy-MM-dd`；其他时间最终删除分隔空格，返回 `yyyy-MM-ddHH:mm:ss` |
| `Long` 及其他对象 | `String.valueOf` |
| 转换异常 | 空字符串 |

## 使用

将 [ObjectUtil.java](ObjectUtil.java) 放入 Java 8+ 项目，添加 Apache Commons Lang 3（`org.apache.commons.lang3.StringUtils`）依赖：

```java
String result = ObjectUtil.getString("a b "); // "ab"
String empty = ObjectUtil.getString(null);     // ""
```

日期转换使用系统默认时区。代码会删除所有普通空格，而不只是首尾空格，不适用于需要原样保留格式的文本。

## 文件说明

- `ObjectUtil.java`：使用不可变 `DateTimeFormatter` 的实现。
- `ObjectUtilOld.java`：使用 `ThreadLocal<SimpleDateFormat>` 的历史实现，包含 `clearThreadLocals()`。两个文件均声明公有类 `ObjectUtil`；不要同时编译，应选择一种并保持文件名匹配。旧实现含 Java 8 的 lambda/withInitial，不能据注释断言兼容 Java 7。

## 最小可运行示例

在 Java 8+ Maven 工程中，将 [ObjectUtil.java](ObjectUtil.java) 放入与调用示例相同的包，添加 Apache Commons Lang 3。下面是依赖坐标示例（版本应统一采用项目兼容版本）：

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

源码在最终返回时还会删除日期格式中的空格。因此系统时区下的 2025-01-02 03:04:05 实际结果为 `2025-01-0203:04:05`，午夜为 `2025-01-02`。如果需要保留日期分隔空格、业务文本中的所有空白、原始对象类型或区分转换错误与 null，请使用专门的转换/序列化工具。

## 项目状态

仓库只有源码示例，没有构建清单、测试或独立许可证文件；需要在自己的工程中集成和验证。

