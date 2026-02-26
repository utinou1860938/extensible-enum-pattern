package com.example.demo.enums.config;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * アプリケーション起動時にEnumのラベルを初期化するクラス。
 * <p>
 * {@link EnumLabelsProperties}から定義されたラベルを読み込み、
 * {@link ExposedEnumRegistry}に登録されたEnumクラスに対応するラベルを
 * {@link EnumLabelStore}に登録する。
 * これにより、アプリケーション全体でEnumの値に対応するラベルを一元管理できるようになる。
 * </p>
 *
 * <h2>初期化の流れ</h2>
 * <ol>
 *   <li>プロパティファイルからラベル定義を読み込み（{@link EnumLabelsProperties}）</li>
 *   <li>公開対象のEnumクラス一覧を取得（{@link ExposedEnumRegistry}）</li>
 *   <li>各Enumクラスに対応するラベルを{@link EnumLabelStore}に登録</li>
 * </ol>
 *
 * @see EnumLabelsProperties
 * @see ExposedEnumRegistry
 * @see EnumLabelStore
 */
@Component
@RequiredArgsConstructor
public class EnumLabelInitializer {

    /** プロパティファイルから読み込んだラベル定義 */
    private final EnumLabelsProperties props;

    /** 公開対象のEnumクラスを管理するレジストリ */
    private final ExposedEnumRegistry registry;

    /** ラベルを保持するストア */
    private final EnumLabelStore store;

    /**
     * アプリケーション起動時にEnumラベルを初期化する。
     * <p>
     * {@link ExposedEnumRegistry}に登録された各Enumクラスについて、
     * プロパティファイルで定義されたラベルを{@link EnumLabelStore}に登録する。
     * プロパティが未定義の場合は処理をスキップする。
     * </p>
     */
    @PostConstruct
    public void init() {
        Map<String, Map<String, String>> allLabels = props.getLabels();
        if (allLabels == null) return;

        registry.all().forEach((key, enumClass) -> {
            Map<String, String> labels = allLabels.get(key);
            if (labels != null) {
                store.register(enumClass, labels);
            }
        });
    }
}
