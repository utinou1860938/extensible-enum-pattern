package com.example.demo.enums.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.AnnotationTypeFilter;
import org.springframework.stereotype.Component;

import java.util.*;

/**
 * {@link ExposedOptions}アノテーションが付与されたEnumクラスをスキャンして、キーとクラスのマッピングを保持するレジストリ。
 * <p>
 * アプリケーション起動時に指定されたベースパッケージ配下をスキャンし、
 * {@link ExposedOptions}アノテーションが付与されたEnumクラスを自動的に検出・登録する。
 * 登録されたEnumは、クラス名をkebab-case形式に変換したキーでアクセスできる。
 * </p>
 *
 * <h2>設定例</h2>
 * <pre>{@code
 * app:
 *   option-enum:
 *     base-package: com.example.demo.enums
 * }</pre>
 *
 * @see ExposedOptions
 */
@Component
public class ExposedEnumRegistry {

    /** kebab-case形式のキーとEnumクラスのマッピング */
    private final Map<String, Class<? extends Enum<?>>> byKey = new LinkedHashMap<>();

    /**
     * 指定されたベースパッケージをスキャンして、{@link ExposedOptions}アノテーションが付与されたEnumを登録する。
     *
     * @param basePackage スキャン対象のベースパッケージ（{@code app.option-enum.base-package}プロパティから取得）
     * @throws IllegalStateException 同じキーを持つEnumが複数存在する場合、またはクラスの読み込みに失敗した場合
     */
    public ExposedEnumRegistry(@Value("${app.option-enum.base-package}") String basePackage) {

        var scanner = new ClassPathScanningCandidateComponentProvider(false);
        scanner.addIncludeFilter(new AnnotationTypeFilter(ExposedOptions.class));

        for (var bd : scanner.findCandidateComponents(basePackage)) {
            try {
                Class<?> clazz = Class.forName(bd.getBeanClassName());
                if (!clazz.isEnum()) continue;

                @SuppressWarnings("unchecked")
                Class<? extends Enum<?>> enumClass = (Class<? extends Enum<?>>) clazz;

                String key = toKebabCase(enumClass.getSimpleName());
                if (byKey.containsKey(key)) {
                    throw new IllegalStateException("Duplicate options key: " + key + " for " + enumClass.getName());
                }
                byKey.put(key, enumClass);

            } catch (ClassNotFoundException e) {
                throw new IllegalStateException(e);
            }
        }

    }

    /**
     * 登録された全てのEnumクラスを取得する。
     *
     * @return kebab-case形式のキーとEnumクラスの不変マップ
     */
    public Map<String, Class<? extends Enum<?>>> all() {
        return Collections.unmodifiableMap(byKey);
    }

    private String toKebabCase(String s) {
        return s.replaceAll("([a-z])([A-Z])", "$1-$2").toLowerCase(Locale.ROOT);
    }
}
