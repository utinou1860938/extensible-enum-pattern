package com.example.demo.enums.config;

import java.util.List;
import java.util.Map;

/**
 * Enumのオプション情報を保持するレコード。
 * <p>
 * フロントエンド向けにEnum値の一覧とラベルのマッピングを提供する。
 * </p>
 *
 * @param values Enum値の名前リスト（例: {@code ["PENDING", "APPROVED", "REJECTED"]}）
 * @param labels Enum値の名前からラベルへのマッピング（例: {@code {"PENDING": "申請中"}}）
 */
public record OptionsBundle(List<String> values, Map<String, String> labels) {}
