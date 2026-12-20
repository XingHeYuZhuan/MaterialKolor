package dev.drewhamilton.poko

// 本地注解桩：OHOS 社区依赖线没有 poko-annotations 的 KLIB 变体，
// 这里只提供注解声明让 @Poko 通过编译；不生成 equals/hashCode/toString。
@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.BINARY)
public annotation class Poko {
    @Target(AnnotationTarget.PROPERTY, AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD)
    @Retention(AnnotationRetention.BINARY)
    public annotation class ReadArrayContent
}
