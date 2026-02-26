package com.example.demo.enums.config;

import java.lang.annotation.*;

/**
 * マーカーアノテーション
 * <p>
 * このアノテーションが付与されたクラスは、外部に公開されるオプションであることを示す。
 * Enumのクラスに付与することで、/api/optionsの公開されるオプションのリストに含まれることを示す。
 * </p>
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ExposedOptions {
}
