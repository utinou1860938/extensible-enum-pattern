package com.example.demo;

import com.example.demo.enums.config.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Enumのオプション一覧を公開するREST APIコントローラー。
 * <p>
 * {@link ExposedOptions}アノテーションが付与されたEnumクラスの一覧を、
 * フロントエンド向けのセレクトオプション形式で提供する。
 * </p>
 *
 * <h2>エンドポイント</h2>
 * <ul>
 *   <li>{@code GET /api/options} - 全ての公開Enumオプションを取得</li>
 * </ul>
 *
 * <h2>レスポンス例</h2>
 * <pre>{@code
 * {
 *   "approval-status": {
 *     "values": ["PENDING", "APPROVED", "REJECTED"],
 *     "labels": {"PENDING": "申請中", "APPROVED": "承認済", "REJECTED": "却下"}
 *   },
 *   "payment-method": {
 *     "values": ["CREDIT", "CASH"],
 *     "labels": {"CREDIT": "クレジット", "CASH": "現金"}
 *   }
 * }
 * }</pre>
 *
 * @see ExposedEnumRegistry
 * @see EnumLabelStore
 * @see OptionsBundle
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/options")
public class OptionsController {

    /** 公開対象のEnumクラスを管理するレジストリ */
    private final ExposedEnumRegistry registry;

    /** Enumの値に対応するラベルを提供するストア */
    private final EnumLabelStore labelStore;

    /**
     * 全ての公開Enumオプションを取得する。
     * <p>
     * {@link ExposedOptions}アノテーションが付与された全てのEnumクラスについて、
     * kebab-case形式のキーと{@link OptionsBundle}のリストのマッピングを返す。
     * </p>
     *
     * @return キー（kebab-case形式のEnum名）と選択肢リストのマップ
     */
    @GetMapping
    public Map<String, OptionsBundle> all() {
        Map<String, OptionsBundle> result = new LinkedHashMap<>();

        registry.all().forEach((key, enumClass) -> {
            List<String> values = enumValues(enumClass);
            Map<String, String> labels = labelStore.labelsOf(enumClass);

            result.put(key, new OptionsBundle(values, labels));
        });

        return result;
    }

    private List<String> enumValues(Class<? extends Enum<?>> enumClass) {
        Enum<?>[] constants = enumClass.getEnumConstants();
        if (constants == null) return List.of();

        List<String> list = new ArrayList<>(constants.length);
        for (Enum<?> e : constants) list.add(e.name());
        return list;
    }
}
