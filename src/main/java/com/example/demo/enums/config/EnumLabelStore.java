package com.example.demo.enums.config;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Enumの値に対応するラベルを保持するストア。
 * <p>
 * Enumクラスとその値に対応するラベルのマッピングを保持し、
 * アプリケーション全体で一貫したラベル取得を提供する。
 * スレッドセーフな{@link ConcurrentHashMap}を使用して実装されている。
 * </p>
 *
 * @see EnumLabelInitializer
 */
@Component
public class EnumLabelStore {
    /**
     * Enumクラスから各Enum値のラベルへのマッピング。
     * <p>
     * 構造: enumClass -> (enumName -> label)
     * </p>
     * 例: {@code ApprovalStatus.class -> {"PENDING":"申請中", "APPROVED":"承認済", ...}}
     */
    private final Map<Class<? extends Enum<?>>, Map<String, String>> store = new ConcurrentHashMap<>();

    /**
     * 指定されたEnumクラスのラベルマッピングを登録する。
     *
     * @param enumClass 登録対象のEnumクラス
     * @param labels    Enum値の名前からラベルへのマッピング（nullの場合は登録をスキップ）
     */
    public void register(Class<? extends Enum<?>> enumClass, Map<String, String> labels) {
        if (labels == null) return;
        store.put(enumClass, Map.copyOf(labels));
    }

    /**
     * 指定されたEnumクラスのラベルマッピングを取得する。
     *
     * @param enumClass 取得対象のEnumクラス
     * @return Enum値の名前からラベルへのマッピング（登録がない場合は空のMap）
     */
    public Map<String, String> labelsOf(Class<? extends Enum<?>> enumClass) {
        return store.getOrDefault(enumClass, Map.of());
    }
}
