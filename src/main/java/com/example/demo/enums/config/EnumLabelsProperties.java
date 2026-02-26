package com.example.demo.enums.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Enumの値に対応するラベルを定義するプロパティクラス。
 * <p>
 * {@code business-labels.yml}などのプロパティファイルからEnumのラベルを読み込む。
 * プロパティの構造は、{@code business.labels.<カテゴリ名>.<Enum値>}となっている。
 * </p>
 *
 * <h2>設定例</h2>
 * <pre>{@code
 * business:
 *   labels:
 *     approval-status:
 *       PENDING: "申請中"
 *       APPROVED: "承認済"
 * }</pre>
 *
 * @see EnumLabelInitializer
 */
@Component
@ConfigurationProperties(prefix = "business")
@Getter
@Setter
public class EnumLabelsProperties {
    /**
     * key = カテゴリ名（approval-status 等）
     * value = { Enum名 -> label }
     */
    private Map<String, Map<String, String>> labels;
}
